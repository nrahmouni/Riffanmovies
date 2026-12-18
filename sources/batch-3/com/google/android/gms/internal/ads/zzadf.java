package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class zzadf {
    public final zzacz zza;
    public final zzade zzb;

    @Nullable
    public zzadb zzc;
    private final int zzd;

    public zzadf(zzadc zzadcVar, zzade zzadeVar, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.zzb = zzadeVar;
        this.zzd = i;
        this.zza = new zzacz(zzadcVar, j, 0L, j3, j4, j5, j6);
    }

    public static final int zzf(zzadu zzaduVar, long j, zzaep zzaepVar) {
        if (j == zzaduVar.zzf()) {
            return 0;
        }
        zzaepVar.zza = j;
        return 1;
    }

    public final zzaes zzb() {
        return this.zza;
    }

    public final void zzc(boolean z, long j) {
        this.zzc = null;
        this.zzb.zzb();
    }

    public final boolean zze() {
        return this.zzc != null;
    }

    public final int zza(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        while (true) {
            zzadb zzadbVar = this.zzc;
            zzdd.zzb(zzadbVar);
            long j = zzadbVar.zzf;
            long j2 = zzadbVar.zzg;
            long j3 = zzadbVar.zzh;
            if (j2 - j <= this.zzd) {
                zzc(false, j);
                return zzf(zzaduVar, j, zzaepVar);
            }
            if (!zzg(zzaduVar, j3)) {
                return zzf(zzaduVar, j3, zzaepVar);
            }
            zzaduVar.zzj();
            zzadd zzaddVarZza = this.zzb.zza(zzaduVar, zzadbVar.zzb);
            int i = zzaddVarZza.zzb;
            if (i == -3) {
                zzc(false, j3);
                return zzf(zzaduVar, j3, zzaepVar);
            }
            if (i == -2) {
                zzadb.zzh(zzadbVar, zzaddVarZza.zzc, zzaddVarZza.zzd);
            } else {
                if (i != -1) {
                    zzg(zzaduVar, zzaddVarZza.zzd);
                    zzc(true, zzaddVarZza.zzd);
                    return zzf(zzaduVar, zzaddVarZza.zzd, zzaepVar);
                }
                zzadb.zzg(zzadbVar, zzaddVarZza.zzc, zzaddVarZza.zzd);
            }
        }
    }

    public final void zzd(long j) {
        zzadb zzadbVar = this.zzc;
        if (zzadbVar == null || zzadbVar.zza != j) {
            zzacz zzaczVar = this.zza;
            this.zzc = new zzadb(j, zzaczVar.zzf(j), 0L, zzaczVar.zzc, zzaczVar.zzd, zzaczVar.zze, zzaczVar.zzf);
        }
    }

    public static final boolean zzg(zzadu zzaduVar, long j) throws IOException {
        long jZzf = j - zzaduVar.zzf();
        if (jZzf >= 0 && jZzf <= 262144) {
            zzaduVar.zzk((int) jZzf);
            return true;
        }
        return false;
    }
}
