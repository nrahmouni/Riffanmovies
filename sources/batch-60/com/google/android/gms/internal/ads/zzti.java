package com.google.android.gms.internal.ads;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzti {
    public final String zza;
    public final String zzb;
    public final String zzc;

    @Nullable
    public final MediaCodecInfo.CodecCapabilities zzd;
    public final boolean zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    private final boolean zzi;
    private int zzj;
    private int zzk;
    private float zzl;

    public final String toString() {
        return this.zza;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0055 */
    public static zzti zzd(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        boolean z7 = codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback");
        boolean z8 = codecCapabilities != null && codecCapabilities.isFeatureSupported("tunneled-playback");
        boolean z9 = z5 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback"));
        if (Build.VERSION.SDK_INT < 35 || codecCapabilities == null || !codecCapabilities.isFeatureSupported("detached-surface")) {
            z6 = false;
        } else {
            String str4 = Build.MANUFACTURER;
            if (str4.equals("Xiaomi") || str4.equals("OPPO")) {
                z6 = false;
            } else {
                z6 = true;
            }
        }
        return new zzti(str, str2, str3, codecCapabilities, z, z2, z3, z7, z8, z9, z6);
    }

    private final void zzk(String str) {
        zzea.zzb("MediaCodecInfo", "NoSupport [" + str + "] [" + this.zza + ", " + this.zzb + "] [" + zzex.zza + "]");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048 */
    /* JADX WARN: Code duplicated, block: B:18:0x0062 */
    /* JADX WARN: Code duplicated, block: B:20:0x006d */
    /* JADX WARN: Code duplicated, block: B:22:0x0072 */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 */
    /* JADX WARN: Code duplicated, block: B:30:0x0088 */
    /* JADX WARN: Code duplicated, block: B:31:0x008a */
    /* JADX WARN: Code duplicated, block: B:33:0x0092 */
    /* JADX WARN: Code duplicated, block: B:35:0x0095 */
    /* JADX WARN: Code duplicated, block: B:39:0x009c */
    /* JADX WARN: Code duplicated, block: B:43:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:44:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:45:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:67:0x00d8 */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x009c, please report this as an issue */
    private final boolean zzm(zzz zzzVar, boolean z) {
        int iIntValue;
        int iIntValue2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrZzi;
        int length;
        int i;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel;
        String str;
        int iHashCode;
        int i2 = zzuc.zza;
        Pair pairZza = zzdk.zza(zzzVar);
        String str2 = zzzVar.zzo;
        byte b = -1;
        if (str2 != null && str2.equals("video/mv-hevc")) {
            String strZze = zzay.zze(this.zzc);
            if (!strZze.equals("video/mv-hevc")) {
                if (strZze.equals("video/hevc")) {
                    String strZzh = zzfv.zzh(zzzVar.zzr);
                    if (strZzh == null) {
                        pairZza = null;
                    } else {
                        String strTrim = strZzh.trim();
                        String str3 = zzex.zza;
                        pairZza = zzdk.zzb(strZzh, strTrim.split("\\.", -1), zzzVar.zzE);
                    }
                }
                if (pairZza != null) {
                    iIntValue = ((Integer) pairZza.first).intValue();
                    iIntValue2 = ((Integer) pairZza.second).intValue();
                    if ("video/dolby-vision".equals(str2)) {
                        str = this.zzb;
                        iHashCode = str.hashCode();
                        if (iHashCode != -1662735862) {
                            if (iHashCode != -1662541442) {
                                if (iHashCode == 1331836730) {
                                    b = 0;
                                }
                            } else if (str.equals("video/hevc")) {
                                b = 1;
                            }
                        } else if (str.equals("video/av01")) {
                            b = 2;
                        }
                        if (b != 0) {
                            if (b != 1) {
                            }
                        }
                        iIntValue2 = 0;
                    }
                    if (this.zzi) {
                        codecProfileLevelArrZzi = zzi();
                        length = codecProfileLevelArrZzi.length;
                        for (i = 0; i < length; i++) {
                            codecProfileLevel = codecProfileLevelArrZzi[i];
                            if (codecProfileLevel.profile != iIntValue) {
                            }
                        }
                        zzk("codec.profileLevel, " + zzzVar.zzk + ", " + this.zzc);
                        return false;
                    }
                    if (iIntValue == 42) {
                        iIntValue = 42;
                        codecProfileLevelArrZzi = zzi();
                        length = codecProfileLevelArrZzi.length;
                        while (i < length) {
                            codecProfileLevel = codecProfileLevelArrZzi[i];
                            if (codecProfileLevel.profile != iIntValue) {
                            }
                        }
                        zzk("codec.profileLevel, " + zzzVar.zzk + ", " + this.zzc);
                        return false;
                    }
                }
            }
        } else if (pairZza != null) {
            iIntValue = ((Integer) pairZza.first).intValue();
            iIntValue2 = ((Integer) pairZza.second).intValue();
            if ("video/dolby-vision".equals(str2)) {
                str = this.zzb;
                iHashCode = str.hashCode();
                if (iHashCode != -1662735862) {
                    if (iHashCode != -1662541442) {
                        if (iHashCode == 1331836730 && str.equals("video/avc")) {
                            b = 0;
                        }
                    } else if (str.equals("video/hevc")) {
                        b = 1;
                    }
                } else if (str.equals("video/av01")) {
                    b = 2;
                }
                if (b != 0) {
                    iIntValue = (b != 1 || b == 2) ? 2 : 8;
                }
                iIntValue2 = 0;
            }
            if (this.zzi) {
                codecProfileLevelArrZzi = zzi();
                length = codecProfileLevelArrZzi.length;
                while (i < length) {
                    codecProfileLevel = codecProfileLevelArrZzi[i];
                    if (codecProfileLevel.profile != iIntValue && (codecProfileLevel.level >= iIntValue2 || !z)) {
                        if ("video/hevc".equals(this.zzb) && iIntValue == 2) {
                            String str4 = Build.DEVICE;
                            if ("sailfish".equals(str4) || "marlin".equals(str4)) {
                            }
                        }
                    }
                }
                zzk("codec.profileLevel, " + zzzVar.zzk + ", " + this.zzc);
                return false;
            }
            if (iIntValue == 42) {
                iIntValue = 42;
                codecProfileLevelArrZzi = zzi();
                length = codecProfileLevelArrZzi.length;
                while (i < length) {
                    codecProfileLevel = codecProfileLevelArrZzi[i];
                    if (codecProfileLevel.profile != iIntValue) {
                    }
                }
                zzk("codec.profileLevel, " + zzzVar.zzk + ", " + this.zzc);
                return false;
            }
        }
        return true;
    }

    private final boolean zzn(zzz zzzVar) {
        return (Objects.equals(zzzVar.zzo, "audio/flac") && zzzVar.zzI == 22 && Build.VERSION.SDK_INT < 34 && this.zza.equals("c2.android.flac.decoder")) ? false : true;
    }

    private final boolean zzo(zzz zzzVar) {
        String str = this.zzb;
        return str.equals(zzzVar.zzo) || str.equals(zzuc.zzb(zzzVar));
    }

    public final float zza(int i, int i2) {
        if (!this.zzi) {
            return -3.4028235E38f;
        }
        float f = this.zzl;
        if (f != -3.4028235E38f && this.zzj == i && this.zzk == i2) {
            return f;
        }
        float f2 = 1024.0f;
        if (!zzh(i, i2, 1024.0d)) {
            float f3 = 0.0f;
            while (true) {
                float f4 = f2 - f3;
                if (Math.abs(f4) <= 5.0f) {
                    break;
                }
                float f5 = (f4 / 2.0f) + f3;
                boolean zZzh = zzh(i, i2, f5);
                if (true == zZzh) {
                    f3 = f5;
                }
                if (true != zZzh) {
                    f2 = f5;
                }
            }
            f2 = f3;
        }
        this.zzl = f2;
        this.zzj = i;
        this.zzk = i2;
        return f2;
    }

    @Nullable
    public final Point zzb(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return zzj(videoCapabilities, i, i2);
    }

    public final zzie zzc(zzz zzzVar, zzz zzzVar2) {
        int i;
        int i2 = true != Objects.equals(zzzVar.zzo, zzzVar2.zzo) ? 8 : 0;
        if (this.zzi) {
            if (zzzVar.zzA != zzzVar2.zzA) {
                i2 |= 1024;
            }
            boolean z = (zzzVar.zzv == zzzVar2.zzv && zzzVar.zzw == zzzVar2.zzw) ? false : true;
            if (!this.zze && z) {
                i2 |= 512;
            }
            zzk zzkVar = zzzVar.zzE;
            if ((!zzk.zzg(zzkVar) || !zzk.zzg(zzzVar2.zzE)) && !Objects.equals(zzkVar, zzzVar2.zzE)) {
                i2 |= 2048;
            }
            String str = this.zza;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str) && !zzzVar.zzd(zzzVar2)) {
                i2 |= 2;
            }
            int i3 = zzzVar.zzx;
            if (i3 != -1 && (i = zzzVar.zzy) != -1 && i3 == zzzVar2.zzx && i == zzzVar2.zzy && z) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new zzie(str, zzzVar, zzzVar2, true != zzzVar.zzd(zzzVar2) ? 2 : 3, 0);
            }
        } else {
            if (zzzVar.zzG != zzzVar2.zzG) {
                i2 |= 4096;
            }
            if (zzzVar.zzH != zzzVar2.zzH) {
                i2 |= 8192;
            }
            if (zzzVar.zzI != zzzVar2.zzI) {
                i2 |= 16384;
            }
            if (i2 == 0 && "audio/mp4a-latm".equals(this.zzb)) {
                int i4 = zzuc.zza;
                Pair pairZza = zzdk.zza(zzzVar);
                Pair pairZza2 = zzdk.zza(zzzVar2);
                if (pairZza != null && pairZza2 != null) {
                    int iIntValue = ((Integer) pairZza.first).intValue();
                    int iIntValue2 = ((Integer) pairZza2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new zzie(this.zza, zzzVar, zzzVar2, 3, 0);
                    }
                }
            }
            if (!zzzVar.zzd(zzzVar2)) {
                i2 |= 32;
            }
            if ("audio/opus".equals(this.zzb)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new zzie(this.zza, zzzVar, zzzVar2, 1, 0);
            }
        }
        return new zzie(this.zza, zzzVar, zzzVar2, 0, i2);
    }

    public final boolean zzg(zzz zzzVar) {
        if (this.zzi) {
            return this.zze;
        }
        int i = zzuc.zza;
        Pair pairZza = zzdk.zza(zzzVar);
        return pairZza != null && ((Integer) pairZza.first).intValue() == 42;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055 */
    /* JADX WARN: Code duplicated, block: B:22:0x0057 */
    public final boolean zzh(int i, int i2, double d) {
        String str;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null) {
            zzk("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            zzk("sizeAndRate.vCaps");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int iZza = zztk.zza(videoCapabilities, i, i2, d);
            if (iZza != 2) {
                if (iZza == 1) {
                    zzk("sizeAndRate.cover, " + i + "x" + i2 + "@" + d);
                    return false;
                }
                if (!zzl(videoCapabilities, i, i2, d)) {
                    if (i < i2) {
                        str = this.zza;
                        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str)) {
                            zzea.zzb("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i + "x" + i2 + "@" + d) + "] [" + str + ", " + this.zzb + "] [" + zzex.zza + "]");
                        } else {
                            zzea.zzb("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i + "x" + i2 + "@" + d) + "] [" + str + ", " + this.zzb + "] [" + zzex.zza + "]");
                        }
                    }
                    zzk("sizeAndRate.support, " + i + "x" + i2 + "@" + d);
                    return false;
                }
            }
        } else if (!zzl(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                str = this.zza;
                if (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && zzl(videoCapabilities, i2, i, d)) {
                    zzea.zzb("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i + "x" + i2 + "@" + d) + "] [" + str + ", " + this.zzb + "] [" + zzex.zza + "]");
                }
            }
            zzk("sizeAndRate.support, " + i + "x" + i2 + "@" + d);
            return false;
        }
        return true;
    }

    public final MediaCodecInfo.CodecProfileLevel[] zzi() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    @VisibleForTesting
    public zzti(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        str.getClass();
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = codecCapabilities;
        this.zzg = z;
        this.zze = z4;
        this.zzf = z6;
        this.zzh = z7;
        this.zzi = zzay.zzj(str2);
        this.zzl = -3.4028235E38f;
        this.zzj = -1;
        this.zzk = -1;
    }

    private static Point zzj(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        String str = zzex.zza;
        return new Point((((i + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i2 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    private static boolean zzl(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point pointZzj = zzj(videoCapabilities, i, i2);
        int i3 = pointZzj.x;
        int i4 = pointZzj.y;
        if (d != -1.0d && d >= 1.0d) {
            double dFloor = Math.floor(d);
            if (!videoCapabilities.areSizeAndRateSupported(i3, i4, dFloor)) {
                return false;
            }
            Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4);
            if (achievableFrameRatesFor != null && dFloor > ((Double) achievableFrameRatesFor.getUpper()).doubleValue()) {
                return false;
            }
            return true;
        }
        return videoCapabilities.isSizeSupported(i3, i4);
    }

    public final boolean zze(zzz zzzVar) {
        if (!zzo(zzzVar) || !zzm(zzzVar, false) || !zzn(zzzVar)) {
            return false;
        }
        return true;
    }

    public final boolean zzf(zzz zzzVar) throws zztw {
        int i;
        int i2;
        if (!zzo(zzzVar) || !zzm(zzzVar, true) || !zzn(zzzVar)) {
            return false;
        }
        if (this.zzi) {
            int i3 = zzzVar.zzv;
            if (i3 <= 0 || (i2 = zzzVar.zzw) <= 0) {
                return true;
            }
            return zzh(i3, i2, zzzVar.zzz);
        }
        int i4 = zzzVar.zzH;
        if (i4 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
            if (codecCapabilities == null) {
                zzk("sampleRate.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                zzk("sampleRate.aCaps");
                return false;
            }
            if (!audioCapabilities.isSampleRateSupported(i4)) {
                zzk("sampleRate.support, " + i4);
                return false;
            }
        }
        int i5 = zzzVar.zzG;
        if (i5 == -1) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.zzd;
        if (codecCapabilities2 == null) {
            zzk("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
        if (audioCapabilities2 == null) {
            zzk("channelCount.aCaps");
            return false;
        }
        String str = this.zza;
        String str2 = this.zzb;
        int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
        if (maxInputChannelCount <= 1 && ((Build.VERSION.SDK_INT < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
            if ("audio/ac3".equals(str2)) {
                i = 6;
            } else if ("audio/eac3".equals(str2)) {
                i = 16;
            } else {
                i = 30;
            }
            zzea.zzf("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i + "]");
            maxInputChannelCount = i;
        }
        if (maxInputChannelCount >= i5) {
            return true;
        }
        zzk("channelCount.support, " + i5);
        return false;
    }
}
