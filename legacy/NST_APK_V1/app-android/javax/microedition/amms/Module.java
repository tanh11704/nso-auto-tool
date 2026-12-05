package javax.microedition.amms;

import javax.microedition.media.Controllable;
import javax.microedition.media.Player;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface Module extends Controllable {
    void addMIDIChannel(Player player, int i);

    void addPlayer(Player player);

    void removeMIDIChannel(Player player, int i);

    void removePlayer(Player player);
}
