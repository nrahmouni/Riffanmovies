package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzaeb {
    @Nullable
    public static zzav zza(zzadu zzaduVar, boolean z) throws IOException {
        zzav zzavVarZza = new zzaej().zza(zzaduVar, z ? null : zzahc.zza);
        if (zzavVarZza == null || zzavVarZza.zza() == 0) {
            return null;
        }
        return zzavVarZza;
    }

    public static zzaed zzb(zzen zzenVar) {
        zzenVar.zzM(1);
        int iZzo = zzenVar.zzo();
        long jZzc = zzenVar.zzc();
        long j = iZzo;
        int i = iZzo / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            long jZzt = zzenVar.zzt();
            if (jZzt == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jZzt;
            jArrCopyOf2[i2] = zzenVar.zzt();
            zzenVar.zzM(2);
        }
        zzenVar.zzM((int) ((jZzc + j) - ((long) zzenVar.zzc())));
        return new zzaed(jArrCopyOf, jArrCopyOf2);
    }
}
