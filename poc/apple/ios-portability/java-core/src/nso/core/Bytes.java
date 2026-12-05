package nso.core;

/**
 * Big-endian binary reader/writer with java.io.DataInput semantics (incl. modified UTF-8),
 * written without java.io streams so the same logic can be translated (J2ObjC) or ported (Swift) 1:1.
 * Mirrors how the legacy game parses protocol/RMS data (DataInputStream.readInt/readUTF...).
 */
public final class Bytes {
    private Bytes() {}

    public static final class FormatException extends Exception {
        public FormatException(String m) { super(m); }
    }

    public static final class Reader {
        private final byte[] b;
        private int p;
        private final int end;

        public Reader(byte[] b) { this(b, 0, b.length); }
        public Reader(byte[] b, int off, int len) { this.b = b; this.p = off; this.end = off + len; }

        public int position() { return p; }
        public int remaining() { return end - p; }

        private void need(int n) throws FormatException {
            if (n < 0 || end - p < n) throw new FormatException("EOF: need " + n + " have " + (end - p));
        }

        public int u8() throws FormatException { need(1); return b[p++] & 0xFF; }
        public byte s8() throws FormatException { need(1); return b[p++]; }
        public short s16() throws FormatException { need(2); int v = ((b[p] & 0xFF) << 8) | (b[p + 1] & 0xFF); p += 2; return (short) v; }
        public int u16() throws FormatException { return s16() & 0xFFFF; }
        public int s32() throws FormatException {
            need(4);
            int v = ((b[p] & 0xFF) << 24) | ((b[p + 1] & 0xFF) << 16) | ((b[p + 2] & 0xFF) << 8) | (b[p + 3] & 0xFF);
            p += 4;
            return v;
        }
        public long s64() throws FormatException {
            long hi = s32() & 0xFFFFFFFFL;
            long lo = s32() & 0xFFFFFFFFL;
            return (hi << 32) | lo;
        }
        public byte[] bytes(int n) throws FormatException {
            need(n);
            byte[] o = new byte[n];
            System.arraycopy(b, p, o, 0, n);
            p += n;
            return o;
        }
        public void skip(int n) throws FormatException { need(n); p += n; }

        /** java.io.DataInput.readUTF: u16 length + modified UTF-8 (0x0000 as C0 80, supplementary as surrogate pairs). */
        public String utf() throws FormatException {
            int len = u16();
            need(len);
            StringBuilder sb = new StringBuilder(len);
            int i = p, stop = p + len;
            while (i < stop) {
                int c = b[i] & 0xFF;
                if (c < 0x80) {
                    sb.append((char) c);
                    i++;
                } else if ((c & 0xE0) == 0xC0) {
                    if (i + 1 >= stop) throw new FormatException("bad UTF: truncated 2-byte");
                    int c2 = b[i + 1] & 0xFF;
                    if ((c2 & 0xC0) != 0x80) throw new FormatException("bad UTF: continuation");
                    sb.append((char) (((c & 0x1F) << 6) | (c2 & 0x3F)));
                    i += 2;
                } else if ((c & 0xF0) == 0xE0) {
                    if (i + 2 >= stop) throw new FormatException("bad UTF: truncated 3-byte");
                    int c2 = b[i + 1] & 0xFF, c3 = b[i + 2] & 0xFF;
                    if ((c2 & 0xC0) != 0x80 || (c3 & 0xC0) != 0x80) throw new FormatException("bad UTF: continuation");
                    sb.append((char) (((c & 0x0F) << 12) | ((c2 & 0x3F) << 6) | (c3 & 0x3F)));
                    i += 3;
                } else {
                    throw new FormatException("bad UTF: lead byte " + c);
                }
            }
            p = stop;
            return sb.toString();
        }
    }

    public static final class Writer {
        private byte[] b = new byte[64];
        private int n;

        private void grow(int k) {
            if (n + k <= b.length) return;
            int cap = b.length * 2;
            while (cap < n + k) cap *= 2;
            byte[] nb = new byte[cap];
            System.arraycopy(b, 0, nb, 0, n);
            b = nb;
        }
        public Writer u8(int v) { grow(1); b[n++] = (byte) v; return this; }
        public Writer s16(int v) { grow(2); b[n++] = (byte) (v >> 8); b[n++] = (byte) v; return this; }
        public Writer s32(int v) { grow(4); for (int s = 24; s >= 0; s -= 8) b[n++] = (byte) (v >> s); return this; }
        public Writer s64(long v) { s32((int) (v >>> 32)); return s32((int) v); }
        public Writer bytes(byte[] x) { grow(x.length); System.arraycopy(x, 0, b, n, x.length); n += x.length; return this; }
        public Writer utf(String s) {
            Writer body = new Writer();
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c >= 1 && c < 0x80) body.u8(c);
                else if (c < 0x800) { body.u8(0xC0 | (c >> 6)); body.u8(0x80 | (c & 0x3F)); }
                else { body.u8(0xE0 | (c >> 12)); body.u8(0x80 | ((c >> 6) & 0x3F)); body.u8(0x80 | (c & 0x3F)); }
            }
            s16(body.n);
            grow(body.n);
            System.arraycopy(body.b, 0, b, n, body.n);
            n += body.n;
            return this;
        }
        public byte[] toBytes() { byte[] o = new byte[n]; System.arraycopy(b, 0, o, 0, n); return o; }
    }

    public static String hex(byte[] x) {
        final String d = "0123456789abcdef";
        StringBuilder sb = new StringBuilder(x.length * 2);
        for (int i = 0; i < x.length; i++) { sb.append(d.charAt((x[i] >> 4) & 15)); sb.append(d.charAt(x[i] & 15)); }
        return sb.toString();
    }

    public static byte[] unhex(String s) {
        byte[] o = new byte[s.length() / 2];
        for (int i = 0; i < o.length; i++) o[i] = (byte) Integer.parseInt(s.substring(2 * i, 2 * i + 2), 16);
        return o;
    }

    /** FNV-1a 64 over UTF-16 code units' low/high bytes — trivially reproducible in any language. */
    public static long fnv1a64(String s) {
        long h = 0xcbf29ce484222325L;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            h ^= (c & 0xFF); h *= 0x100000001b3L;
            h ^= ((c >> 8) & 0xFF); h *= 0x100000001b3L;
        }
        return h;
    }
}
