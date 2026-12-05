package nso.core;

import java.util.Vector;

/**
 * Representative legacy data codecs:
 *  - MicroEmulator RMS file (.rs) — exact format of org.microemu.util.RecordStoreImpl (verified in macOS PoC).
 *  - Framed binary messages — same shape as the game's DataInputStream-based handlers (cmd byte + length + fields).
 *  - Obfuscated string literal decoder — same algorithm shape as the game's per-class $d_*() (xor/sub + 31-checksum).
 */
public final class Codecs {
    private Codecs() {}

    // ------------------------------------------------------------------ RMS

    public static final class RmsStore {
        public String name;
        public int version;
        public long lastModified;
        public int nextId;
        public final Vector ids = new Vector();      // Integer, file order
        public final Vector records = new Vector();  // byte[]

        public String canonical() {
            StringBuilder sb = new StringBuilder();
            sb.append("name=").append(name).append(" version=").append(version).append(" next=").append(nextId)
              .append(" n=").append(ids.size());
            for (int i = 0; i < ids.size(); i++) {
                sb.append(" #").append(ids.elementAt(i)).append('=').append(Bytes.hex((byte[]) records.elementAt(i)));
            }
            return sb.toString();
        }
    }

    public static RmsStore parseRms(byte[] data) throws Bytes.FormatException {
        Bytes.Reader r = new Bytes.Reader(data);
        RmsStore s = new RmsStore();
        s.name = r.utf();
        s.version = r.s32();
        s.lastModified = r.s64();
        s.nextId = r.s32();
        if (s.nextId < 1) throw new Bytes.FormatException("nextId<1");
        while (r.remaining() > 0) {
            int id = r.s32();
            int len = r.s32();
            if (id < 1 || id >= s.nextId) throw new Bytes.FormatException("id out of range " + id);
            if (len < 0 || len > (1 << 20)) throw new Bytes.FormatException("len out of range " + len);
            for (int i = 0; i < s.ids.size(); i++) {
                if (((Integer) s.ids.elementAt(i)).intValue() == id) throw new Bytes.FormatException("duplicate id " + id);
            }
            s.ids.addElement(Integer.valueOf(id));
            s.records.addElement(r.bytes(len));
        }
        return s;
    }

    public static byte[] writeRms(RmsStore s) {
        Bytes.Writer w = new Bytes.Writer();
        w.utf(s.name).s32(s.version).s64(s.lastModified).s32(s.nextId);
        for (int i = 0; i < s.ids.size(); i++) {
            byte[] rec = (byte[]) s.records.elementAt(i);
            w.s32(((Integer) s.ids.elementAt(i)).intValue()).s32(rec.length).bytes(rec);
        }
        return w.toBytes();
    }

    // ------------------------------------------------------------------ framed messages

    /** Frame: u8 cmd, u16 length, payload. Unknown commands are skipped by length (forward compatible). */
    public static Vector decodeFrames(byte[] stream) throws Bytes.FormatException {
        Vector out = new Vector();
        Bytes.Reader r = new Bytes.Reader(stream);
        while (r.remaining() > 0) {
            int cmd = r.u8();
            int len = r.u16();
            byte[] payload = r.bytes(len);
            Bytes.Reader p = new Bytes.Reader(payload);
            StringBuilder sb = new StringBuilder();
            switch (cmd) {
                case 10: { // character snapshot
                    sb.append("CHAR name=").append(escape(p.utf())).append(" level=").append(p.u8()).append(" exp=").append(p.s64())
                      .append(" hp=").append(p.s16());
                    int nf = p.u8();
                    sb.append(" flags=").append(Bytes.hex(p.bytes(nf)));
                    break;
                }
                case 20: { // inventory
                    int n = p.u16();
                    sb.append("INV n=").append(n);
                    for (int i = 0; i < n; i++) sb.append(' ').append(p.s16()).append('x').append(p.s32());
                    break;
                }
                case 30: // map change
                    sb.append("MAP id=").append(p.s16()).append(" x=").append(p.s16()).append(" y=").append(p.s16());
                    break;
                case 40: // chat text, Vietnamese / modified UTF-8 coverage
                    sb.append("TEXT ").append(escape(p.utf()));
                    break;
                default:
                    sb.append("SKIP cmd=").append(cmd).append(" len=").append(len);
                    p.skip(len);
            }
            if (p.remaining() != 0) throw new Bytes.FormatException("trailing bytes in cmd " + cmd);
            out.addElement(sb.toString());
        }
        return out;
    }

    /** Non-ASCII as \\uXXXX so the canonical report is pure ASCII and comparable across languages. */
    public static String escape(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 0x20 && c < 0x7F) sb.append(c);
            else {
                String h = Integer.toHexString(c);
                sb.append("\\u");
                for (int k = h.length(); k < 4; k++) sb.append('0');
                sb.append(h);
            }
        }
        return sb.toString();
    }

    public static byte[] sampleFrames() {
        Bytes.Writer w = new Bytes.Writer();
        frame(w, 10, new Bytes.Writer().utf("NinjaĐại").u8(42).s64(9876543210L).s16(-5).u8(3).bytes(new byte[] {1, (byte) 0xFE, 7}).toBytes());
        frame(w, 20, new Bytes.Writer().s16(3).s16(101).s32(5).s16(-2).s32(2147483647).s16(7).s32(-1).toBytes());
        frame(w, 99, new byte[] {9, 9, 9, 9});
        frame(w, 30, new Bytes.Writer().s16(22).s16(-100).s16(32767).toBytes());
        frame(w, 40, new Bytes.Writer().utf("Xin chào \u0000 世界").toBytes());
        return w.toBytes();
    }

    private static void frame(Bytes.Writer w, int cmd, byte[] p) { w.u8(cmd).s16(p.length).bytes(p); }

    // ------------------------------------------------------------------ obfuscated literal decoder

    /** Same structure as the game's $d_*(byte[]): per-byte xor(i*13), xor key[(i*7+3)&15], minus key[i&15]; trailing u16 checksum (h*31+b). */
    public static String decodeLiteral(byte[] enc, byte[] key) {
        int n = enc.length - 2;
        if (n < 0) return "";
        byte[] out = new byte[n];
        for (int i = 0; i < n; i++) {
            int v = enc[i] & 255;
            v ^= i * 13 & 255;
            v ^= key[i * 7 + 3 & 15] & 255;
            v = v - (key[i & 15] & 255) & 255;
            out[i] = (byte) v;
        }
        int h = 0;
        for (int i = 0; i < n; i++) h = h * 31 + (out[i] & 255) & 0xFFFF;
        int expect = (enc[n] & 255) << 8 | enc[n + 1] & 255;
        if (h != expect) return "";
        return utf8(out);
    }

    public static byte[] encodeLiteral(String s, byte[] key) {
        byte[] plain = utf8Bytes(s);
        int n = plain.length;
        byte[] enc = new byte[n + 2];
        int h = 0;
        for (int i = 0; i < n; i++) {
            int v = plain[i] & 255;
            v = v + (key[i & 15] & 255) & 255;
            v ^= key[i * 7 + 3 & 15] & 255;
            v ^= i * 13 & 255;
            enc[i] = (byte) v;
            h = h * 31 + (plain[i] & 255) & 0xFFFF;
        }
        enc[n] = (byte) (h >> 8);
        enc[n + 1] = (byte) h;
        return enc;
    }

    /** Standard UTF-8 (BMP only, as used by the game's literal tables). */
    static String utf8(byte[] b) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < b.length) {
            int c = b[i] & 0xFF;
            if (c < 0x80) { sb.append((char) c); i++; }
            else if ((c & 0xE0) == 0xC0 && i + 1 < b.length) { sb.append((char) (((c & 0x1F) << 6) | (b[i + 1] & 0x3F))); i += 2; }
            else if ((c & 0xF0) == 0xE0 && i + 2 < b.length) { sb.append((char) (((c & 0x0F) << 12) | ((b[i + 1] & 0x3F) << 6) | (b[i + 2] & 0x3F))); i += 3; }
            else { sb.append('�'); i++; }
        }
        return sb.toString();
    }

    static byte[] utf8Bytes(String s) {
        Bytes.Writer w = new Bytes.Writer();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < 0x80) w.u8(c);
            else if (c < 0x800) { w.u8(0xC0 | (c >> 6)); w.u8(0x80 | (c & 0x3F)); }
            else { w.u8(0xE0 | (c >> 12)); w.u8(0x80 | ((c >> 6) & 0x3F)); w.u8(0x80 | (c & 0x3F)); }
        }
        return w.toBytes();
    }
}
