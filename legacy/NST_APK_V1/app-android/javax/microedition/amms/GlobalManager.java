package javax.microedition.amms;

import java.util.HashMap;
import javax.microedition.amms.control.audioeffect.EqualizerControl;
import javax.microedition.media.Control;
import javax.microedition.media.InternalEqualizer;
import javax.microedition.media.Manager;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class GlobalManager {
    private static Spectator spectator = new Spectator();
    private static HashMap<String, Control> controls = new HashMap<>();

    static {
        controls.put(EqualizerControl.class.getName(), new InternalEqualizer());
    }

    public static EffectModule createEffectModule() {
        return new EffectModuleImpl();
    }

    public static MediaProcessor createMediaProcessor(String str) {
        return null;
    }

    public static SoundSource3D createSoundSource3D() {
        return new SoundSource3DImpl();
    }

    public static Control getControl(String str) {
        return controls.get(str);
    }

    public static Control[] getControls() {
        return (Control[]) controls.values().toArray(new Control[0]);
    }

    public static Spectator getSpectator() {
        return spectator;
    }

    public static String[] getSupportedMediaProcessorInputTypes() {
        return new String[0];
    }

    public static String[] getSupportedSoundSource3DPlayerTypes() {
        return Manager.getSupportedContentTypes(null);
    }
}
