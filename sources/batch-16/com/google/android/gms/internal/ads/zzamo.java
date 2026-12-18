package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzamo implements zzadt {
    private final zzamp zza = new zzamp(null, 0, "audio/ac3");
    private final zzen zzb = new zzen(2786);
    private boolean zzc;

    public final /* synthetic */ zzadt zzc() {
        return this;
    }

    public final void zzf(long j, long j2) {
        this.zzc = false;
        this.zza.zze();
    }

    public final int zzb(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        zzen zzenVar = this.zzb;
        int iZza = zzaduVar.zza(zzenVar.zzN(), 0, 2786);
        if (iZza == -1) {
            return -1;
        }
        zzenVar.zzL(0);
        zzenVar.zzK(iZza);
        if (!this.zzc) {
            this.zza.zzd(0L, 4);
            this.zzc = true;
        }
        this.zza.zza(zzenVar);
        return 0;
    }

    public final void zze(zzadw zzadwVar) {
        this.zza.zzb(zzadwVar, new zzaol(Integer.MIN_VALUE, 0, 1));
        zzadwVar.zzG();
        zzadwVar.zzP(new zzaer(-9223372036854775807L, 0L));
    }

    public final boolean zzi(zzadu zzaduVar) throws IOException {
        zzen zzenVar = new zzen(10);
        int i = 0;
        while (true) {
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
        int i2 = 0;
        int i3 = i;
        while (true) {
            zzadjVar2.zzm(zzenVar.zzN(), 0, 6, false);
            zzenVar.zzL(0);
            if (zzenVar.zzq() != 2935) {
                zzaduVar.zzj();
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                zzadjVar2.zzl(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int iZzb = zzact.zzb(zzenVar.zzN());
                if (iZzb == -1) {
                    return false;
                }
                zzadjVar2.zzl(iZzb - 6, false);
            }
        }
    }

    public final /* synthetic */ List zzd() {
        return zzfyf.zzn();
    }
}
