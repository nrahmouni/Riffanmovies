package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.os.Build;
import androidx.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@RequiresApi(29)
final class zztj {
    private static int zzb(boolean z) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List listA;
        try {
            zzx zzxVar = new zzx();
            zzxVar.zzah("video/avc");
            zzz zzzVarZzan = zzxVar.zzan();
            if (zzzVarZzan.zzo != null) {
                List listZze = zzuc.zze(zztr.zza, zzzVarZzan, z, false);
                for (int i = 0; i < listZze.size(); i++) {
                    if (((zzti) listZze.get(i)).zzd != null && (videoCapabilities = ((zzti) listZze.get(i)).zzd.getVideoCapabilities()) != null && (listA = r.a(videoCapabilities)) != null && !listA.isEmpty()) {
                        return zzc(listA, new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60));
                    }
                }
            }
        } catch (zztw unused) {
        }
        return 0;
    }

    private static int zzc(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
        for (int i = 0; i < list.size(); i++) {
            if (((MediaCodecInfo.VideoCapabilities.PerformancePoint) list.get(i)).covers(performancePoint)) {
                return 2;
            }
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027 */
    public static int zza(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        List listA = r.a(videoCapabilities);
        if (listA == null || listA.isEmpty()) {
            return 0;
        }
        int iZzc = zzc(listA, new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, (int) d));
        boolean z = true;
        if (iZzc == 1 && zztk.zzb() == null) {
            if (Build.VERSION.SDK_INT >= 35) {
                z = false;
            } else {
                int iZzb = zzb(false);
                int iZzb2 = zzb(true);
                if (iZzb != 0 && (iZzb2 != 0 ? !(iZzb != 2 || iZzb2 != 2) : iZzb == 2)) {
                    z = false;
                }
            }
            zztk.zzc(Boolean.valueOf(z));
            if (zztk.zzb().booleanValue()) {
                return 0;
            }
        }
        return iZzc;
    }
}
