package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@VisibleForTesting
final class zzaqu {
    public long zza;
    public final String zzb;
    public final String zzc;
    public final long zzd;
    public final long zze;
    public final long zzf;
    public final long zzg;
    public final List zzh;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzaqu(String str, zzapk zzapkVar) {
        String str2 = zzapkVar.zzb;
        long j = zzapkVar.zzc;
        long j2 = zzapkVar.zzd;
        long j3 = zzapkVar.zze;
        long j4 = zzapkVar.zzf;
        List arrayList = zzapkVar.zzh;
        if (arrayList == null) {
            Map map = zzapkVar.zzg;
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new zzapt((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        this(str, str2, j, j2, j3, j4, arrayList);
    }

    public static zzaqu zza(zzaqv zzaqvVar) throws IOException {
        List arrayList;
        if (zzaqx.zze(zzaqvVar) == 538247942) {
            String strZzh = zzaqx.zzh(zzaqvVar);
            String strZzh2 = zzaqx.zzh(zzaqvVar);
            long jZzf = zzaqx.zzf(zzaqvVar);
            long jZzf2 = zzaqx.zzf(zzaqvVar);
            long jZzf3 = zzaqx.zzf(zzaqvVar);
            long jZzf4 = zzaqx.zzf(zzaqvVar);
            int iZze = zzaqx.zze(zzaqvVar);
            if (iZze >= 0) {
                if (iZze == 0) {
                    arrayList = Collections.emptyList();
                } else {
                    arrayList = new ArrayList();
                }
                List list = arrayList;
                for (int i = 0; i < iZze; i++) {
                    list.add(new zzapt(zzaqx.zzh(zzaqvVar).intern(), zzaqx.zzh(zzaqvVar).intern()));
                }
                return new zzaqu(strZzh, strZzh2, jZzf, jZzf2, jZzf3, jZzf4, list);
            }
            throw new IOException("readHeaderList size=" + iZze);
        }
        throw new IOException();
    }

    private zzaqu(String str, String str2, long j, long j2, long j3, long j4, List list) {
        this.zzb = str;
        this.zzc = true == "".equals(str2) ? null : str2;
        this.zzd = j;
        this.zze = j2;
        this.zzf = j3;
        this.zzg = j4;
        this.zzh = list;
    }
}
