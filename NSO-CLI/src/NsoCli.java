import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import javax.microedition.lcdui.Canvas;
import javax.microedition.midlet.MIDlet;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Headless;
import org.microemu.device.impl.ButtonDetaultDeviceKeyCodes;
import org.microemu.device.impl.ButtonName;

public final class NsoCli {
    private static final long DEFAULT_HOLD_MILLIS = 100;
    private static final long DISPLAY_TIMEOUT_MILLIS = 5000;

    private enum Operation { PRESS, WAIT, QUIT }

    private static final class Step {
        final Operation operation;
        final int line;
        final String keyName;
        final int keyCode;
        final long millis;

        Step(Operation operation, int line, String keyName, int keyCode, long millis) {
            this.operation = operation;
            this.line = line;
            this.keyName = keyName;
            this.keyCode = keyCode;
            this.millis = millis;
        }
    }

    public static void main(String[] args) {
        // MicroEmu keeps its display thread alive after the MIDlet is stopped.
        System.exit(run(args));
    }

    private static int run(String[] args) {
        if (args.length == 2 && ("--help".equals(args[1]) || "-h".equals(args[1]))) {
            usage(System.out);
            return 0;
        }
        if (args.length != 2) {
            usage(System.err);
            return 2;
        }

        List<Step> steps;
        Path game;
        String midletClass;
        try {
            steps = readScript(Paths.get(args[1]));
            game = Paths.get(args[0]).toAbsolutePath();
            midletClass = readMidletClass(game);
        } catch (IOException | IllegalArgumentException error) {
            System.err.println("Không thể đọc đầu vào — " + error.getMessage());
            return 2;
        }

        try {
            System.out.println("Đang khởi động game ở chế độ headless…");
            Headless.main(new String[] {game.toString()});
            MIDletAccess midlet = awaitDisplay(midletClass);
            try {
                System.out.println("Game sẵn sàng. Bắt đầu chạy kịch bản.");
                execute(steps, midlet);
            } finally {
                if (MIDletBridge.getCurrentMIDlet() == midlet.midlet) {
                    midlet.destroyApp(true);
                }
            }
            System.out.println("Đã thoát.");
            return 0;
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
            System.err.println("Đã ngắt kịch bản.");
            return 130;
        } catch (RuntimeException | LinkageError error) {
            System.err.println("MicroEmu không thể chạy kịch bản — " + error);
            return 1;
        }
    }

    private static void usage(java.io.PrintStream stream) {
        stream.println("Cách dùng  ./nso-cli <file-kịch-bản>");
        stream.println("Lệnh       press <phím> [ms]    wait <ms>    quit");
        stream.println("Phím       0–9, UP, DOWN, LEFT, RIGHT, SELECT, FIRE, SOFT1, SOFT2, STAR, POUND");
        stream.println("Ghi chú     # ở đầu dòng hoặc sau lệnh");
    }

    private static List<Step> readScript(Path script) throws IOException {
        List<Step> steps = new ArrayList<>();
        try (BufferedReader input = Files.newBufferedReader(script, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = input.readLine()) != null) {
                lineNumber++;
                if (lineNumber == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                int comment = line.indexOf('#');
                if (comment >= 0) {
                    line = line.substring(0, comment);
                }
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                Step step;
                try {
                    step = parseStep(line.split("\\s+"), lineNumber);
                } catch (IllegalArgumentException error) {
                    throw new IllegalArgumentException(script + " dòng " + lineNumber + " — " + error.getMessage());
                }
                steps.add(step);
                if (step.operation == Operation.QUIT) {
                    break;
                }
            }
        }
        return steps;
    }

    private static Step parseStep(String[] words, int line) {
        switch (words[0].toLowerCase(Locale.ROOT)) {
            case "press":
                if (words.length < 2 || words.length > 3) {
                    throw new IllegalArgumentException("Dùng press <phím> [ms].");
                }
                String key = words[1].toUpperCase(Locale.ROOT);
                int keyCode = resolveKey(key);
                long holdMillis = words.length == 3 ? parseMillis(words[2]) : DEFAULT_HOLD_MILLIS;
                return new Step(Operation.PRESS, line, key, keyCode, holdMillis);
            case "wait":
                if (words.length != 2) {
                    throw new IllegalArgumentException("Dùng wait <ms>.");
                }
                return new Step(Operation.WAIT, line, null, 0, parseMillis(words[1]));
            case "quit":
                if (words.length != 1) {
                    throw new IllegalArgumentException("Dùng quit.");
                }
                return new Step(Operation.QUIT, line, null, 0, 0);
            default:
                throw new IllegalArgumentException("Lệnh không hợp lệ \"" + words[0] + "\". Dùng press, wait hoặc quit.");
        }
    }

    private static long parseMillis(String value) {
        try {
            long millis = Long.parseLong(value);
            if (millis >= 0) {
                return millis;
            }
        } catch (NumberFormatException ignored) {
            // Report malformed and out-of-range values in the same format.
        }
        throw new IllegalArgumentException("Thời gian phải là số nguyên không âm tính bằng ms.");
    }

    private static int resolveKey(String key) {
        if (key.length() == 1 && key.charAt(0) >= '0' && key.charAt(0) <= '9') {
            return Canvas.KEY_NUM0 + key.charAt(0) - '0';
        }
        switch (key) {
            case "UP":
                return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.UP);
            case "DOWN":
                return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.DOWN);
            case "LEFT":
                return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.LEFT);
            case "RIGHT":
                return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.RIGHT);
            case "FIRE":
            case "SELECT":
                return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.SELECT);
            case "SOFT1":
                return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.SOFT1);
            case "SOFT2":
                return ButtonDetaultDeviceKeyCodes.getKeyCode(ButtonName.SOFT2);
            case "*":
            case "STAR":
                return Canvas.KEY_STAR;
            case "POUND":
                return Canvas.KEY_POUND;
            default:
                throw new IllegalArgumentException("Không nhận ra phím \"" + key + "\". Xem ./nso-cli --help.");
        }
    }

    private static String readMidletClass(Path game) throws IOException {
        try (JarFile jar = new JarFile(game.toFile())) {
            Manifest manifest = jar.getManifest();
            String entry = manifest == null ? null : manifest.getMainAttributes().getValue("MIDlet-1");
            if (entry == null || entry.lastIndexOf(',') < 0) {
                throw new IOException("Không tìm thấy MIDlet-1 trong " + game);
            }
            String className = entry.substring(entry.lastIndexOf(',') + 1).trim();
            if (className.isEmpty()) {
                throw new IOException("MIDlet-1 thiếu tên lớp trong " + game);
            }
            return className;
        }
    }

    private static MIDletAccess awaitDisplay(String className) throws InterruptedException {
        long started = System.nanoTime();
        do {
            MIDlet current = MIDletBridge.getCurrentMIDlet();
            if (current != null && current.getClass().getName().equals(className)) {
                MIDletAccess midlet = MIDletBridge.getMIDletAccess(current);
                if (midlet != null && midlet.getDisplayAccess() != null
                        && midlet.getDisplayAccess().getCurrent() != null) {
                    return midlet;
                }
            }
            Thread.sleep(25);
        } while (System.nanoTime() - started < TimeUnit.MILLISECONDS.toNanos(DISPLAY_TIMEOUT_MILLIS));
        throw new IllegalStateException("Game chưa mở được màn hình để nhận phím.");
    }

    private static void execute(List<Step> steps, MIDletAccess midlet) throws InterruptedException {
        for (Step step : steps) {
            switch (step.operation) {
                case PRESS:
                    System.out.printf("Dòng %d  press %s %d ms%n", step.line, step.keyName, step.millis);
                    if (MIDletBridge.getCurrentMIDlet() != midlet.midlet) {
                        throw new IllegalStateException("Game đã đóng trước dòng " + step.line + ".");
                    }
                    press(midlet.getDisplayAccess(), step.keyCode, step.millis);
                    break;
                case WAIT:
                    System.out.printf("Dòng %d  wait %d ms%n", step.line, step.millis);
                    Thread.sleep(step.millis);
                    break;
                case QUIT:
                    System.out.printf("Dòng %d  quit%n", step.line);
                    return;
            }
        }
    }

    private static void press(DisplayAccess display, int keyCode, long holdMillis) throws InterruptedException {
        display.keyPressed(keyCode);
        try {
            awaitDisplayEvents(display);
            Thread.sleep(holdMillis);
        } finally {
            display.keyReleased(keyCode);
        }
        awaitDisplayEvents(display);
    }

    private static void awaitDisplayEvents(DisplayAccess display) throws InterruptedException {
        CountDownLatch finished = new CountDownLatch(1);
        display.getDisplay().callSerially(finished::countDown);
        if (!finished.await(DISPLAY_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS)) {
            throw new IllegalStateException("Game không phản hồi sự kiện bàn phím.");
        }
    }
}
