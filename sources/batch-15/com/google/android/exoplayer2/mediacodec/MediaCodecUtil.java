package com.google.android.exoplayer2.mediacodec;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseIntArray;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.applovin.impl.sdk.t0;
import com.applovin.impl.sdk.u0;
import com.bumptech.glide.load.engine.cache.MemorySizeCalculator;
import com.explorestack.protobuf.CodedOutputStream;
import com.explorestack.protobuf.compiler.PluginProtos;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.video.ColorInfo;
import e5.h0;
import e5.k;
import e5.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@SuppressLint({"InlinedApi"})
public final class MediaCodecUtil {
    public static final SparseIntArray c;
    public static final SparseIntArray d;
    public static final SparseIntArray e;
    public static final SparseIntArray f;
    public static final Map<String, Integer> g;
    public static final Map<String, Integer> h;
    public static final Map<String, Integer> i;
    public static final SparseIntArray j;
    public static final SparseIntArray k;
    public static final Pattern a = Pattern.compile("^\\D?(\\d+)$");
    public static final HashMap<b, List<com.google.android.exoplayer2.mediacodec.a>> b = new HashMap<>();
    public static int l = -1;

    public static class DecoderQueryException extends Exception {
        public DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    public static final class b {
        public final String a;
        public final boolean b;
        public final boolean c;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return TextUtils.equals(this.a, bVar.a) && this.b == bVar.b && this.c == bVar.c;
        }

        public int hashCode() {
            return ((((this.a.hashCode() + 31) * 31) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
        }

        public b(String str, boolean z, boolean z2) {
            this.a = str;
            this.b = z;
            this.c = z2;
        }
    }

    public interface c {
        int getCodecCount();

        MediaCodecInfo getCodecInfoAt(int i);

        boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean secureDecodersExplicit();
    }

    public static final class d implements c {
        public d() {
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean secureDecodersExplicit() {
            return false;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public int getCodecCount() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public MediaCodecInfo getCodecInfoAt(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }
    }

    @TargetApi(21)
    public static final class e implements c {
        public final int a;

        @Nullable
        public MediaCodecInfo[] b;

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean secureDecodersExplicit() {
            return true;
        }

        public final void a() {
            if (this.b == null) {
                this.b = new MediaCodecList(this.a).getCodecInfos();
            }
        }

        public e(boolean z, boolean z2) {
            int i;
            if (!z && !z2) {
                i = 0;
            } else {
                i = 1;
            }
            this.a = i;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public int getCodecCount() {
            a();
            return this.b.length;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public MediaCodecInfo getCodecInfoAt(int i) {
            a();
            return this.b[i];
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }
    }

    public interface f<T> {
        int getScore(T t);
    }

    public static int f(int i2) {
        if (i2 == 1 || i2 == 2) {
            return 25344;
        }
        switch (i2) {
            case 8:
            case PluginProtos.CodeGeneratorResponse.File.GENERATED_CODE_INFO_FIELD_NUMBER /* 16 */:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case CodedOutputStream.DEFAULT_BUFFER_SIZE /* 4096 */:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            default:
                return -1;
        }
    }

    @Nullable
    public static Pair<Integer, Integer> h(String str, String[] strArr) {
        if (strArr.length != 3) {
            k.h("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(n.f(Integer.parseInt(strArr[1], 16)))) {
                int i2 = k.get(Integer.parseInt(strArr[2]), -1);
                if (i2 != -1) {
                    return new Pair<>(Integer.valueOf(i2), 0);
                }
            }
        } catch (NumberFormatException unused) {
            k.h("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    @Nullable
    public static Pair<Integer, Integer> i(String str, String[] strArr, @Nullable ColorInfo colorInfo) {
        int i2;
        if (strArr.length < 4) {
            k.h("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i3 = 1;
        try {
            int i5 = Integer.parseInt(strArr[1]);
            int i6 = Integer.parseInt(strArr[2].substring(0, 2));
            int i7 = Integer.parseInt(strArr[3]);
            if (i5 != 0) {
                k.h("MediaCodecUtil", "Unknown AV1 profile: " + i5);
                return null;
            }
            if (i7 != 8 && i7 != 10) {
                k.h("MediaCodecUtil", "Unknown AV1 bit depth: " + i7);
                return null;
            }
            if (i7 != 8) {
                i3 = (colorInfo == null || !(colorInfo.d != null || (i2 = colorInfo.c) == 7 || i2 == 6)) ? 2 : CodedOutputStream.DEFAULT_BUFFER_SIZE;
            }
            int i8 = j.get(i6, -1);
            if (i8 != -1) {
                return new Pair<>(Integer.valueOf(i3), Integer.valueOf(i8));
            }
            k.h("MediaCodecUtil", "Unknown AV1 level: " + i6);
            return null;
        } catch (NumberFormatException unused) {
            k.h("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    @Nullable
    public static Pair<Integer, Integer> j(String str, String[] strArr) {
        int i2;
        int i3;
        if (strArr.length < 2) {
            k.h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i3 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i2 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    k.h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i5 = Integer.parseInt(strArr[1]);
                i2 = Integer.parseInt(strArr[2]);
                i3 = i5;
            }
            int i6 = c.get(i3, -1);
            if (i6 == -1) {
                k.h("MediaCodecUtil", "Unknown AVC profile: " + i3);
                return null;
            }
            int i7 = d.get(i2, -1);
            if (i7 != -1) {
                return new Pair<>(Integer.valueOf(i6), Integer.valueOf(i7));
            }
            k.h("MediaCodecUtil", "Unknown AVC level: " + i2);
            return null;
        } catch (NumberFormatException unused) {
            k.h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    @Nullable
    public static Pair<Integer, Integer> q(String str, String[] strArr) {
        if (strArr.length < 3) {
            k.h("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = a.matcher(strArr[1]);
        if (!matcher.matches()) {
            k.h("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer num = h.get(strGroup);
        if (num == null) {
            k.h("MediaCodecUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer num2 = i.get(str2);
        if (num2 != null) {
            return new Pair<>(num, num2);
        }
        k.h("MediaCodecUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    @Nullable
    public static Pair<Integer, Integer> r(String str, String[] strArr) {
        if (strArr.length < 4) {
            k.h("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i2 = 1;
        Matcher matcher = a.matcher(strArr[1]);
        if (!matcher.matches()) {
            k.h("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                k.h("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
            i2 = 2;
        }
        String str2 = strArr[3];
        Integer num = g.get(str2);
        if (num != null) {
            return new Pair<>(Integer.valueOf(i2), num);
        }
        k.h("MediaCodecUtil", "Unknown HEVC level string: " + str2);
        return null;
    }

    @Nullable
    public static Pair<Integer, Integer> t(String str, String[] strArr) {
        if (strArr.length < 3) {
            k.h("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i2 = Integer.parseInt(strArr[1]);
            int i3 = Integer.parseInt(strArr[2]);
            int i5 = e.get(i2, -1);
            if (i5 == -1) {
                k.h("MediaCodecUtil", "Unknown VP9 profile: " + i2);
                return null;
            }
            int i6 = f.get(i3, -1);
            if (i6 != -1) {
                return new Pair<>(Integer.valueOf(i5), Integer.valueOf(i6));
            }
            k.h("MediaCodecUtil", "Unknown VP9 level: " + i3);
            return null;
        } catch (NumberFormatException unused) {
            k.h("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(66, 1);
        sparseIntArray.put(77, 2);
        sparseIntArray.put(88, 4);
        sparseIntArray.put(100, 8);
        sparseIntArray.put(FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD, 16);
        sparseIntArray.put(122, 32);
        sparseIntArray.put(244, 64);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        d = sparseIntArray2;
        sparseIntArray2.put(10, 1);
        sparseIntArray2.put(11, 4);
        sparseIntArray2.put(12, 8);
        sparseIntArray2.put(13, 16);
        sparseIntArray2.put(20, 32);
        sparseIntArray2.put(21, 64);
        sparseIntArray2.put(22, 128);
        sparseIntArray2.put(30, 256);
        sparseIntArray2.put(31, 512);
        sparseIntArray2.put(32, 1024);
        sparseIntArray2.put(40, 2048);
        sparseIntArray2.put(41, CodedOutputStream.DEFAULT_BUFFER_SIZE);
        sparseIntArray2.put(42, 8192);
        sparseIntArray2.put(50, 16384);
        sparseIntArray2.put(51, 32768);
        sparseIntArray2.put(52, 65536);
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        e = sparseIntArray3;
        sparseIntArray3.put(0, 1);
        sparseIntArray3.put(1, 2);
        sparseIntArray3.put(2, 4);
        sparseIntArray3.put(3, 8);
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        f = sparseIntArray4;
        sparseIntArray4.put(10, 1);
        sparseIntArray4.put(11, 2);
        sparseIntArray4.put(20, 4);
        sparseIntArray4.put(21, 8);
        sparseIntArray4.put(30, 16);
        sparseIntArray4.put(31, 32);
        sparseIntArray4.put(40, 64);
        sparseIntArray4.put(41, 128);
        sparseIntArray4.put(50, 256);
        sparseIntArray4.put(51, 512);
        sparseIntArray4.put(60, 2048);
        sparseIntArray4.put(61, CodedOutputStream.DEFAULT_BUFFER_SIZE);
        sparseIntArray4.put(62, 8192);
        HashMap map = new HashMap();
        g = map;
        map.put("L30", 1);
        map.put("L60", 4);
        map.put("L63", 16);
        map.put("L90", 64);
        map.put("L93", 256);
        map.put("L120", 1024);
        map.put("L123", Integer.valueOf(CodedOutputStream.DEFAULT_BUFFER_SIZE));
        map.put("L150", 16384);
        map.put("L153", 65536);
        map.put("L156", 262144);
        map.put("L180", 1048576);
        map.put("L183", Integer.valueOf(MemorySizeCalculator.Builder.ARRAY_POOL_SIZE_BYTES));
        map.put("L186", 16777216);
        map.put("H30", 2);
        map.put("H60", 8);
        map.put("H63", 32);
        map.put("H90", 128);
        map.put("H93", 512);
        map.put("H120", 2048);
        map.put("H123", 8192);
        map.put("H150", 32768);
        map.put("H153", 131072);
        map.put("H156", 524288);
        map.put("H180", 2097152);
        map.put("H183", 8388608);
        map.put("H186", 33554432);
        HashMap map2 = new HashMap();
        h = map2;
        map2.put("00", 1);
        map2.put("01", 2);
        map2.put("02", 4);
        map2.put("03", 8);
        map2.put("04", 16);
        map2.put("05", 32);
        map2.put("06", 64);
        map2.put("07", 128);
        map2.put("08", 256);
        map2.put("09", 512);
        HashMap map3 = new HashMap();
        i = map3;
        map3.put("01", 1);
        map3.put("02", 2);
        map3.put("03", 4);
        map3.put("04", 8);
        map3.put("05", 16);
        map3.put("06", 32);
        map3.put("07", 64);
        map3.put("08", 128);
        map3.put("09", 256);
        SparseIntArray sparseIntArray5 = new SparseIntArray();
        j = sparseIntArray5;
        sparseIntArray5.put(0, 1);
        sparseIntArray5.put(1, 2);
        sparseIntArray5.put(2, 4);
        sparseIntArray5.put(3, 8);
        sparseIntArray5.put(4, 16);
        sparseIntArray5.put(5, 32);
        sparseIntArray5.put(6, 64);
        sparseIntArray5.put(7, 128);
        sparseIntArray5.put(8, 256);
        sparseIntArray5.put(9, 512);
        sparseIntArray5.put(10, 1024);
        sparseIntArray5.put(11, 2048);
        sparseIntArray5.put(12, CodedOutputStream.DEFAULT_BUFFER_SIZE);
        sparseIntArray5.put(13, 8192);
        sparseIntArray5.put(14, 16384);
        sparseIntArray5.put(15, 32768);
        sparseIntArray5.put(16, 65536);
        sparseIntArray5.put(17, 131072);
        sparseIntArray5.put(18, 262144);
        sparseIntArray5.put(19, 524288);
        sparseIntArray5.put(20, 1048576);
        sparseIntArray5.put(21, 2097152);
        sparseIntArray5.put(22, MemorySizeCalculator.Builder.ARRAY_POOL_SIZE_BYTES);
        sparseIntArray5.put(23, 8388608);
        SparseIntArray sparseIntArray6 = new SparseIntArray();
        k = sparseIntArray6;
        sparseIntArray6.put(1, 1);
        sparseIntArray6.put(2, 2);
        sparseIntArray6.put(3, 3);
        sparseIntArray6.put(4, 4);
        sparseIntArray6.put(5, 5);
        sparseIntArray6.put(6, 6);
        sparseIntArray6.put(17, 17);
        sparseIntArray6.put(20, 20);
        sparseIntArray6.put(23, 23);
        sparseIntArray6.put(29, 29);
        sparseIntArray6.put(39, 39);
        sparseIntArray6.put(42, 42);
    }

    public static boolean B(MediaCodecInfo mediaCodecInfo) {
        if (h0.a >= 29) {
            return C(mediaCodecInfo);
        }
        String strB0 = h0.B0(mediaCodecInfo.getName());
        return (strB0.startsWith("omx.google.") || strB0.startsWith("c2.android.") || strB0.startsWith("c2.google.")) ? false : true;
    }

    public static /* synthetic */ int D(com.google.android.exoplayer2.mediacodec.a aVar) {
        String str = aVar.a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (h0.a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    public static /* synthetic */ int E(com.google.android.exoplayer2.mediacodec.a aVar) {
        return aVar.a.startsWith("OMX.google") ? 1 : 0;
    }

    public static int H() throws DecoderQueryException {
        if (l == -1) {
            int iMax = 0;
            com.google.android.exoplayer2.mediacodec.a aVarM = m("video/avc", false, false);
            if (aVarM != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrF = aVarM.f();
                int length = codecProfileLevelArrF.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(f(codecProfileLevelArrF[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, h0.a >= 21 ? 345600 : 172800);
            }
            l = iMax;
        }
        return l;
    }

    public static <T> void I(List<T> list, f<T> fVar) {
        Collections.sort(list, new z3.f(fVar));
    }

    public static void e(String str, List<com.google.android.exoplayer2.mediacodec.a> list) {
        if ("audio/raw".equals(str)) {
            if (h0.a < 26 && h0.b.equals("R9") && list.size() == 1 && list.get(0).a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(com.google.android.exoplayer2.mediacodec.a.w("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            I(list, new z3.c());
        }
        int i2 = h0.a;
        if (i2 < 21 && list.size() > 1) {
            String str2 = list.get(0).a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                I(list, new z3.d());
            }
        }
        if (i2 >= 30 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).a)) {
            return;
        }
        list.add(list.remove(0));
    }

    public static boolean g(String str) {
        if (h0.a <= 22) {
            String str2 = h0.d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static Pair<Integer, Integer> l(Format format) {
        String str = format.f;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(format.i)) {
            return q(format.f, strArrSplit);
        }
        byte b2 = 0;
        String str2 = strArrSplit[0];
        str2.hashCode();
        switch (str2.hashCode()) {
            case 3004662:
                if (!str2.equals("av01")) {
                    b2 = -1;
                }
                break;
            case 3006243:
                b2 = !str2.equals("avc1") ? (byte) -1 : (byte) 1;
                break;
            case 3006244:
                b2 = !str2.equals("avc2") ? (byte) -1 : (byte) 2;
                break;
            case 3199032:
                b2 = !str2.equals("hev1") ? (byte) -1 : (byte) 3;
                break;
            case 3214780:
                b2 = !str2.equals("hvc1") ? (byte) -1 : (byte) 4;
                break;
            case 3356560:
                b2 = !str2.equals("mp4a") ? (byte) -1 : (byte) 5;
                break;
            case 3624515:
                b2 = !str2.equals("vp09") ? (byte) -1 : (byte) 6;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                return i(format.f, strArrSplit, format.u);
            case 1:
            case 2:
                return j(format.f, strArrSplit);
            case 3:
            case 4:
                return r(format.f, strArrSplit);
            case 5:
                return h(format.f, strArrSplit);
            case 6:
                return t(format.f, strArrSplit);
            default:
                return null;
        }
    }

    public static synchronized List<com.google.android.exoplayer2.mediacodec.a> n(String str, boolean z, boolean z2) throws DecoderQueryException {
        b bVar = new b(str, z, z2);
        HashMap<b, List<com.google.android.exoplayer2.mediacodec.a>> map = b;
        List<com.google.android.exoplayer2.mediacodec.a> list = map.get(bVar);
        if (list != null) {
            return list;
        }
        int i2 = h0.a;
        ArrayList<com.google.android.exoplayer2.mediacodec.a> arrayListO = o(bVar, i2 >= 21 ? new e(z, z2) : new d());
        if (z && arrayListO.isEmpty() && 21 <= i2 && i2 <= 23) {
            arrayListO = o(bVar, new d());
            if (!arrayListO.isEmpty()) {
                k.h("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + arrayListO.get(0).a);
            }
        }
        e(str, arrayListO);
        List<com.google.android.exoplayer2.mediacodec.a> listUnmodifiableList = Collections.unmodifiableList(arrayListO);
        map.put(bVar, listUnmodifiableList);
        return listUnmodifiableList;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0085 */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:7:0x0025 */
    public static ArrayList<com.google.android.exoplayer2.mediacodec.a> o(b bVar, c cVar) throws DecoderQueryException {
        String strK;
        Exception e2;
        String str;
        String str2;
        int i2;
        boolean z;
        int i3;
        String str3;
        b bVar2 = bVar;
        try {
            ArrayList<com.google.android.exoplayer2.mediacodec.a> arrayList = new ArrayList<>();
            String str4 = bVar2.a;
            boolean zSecureDecodersExplicit = cVar.secureDecodersExplicit();
            int i5 = 0;
            for (int codecCount = cVar.getCodecCount(); i5 < codecCount; codecCount = i3) {
                MediaCodecInfo codecInfoAt = cVar.getCodecInfoAt(i5);
                if (u(codecInfoAt)) {
                    i2 = i5;
                    z = zSecureDecodersExplicit;
                    i3 = codecCount;
                } else {
                    String name = codecInfoAt.getName();
                    if (w(codecInfoAt, name, zSecureDecodersExplicit, str4) && (strK = k(codecInfoAt, name, str4)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(strK);
                            boolean zIsFeatureSupported = cVar.isFeatureSupported("tunneled-playback", strK, capabilitiesForType);
                            boolean zIsFeatureRequired = cVar.isFeatureRequired("tunneled-playback", strK, capabilitiesForType);
                            boolean z2 = bVar2.c;
                            if ((z2 || !zIsFeatureRequired) && (!z2 || zIsFeatureSupported)) {
                                boolean zIsFeatureSupported2 = cVar.isFeatureSupported("secure-playback", strK, capabilitiesForType);
                                boolean zIsFeatureRequired2 = cVar.isFeatureRequired("secure-playback", strK, capabilitiesForType);
                                boolean z3 = bVar2.b;
                                if ((z3 || !zIsFeatureRequired2) && (!z3 || zIsFeatureSupported2)) {
                                    boolean zX = x(codecInfoAt);
                                    boolean z4 = z(codecInfoAt);
                                    boolean zB = B(codecInfoAt);
                                    boolean zG = g(name);
                                    try {
                                        if (zSecureDecodersExplicit && bVar2.b == zIsFeatureSupported2) {
                                            str = strK;
                                            str3 = name;
                                            i2 = i5;
                                            z = zSecureDecodersExplicit;
                                            i3 = codecCount;
                                            arrayList.add(com.google.android.exoplayer2.mediacodec.a.w(name, str4, strK, capabilitiesForType, zX, z4, zB, zG, false));
                                        } else if (zSecureDecodersExplicit) {
                                            str = strK;
                                            str3 = name;
                                            i2 = i5;
                                            z = zSecureDecodersExplicit;
                                            i3 = codecCount;
                                            if (!z) {
                                                continue;
                                            }
                                        } else {
                                            try {
                                                if (bVar2.b) {
                                                    str = strK;
                                                    str3 = name;
                                                    i2 = i5;
                                                    z = zSecureDecodersExplicit;
                                                    i3 = codecCount;
                                                    if (!z && zIsFeatureSupported2) {
                                                        StringBuilder sb = new StringBuilder();
                                                        try {
                                                            sb.append(str3);
                                                            sb.append(".secure");
                                                            str2 = str3;
                                                            try {
                                                                arrayList.add(com.google.android.exoplayer2.mediacodec.a.w(sb.toString(), str4, str, capabilitiesForType, zX, z4, zB, zG, true));
                                                                return arrayList;
                                                            } catch (Exception e3) {
                                                                e2 = e3;
                                                                if (h0.a <= 23 || arrayList.isEmpty()) {
                                                                    k.c("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                                    throw e2;
                                                                }
                                                                k.c("MediaCodecUtil", "Skipping codec " + str2 + " (failed to query capabilities)");
                                                                i5 = i2 + 1;
                                                                bVar2 = bVar;
                                                                zSecureDecodersExplicit = z;
                                                            }
                                                        } catch (Exception e4) {
                                                            e2 = e4;
                                                            str2 = str3;
                                                        }
                                                    }
                                                } else {
                                                    str = strK;
                                                    str3 = name;
                                                    i2 = i5;
                                                    z = zSecureDecodersExplicit;
                                                    i3 = codecCount;
                                                    arrayList.add(com.google.android.exoplayer2.mediacodec.a.w(name, str4, strK, capabilitiesForType, zX, z4, zB, zG, false));
                                                }
                                            } catch (Exception e5) {
                                                e2 = e5;
                                                str = strK;
                                                i2 = i5;
                                                z = zSecureDecodersExplicit;
                                                i3 = codecCount;
                                                str2 = name;
                                                if (h0.a <= 23) {
                                                }
                                                k.c("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                throw e2;
                                            }
                                        }
                                    } catch (Exception e6) {
                                        e2 = e6;
                                        str2 = str3;
                                    }
                                } else {
                                    i2 = i5;
                                    z = zSecureDecodersExplicit;
                                    i3 = codecCount;
                                }
                            } else {
                                i2 = i5;
                                z = zSecureDecodersExplicit;
                                i3 = codecCount;
                            }
                        } catch (Exception e7) {
                            e2 = e7;
                            str = strK;
                            str2 = name;
                            i2 = i5;
                            z = zSecureDecodersExplicit;
                            i3 = codecCount;
                        }
                    } else {
                        i2 = i5;
                        z = zSecureDecodersExplicit;
                        i3 = codecCount;
                    }
                }
                i5 = i2 + 1;
                bVar2 = bVar;
                zSecureDecodersExplicit = z;
            }
            return arrayList;
        } catch (Exception e8) {
            throw new DecoderQueryException(e8);
        }
    }

    @CheckResult
    public static List<com.google.android.exoplayer2.mediacodec.a> p(List<com.google.android.exoplayer2.mediacodec.a> list, Format format) {
        ArrayList arrayList = new ArrayList(list);
        I(arrayList, new z3.e(format));
        return arrayList;
    }

    @Nullable
    public static com.google.android.exoplayer2.mediacodec.a s() throws DecoderQueryException {
        com.google.android.exoplayer2.mediacodec.a aVarM = m("audio/raw", false, false);
        if (aVarM == null) {
            return null;
        }
        return com.google.android.exoplayer2.mediacodec.a.x(aVarM.a);
    }

    public static boolean u(MediaCodecInfo mediaCodecInfo) {
        return h0.a >= 29 && v(mediaCodecInfo);
    }

    public static boolean x(MediaCodecInfo mediaCodecInfo) {
        return h0.a >= 29 ? y(mediaCodecInfo) : !z(mediaCodecInfo);
    }

    public static boolean z(MediaCodecInfo mediaCodecInfo) {
        if (h0.a >= 29) {
            return A(mediaCodecInfo);
        }
        String strB0 = h0.B0(mediaCodecInfo.getName());
        if (strB0.startsWith("arc.")) {
            return false;
        }
        return strB0.startsWith("omx.google.") || strB0.startsWith("omx.ffmpeg.") || (strB0.startsWith("omx.sec.") && strB0.contains(".sw.")) || strB0.equals("omx.qcom.video.decoder.hevcswvdec") || strB0.startsWith("c2.android.") || strB0.startsWith("c2.google.") || !(strB0.startsWith("omx.") || strB0.startsWith("c2."));
    }

    @TargetApi(29)
    public static boolean A(MediaCodecInfo mediaCodecInfo) {
        return u0.a(mediaCodecInfo);
    }

    @TargetApi(29)
    public static boolean C(MediaCodecInfo mediaCodecInfo) {
        return z3.b.a(mediaCodecInfo);
    }

    public static /* synthetic */ int F(Format format, com.google.android.exoplayer2.mediacodec.a aVar) {
        try {
            return aVar.l(format) ? 1 : 0;
        } catch (DecoderQueryException unused) {
            return -1;
        }
    }

    public static /* synthetic */ int G(f fVar, Object obj, Object obj2) {
        return fVar.getScore(obj2) - fVar.getScore(obj);
    }

    @Nullable
    public static String k(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        return null;
    }

    @Nullable
    public static com.google.android.exoplayer2.mediacodec.a m(String str, boolean z, boolean z2) throws DecoderQueryException {
        List<com.google.android.exoplayer2.mediacodec.a> listN = n(str, z, z2);
        if (listN.isEmpty()) {
            return null;
        }
        return listN.get(0);
    }

    @RequiresApi(29)
    public static boolean v(MediaCodecInfo mediaCodecInfo) {
        return z3.a.a(mediaCodecInfo);
    }

    public static boolean w(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        int i2 = h0.a;
        if (i2 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i2 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = h0.b;
            if ("a70".equals(str3) || ("Xiaomi".equals(h0.c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i2 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = h0.b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i2 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = h0.b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i2 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(h0.c))) {
            String str6 = h0.b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i2 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(h0.c)) {
            String str7 = h0.b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i2 <= 19 && h0.b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        if ("audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) {
            return false;
        }
        return true;
    }

    @TargetApi(29)
    public static boolean y(MediaCodecInfo mediaCodecInfo) {
        return t0.a(mediaCodecInfo);
    }
}
