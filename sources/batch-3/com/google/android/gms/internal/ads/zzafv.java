package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class zzafv implements zzade {
    private final zzaee zza;
    private final int zzb;
    private final zzadz zzc = new zzadz();

    public /* synthetic */ zzafv(zzaee zzaeeVar, int i, zzafw zzafwVar) {
        this.zza = zzaeeVar;
        this.zzb = i;
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final /* synthetic */ void zzb() {
    }

    private final long zzc(zzadu zzaduVar) throws IOException {
        while (zzaduVar.zze() < zzaduVar.zzd() - 6) {
            zzaee zzaeeVar = this.zza;
            int i = this.zzb;
            zzadz zzadzVar = this.zzc;
            long jZze = zzaduVar.zze();
            byte[] bArr = new byte[2];
            zzaduVar.zzh(bArr, 0, 2);
            if ((((bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) != i) {
                zzaduVar.zzj();
                zzaduVar.zzg((int) (jZze - zzaduVar.zzf()));
            } else {
                zzen zzenVar = new zzen(16);
                System.arraycopy(bArr, 0, zzenVar.zzN(), 0, 2);
                zzenVar.zzK(zzadx.zza(zzaduVar, zzenVar.zzN(), 2, 14));
                zzaduVar.zzj();
                zzaduVar.zzg((int) (jZze - zzaduVar.zzf()));
                if (zzaea.zzc(zzenVar, zzaeeVar, i, zzadzVar)) {
                    break;
                }
            }
            zzaduVar.zzg(1);
        }
        if (zzaduVar.zze() >= zzaduVar.zzd() - 6) {
            zzaduVar.zzg((int) (zzaduVar.zzd() - zzaduVar.zze()));
            return this.zza.zzj;
        }
        return this.zzc.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final zzadd zza(zzadu zzaduVar, long j) throws IOException {
        long jZzf = zzaduVar.zzf();
        long jZzc = zzc(zzaduVar);
        long jZze = zzaduVar.zze();
        zzaduVar.zzg(Math.max(6, this.zza.zzc));
        long jZzc2 = zzc(zzaduVar);
        long jZze2 = zzaduVar.zze();
        if (jZzc <= j && jZzc2 > j) {
            return zzadd.zze(jZze);
        }
        if (jZzc2 <= j) {
            return zzadd.zzf(jZzc2, jZze2);
        }
        return zzadd.zzd(jZzc, jZzf);
    }
}
