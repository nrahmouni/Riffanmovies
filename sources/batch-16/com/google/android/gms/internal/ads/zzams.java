package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzams implements zzadt {
    private final zzamt zza;
    private final zzen zzb;
    private final zzen zzc;
    private final zzem zzd;
    private zzadw zze;
    private long zzf;
    private long zzg;
    private boolean zzh;
    private boolean zzi;

    public zzams() {
        throw null;
    }

    public final /* synthetic */ zzadt zzc() {
        return this;
    }

    public final void zzf(long j, long j2) {
        this.zzh = false;
        this.zza.zze();
        this.zzf = j2;
    }

    public final boolean zzi(zzadu zzaduVar) throws IOException {
        zzen zzenVar;
        int i = 0;
        while (true) {
            zzenVar = this.zzc;
            zzadj zzadjVar = (zzadj) zzaduVar;
            zzadjVar.zzm(zzenVar.zzN(), 0, 10, false);
            zzenVar.zzL(0);
            if (zzenVar.zzo() != 4801587) {
                break;
            }
            zzenVar.zzM(3);
            int iZzl = zzenVar.zzl();
            i += iZzl + 10;
            zzadjVar.zzl(iZzl, false);
        }
        zzaduVar.zzj();
        zzadj zzadjVar2 = (zzadj) zzaduVar;
        zzadjVar2.zzl(i, false);
        if (this.zzg == -1) {
            this.zzg = i;
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = i;
        do {
            zzadjVar2.zzm(zzenVar.zzN(), 0, 2, false);
            zzenVar.zzL(0);
            if (zzamt.zzf(zzenVar.zzq())) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                zzadjVar2.zzm(zzenVar.zzN(), 0, 4, false);
                zzem zzemVar = this.zzd;
                zzemVar.zzl(14);
                int iZzd = zzemVar.zzd(13);
                if (iZzd <= 6) {
                    i4++;
                    zzaduVar.zzj();
                    zzadjVar2.zzl(i4, false);
                } else {
                    zzadjVar2.zzl(iZzd - 6, false);
                    i3 += iZzd;
                }
            } else {
                i4++;
                zzaduVar.zzj();
                zzadjVar2.zzl(i4, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i4 - i < 8192);
        return false;
    }

    public final int zzb(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        zzdd.zzb(this.zze);
        zzen zzenVar = this.zzb;
        int iZza = zzaduVar.zza(zzenVar.zzN(), 0, 2048);
        if (!this.zzi) {
            this.zze.zzP(new zzaer(-9223372036854775807L, 0L));
            this.zzi = true;
        }
        if (iZza == -1) {
            return -1;
        }
        zzenVar.zzL(0);
        zzenVar.zzK(iZza);
        if (!this.zzh) {
            this.zza.zzd(this.zzf, 4);
            this.zzh = true;
        }
        this.zza.zza(zzenVar);
        return 0;
    }

    public final void zze(zzadw zzadwVar) {
        this.zze = zzadwVar;
        this.zza.zzb(zzadwVar, new zzaol(Integer.MIN_VALUE, 0, 1));
        zzadwVar.zzG();
    }

    public zzams(int i) {
        this.zza = new zzamt(true, null, 0, "audio/mp4a-latm");
        this.zzb = new zzen(2048);
        this.zzg = -1L;
        zzen zzenVar = new zzen(10);
        this.zzc = zzenVar;
        byte[] bArrZzN = zzenVar.zzN();
        this.zzd = new zzem(bArrZzN, bArrZzN.length);
    }

    public final /* synthetic */ List zzd() {
        return zzfyf.zzn();
    }
}
