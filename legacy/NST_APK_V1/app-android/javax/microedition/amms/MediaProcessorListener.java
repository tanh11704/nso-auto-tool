package javax.microedition.amms;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface MediaProcessorListener {
    public static final String PROCESSING_ABORTED = "processingAborted";
    public static final String PROCESSING_COMPLETED = "processingCompleted";
    public static final String PROCESSING_ERROR = "processingError";
    public static final String PROCESSING_STARTED = "processingStarted";
    public static final String PROCESSING_STOPPED = "processingStopped";
    public static final String PROCESSOR_REALIZED = "processRealized";

    void mediaProcessorUpdate(MediaProcessor mediaProcessor, String str, Object obj);
}
