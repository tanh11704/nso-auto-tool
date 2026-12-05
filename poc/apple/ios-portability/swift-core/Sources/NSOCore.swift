// Swift selective port of nso.core (Bytes, Codecs, Runtime, CoreSelfTest).
// Goal: byte-identical canonical report vs the Java canonical implementation on macOS and iOS Simulator.
// Java semantics that need explicit care in Swift are marked JAVA-SEMANTICS.

import Foundation

// JAVA-SEMANTICS: Java String = UTF-16 code units. We keep [UInt16] where Java logic indexes chars.
typealias JString = [UInt16]

struct FormatError: Error { let message: String }

// MARK: - Bytes

final class ByteReader {
    private let b: [UInt8]
    private var p: Int
    private let end: Int
    init(_ b: [UInt8]) { self.b = b; p = 0; end = b.count }
    var remaining: Int { end - p }

    private func need(_ n: Int) throws {
        if n < 0 || end - p < n { throw FormatError(message: "EOF: need \(n) have \(end - p)") }
    }
    func u8() throws -> Int { try need(1); defer { p += 1 }; return Int(b[p]) }
    func s16() throws -> Int16 { try need(2); let v = UInt16(b[p]) << 8 | UInt16(b[p + 1]); p += 2; return Int16(bitPattern: v) }
    func u16() throws -> Int { Int(UInt16(bitPattern: try s16())) }
    func s32() throws -> Int32 {
        try need(4)
        let v = UInt32(b[p]) << 24 | UInt32(b[p + 1]) << 16 | UInt32(b[p + 2]) << 8 | UInt32(b[p + 3])
        p += 4
        return Int32(bitPattern: v)
    }
    func s64() throws -> Int64 {
        let hi = UInt64(UInt32(bitPattern: try s32())), lo = UInt64(UInt32(bitPattern: try s32()))
        return Int64(bitPattern: hi << 32 | lo)
    }
    func bytes(_ n: Int) throws -> [UInt8] { try need(n); defer { p += n }; return Array(b[p..<p + n]) }
    func skip(_ n: Int) throws { try need(n); p += n }

    /// java.io.DataInput.readUTF (modified UTF-8).
    func utf() throws -> JString {
        let len = try u16()
        try need(len)
        var out: JString = []
        var i = p
        let stop = p + len
        while i < stop {
            let c = Int(b[i])
            if c < 0x80 { out.append(UInt16(c)); i += 1 }
            else if c & 0xE0 == 0xC0 {
                if i + 1 >= stop { throw FormatError(message: "bad UTF: truncated 2-byte") }
                let c2 = Int(b[i + 1])
                if c2 & 0xC0 != 0x80 { throw FormatError(message: "bad UTF: continuation") }
                out.append(UInt16((c & 0x1F) << 6 | (c2 & 0x3F))); i += 2
            } else if c & 0xF0 == 0xE0 {
                if i + 2 >= stop { throw FormatError(message: "bad UTF: truncated 3-byte") }
                let c2 = Int(b[i + 1]), c3 = Int(b[i + 2])
                if c2 & 0xC0 != 0x80 || c3 & 0xC0 != 0x80 { throw FormatError(message: "bad UTF: continuation") }
                out.append(UInt16((c & 0x0F) << 12 | (c2 & 0x3F) << 6 | (c3 & 0x3F))); i += 3
            } else { throw FormatError(message: "bad UTF: lead byte \(c)") }
        }
        p = stop
        return out
    }
}

final class ByteWriter {
    private(set) var b: [UInt8] = []
    @discardableResult func u8(_ v: Int) -> ByteWriter { b.append(UInt8(truncatingIfNeeded: v)); return self }
    @discardableResult func s16(_ v: Int) -> ByteWriter { u8(v >> 8); return u8(v) }
    @discardableResult func s32(_ v: Int32) -> ByteWriter { for s in stride(from: 24, through: 0, by: -8) { u8(Int(v >> Int32(s))) }; return self }
    @discardableResult func s64(_ v: Int64) -> ByteWriter { s32(Int32(truncatingIfNeeded: v >> 32)); return s32(Int32(truncatingIfNeeded: v)) }
    @discardableResult func bytes(_ x: [UInt8]) -> ByteWriter { b.append(contentsOf: x); return self }
    @discardableResult func utf(_ s: JString) -> ByteWriter {
        let body = ByteWriter()
        for cu in s {
            let c = Int(cu)
            if c >= 1 && c < 0x80 { body.u8(c) }
            else if c < 0x800 { body.u8(0xC0 | c >> 6); body.u8(0x80 | c & 0x3F) }
            else { body.u8(0xE0 | c >> 12); body.u8(0x80 | (c >> 6) & 0x3F); body.u8(0x80 | c & 0x3F) }
        }
        s16(body.b.count)
        return bytes(body.b)
    }
}

func hex(_ x: [UInt8]) -> String { x.map { String(format: "%02x", $0) }.joined() }
func unhex(_ s: String) -> [UInt8] {
    let a = Array(s.utf8)
    return stride(from: 0, to: a.count, by: 2).map { UInt8(String(decoding: a[$0..<$0 + 2], as: UTF8.self), radix: 16)! }
}
func j(_ s: String) -> JString { Array(s.utf16) }
func str(_ s: JString) -> String { String(decoding: s, as: UTF16.self) }

/// FNV-1a 64 over UTF-16 code units (low byte, high byte) — JAVA-SEMANTICS: wrapping multiply (&*).
func fnv1a64(_ s: String) -> UInt64 {
    var h: UInt64 = 0xcbf29ce484222325
    for c in s.utf16 {
        h ^= UInt64(c & 0xFF); h = h &* 0x100000001b3
        h ^= UInt64(c >> 8); h = h &* 0x100000001b3
    }
    return h
}

/// Non-ASCII as \uXXXX (Integer.toHexString, zero padded to 4).
func escape(_ s: JString) -> String {
    var out = ""
    for c in s {
        if c >= 0x20 && c < 0x7F { out.unicodeScalars.append(Unicode.Scalar(UInt8(c))) }
        else { let h = String(c, radix: 16); out += "\\u" + String(repeating: "0", count: max(0, 4 - h.count)) + h }
    }
    return out
}

// MARK: - Codecs

struct RmsStore {
    var name: JString = []
    var version: Int32 = 0
    var lastModified: Int64 = 0
    var nextId: Int32 = 0
    var ids: [Int32] = []
    var records: [[UInt8]] = []
    func canonical() -> String {
        var s = "name=\(str(name)) version=\(version) next=\(nextId) n=\(ids.count)"
        for (i, id) in ids.enumerated() { s += " #\(id)=\(hex(records[i]))" }
        return s
    }
}

enum Codecs {
    static func parseRms(_ data: [UInt8]) throws -> RmsStore {
        let r = ByteReader(data)
        var s = RmsStore()
        s.name = try r.utf()
        s.version = try r.s32()
        s.lastModified = try r.s64()
        s.nextId = try r.s32()
        if s.nextId < 1 { throw FormatError(message: "nextId<1") }
        while r.remaining > 0 {
            let id = try r.s32(), len = try r.s32()
            if id < 1 || id >= s.nextId { throw FormatError(message: "id out of range \(id)") }
            if len < 0 || len > (1 << 20) { throw FormatError(message: "len out of range \(len)") }
            if s.ids.contains(id) { throw FormatError(message: "duplicate id \(id)") }
            s.ids.append(id)
            s.records.append(try r.bytes(Int(len)))
        }
        return s
    }

    static func writeRms(_ s: RmsStore) -> [UInt8] {
        let w = ByteWriter().utf(s.name).s32(s.version).s64(s.lastModified).s32(s.nextId)
        for (i, id) in s.ids.enumerated() { w.s32(id).s32(Int32(s.records[i].count)).bytes(s.records[i]) }
        return w.b
    }

    static func decodeFrames(_ stream: [UInt8]) throws -> [String] {
        var out: [String] = []
        let r = ByteReader(stream)
        while r.remaining > 0 {
            let cmd = try r.u8(), len = try r.u16()
            let p = ByteReader(try r.bytes(len))
            var sb = ""
            switch cmd {
            case 10:
                sb = "CHAR name=\(escape(try p.utf())) level=\(try p.u8()) exp=\(try p.s64()) hp=\(try p.s16())"
                let nf = try p.u8()
                sb += " flags=\(hex(try p.bytes(nf)))"
            case 20:
                let n = try p.u16()
                sb = "INV n=\(n)"
                for _ in 0..<n { sb += " \(try p.s16())x\(try p.s32())" }
            case 30:
                sb = "MAP id=\(try p.s16()) x=\(try p.s16()) y=\(try p.s16())"
            case 40:
                sb = "TEXT \(escape(try p.utf()))"
            default:
                sb = "SKIP cmd=\(cmd) len=\(len)"
                try p.skip(len)
            }
            if p.remaining != 0 { throw FormatError(message: "trailing bytes in cmd \(cmd)") }
            out.append(sb)
        }
        return out
    }

    static func sampleFrames() -> [UInt8] {
        let w = ByteWriter()
        func frame(_ cmd: Int, _ p: [UInt8]) { w.u8(cmd).s16(p.count).bytes(p) }
        frame(10, ByteWriter().utf(j("Ninja\u{0110}\u{1ea1}i")).u8(42).s64(9876543210).s16(-5).u8(3).bytes([1, 0xFE, 7]).b)
        frame(20, ByteWriter().s16(3).s16(101).s32(5).s16(-2).s32(2147483647).s16(7).s32(-1).b)
        frame(99, [9, 9, 9, 9])
        frame(30, ByteWriter().s16(22).s16(-100).s16(32767).b)
        frame(40, ByteWriter().utf(j("Xin ch\u{00e0}o \u{0000} \u{4e16}\u{754c}")).b)
        return w.b
    }

    static func decodeLiteral(_ enc: [UInt8], _ key: [Int8]) -> JString {
        let n = enc.count - 2
        if n < 0 { return [] }
        var out = [UInt8](repeating: 0, count: n)
        for i in 0..<n {
            var v = Int(enc[i])
            v ^= i * 13 & 255
            v ^= Int(UInt8(bitPattern: key[(i * 7 + 3) & 15]))
            v = (v - Int(UInt8(bitPattern: key[i & 15]))) & 255
            out[i] = UInt8(v)
        }
        var h = 0
        for x in out { h = (h * 31 + Int(x)) & 0xFFFF }
        if h != (Int(enc[n]) << 8 | Int(enc[n + 1])) { return [] }
        return utf8Decode(out)
    }

    static func encodeLiteral(_ s: JString, _ key: [Int8]) -> [UInt8] {
        let plain = utf8Encode(s)
        var enc = [UInt8](repeating: 0, count: plain.count + 2)
        var h = 0
        for i in 0..<plain.count {
            var v = Int(plain[i])
            v = (v + Int(UInt8(bitPattern: key[i & 15]))) & 255
            v ^= Int(UInt8(bitPattern: key[(i * 7 + 3) & 15]))
            v ^= i * 13 & 255
            enc[i] = UInt8(v)
            h = (h * 31 + Int(plain[i])) & 0xFFFF
        }
        enc[plain.count] = UInt8(h >> 8)
        enc[plain.count + 1] = UInt8(h & 0xFF)
        return enc
    }

    static func utf8Decode(_ b: [UInt8]) -> JString {
        var out: JString = []
        var i = 0
        while i < b.count {
            let c = Int(b[i])
            if c < 0x80 { out.append(UInt16(c)); i += 1 }
            else if c & 0xE0 == 0xC0 && i + 1 < b.count { out.append(UInt16((c & 0x1F) << 6 | Int(b[i + 1]) & 0x3F)); i += 2 }
            else if c & 0xF0 == 0xE0 && i + 2 < b.count { out.append(UInt16((c & 0x0F) << 12 | (Int(b[i + 1]) & 0x3F) << 6 | Int(b[i + 2]) & 0x3F)); i += 3 }
            else { out.append(0xFFFD); i += 1 }
        }
        return out
    }

    static func utf8Encode(_ s: JString) -> [UInt8] {
        let w = ByteWriter()
        for cu in s {
            let c = Int(cu)
            if c < 0x80 { w.u8(c) }
            else if c < 0x800 { w.u8(0xC0 | c >> 6); w.u8(0x80 | c & 0x3F) }
            else { w.u8(0xE0 | c >> 12); w.u8(0x80 | (c >> 6) & 0x3F); w.u8(0x80 | c & 0x3F) }
        }
        return w.b
    }
}

// MARK: - Runtime

enum LState: Int { case CREATED, STARTING, READY, PAUSED, STOPPING, STOPPED, FAILED }
enum LEvent: Int { case start, ready, pause, resume, stop, exited, error, restart }

final class Lifecycle {
    private(set) var state = LState.CREATED
    private(set) var generation = 0
    private(set) var log: [String] = []
    let pauseSupported: Bool
    init(pauseSupported: Bool) { self.pauseSupported = pauseSupported }

    @discardableResult func fire(_ ev: LEvent) -> Bool {
        let nx = next(state, ev)
        log.append("\(state) --\(ev)--> \(nx.map { "\($0)" } ?? "REJECTED")")
        guard let n = nx else { return false }
        if n == .STARTING && (state == .STOPPED || state == .FAILED || state == .CREATED) { generation += 1 }
        state = n
        return true
    }

    private func next(_ s: LState, _ ev: LEvent) -> LState? {
        if ev == .error && s != .STOPPED && s != .CREATED { return .FAILED }
        switch s {
        case .CREATED: return ev == .start ? .STARTING : nil
        case .STARTING: return ev == .ready ? .READY : ev == .stop ? .STOPPING : nil
        case .READY: return ev == .pause ? (pauseSupported ? .PAUSED : nil) : ev == .stop ? .STOPPING : nil
        case .PAUSED: return ev == .resume ? .READY : ev == .stop ? .STOPPING : nil
        case .STOPPING: return ev == .exited ? .STOPPED : nil
        case .STOPPED: return ev == .start || ev == .restart ? .STARTING : nil
        case .FAILED: return ev == .restart ? .STARTING : ev == .exited ? .FAILED : nil
        }
    }
}

protocol TimerPort {
    @discardableResult func schedule(_ delayMs: Int64, _ periodMs: Int64, _ task: @escaping (Int64) -> Void) -> Int
    func cancel(_ id: Int)
}

final class FakeTimers: TimerPort {
    private(set) var now: Int64 = 0
    private var seq = 0
    private var entries: [(id: Int, due: Int64, period: Int64)] = []
    private var tasks: [Int: (Int64) -> Void] = [:]

    func schedule(_ delayMs: Int64, _ periodMs: Int64, _ task: @escaping (Int64) -> Void) -> Int {
        seq += 1
        entries.append((seq, now + delayMs, periodMs))
        tasks[seq] = task
        return seq
    }
    func cancel(_ id: Int) { tasks[id] = nil; entries.removeAll { $0.id == id } }

    func advance(_ ms: Int64) {
        let target = now + ms
        while true {
            var best = -1
            for (i, e) in entries.enumerated() where e.due <= target {
                if best < 0 || e.due < entries[best].due || (e.due == entries[best].due && e.id < entries[best].id) { best = i }
            }
            if best < 0 { break }
            let e = entries[best]
            now = e.due
            let t = tasks[e.id]
            if e.period > 0 { entries[best].due += e.period } else { entries.remove(at: best) }
            t?(now)
        }
        now = target
    }
}

protocol KeyValueStore {
    func add(_ store: String, _ data: [UInt8]) -> Int
    func get(_ store: String, _ id: Int) -> [UInt8]?
    func set(_ store: String, _ id: Int, _ data: [UInt8]) -> Bool
    func delete(_ store: String, _ id: Int) -> Bool
    func count(_ store: String) -> Int
}

final class MemoryStore: KeyValueStore {
    private var stores: [String: [Int: [UInt8]]] = [:]
    private var next: [String: Int] = [:]
    func add(_ store: String, _ data: [UInt8]) -> Int {
        let id = next[store, default: 1]
        next[store] = id + 1
        stores[store, default: [:]][id] = data
        return id
    }
    func get(_ store: String, _ id: Int) -> [UInt8]? { stores[store]?[id] } // value semantics = defensive copy
    func set(_ store: String, _ id: Int, _ data: [UInt8]) -> Bool {
        guard stores[store]?[id] != nil else { return false }
        stores[store]![id] = data
        return true
    }
    func delete(_ store: String, _ id: Int) -> Bool { stores[store]?.removeValue(forKey: id) != nil }
    func count(_ store: String) -> Int { stores[store]?.count ?? 0 }
}

func storeContract(_ kv: KeyValueStore) -> [String] {
    var out: [String] = []
    let a = kv.add("s", [1, 2]), b = kv.add("s", [3]), c = kv.add("other", [9])
    out.append("ids \(a),\(b),\(c)")
    out.append("get \(hex(kv.get("s", a)!)),\(hex(kv.get("s", b)!))")
    let setOk = kv.set("s", a, [7, 7, 7])
    out.append("set \(setOk) \(hex(kv.get("s", a)!)) setMissing=\(kv.set("s", 99, []))")
    let d1 = kv.delete("s", b), d2 = kv.delete("s", b)
    out.append("delete \(d1) again=\(d2) getDeleted=\(kv.get("s", b) == nil)")
    let d = kv.add("s", [])
    out.append("idAfterDelete \(d) count=\(kv.count("s")) isolation=\(kv.count("other"))")
    var g = kv.get("s", a)!
    g[0] = 0
    out.append("defensiveCopy \(hex(kv.get("s", a)!))")
    return out
}

// MARK: - Self test (mirror of nso.core.CoreSelfTest)

func javaLongHex(_ v: UInt64) -> String { String(v, radix: 16) }

func runSelfTest(dir: String) -> [String] {
    var out: [String] = []
    func load(_ name: String) throws -> [UInt8] {
        guard let d = FileManager.default.contents(atPath: dir + "/" + name) else { throw FormatError(message: "missing resource \(name)") }
        return [UInt8](d)
    }
    do {
        let manifest = String(decoding: try load("manifest.txt"), as: UTF8.self)
        for name in manifest.split(separator: "\n").map({ $0.trimmingCharacters(in: .whitespaces) }).filter({ !$0.isEmpty }) {
            let raw = try load(name)
            let s = try Codecs.parseRms(raw)
            out.append("RMS \(name) \(s.canonical()) roundtrip=\(Codecs.writeRms(s) == raw)")
        }
    } catch let e as FormatError { out.append("RMS ERROR \(e.message)") } catch { out.append("RMS ERROR \(error)") }

    let bad = ["00", "000474657374", "0001410000000000000000000000000000000002000000010000000a0102"]
    for (i, h) in bad.enumerated() {
        do { _ = try Codecs.parseRms(unhex(h)); out.append("RMSBAD \(i) accepted") }
        catch let e as FormatError { out.append("RMSBAD \(i) rejected: \(e.message)") } catch {}
    }
    do {
        let frames = Codecs.sampleFrames()
        out.append("FRAMES hex=\(hex(frames))")
        for m in try Codecs.decodeFrames(frames) { out.append("MSG \(m)") }
        _ = try Codecs.decodeFrames(Array(frames[0..<frames.count - 3]))
        out.append("TRUNCATED accepted")
    } catch let e as FormatError { out.append("TRUNCATED rejected: \(e.message)") } catch {}

    let key: [Int8] = [67, -75, 68, 54, 103, 125, 75, 124, -30, -11, -96, -99, -111, 19, 59, 103]
    for lit in ["Đang tải dữ liệu", "socket", "", "Ninja School Online"] {
        let enc = Codecs.encodeLiteral(j(lit), key)
        out.append("LIT \(hex(enc)) -> \(escape(Codecs.decodeLiteral(enc, key)))")
    }
    var tampered = Codecs.encodeLiteral(j("socket"), key)
    tampered[0] ^= 1
    out.append("LIT tampered -> '\(str(Codecs.decodeLiteral(tampered, key)))'")

    let lc = Lifecycle(pauseSupported: false)
    for ev in [LEvent.pause, .start, .ready, .pause, .stop, .ready, .exited, .restart, .error, .restart, .ready] { lc.fire(ev) }
    for l in lc.log { out.append("FSM \(l)") }
    out.append("FSM final=\(lc.state) generation=\(lc.generation)")

    let t = FakeTimers()
    var fired = ""
    var periodic = 0
    periodic = t.schedule(100, 250) { fired += "P@\($0) " }
    t.schedule(300, 0) { fired += "O@\($0) " }
    t.schedule(600, 0) { fired += "C@\($0) "; t.cancel(periodic) }
    t.advance(1000)
    out.append("TIMER \(fired.trimmingCharacters(in: .whitespaces)) now=\(t.now)")

    for l in storeContract(MemoryStore()) { out.append("KV \(l)") }

    // JAVA-SEMANTICS: Swift traps on overflow and rounds division the same as Java (toward zero) but needs &+, >>> emulation.
    let big: Int32 = 2147483647
    let l: Int64 = -7
    let ushr = Int32(bitPattern: UInt32(bitPattern: -8) >> 28)
    let lshr = Int64(bitPattern: UInt64(bitPattern: l) >> 60)
    out.append("ARITH ovf=\(big &+ 1) div=\(Int32(-7) / 2) mod=\(Int32(-7) % 2) ushr=\(ushr) shr=\(Int32(-8) >> 1)"
        + " lshr=\(lshr) byte=\(Int8(truncatingIfNeeded: 200)) char=\(Int(UInt16(truncatingIfNeeded: -1))) i2b=\(Int8(truncatingIfNeeded: 0x1FF))")

    let all = out.map { $0 + "\n" }.joined()
    out.append("DIGEST fnv1a64=\(javaLongHex(fnv1a64(all))) lines=\(out.count)")
    return out
}
