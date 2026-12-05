package javax.microedition.lcdui;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Ticker {
    protected String text;

    public Ticker(String str) {
        setString(str);
    }

    public String getString() {
        return this.text;
    }

    public void setString(String str) {
        this.text = str;
    }
}
