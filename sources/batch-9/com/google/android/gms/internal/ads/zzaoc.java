package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzaoc implements zzade {
    private final zzeu zza;
    private final zzen zzb = new zzen();
    private final int zzc;

    public final zzadd zza(zzadu zzaduVar, long j) throws IOException {
        int iZza;
        int iZza2;
        long jZzf = zzaduVar.zzf();
        int iMin = (int) Math.min(112800L, zzaduVar.zzd() - jZzf);
        zzen zzenVar = this.zzb;
        zzenVar.zzI(iMin);
        zzaduVar.zzh(zzenVar.zzN(), 0, iMin);
        int iZzd = zzenVar.zzd();
        long j2 = -1;
        long j3 = -9223372036854775807L;
        long j4 = -1;
        while (zzenVar.zza() >= 188 && (iZza2 = (iZza = zzaon.zza(zzenVar.zzN(), zzenVar.zzc(), iZzd)) + 188) <= iZzd) {
            long jZzb = zzaon.zzb(zzenVar, iZza, this.zzc);
            if (jZzb != -9223372036854775807L) {
                long jZzb2 = this.zza.zzb(jZzb);
                if (jZzb2 <= j) {
                    j4 = iZza;
                    if (100000 + jZzb2 <= j) {
                        j3 = jZzb2;
                    }
                } else if (j3 == -9223372036854775807L) {
                    return zzadd.zzd(jZzb2, jZzf);
                }
                return zzadd.zze(jZzf + j4);
            }
            zzenVar.zzL(iZza2);
            j2 = iZza2;
        }
        return j3 != -9223372036854775807L ? zzadd.zzf(j3, jZzf + j2) : zzadd.zza;
    }

    public final void zzb() {
        byte[] bArr = zzex.zzb;
        int length = bArr.length;
        this.zzb.zzJ(bArr, 0);
    }

    public zzaoc(int i, zzeu zzeuVar, int i2) {
        this.zzc = i;
        this.zza = zzeuVar;
    }
}
