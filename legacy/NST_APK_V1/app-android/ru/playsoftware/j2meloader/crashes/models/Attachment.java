package ru.playsoftware.j2meloader.crashes.models;

import java.util.UUID;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Attachment extends AbstractLog {
    public final String contentType;
    public String data;
    public String errorId;
    public final String fileName;
    public final String type;

    public Attachment(String str) {
        super(UUID.randomUUID().toString());
        this.type = "errorAttachment";
        this.contentType = "text/plain";
        this.fileName = str;
    }
}
