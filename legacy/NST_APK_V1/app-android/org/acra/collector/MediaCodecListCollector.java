package org.acra.collector;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.SparseArray;
import defpackage.Bi;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.Ua;
import defpackage.V0;
import defpackage.Vt;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import org.acra.ReportField;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MediaCodecListCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MediaCodecListCollector extends BaseReportFieldCollector {
    private static final String COLOR_FORMAT_PREFIX = "COLOR_";
    private final SparseArray<String> mAACProfileValues;
    private final SparseArray<String> mAVCLevelValues;
    private final SparseArray<String> mAVCProfileValues;
    private final SparseArray<String> mColorFormatValues;
    private final SparseArray<String> mH263LevelValues;
    private final SparseArray<String> mH263ProfileValues;
    private final SparseArray<String> mMPEG4LevelValues;
    private final SparseArray<String> mMPEG4ProfileValues;
    public static final a Companion = new a();
    private static final String[] MPEG4_TYPES = {"mp4", "mpeg4", "MP4", "MPEG4"};
    private static final String[] AVC_TYPES = {"avc", "h264", "AVC", "H264"};
    private static final String[] H263_TYPES = {"h263", "H263"};
    private static final String[] AAC_TYPES = {"aac", "AAC"};

    /* JADX INFO: compiled from: MediaCodecListCollector.kt */
    public enum CodecType {
        AVC,
        H263,
        MPEG4,
        AAC
    }

    /* JADX INFO: compiled from: MediaCodecListCollector.kt */
    public static final class a {
    }

    /* JADX INFO: compiled from: MediaCodecListCollector.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CodecType.values().length];
            iArr[CodecType.AVC.ordinal()] = 1;
            iArr[CodecType.H263.ordinal()] = 2;
            iArr[CodecType.MPEG4.ordinal()] = 3;
            iArr[CodecType.AAC.ordinal()] = 4;
            a = iArr;
        }
    }

    public MediaCodecListCollector() {
        super(ReportField.MEDIA_CODEC_LIST);
        this.mColorFormatValues = new SparseArray<>();
        this.mAVCLevelValues = new SparseArray<>();
        this.mAVCProfileValues = new SparseArray<>();
        this.mH263LevelValues = new SparseArray<>();
        this.mH263ProfileValues = new SparseArray<>();
        this.mMPEG4LevelValues = new SparseArray<>();
        this.mMPEG4ProfileValues = new SparseArray<>();
        this.mAACProfileValues = new SparseArray<>();
    }

    @TargetApi(16)
    private JSONObject collectCapabilitiesForType(MediaCodecInfo mediaCodecInfo, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
        int[] iArr = capabilitiesForType.colorFormats;
        Bi.d("colorFormats", iArr);
        if (!(iArr.length == 0)) {
            JSONArray jSONArray = new JSONArray();
            for (int i : iArr) {
                jSONArray.put(this.mColorFormatValues.get(i));
            }
            jSONObject.put("colorFormats", jSONArray);
        }
        CodecType codecTypeIdentifyCodecType = identifyCodecType(mediaCodecInfo);
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
        Bi.d("codecProfileLevels", codecProfileLevelArr);
        if (!(codecProfileLevelArr.length == 0)) {
            JSONArray jSONArray2 = new JSONArray();
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                int i2 = codecProfileLevel.profile;
                int i3 = codecProfileLevel.level;
                if (codecTypeIdentifyCodecType == null) {
                    jSONArray2.put(i2 + 45 + i3);
                    break;
                }
                int i4 = b.a[codecTypeIdentifyCodecType.ordinal()];
                if (i4 == 1) {
                    jSONArray2.put(i2 + this.mAVCProfileValues.get(i2) + '-' + this.mAVCLevelValues.get(i3));
                } else if (i4 == 2) {
                    jSONArray2.put(this.mH263ProfileValues.get(i2) + '-' + this.mH263LevelValues.get(i3));
                } else if (i4 == 3) {
                    jSONArray2.put(this.mMPEG4ProfileValues.get(i2) + '-' + this.mMPEG4LevelValues.get(i3));
                } else if (i4 == 4) {
                    jSONArray2.put(this.mAACProfileValues.get(i2));
                }
            }
            jSONObject.put("profileLevels", jSONArray2);
        }
        return jSONObject;
    }

    @TargetApi(16)
    private JSONObject collectMediaCodecList() throws JSONException {
        MediaCodecInfo[] codecInfos;
        prepare();
        if (Build.VERSION.SDK_INT < 21) {
            int codecCount = MediaCodecList.getCodecCount();
            codecInfos = new MediaCodecInfo[codecCount];
            for (int i = 0; i < codecCount; i++) {
                codecInfos[i] = MediaCodecList.getCodecInfoAt(i);
            }
        } else {
            codecInfos = new MediaCodecList(1).getCodecInfos();
            Bi.d("MediaCodecList(MediaCode…st.ALL_CODECS).codecInfos", codecInfos);
        }
        JSONObject jSONObject = new JSONObject();
        int length = codecInfos.length;
        for (int i2 = 0; i2 < length; i2++) {
            MediaCodecInfo mediaCodecInfo = codecInfos[i2];
            JSONObject jSONObject2 = new JSONObject();
            Bi.b(mediaCodecInfo);
            String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
            jSONObject2.put("name", mediaCodecInfo.getName()).put("isEncoder", mediaCodecInfo.isEncoder());
            JSONObject jSONObject3 = new JSONObject();
            Bi.d("supportedTypes", supportedTypes);
            for (String str : supportedTypes) {
                Bi.d("type", str);
                jSONObject3.put(str, collectCapabilitiesForType(mediaCodecInfo, str));
            }
            jSONObject2.put("supportedTypes", jSONObject3);
            jSONObject.put(String.valueOf(i2), jSONObject2);
        }
        return jSONObject;
    }

    @TargetApi(16)
    private CodecType identifyCodecType(MediaCodecInfo mediaCodecInfo) {
        String name = mediaCodecInfo.getName();
        Bi.d("codecInfo.name", name);
        for (String str : AVC_TYPES) {
            if (Vt.K(name, str)) {
                return CodecType.AVC;
            }
        }
        for (String str2 : H263_TYPES) {
            if (Vt.K(name, str2)) {
                return CodecType.H263;
            }
        }
        for (String str3 : MPEG4_TYPES) {
            if (Vt.K(name, str3)) {
                return CodecType.MPEG4;
            }
        }
        for (String str4 : AAC_TYPES) {
            if (Vt.K(name, str4)) {
                return CodecType.AAC;
            }
        }
        return null;
    }

    private void prepare() {
        try {
            Field[] fields = Class.forName("android.media.MediaCodecInfo$CodecCapabilities").getFields();
            Bi.d("codecCapabilitiesClass.fields", fields);
            for (Field field : fields) {
                if (Modifier.isStatic(field.getModifiers()) && Modifier.isFinal(field.getModifiers())) {
                    String name = field.getName();
                    Bi.d("f.name", name);
                    if (Vt.T(name, COLOR_FORMAT_PREFIX)) {
                        this.mColorFormatValues.put(field.getInt(null), field.getName());
                    }
                }
            }
            Field[] fields2 = Class.forName("android.media.MediaCodecInfo$CodecProfileLevel").getFields();
            Bi.d("codecProfileLevelClass.fields", fields2);
            for (Field field2 : fields2) {
                if (Modifier.isStatic(field2.getModifiers()) && Modifier.isFinal(field2.getModifiers())) {
                    String name2 = field2.getName();
                    Bi.d("f.name", name2);
                    if (Vt.T(name2, "AVCLevel")) {
                        this.mAVCLevelValues.put(field2.getInt(null), field2.getName());
                    } else {
                        String name3 = field2.getName();
                        Bi.d("f.name", name3);
                        if (Vt.T(name3, "AVCProfile")) {
                            this.mAVCProfileValues.put(field2.getInt(null), field2.getName());
                        } else {
                            String name4 = field2.getName();
                            Bi.d("f.name", name4);
                            if (Vt.T(name4, "H263Level")) {
                                this.mH263LevelValues.put(field2.getInt(null), field2.getName());
                            } else {
                                String name5 = field2.getName();
                                Bi.d("f.name", name5);
                                if (Vt.T(name5, "H263Profile")) {
                                    this.mH263ProfileValues.put(field2.getInt(null), field2.getName());
                                } else {
                                    String name6 = field2.getName();
                                    Bi.d("f.name", name6);
                                    if (Vt.T(name6, "MPEG4Level")) {
                                        this.mMPEG4LevelValues.put(field2.getInt(null), field2.getName());
                                    } else {
                                        String name7 = field2.getName();
                                        Bi.d("f.name", name7);
                                        if (Vt.T(name7, "MPEG4Profile")) {
                                            this.mMPEG4ProfileValues.put(field2.getInt(null), field2.getName());
                                        } else {
                                            String name8 = field2.getName();
                                            Bi.d("f.name", name8);
                                            if (Vt.T(name8, "AAC")) {
                                                this.mAACProfileValues.put(field2.getInt(null), field2.getName());
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | SecurityException unused) {
        }
    }

    @Override // org.acra.collector.BaseReportFieldCollector
    public void collect(ReportField reportField, Context context, Ja ja, Eq eq, Ua ua) {
        Bi.e("reportField", reportField);
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        Bi.e("target", ua);
        ua.j(ReportField.MEDIA_CODEC_LIST, collectMediaCodecList());
    }

    @Override // org.acra.collector.BaseReportFieldCollector, org.acra.collector.Collector, defpackage.Eo
    public /* bridge */ /* synthetic */ boolean enabled(Ja ja) {
        V0.b(ja);
        return true;
    }

    @Override // org.acra.collector.BaseReportFieldCollector, org.acra.collector.Collector
    public Collector.Order getOrder() {
        return Collector.Order.LATE;
    }

    @Override // org.acra.collector.BaseReportFieldCollector
    public boolean shouldCollect(Context context, Ja ja, ReportField reportField, Eq eq) {
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("collect", reportField);
        Bi.e("reportBuilder", eq);
        return super.shouldCollect(context, ja, reportField, eq) && Build.VERSION.SDK_INT >= 16;
    }
}
