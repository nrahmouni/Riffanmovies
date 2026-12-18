package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzajz {
    public int zza;
    public long zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public final int[] zzf = new int[255];
    private final zzen zzg = new zzen(255);

    public final void zza() {
        this.zza = 0;
        this.zzb = 0L;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = 0;
    }

    public final boolean zzb(zzadu zzaduVar, boolean z) throws IOException {
        zza();
        zzen zzenVar = this.zzg;
        zzenVar.zzI(27);
        if (zzadx.zzc(zzaduVar, zzenVar.zzN(), 0, 27, z) && zzenVar.zzu() == 1332176723) {
            if (zzenVar.zzm() != 0) {
                if (z) {
                    return false;
                }
                throw zzaz.zzc("unsupported bit stream revision");
            }
            this.zza = zzenVar.zzm();
            this.zzb = zzenVar.zzr();
            zzenVar.zzs();
            zzenVar.zzs();
            zzenVar.zzs();
            int iZzm = zzenVar.zzm();
            this.zzc = iZzm;
            this.zzd = iZzm + 27;
            zzenVar.zzI(iZzm);
            if (zzadx.zzc(zzaduVar, zzenVar.zzN(), 0, this.zzc, z)) {
                for (int i = 0; i < this.zzc; i++) {
                    int[] iArr = this.zzf;
                    int iZzm2 = zzenVar.zzm();
                    iArr[i] = iZzm2;
                    this.zze += iZzm2;
                }
                return true;
            }
        }
        return false;
    }

    public final boolean zzc(zzadu zzaduVar, long j) throws IOException {
        boolean z;
        if (zzaduVar.zzf() == zzaduVar.zze()) {
            z = true;
        } else {
            z = false;
        }
        zzdd.zzd(z);
        zzen zzenVar = this.zzg;
        zzenVar.zzI(4);
        while (true) {
            if ((j != -1 && zzaduVar.zzf() + 4 >= j) || !zzadx.zzc(zzaduVar, zzenVar.zzN(), 0, 4, true)) {
                break;
            }
            zzenVar.zzL(0);
            if (zzenVar.zzu() == 1332176723) {
                zzaduVar.zzj();
                return true;
            }
            zzaduVar.zzk(1);
        }
        do {
            if (j != -1 && zzaduVar.zzf() >= j) {
                break;
            }
        } while (zzaduVar.zzc(1) != -1);
        return false;
    }
}
