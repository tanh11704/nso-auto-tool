package nso.farm;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.*;
import java.util.jar.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;

/**
 * Verifies offline (without loading any classes) that a mod JAR satisfies every legacy member descriptor used by the
 * farm reflection boundary plus the in-memory guard patch targets and MIDlet manifest metadata.
 */
public final class ModCompat {
    public record Result(boolean ok, List<String> missing, String midletName, String midletClass, String suite) {}
    private record MemberSpec(String owner, String name, String descriptor, String kind) {}
    private record GuardSpec(String owner, String name, String descriptor, boolean isStatic) {}

    private static final List<GuardSpec> GUARD_TARGETS = List.of(
        new GuardSpec("bv", "s", "()Ljava/lang/String;", true),
        new GuardSpec("bP", "x", "(LaL;)V", false),
        new GuardSpec("bK", "F", "(I)V", false),
        new GuardSpec("bK", "b", "(III)V", false),
        new GuardSpec("bK", "a", "(BIII)V", false)
    );
    private static final int MAX_MISSING = 50;
    private static final List<MemberSpec> MANIFEST_MEMBERS = loadManifest();

    private ModCompat() {}

    private static List<MemberSpec> loadManifest() {
        try (InputStream in = ModCompat.class.getResourceAsStream("/farm/legacy-members.json")) {
            if (in == null) throw new IllegalStateException("LEGACY_MEMBERS_MANIFEST_MISSING");
            Map<String, Object> root = Data.object(new String(in.readAllBytes(), StandardCharsets.UTF_8), 2 << 20);
            Object raw = root.get("members");
            if (!(raw instanceof List<?> list)) throw new IllegalStateException("INVALID_LEGACY_MEMBERS_MANIFEST");
            List<MemberSpec> out = new ArrayList<>(list.size());
            for (Object item : list) {
                Map<String, Object> m = Data.map(item);
                out.add(new MemberSpec(Data.str(m, "owner"), Data.str(m, "name"), Data.str(m, "descriptor"), Data.str(m, "kind")));
            }
            return List.copyOf(out);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static Result check(Path jarPath) throws IOException {
        List<String> missing = new ArrayList<>();
        String midletName = "";
        String midletClass = "";
        String suite = "";
        try (JarFile jar = new JarFile(jarPath.toFile(), false)) {
            Manifest mf = jar.getManifest();
            Attributes attrs = mf == null ? null : mf.getMainAttributes();
            String midlet1 = attrs == null ? null : attrs.getValue("MIDlet-1");
            String mName = attrs == null ? null : attrs.getValue("MIDlet-Name");
            if (midlet1 == null || midlet1.isBlank() || !midlet1.contains(",")) {
                addMissing(missing, "META-INF/MANIFEST.MF:MIDlet-1");
            } else {
                midletClass = midlet1.substring(midlet1.lastIndexOf(',') + 1).trim();
                if (midletClass.isEmpty() || jar.getEntry(midletClass.replace('.', '/') + ".class") == null) {
                    addMissing(missing, "MIDlet-1 class: " + midletClass);
                }
            }
            if (mName == null || mName.isBlank()) {
                addMissing(missing, "META-INF/MANIFEST.MF:MIDlet-Name");
            } else {
                midletName = mName.trim();
                suite = "suite-" + midletName;
            }

            Map<String, ParsedClass> cache = new HashMap<>();
            for (MemberSpec spec : MANIFEST_MEMBERS) {
                if (missing.size() >= MAX_MISSING) break;
                ParsedClass cls = loadClass(jar, cache, spec.owner);
                if (cls == null) {
                    addMissing(missing, spec.owner + " (class missing)");
                    continue;
                }
                if ("class".equals(spec.kind)) continue;
                Map<String, Boolean> map = "field".equals(spec.kind) ? cls.fields : cls.methods;
                if (!map.containsKey(spec.name + ":" + spec.descriptor)) {
                    addMissing(missing, spec.owner + "." + spec.name + ":" + spec.descriptor);
                }
            }
            for (GuardSpec g : GUARD_TARGETS) {
                if (missing.size() >= MAX_MISSING) break;
                ParsedClass cls = loadClass(jar, cache, g.owner);
                if (cls == null) {
                    addMissing(missing, g.owner + " (guard class missing)");
                    continue;
                }
                Boolean isStatic = cls.methods.get(g.name + ":" + g.descriptor);
                if (isStatic == null || isStatic != g.isStatic) {
                    addMissing(missing, "guard:" + g.owner + "." + g.name + ":" + g.descriptor);
                }
            }
            ParsedClass bk = loadClass(jar, cache, "bK");
            if (bk != null && bk.hasObservedPrefix) {
                addMissing(missing, "guard:bK.$nso$observed$ conflict");
            }
        } catch (ZipException e) {
            throw e;
        }
        return new Result(missing.isEmpty(), List.copyOf(missing), midletName, midletClass, suite);
    }

    private static void addMissing(List<String> missing, String item) {
        if (missing.size() < MAX_MISSING && !missing.contains(item)) missing.add(item);
    }

    private static ParsedClass loadClass(JarFile jar, Map<String, ParsedClass> cache, String owner) throws IOException {
        if (cache.containsKey(owner)) return cache.get(owner);
        ZipEntry entry = jar.getEntry(owner.replace('.', '/') + ".class");
        if (entry == null) {
            cache.put(owner, null);
            return null;
        }
        try (InputStream in = jar.getInputStream(entry)) {
            ParsedClass parsed = parseClass(in.readAllBytes());
            cache.put(owner, parsed);
            return parsed;
        }
    }

    private record ParsedClass(Map<String, Boolean> fields, Map<String, Boolean> methods, boolean hasObservedPrefix) {}

    private static ParsedClass parseClass(byte[] bytes) throws IOException {
        var in = new DataInputStream(new ByteArrayInputStream(bytes));
        if (in.readInt() != 0xcafebabe) throw new ZipException("INVALID_CLASS_MAGIC");
        in.readUnsignedShort(); // minor
        in.readUnsignedShort(); // major
        int count = in.readUnsignedShort();
        String[] utf = new String[count];
        boolean observedPrefix = false;
        for (int i = 1; i < count; i++) {
            int tag = in.readUnsignedByte();
            if (tag == 1) {
                String s = in.readUTF();
                utf[i] = s;
                if (s.startsWith("$nso$observed$")) observedPrefix = true;
                continue;
            }
            int length = switch (tag) {
                case 3, 4, 9, 10, 11, 12, 17, 18 -> 4;
                case 5, 6 -> 8;
                case 7, 8, 16, 19, 20 -> 2;
                case 15 -> 3;
                default -> throw new ZipException("INVALID_CONSTANT_POOL");
            };
            skipFully(in, length);
            if (tag == 5 || tag == 6) i++;
        }
        skipFully(in, 6); // access_flags, this_class, super_class
        int interfaces = in.readUnsignedShort();
        skipFully(in, interfaces * 2);
        Map<String, Boolean> fields = readMembers(in, utf);
        Map<String, Boolean> methods = readMembers(in, utf);
        return new ParsedClass(fields, methods, observedPrefix);
    }

    private static Map<String, Boolean> readMembers(DataInputStream in, String[] utf) throws IOException {
        int count = in.readUnsignedShort();
        Map<String, Boolean> out = new HashMap<>(count);
        for (int i = 0; i < count; i++) {
            int access = in.readUnsignedShort();
            int nameIdx = in.readUnsignedShort();
            int descIdx = in.readUnsignedShort();
            int attrs = in.readUnsignedShort();
            String name = nameIdx > 0 && nameIdx < utf.length ? utf[nameIdx] : null;
            String desc = descIdx > 0 && descIdx < utf.length ? utf[descIdx] : null;
            if (name != null && desc != null) out.put(name + ":" + desc, (access & 8) != 0);
            for (int a = 0; a < attrs; a++) {
                in.readUnsignedShort(); // attribute_name_index
                int length = in.readInt();
                if (length < 0 || length > 16_000_000) throw new ZipException("INVALID_ATTRIBUTE");
                skipFully(in, length);
            }
        }
        return out;
    }

    private static void skipFully(DataInputStream in, int n) throws IOException {
        byte[] skipped = in.readNBytes(n);
        if (skipped.length != n) throw new EOFException("TRUNCATED_CLASS");
    }
}
