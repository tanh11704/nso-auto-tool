package nso.poc.common;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Minimal JSON writer + flat-object reader. No external dependency on purpose (PoC, offline). */
public final class Json {
    private Json() {}

    public static Obj obj() { return new Obj(); }

    public static final class Obj {
        private final LinkedHashMap<String, Object> m = new LinkedHashMap<>();
        public Obj put(String k, Object v) { m.put(k, v); return this; }
        public Map<String, Object> map() { return m; }
        @Override public String toString() { return write(m); }
    }

    public static String write(Object v) {
        StringBuilder sb = new StringBuilder();
        write(sb, v);
        return sb.toString();
    }

    @SuppressWarnings("unchecked")
    private static void write(StringBuilder sb, Object v) {
        if (v == null) {
            sb.append("null");
        } else if (v instanceof Obj) {
            write(sb, ((Obj) v).m);
        } else if (v instanceof Map) {
            sb.append('{');
            Iterator<Map.Entry<String, Object>> it = ((Map<String, Object>) v).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Object> e = it.next();
                str(sb, e.getKey());
                sb.append(':');
                write(sb, e.getValue());
                if (it.hasNext()) sb.append(',');
            }
            sb.append('}');
        } else if (v instanceof List) {
            sb.append('[');
            List<Object> l = (List<Object>) v;
            for (int i = 0; i < l.size(); i++) {
                if (i > 0) sb.append(',');
                write(sb, l.get(i));
            }
            sb.append(']');
        } else if (v instanceof Number || v instanceof Boolean) {
            double d = v instanceof Number ? ((Number) v).doubleValue() : 0;
            if (v instanceof Number && (Double.isNaN(d) || Double.isInfinite(d))) sb.append("null");
            else sb.append(v);
        } else {
            str(sb, v.toString());
        }
    }

    private static void str(StringBuilder sb, String s) {
        sb.append('"');
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (c < 0x20) sb.append(String.format("\\u%04x", (int) c));
                    else sb.append(c);
            }
        }
        sb.append('"');
    }

    /**
     * Reads top-level scalar fields of a JSON object (strings, numbers, booleans, null).
     * Nested objects/arrays are skipped and returned as raw text. Enough for PoC protocol checks.
     */
    public static Map<String, String> readFlat(String json) {
        Map<String, String> out = new LinkedHashMap<>();
        int[] p = {skipWs(json, 0)};
        if (p[0] >= json.length() || json.charAt(p[0]) != '{') throw new IllegalArgumentException("not an object");
        p[0]++;
        while (true) {
            p[0] = skipWs(json, p[0]);
            if (json.charAt(p[0]) == '}') break;
            String key = readString(json, p);
            p[0] = skipWs(json, p[0]);
            if (json.charAt(p[0]) != ':') throw new IllegalArgumentException("expected :");
            p[0] = skipWs(json, p[0] + 1);
            int start = p[0];
            char c = json.charAt(start);
            String val;
            if (c == '"') {
                val = readString(json, p);
            } else if (c == '{' || c == '[') {
                p[0] = skipNested(json, start);
                val = json.substring(start, p[0]);
            } else {
                while (p[0] < json.length() && ",}".indexOf(json.charAt(p[0])) < 0) p[0]++;
                val = json.substring(start, p[0]).trim();
                if (val.equals("null")) val = null;
            }
            out.put(key, val);
            p[0] = skipWs(json, p[0]);
            if (json.charAt(p[0]) == ',') { p[0]++; continue; }
            if (json.charAt(p[0]) == '}') break;
            throw new IllegalArgumentException("bad json at " + p[0]);
        }
        return out;
    }

    private static int skipWs(String s, int i) {
        while (i < s.length() && Character.isWhitespace(s.charAt(i))) i++;
        return i;
    }

    private static int skipNested(String s, int i) {
        int depth = 0;
        boolean inStr = false;
        for (; i < s.length(); i++) {
            char c = s.charAt(i);
            if (inStr) {
                if (c == '\\') i++;
                else if (c == '"') inStr = false;
            } else if (c == '"') inStr = true;
            else if (c == '{' || c == '[') depth++;
            else if (c == '}' || c == ']') { depth--; if (depth == 0) return i + 1; }
        }
        throw new IllegalArgumentException("unterminated");
    }

    private static String readString(String s, int[] p) {
        if (s.charAt(p[0]) != '"') throw new IllegalArgumentException("expected string at " + p[0]);
        StringBuilder sb = new StringBuilder();
        int i = p[0] + 1;
        while (true) {
            char c = s.charAt(i++);
            if (c == '"') break;
            if (c == '\\') {
                char e = s.charAt(i++);
                switch (e) {
                    case 'n': sb.append('\n'); break;
                    case 'r': sb.append('\r'); break;
                    case 't': sb.append('\t'); break;
                    case 'u': sb.append((char) Integer.parseInt(s.substring(i, i + 4), 16)); i += 4; break;
                    default: sb.append(e);
                }
            } else sb.append(c);
        }
        p[0] = i;
        return sb.toString();
    }
}
