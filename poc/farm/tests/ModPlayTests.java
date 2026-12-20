package nso.farm;

import java.io.*;
import java.net.*;
import java.net.http.*;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.jar.*;
import java.util.zip.*;
import nso.poc.common.Json;
import nso.poc.launcher.NsoPoc;

/** Offline tests for ModCompat, ModStore, Users, Accounts, RBAC, direct play & PNG stream. */
public final class ModPlayTests {
    static int pass, fail;

    interface Test { void run() throws Exception; }

    static void test(String name, Test body) {
        try {
            body.run();
            pass++;
            System.out.println("PASS " + name);
        } catch (Throwable e) {
            fail++;
            System.out.println("FAIL " + name + " " + e);
            e.printStackTrace();
        }
    }

    static void check(boolean value, String message) {
        if (!value) throw new AssertionError(message);
    }

    static void rejects(Test body, String code) throws Exception {
        try {
            body.run();
            throw new AssertionError("expected error " + code);
        } catch (IllegalArgumentException | IllegalStateException e) {
            check(e.getMessage() != null && e.getMessage().contains(code), "expected " + code + " got " + e.getMessage());
        }
    }

    static Path gameJar() {
        Path home = Path.of(System.getProperty("nso.poc.home", "poc"));
        return home.resolve("../NSO-CLI/lib/game.jar").normalize();
    }

    static Path copyWithExtraEntry(Path srcJar, Path dstJar, String entryName, byte[] entryBytes) throws IOException {
        try (var in = new ZipFile(srcJar.toFile());
             var out = new ZipOutputStream(Files.newOutputStream(dstJar))) {
            var en = in.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (e.getName().equals(entryName)) continue;
                ZipEntry copy = new ZipEntry(e.getName());
                out.putNextEntry(copy);
                try (InputStream ein = in.getInputStream(e)) {
                    ein.transferTo(out);
                }
                out.closeEntry();
            }
            if (entryName != null) {
                out.putNextEntry(new ZipEntry(entryName));
                out.write(entryBytes);
                out.closeEntry();
            }
        }
        return dstJar;
    }

    /** Minimal valid JVM class file (version 52, public class <internalName> extends java/lang/Object) with no methods. */
    static byte[] emptyClass(String internalName) throws IOException {
        var buf = new ByteArrayOutputStream();
        var out = new DataOutputStream(buf);
        out.writeInt(0xcafebabe);
        out.writeShort(0); out.writeShort(52);
        out.writeShort(5); // cp count: 1=Utf8(self), 2=Class(1), 3=Utf8(Object), 4=Class(3)
        out.writeByte(1); out.writeUTF(internalName);
        out.writeByte(7); out.writeShort(1);
        out.writeByte(1); out.writeUTF("java/lang/Object");
        out.writeByte(7); out.writeShort(3);
        out.writeShort(0x0021); // public super
        out.writeShort(2); // this_class
        out.writeShort(4); // super_class
        out.writeShort(0); // interfaces
        out.writeShort(0); // fields
        out.writeShort(0); // methods
        out.writeShort(0); // attrs
        return buf.toByteArray();
    }

    static Path jarWithoutManifestMidlet(Path dst) throws IOException {
        Manifest mf = new Manifest();
        mf.getMainAttributes().put(Attributes.Name.MANIFEST_VERSION, "1.0");
        try (var out = new JarOutputStream(Files.newOutputStream(dst), mf)) {
            out.putNextEntry(new ZipEntry("Dummy.class"));
            out.write(emptyClass("Dummy"));
            out.closeEntry();
        }
        return dst;
    }

    static HttpResponse<String> send(HttpClient client, String url, String method, String token, String body) throws Exception {
        var b = HttpRequest.newBuilder(URI.create(url));
        if (token != null) b.header("Authorization", "Bearer " + token);
        if (body != null) b.header("Content-Type", "application/json");
        b.method(method, body == null ? HttpRequest.BodyPublishers.noBody() : HttpRequest.BodyPublishers.ofString(body));
        return client.send(b.build(), HttpResponse.BodyHandlers.ofString());
    }

    public static void main(String[] args) throws Exception {
        test("ModCompat accepts game.jar copy, rejects missing bv.s or missing MIDlet-1, reports legacy/NST_X1.jar", () -> {
            Path tmp = Files.createTempDirectory("nso-modcompat");
            Path copy = Files.copy(gameJar(), tmp.resolve("copy.jar"));
            ModCompat.Result okRes = ModCompat.check(copy);
            check(okRes.ok() && okRes.missing().isEmpty(), "copy should pass: " + okRes.missing());
            check("suite-nsotien".equals(okRes.suite()), "suite=" + okRes.suite());
            check("nso.GameMidlet".equals(okRes.midletClass()), "midletClass=" + okRes.midletClass());

            Path missingBvs = copyWithExtraEntry(gameJar(), tmp.resolve("no-bvs.jar"), "bv.class", emptyClass("bv"));
            ModCompat.Result badBvs = ModCompat.check(missingBvs);
            check(!badBvs.ok() && badBvs.missing().stream().anyMatch(s -> s.contains("bv.s")), "expected bv.s missing: " + badBvs.missing());

            Path noMidlet = jarWithoutManifestMidlet(tmp.resolve("no-midlet.jar"));
            ModCompat.Result badMf = ModCompat.check(noMidlet);
            check(!badMf.ok() && badMf.missing().stream().anyMatch(s -> s.contains("MIDlet-1")), "expected MIDlet-1 missing: " + badMf.missing());

            Path nstX1 = gameJar().getParent().resolve("../../legacy/NST_X1.jar").normalize();
            if (Files.isRegularFile(nstX1)) {
                ModCompat.Result x1Res = ModCompat.check(nstX1);
                System.out.println("  INFO legacy/NST_X1.jar compat ok=" + x1Res.ok() + " missingCount=" + x1Res.missing().size()
                    + (x1Res.missing().isEmpty() ? "" : " sample=" + x1Res.missing().subList(0, Math.min(5, x1Res.missing().size()))));
            }
        });

        test("ModStore enforces 16 MiB cap, builtin check, duplicates, in-use delete, and hash pin", () -> {
            Path root = Files.createTempDirectory("nso-modstore");
            ModStore store = new ModStore(root);
            check(store.list().size() == 1 && Boolean.TRUE.equals(store.list().get(0).get("builtin")), "builtin first");

            // > 16 MiB rejected
            rejects(() -> store.upload("big.jar", new ByteArrayInputStream(new byte[10]), ModStore.MAX_BYTES + 1, "admin"), "MOD_TOO_LARGE");
            byte[] oversized = new byte[(int) ModStore.MAX_BYTES + 1];
            rejects(() -> store.upload("big2.jar", new ByteArrayInputStream(oversized), -1, "admin"), "MOD_TOO_LARGE");

            // Exact copy of game.jar rejected as MOD_IS_BUILTIN
            try (InputStream in = Files.newInputStream(gameJar())) {
                rejects(() -> store.upload("builtin.jar", in, Files.size(gameJar()), "admin"), "MOD_IS_BUILTIN");
            }

            // Valid modified JAR accepted
            Path modJar = copyWithExtraEntry(gameJar(), root.resolve("src-mod.jar"), "nso-mod-marker.txt", "v1".getBytes(StandardCharsets.UTF_8));
            Map<String, Object> uploaded;
            try (InputStream in = Files.newInputStream(modJar)) {
                uploaded = store.upload("Mod v1", in, Files.size(modJar), "admin");
            }
            String sha = Data.str(uploaded, "sha256");
            check(sha.matches("[a-f0-9]{64}") && !NsoPoc.PINNED.get("game.jar").equals(sha), "mod sha");
            check(store.list().size() == 2, "list count");

            // Duplicate hash rejected
            try (InputStream in = Files.newInputStream(modJar)) {
                rejects(() -> store.upload("Mod v1 dup", in, Files.size(modJar), "admin"), "MOD_EXISTS");
            }

            // Delete while in use rejected
            Map<String, Object> p = Profiles.defaults("01");
            Data.section(p, "game").put("mod", sha);
            rejects(() -> store.delete(sha, List.of(p)), "MOD_IN_USE");

            // Corrupt jar on disk -> MOD_HASH_MISMATCH on resolve
            Path storedJar = root.resolve("mods").resolve(sha + ".jar");
            Files.writeString(storedJar, "tampered");
            rejects(() -> store.resolve(sha), "MOD_HASH_MISMATCH");

            // Delete after unused works
            store.delete(sha, List.of());
            check(store.list().size() == 1, "deleted");
        });

        test("Users PBKDF2 hashing, rate limit, LAST_ADMIN, and session revocation", () -> {
            Path root = Files.createTempDirectory("nso-users");
            AtomicLong now = new AtomicLong(1_000_000L);
            Users users = new Users(root, now::get);
            users.create("alice", "admin", "secret123".toCharArray());
            users.create("bob", "player", "playerpass1".toCharArray());
            String rawUsersJson = Files.readString(root.resolve("users.json"));
            check(!rawUsersJson.contains("secret123") && !rawUsersJson.contains("playerpass1"), "plaintext password in users.json");

            // Last admin cannot be deleted or demoted
            rejects(() -> users.delete("alice"), "LAST_ADMIN");
            rejects(() -> users.update("alice", "player", null), "LAST_ADMIN");

            var login = users.login("bob", "playerpass1".toCharArray());
            String tok = Data.str(login, "token");
            check("player".equals(login.get("role")) && users.resolveSession(tok) != null, "session valid");

            users.remember(tok);
            check(!Files.readString(root.resolve("users.json")).contains(tok),"never persist raw session");
            Users restarted=new Users(root,now::get);
            check(restarted.resolveSession(tok)!=null,"remember across restart");
            restarted.revoke("bob");
            check(new Users(root,now::get).resolveSession(tok)==null,"admin revoke survives restart");
            String single=Data.str(users.login("bob","playerpass1".toCharArray()),"token");
            users.remember(single);
            users.logout(single);
            check(new Users(root,now::get).resolveSession(single)==null,"logout survives restart");
            String other=Data.str(users.login("bob","playerpass1".toCharArray()),"token");
            users.remember(other);
            now.addAndGet(Users.REMEMBER_MS-1);
            check(users.resolveSession(other)!=null,"still active");
            now.incrementAndGet();
            check(users.resolveSession(other)==null,"fixed expiry");
            // Password change revokes session
            users.update("bob", null, "newpassword1".toCharArray());
            check(users.resolveSession(tok) == null, "session revoked on password change");

            var login2 = users.login("bob", "newpassword1".toCharArray());
            String tok2 = Data.str(login2, "token");
            users.update("bob", "viewer", null);
            check(users.resolveSession(tok2) == null, "session revoked on role change");

            // Rate limit after 5 failed attempts in 60s
            for (int i = 0; i < 5; i++) {
                rejects(() -> users.login("bob", "wrongpass".toCharArray()), "INVALID_CREDENTIALS");
            }
            rejects(() -> users.login("bob", "newpassword1".toCharArray()), "LOGIN_RATE_LIMIT");
            now.addAndGet(61_000L);
            check(users.login("bob", "newpassword1".toCharArray()) != null, "rate limit expires after 60s");
        });

        test("Accounts CRUD, ACCOUNT_IN_USE, profile sync, and secretRef", () -> {
            Path root = Files.createTempDirectory("nso-accounts");
            Secrets mem = new Secrets.Memory();
            Accounts accs = new Accounts(root, mem, Set.of("Bokken", "Tessen"));
            var created = accs.create(Map.of("label", "Acc 1", "server", "Bokken", "username", "ninja01", "characterName", "Satoshi"));
            String accId = Data.str(created, "id");
            accs.credentials(accId, "pw123456".toCharArray());
            check(mem.has("account-" + accId), "account secret stored");

            Map<String, Object> p = Profiles.defaults("01");
            accs.applyToProfile(accId, p);
            check("Bokken".equals(Data.section(p, "account").get("server"))
                && "ninja01".equals(Data.section(p, "account").get("username"))
                && ("keychain:nso/account-" + accId).equals(Data.section(p, "account").get("passwordRef")), "applied to profile");
            check(("account-" + accId).equals(Profiles.secretRef(p)), "secretRef points to account");
            check("slot-02".equals(Profiles.secretRef(Profiles.defaults("02"))), "default secretRef points to slot");

            var validated = Profiles.validate("01", p, Map.of(), Map.of(), Set.of("Bokken", "Tessen"));
            check(accId.equals(Data.section(validated, "account").get("accountRef")), "validated with accountRef");
            rejects(() -> accs.delete(accId, List.of(validated)), "ACCOUNT_IN_USE");
            accs.delete(accId, List.of());
            check(!mem.has("account-" + accId), "secret deleted on account delete");
        });

        test("Old profiles missing game, owner, and accountRef migrate cleanly", () -> {
            Map<String, Object> old = Profiles.defaults("01");
            Data.section(old, "account").put("username", "legacyuser");
            old.remove("game");
            old.remove("owner");
            Data.section(old, "account").remove("accountRef");
            var migrated = Profiles.validate("01", old, Map.of(), Map.of(), Set.of("Bokken"));
            check("".equals(migrated.get("owner")) && "".equals(Data.section(migrated, "game").get("mod"))
                && "".equals(Data.section(migrated, "account").get("accountRef")), "migrated defaults");
        });

        test("HTTP RBAC matrix, mod upload, fake-mode play, key/pointer rate limit, and PNG stream", () -> {
            Path root = Files.createTempDirectory("nso-http-play");
            var mem = new Secrets.Memory();
            var remote = new RemoteAccess(List.of(), false, true);
            try (var daemon = new FarmDaemon(root, 0, true, mem, null, false, FarmDaemon.LIVE_DNS, remote)) {
                daemon.start();
                String base = "http://127.0.0.1:" + daemon.port();
                String adminTok = Files.readString(root.resolve("token")).trim();
                String viewerTok = Files.readString(root.resolve("viewer-token")).trim();
                HttpClient client = HttpClient.newBuilder().connectTimeout(java.time.Duration.ofSeconds(3)).build();

                // Admin creates player alice and bob
                check(send(client, base + "/api/users", "POST", adminTok, "{\"username\":\"alice\",\"role\":\"player\",\"password\":\"alicepass1\"}").statusCode() == 200, "create alice");
                check(send(client, base + "/api/users", "POST", adminTok, "{\"username\":\"bob\",\"role\":\"player\",\"password\":\"bobpass123\"}").statusCode() == 200, "create bob");

                // Unauthenticated blocked
                check(send(client, base + "/api/slots", "GET", null, null).statusCode() == 401, "unauth blocked");
                // Bad login -> 401
                check(send(client, base + "/api/login", "POST", null, "{\"username\":\"alice\",\"password\":\"wrong123\"}").statusCode() == 401, "bad login");

                var web=send(client,base+"/api/login","POST",null,"{\"username\":\"alice\",\"password\":\"alicepass1\",\"browser\":true,\"remember\":true}");
                String cookie=web.headers().firstValue("Set-Cookie").orElseThrow();
                check(cookie.contains("HttpOnly")&&cookie.contains("SameSite=Strict")&&cookie.contains("Max-Age=2592000")&&!web.body().contains("token"),"protected cookie");
                var sessionReq=java.net.http.HttpRequest.newBuilder(java.net.URI.create(base+"/api/info")).header("Cookie",cookie.split(";")[0]).header("Authorization","Session").GET().build();
                check(client.send(sessionReq,java.net.http.HttpResponse.BodyHandlers.ofString()).statusCode()==200,"session cookie");
                check(send(client,base+"/api/users/alice/revoke","POST",adminTok,"{}").statusCode()==200,"admin revoke");
                check(client.send(sessionReq,java.net.http.HttpResponse.BodyHandlers.ofString()).statusCode()==401,"session revoked");
                var aliceLogin = Data.object(send(client, base + "/api/login", "POST", null, "{\"username\":\"alice\",\"password\":\"alicepass1\"}").body());
                var bobLogin = Data.object(send(client, base + "/api/login", "POST", null, "{\"username\":\"bob\",\"password\":\"bobpass123\"}").body());
                String aliceTok = Data.str(aliceLogin, "token");
                String bobTok = Data.str(bobLogin, "token");
                check("player".equals(aliceLogin.get("role")) && "alice".equals(aliceLogin.get("username")), "alice role");

                // Admin uploads compatible mod JAR and incompatible JAR
                Path goodMod = copyWithExtraEntry(gameJar(), root.resolve("good.jar"), "mod-tag.txt", "ok".getBytes(StandardCharsets.UTF_8));
                var upReq = HttpRequest.newBuilder(URI.create(base + "/api/mods"))
                    .header("Authorization", "Bearer " + adminTok)
                    .header("Content-Type", "application/java-archive")
                    .header("X-Mod-Name", URLEncoder.encode("Mod Hợp Lệ", StandardCharsets.UTF_8))
                    .POST(HttpRequest.BodyPublishers.ofFile(goodMod)).build();
                var upRes = client.send(upReq, HttpResponse.BodyHandlers.ofString());
                check(upRes.statusCode() == 200, "admin upload mod: " + upRes.body());
                String modSha = Data.str(Data.object(upRes.body()), "sha256");

                Path badMod = copyWithExtraEntry(gameJar(), root.resolve("bad.jar"), "bv.class", emptyClass("bv"));
                var badReq = HttpRequest.newBuilder(URI.create(base + "/api/mods"))
                    .header("Authorization", "Bearer " + adminTok)
                    .header("Content-Type", "application/java-archive")
                    .header("X-Mod-Name", "BadMod")
                    .POST(HttpRequest.BodyPublishers.ofFile(badMod)).build();
                var badRes = client.send(badReq, HttpResponse.BodyHandlers.ofString());
                check(badRes.statusCode() == 409 && badRes.body().contains("MOD_INCOMPATIBLE") && badRes.body().contains("bv.s"), "incompatible mod: " + badRes.body());

                // Player cannot upload mod or view users/proxies
                var playerUpReq = HttpRequest.newBuilder(URI.create(base + "/api/mods"))
                    .header("Authorization", "Bearer " + aliceTok)
                    .header("Content-Type", "application/java-archive")
                    .header("X-Mod-Name", "PlayerMod")
                    .POST(HttpRequest.BodyPublishers.ofFile(goodMod)).build();
                check(client.send(playerUpReq, HttpResponse.BodyHandlers.ofString()).statusCode() == 403, "player upload forbidden");
                check(send(client, base + "/api/users", "GET", aliceTok, null).statusCode() == 403, "player users forbidden");
                check(send(client, base + "/api/proxies", "GET", aliceTok, null).statusCode() == 403, "player proxies forbidden");

                // Admin creates game account; player sees redacted version
                var accRes = Data.object(send(client, base + "/api/accounts", "POST", adminTok,
                    "{\"label\":\"Chính\",\"server\":\"Bokken\",\"username\":\"secretuser\",\"characterName\":\"Kenji\"}").body());
                String accId = Data.str(accRes, "id");
                check(send(client, base + "/api/accounts/" + accId + "/credentials", "PUT", adminTok, "{\"password\":\"gamepw123\"}").statusCode() == 200, "acc creds");
                String playerAccs = send(client, base + "/api/accounts", "GET", aliceTok, null).body();
                check(playerAccs.contains("Chính") && !playerAccs.contains("secretuser"), "redacted player accounts: " + playerAccs);

                // Viewer blocked from /api/play and /api/mods POST
                check(send(client, base + "/api/play", "POST", viewerTok, "{\"mod\":\"\",\"accountRef\":\"\"}").statusCode() == 403, "viewer play blocked");

                // Alice starts play session on mod + account
                var playRes = send(client, base + "/api/play", "POST", aliceTok, "{\"mod\":\"" + modSha + "\",\"accountRef\":\"" + accId + "\"}");
                check(playRes.statusCode() == 200, "alice play: " + playRes.body());
                String slot = Data.str(Data.object(playRes.body()), "slot");

                // Wait for fake worker to become RUNNING
                long deadline = System.currentTimeMillis() + 5000;
                boolean running = false;
                while (System.currentTimeMillis() < deadline) {
                    var list = (List<?>) Data.parse(send(client, base + "/api/slots", "GET", aliceTok, null).body());
                    if (!list.isEmpty() && "RUNNING".equals(Data.map(list.get(0)).get("state"))) { running = true; break; }
                    Thread.sleep(50);
                }
                check(running, "play slot did not reach RUNNING");

                // Bob cannot see or control Alice's slot
                check("[]".equals(send(client, base + "/api/slots", "GET", bobTok, null).body().trim()), "bob cannot see alice slot");
                check(send(client, base + "/api/slots/" + slot + "/profile", "GET", bobTok, null).statusCode() == 403, "bob profile forbidden");
                check(send(client, base + "/api/slots/" + slot + "/play-key", "POST", bobTok, "{\"key\":\"UP\",\"action\":\"down\"}").statusCode() == 403, "bob key forbidden");
                check(send(client, base + "/api/slots/" + slot + "/stop", "POST", bobTok, "{}").statusCode() == 403, "bob stop forbidden");
                check(send(client, base + "/api/slots/" + slot, "DELETE", bobTok, null).statusCode() == 403, "bob delete forbidden");

                // Alice sends key/pointer/release
                check(send(client, base + "/api/slots/" + slot + "/play-key", "POST", aliceTok, "{\"key\":\"UP\",\"action\":\"down\"}").statusCode() == 200, "keyDown");
                check(send(client, base + "/api/slots/" + slot + "/play-key", "POST", aliceTok, "{\"key\":\"UP\",\"action\":\"up\"}").statusCode() == 200, "keyUp");
                check(send(client, base + "/api/slots/" + slot + "/play-pointer", "POST", aliceTok, "{\"x\":50,\"y\":60,\"action\":\"down\"}").statusCode() == 200, "ptrDown");
                check(send(client, base + "/api/slots/" + slot + "/play-pointer", "POST", aliceTok, "{\"x\":55,\"y\":65,\"action\":\"move\"}").statusCode() == 200, "ptrMove");
                check(send(client, base + "/api/slots/" + slot + "/play-pointer", "POST", aliceTok, "{\"x\":55,\"y\":65,\"action\":\"up\"}").statusCode() == 200, "ptrUp");
                check(send(client, base + "/api/slots/" + slot + "/play-release", "POST", aliceTok, "{}").statusCode() == 200, "releaseAll");

                // Stream returns >= 1 PNG frame starting with \x89PNG
                var streamReq = HttpRequest.newBuilder(URI.create(base + "/api/slots/" + slot + "/stream?fps=15"))
                    .header("Authorization", "Bearer " + aliceTok).build();
                try (InputStream sin = client.send(streamReq, HttpResponse.BodyHandlers.ofInputStream()).body()) {
                    byte[] hdr = sin.readNBytes(4);
                    check(hdr.length == 4, "stream header");
                    int len = ByteBuffer.wrap(hdr).getInt();
                    while (len == 0) {
                        hdr = sin.readNBytes(4);
                        len = ByteBuffer.wrap(hdr).getInt();
                    }
                    check(len > 100 && len < 1_000_000, "stream png len=" + len);
                    byte[] png = sin.readNBytes(len);
                    check(png.length == len && png[0] == (byte) 0x89 && png[1] == 'P' && png[2] == 'N' && png[3] == 'G', "valid PNG magic");
                }

                // Input rate limit (>40 requests burst -> 429)
                boolean limited = false;
                for (int i = 0; i < 60; i++) {
                    var r = send(client, base + "/api/slots/" + slot + "/play-key", "POST", aliceTok, "{\"key\":\"1\",\"action\":\"down\"}");
                    if (r.statusCode() == 429 && r.body().contains("INPUT_RATE_LIMIT")) { limited = true; break; }
                }
                check(limited, "expected INPUT_RATE_LIMIT on burst");

                // Logout invalidates token
                check(send(client, base + "/api/logout", "POST", aliceTok, "{}").statusCode() == 200, "logout");
                check(send(client, base + "/api/slots", "GET", aliceTok, null).statusCode() == 401, "post-logout 401");

                // Static play.html & play.js served
                check(send(client, base + "/play.html", "GET", null, null).statusCode() == 200, "play.html");
                check(send(client, base + "/play.js", "GET", null, null).statusCode() == 200, "play.js");
                // legacy-members.json must NOT be served statically
                check(send(client, base + "/legacy-members.json", "GET", null, null).statusCode() == 404, "manifest not static");
            }
        });

        System.out.println("SUMMARY pass=" + pass + " fail=" + fail);
        if (fail > 0) System.exit(1);
    }
}
