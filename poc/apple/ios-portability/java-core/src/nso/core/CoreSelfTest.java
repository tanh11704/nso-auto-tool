package nso.core;

import java.util.Vector;

/**
 * Canonical shared-core report. Every port (JVM, J2ObjC, Swift) must print byte-identical output for the same fixtures.
 * Usage: CoreSelfTest <fixtureDir>   (reads rms/*.rs listed in fixtures/manifest.txt)
 */
public final class CoreSelfTest {
    private CoreSelfTest() {}

    public interface FileReader { byte[] read(String path) throws Exception; }

    public static Vector run(final String dir, final FileReader fs) {
        Vector out = new Vector();
        Runtime.ResourcePort res = new Runtime.ResourcePort() {
            public byte[] load(String name) throws Bytes.FormatException {
                try { return fs.read(dir + "/" + name); } catch (Exception e) { throw new Bytes.FormatException("missing resource " + name); }
            }
        };

        // 1. RMS fixtures written by the real MicroEmulator runtime (macOS PoC)
        try {
            String manifest = new String(res.load("manifest.txt"), "UTF-8");
            String[] names = split(manifest);
            for (int i = 0; i < names.length; i++) {
                byte[] raw = res.load(names[i]);
                Codecs.RmsStore s = Codecs.parseRms(raw);
                boolean round = Bytes.hex(Codecs.writeRms(s)).equals(Bytes.hex(raw));
                out.addElement("RMS " + names[i] + " " + s.canonical() + " roundtrip=" + round);
            }
        } catch (Exception e) {
            out.addElement("RMS ERROR " + e.getMessage());
        }
        // 2. RMS corruption handling
        String[] bad = {"00", "000474657374", "0001410000000000000000000000000000000002000000010000000a0102"};
        for (int i = 0; i < bad.length; i++) {
            try { Codecs.parseRms(Bytes.unhex(bad[i])); out.addElement("RMSBAD " + i + " accepted"); }
            catch (Bytes.FormatException e) { out.addElement("RMSBAD " + i + " rejected: " + e.getMessage()); }
        }
        // 3. Framed binary messages (modified UTF-8, signed types, unknown cmd skip)
        try {
            byte[] frames = Codecs.sampleFrames();
            out.addElement("FRAMES hex=" + Bytes.hex(frames));
            Vector msgs = Codecs.decodeFrames(frames);
            for (int i = 0; i < msgs.size(); i++) out.addElement("MSG " + msgs.elementAt(i));
            byte[] cut = new byte[frames.length - 3];
            System.arraycopy(frames, 0, cut, 0, cut.length);
            Codecs.decodeFrames(cut);
            out.addElement("TRUNCATED accepted");
        } catch (Bytes.FormatException e) {
            out.addElement("TRUNCATED rejected: " + e.getMessage());
        }
        // 4. Obfuscated literal codec (round trip + checksum failure)
        byte[] key = {67, -75, 68, 54, 103, 125, 75, 124, -30, -11, -96, -99, -111, 19, 59, 103};
        String[] lits = {"Đang tải dữ liệu", "socket", "", "Ninja School Online"};
        for (int i = 0; i < lits.length; i++) {
            byte[] enc = Codecs.encodeLiteral(lits[i], key);
            out.addElement("LIT " + Bytes.hex(enc) + " -> " + Codecs.escape(Codecs.decodeLiteral(enc, key)));
        }
        byte[] tampered = Codecs.encodeLiteral("socket", key);
        tampered[0] ^= 1;
        out.addElement("LIT tampered -> '" + Codecs.decodeLiteral(tampered, key) + "'");
        // 5. Lifecycle FSM (pause unsupported, as observed on legacy runtime)
        Runtime.Lifecycle lc = new Runtime.Lifecycle(false);
        int[] evs = {Runtime.EV_PAUSE, Runtime.EV_START, Runtime.EV_READY, Runtime.EV_PAUSE, Runtime.EV_STOP, Runtime.EV_READY,
            Runtime.EV_EXITED, Runtime.EV_RESTART, Runtime.EV_ERROR, Runtime.EV_RESTART, Runtime.EV_READY};
        for (int i = 0; i < evs.length; i++) lc.fire(evs[i]);
        for (int i = 0; i < lc.log().size(); i++) out.addElement("FSM " + lc.log().elementAt(i));
        out.addElement("FSM final=" + Runtime.NAMES[lc.state()] + " generation=" + lc.generation());
        // 6. Timer port with deterministic clock
        final Runtime.FakeTimers t = new Runtime.FakeTimers();
        final StringBuilder fired = new StringBuilder();
        final int[] periodic = new int[1];
        periodic[0] = t.schedule(100, 250, new Runtime.Task() { public void run(long now) { fired.append("P@").append(now).append(' '); } });
        t.schedule(300, 0, new Runtime.Task() { public void run(long now) { fired.append("O@").append(now).append(' '); } });
        t.schedule(600, 0, new Runtime.Task() { public void run(long now) { fired.append("C@").append(now).append(' '); t.cancel(periodic[0]); } });
        t.advance(1000);
        out.addElement("TIMER " + fired.toString().trim() + " now=" + t.now());
        // 7. Persistence contract
        Vector c = Runtime.storeContract(new Runtime.MemoryStore());
        for (int i = 0; i < c.size(); i++) out.addElement("KV " + c.elementAt(i));
        // 8. Arithmetic semantics that differ between languages if ported naively
        int big = 2147483647;
        long l = -7L;
        out.addElement("ARITH ovf=" + (big + 1) + " div=" + (-7 / 2) + " mod=" + (-7 % 2) + " ushr=" + (-8 >>> 28) + " shr=" + (-8 >> 1)
            + " lshr=" + (l >>> 60) + " byte=" + (byte) 200 + " char=" + (int) (char) -1 + " i2b=" + (byte) 0x1FF);

        StringBuilder all = new StringBuilder();
        for (int i = 0; i < out.size(); i++) all.append(out.elementAt(i)).append('\n');
        out.addElement("DIGEST fnv1a64=" + Long.toHexString(Bytes.fnv1a64(all.toString())) + " lines=" + out.size());
        return out;
    }

    static String[] split(String s) {
        Vector v = new Vector();
        int start = 0;
        for (int i = 0; i <= s.length(); i++) {
            if (i == s.length() || s.charAt(i) == '\n') {
                String line = s.substring(start, i).trim();
                if (line.length() > 0) v.addElement(line);
                start = i + 1;
            }
        }
        String[] a = new String[v.size()];
        v.copyInto(a);
        return a;
    }

    public static void main(String[] args) {
        Vector out = run(args.length > 0 ? args[0] : "fixtures", new FileReader() {
            public byte[] read(String path) throws Exception {
                java.io.FileInputStream in = new java.io.FileInputStream(path);
                try {
                    java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream();
                    byte[] buf = new byte[4096];
                    int n;
                    while ((n = in.read(buf)) > 0) bo.write(buf, 0, n);
                    return bo.toByteArray();
                } finally {
                    in.close();
                }
            }
        });
        for (int i = 0; i < out.size(); i++) System.out.println(out.elementAt(i));
    }
}
