package javax.microedition.sensor;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface Channel {
    void addCondition(ConditionListener conditionListener, Condition condition);

    ChannelInfo getChannelInfo();

    String getChannelUrl();

    Condition[] getConditions(ConditionListener conditionListener);

    void removeAllConditions();

    void removeCondition(ConditionListener conditionListener, Condition condition);

    void removeConditionListener(ConditionListener conditionListener);
}
