package com.arthenica.mobileffmpeg;

import com.arthenica.mobileffmpeg.util.Pair;
import com.arthenica.mobileffmpeg.util.Trio;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MediaInformationParser {
    public static SimpleDateFormat DURATION_FORMAT;
    public static Date REFERENCE_DURATION;

    static {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("kk:mm:ss", Locale.getDefault());
            DURATION_FORMAT = simpleDateFormat;
            REFERENCE_DURATION = simpleDateFormat.parse("00:00:00");
        } catch (ParseException unused) {
            DURATION_FORMAT = null;
            REFERENCE_DURATION = null;
        }
    }

    public static int count(String str, String str2) {
        int iIndexOf = 0;
        int i = 0;
        do {
            iIndexOf = str.indexOf(str2, iIndexOf);
            if (iIndexOf >= 0) {
                i++;
                iIndexOf = str2.length() + iIndexOf;
            }
        } while (iIndexOf >= 0);
        return i;
    }

    public static MediaInformation from(String str) {
        MediaInformation mediaInformation = new MediaInformation();
        if (str != null) {
            String[] strArrSplit = str.split("\n");
            StringBuilder sb = new StringBuilder();
            StreamInformation streamBlock = null;
            boolean z = false;
            boolean z2 = false;
            for (String str2 : strArrSplit) {
                if (str2.startsWith("[")) {
                    z = false;
                    z2 = false;
                } else {
                    String strTrim = str2.trim();
                    if (strTrim.startsWith("Input")) {
                        Pair<String, String> inputBlock = parseInputBlock(strTrim);
                        mediaInformation.setFormat(inputBlock.getFirst());
                        mediaInformation.setPath(inputBlock.getSecond());
                    } else {
                        if (strTrim.startsWith("Duration")) {
                            Trio<Long, Long, Long> durationBlock = parseDurationBlock(strTrim);
                            mediaInformation.setDuration(durationBlock.getFirst());
                            mediaInformation.setStartTime(durationBlock.getSecond());
                            mediaInformation.setBitrate(durationBlock.getThird());
                        } else {
                            Locale locale = Locale.ENGLISH;
                            if (strTrim.toLowerCase(locale).startsWith("metadata")) {
                                z = true;
                                z2 = false;
                            } else if (strTrim.toLowerCase(locale).startsWith("side data")) {
                                z = false;
                                z2 = true;
                            } else {
                                if (strTrim.startsWith("Stream mapping") || strTrim.startsWith("Press [q] to stop") || strTrim.startsWith("Output")) {
                                    break;
                                }
                                if (strTrim.startsWith("Stream")) {
                                    streamBlock = parseStreamBlock(strTrim);
                                    mediaInformation.addStream(streamBlock);
                                    z = false;
                                    z2 = false;
                                } else if (z) {
                                    Pair<String, String> metadataBlock = parseMetadataBlock(strTrim);
                                    if (metadataBlock.getFirst() != null && metadataBlock.getSecond() != null) {
                                        if (streamBlock != null) {
                                            streamBlock.addMetadata(metadataBlock.getFirst(), metadataBlock.getSecond());
                                        } else {
                                            mediaInformation.addMetadata(metadataBlock.getFirst(), metadataBlock.getSecond());
                                        }
                                    }
                                } else if (z2) {
                                    Pair<String, String> metadataBlock2 = parseMetadataBlock(strTrim);
                                    if (metadataBlock2.getFirst() != null && metadataBlock2.getSecond() != null && streamBlock != null) {
                                        streamBlock.addSidedata(metadataBlock2.getFirst(), metadataBlock2.getSecond());
                                    }
                                }
                            }
                        }
                        sb.append(str2);
                        sb.append("\n");
                    }
                    streamBlock = null;
                    z = false;
                    z2 = false;
                    sb.append(str2);
                    sb.append("\n");
                }
            }
            mediaInformation.setRawInformation(sb.toString());
        }
        return mediaInformation;
    }

    public static int index(String str, String str2, int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            i = str.indexOf(str2, str2.length() + i);
        }
        return i;
    }

    public static Long parseAudioStreamSampleRate(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        boolean zContains = lowerCase.contains("khz");
        boolean zContains2 = lowerCase.contains("mhz");
        String strTrim = lowerCase.replaceAll("khz", "").replaceAll("mhz", "").replaceAll("hz", "").trim();
        if (zContains) {
            return Long.valueOf(toLong(strTrim) * 1000);
        }
        return zContains2 ? Long.valueOf(toLong(strTrim) * 1000000) : Long.valueOf(toLong(strTrim));
    }

    public static Long parseDuration(String str) {
        if (str != null && !str.equals("N/A")) {
            try {
                long time = DURATION_FORMAT.parse(str).getTime() - REFERENCE_DURATION.getTime();
                int iIndexOf = str.indexOf(46);
                if (iIndexOf > -1) {
                    time += toLong(str.substring(iIndexOf + 1)) * 10;
                }
                return Long.valueOf(time);
            } catch (ParseException unused) {
                StringBuilder sb = new StringBuilder("Parsing duration: ");
                sb.append(str);
                sb.append(" failed.");
            }
        }
        return null;
    }

    public static Trio<Long, Long, Long> parseDurationBlock(String str) {
        return new Trio<>(parseDuration(substring(str, "Duration:", ",", Collections.singletonList("uration:"))), parseStartTime(substring(str, "start:", ",", Collections.singletonList("tart:"))), toLongObject(substring(str, "bitrate:", Arrays.asList("itrate:", "kb/s"))));
    }

    public static Pair<String, String> parseInputBlock(String str) {
        return new Pair<>(substring(str, ",", ", from", Collections.emptyList()), substring(str, "'", "'", Collections.emptyList()));
    }

    public static Pair<String, String> parseMetadataBlock(String str) {
        String strTrim;
        String strTrim2;
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(58)) <= -1) {
            strTrim = null;
            strTrim2 = null;
        } else {
            strTrim = str.substring(0, iIndexOf).trim();
            strTrim2 = str.substring(iIndexOf + 1).trim();
        }
        return new Pair<>(strTrim, strTrim2);
    }

    public static Long parseStartTime(String str) {
        if (str != null && !str.equals("N/A")) {
            try {
                return Long.valueOf(new BigDecimal(str).setScale(3, 2).multiply(new BigDecimal(1000)).longValue());
            } catch (NumberFormatException unused) {
                StringBuilder sb = new StringBuilder("Parsing startTime: ");
                sb.append(str);
                sb.append(" failed.");
            }
        }
        return null;
    }

    public static StreamInformation parseStreamBlock(String str) {
        StreamInformation streamInformation = new StreamInformation();
        if (str != null) {
            streamInformation.setIndex(parseStreamIndex(str));
            int iIndex = index(str, ":", 0, 2);
            if (iIndex > -1 && iIndex < str.length()) {
                int i = 1;
                String[] strArrSplit = str.substring(iIndex + 1).split(",");
                String str2 = (String) safeGet(strArrSplit, 0);
                String streamType = parseStreamType(str2);
                streamInformation.setType(streamType);
                streamInformation.setCodec(parseStreamCodec(str2));
                streamInformation.setFullCodec(parseStreamFullCodec(str2));
                String str3 = (String) safeGet(strArrSplit, 1);
                String str4 = (String) safeGet(strArrSplit, 2);
                String str5 = (String) safeGet(strArrSplit, 3);
                String str6 = (String) safeGet(strArrSplit, 4);
                if ("video".equals(streamType)) {
                    if (str3 != null) {
                        int iCount = count(str3, "(");
                        int iCount2 = count(str3, ")");
                        while (iCount != iCount2) {
                            i++;
                            String str7 = (String) safeGet(strArrSplit, i);
                            if (str7 == null) {
                                break;
                            }
                            str3 = str3 + "," + str7;
                            iCount = count(str3, "(");
                            iCount2 = count(str3, ")");
                        }
                        streamInformation.setFullFormat(str3.toLowerCase(Locale.getDefault()).trim());
                        streamInformation.setFormat(str3.replaceAll("\\(.*\\)", "").toLowerCase(Locale.getDefault()).trim());
                    }
                    String str8 = (String) safeGet(strArrSplit, i + 1);
                    if (str8 != null) {
                        String strTrim = str8.toLowerCase(Locale.getDefault()).trim();
                        Pair<Long, Long> videoDimensions = parseVideoDimensions(strTrim);
                        streamInformation.setWidth(videoDimensions.getFirst());
                        streamInformation.setHeight(videoDimensions.getSecond());
                        streamInformation.setSampleAspectRatio(parseVideoStreamSampleAspectRatio(strTrim));
                        streamInformation.setDisplayAspectRatio(parseVideoStreamDisplayAspectRatio(strTrim));
                    }
                    for (int i2 = i + 2; i2 < strArrSplit.length; i2++) {
                        String lowerCase = strArrSplit[i2].replaceAll("\\(.*\\)", "").toLowerCase(Locale.getDefault());
                        if (lowerCase.contains("kb/s")) {
                            streamInformation.setBitrate(toLongObject(lowerCase.replaceAll("kb/s", "").trim()));
                        } else if (lowerCase.contains("fps")) {
                            streamInformation.setAverageFrameRate(lowerCase.replaceAll("fps", "").trim());
                        } else if (lowerCase.contains("tbr")) {
                            streamInformation.setRealFrameRate(lowerCase.replaceAll("tbr", "").trim());
                        } else if (lowerCase.contains("tbn")) {
                            streamInformation.setTimeBase(lowerCase.replaceAll("tbn", "").trim());
                        } else if (lowerCase.contains("tbc")) {
                            streamInformation.setCodecTimeBase(lowerCase.replaceAll("tbc", "").trim());
                        }
                    }
                } else if ("audio".equals(streamType)) {
                    if (str3 != null) {
                        streamInformation.setSampleRate(parseAudioStreamSampleRate(str3));
                    }
                    if (str4 != null) {
                        streamInformation.setChannelLayout(str4.toLowerCase(Locale.getDefault()).trim());
                    }
                    if (str5 != null) {
                        streamInformation.setSampleFormat(str5.toLowerCase(Locale.getDefault()).trim());
                    }
                    if (str6 != null) {
                        streamInformation.setBitrate(toLongObject(str6.toLowerCase(Locale.getDefault()).replaceAll("\\(.*\\)", "").replaceAll("kb/s", "").trim()));
                    }
                } else if ("data".equals(streamType) && str3 != null) {
                    streamInformation.setBitrate(toLongObject(str3.toLowerCase(Locale.getDefault()).replaceAll("\\(.*\\)", "").replaceAll("kb/s", "").trim()));
                }
            }
        }
        return streamInformation;
    }

    public static String parseStreamCodec(String str) {
        if (str != null) {
            return str.toLowerCase(Locale.getDefault()).replaceAll("\\(.*\\)", "").replaceAll("video:", "").replaceAll("audio:", "").replaceAll("data:", "").trim();
        }
        return null;
    }

    public static String parseStreamFullCodec(String str) {
        if (str != null) {
            return str.toLowerCase(Locale.getDefault()).replaceAll("video:", "").replaceAll("audio:", "").replaceAll("data:", "").trim();
        }
        return null;
    }

    public static Long parseStreamIndex(String str) {
        String strSubstring = substring(str, "Stream #0:", ":", Collections.singletonList("tream #0"));
        if (strSubstring != null) {
            return toLongObject(strSubstring.replace(":", "").replaceAll("\\(.*\\)", ""));
        }
        return null;
    }

    public static String parseStreamType(String str) {
        if (str == null) {
            return null;
        }
        if (str.toLowerCase(Locale.getDefault()).contains("audio:")) {
            return "audio";
        }
        if (str.toLowerCase(Locale.getDefault()).contains("video:")) {
            return "video";
        }
        if (str.toLowerCase(Locale.getDefault()).contains("data:")) {
            return "data";
        }
        return null;
    }

    public static Pair<Long, Long> parseVideoDimensions(String str) {
        Long longObject;
        Long longObject2;
        if (str != null) {
            String[] strArrSplit = str.toLowerCase(Locale.getDefault()).replaceAll("\\[.*\\]", "").trim().split("x");
            longObject = toLongObject((String) safeGet(strArrSplit, 0));
            longObject2 = toLongObject((String) safeGet(strArrSplit, 1));
        } else {
            longObject = null;
            longObject2 = null;
        }
        return new Pair<>(longObject, longObject2);
    }

    public static String parseVideoStreamDisplayAspectRatio(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.replaceAll("\\[", "").replaceAll("\\]", "").split(" ");
        for (int i = 0; i < strArrSplit.length; i++) {
            if (strArrSplit[i].toLowerCase(Locale.getDefault()).equals("dar")) {
                return (String) safeGet(strArrSplit, i + 1);
            }
        }
        return null;
    }

    public static String parseVideoStreamSampleAspectRatio(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.replaceAll("\\[", "").replaceAll("\\]", "").split(" ");
        for (int i = 0; i < strArrSplit.length; i++) {
            if (strArrSplit[i].toLowerCase(Locale.getDefault()).equals("sar")) {
                return (String) safeGet(strArrSplit, i + 1);
            }
        }
        return null;
    }

    private static <K> K safeGet(K[] kArr, int i) {
        if (kArr == null) {
            return null;
        }
        try {
            if (kArr.length > i) {
                return kArr[i];
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return null;
    }

    public static String substring(String str, String str2, String str3, List<String> list) {
        int iIndexOf;
        int iIndexOf2;
        String strSubstring = (str == null || (iIndexOf = str.indexOf(str2)) <= -1 || (iIndexOf2 = str.indexOf(str3, str2.length() + iIndexOf)) <= -1) ? null : str.substring(str2.length() + iIndexOf, iIndexOf2);
        if (list != null && strSubstring != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                strSubstring = strSubstring.replaceAll(it.next(), "");
            }
        }
        if (strSubstring == null) {
            return null;
        }
        return strSubstring.trim();
    }

    private static long toLong(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public static Long toLongObject(String str) {
        try {
            return Long.valueOf(Long.parseLong(str));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static String substring(String str, String str2, List<String> list) {
        int iIndexOf;
        String strSubstring = (str == null || (iIndexOf = str.indexOf(str2)) <= -1) ? null : str.substring(iIndexOf + 1);
        if (list != null && strSubstring != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                strSubstring = strSubstring.replaceAll(it.next(), "");
            }
        }
        if (strSubstring == null) {
            return null;
        }
        return strSubstring.trim();
    }
}
