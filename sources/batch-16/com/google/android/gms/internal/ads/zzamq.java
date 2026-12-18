package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzamq implements zzadt {
    private final zzamr zza = new zzamr(null, 0, "audio/ac4");
    private final zzen zzb = new zzen(16384);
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
        int iZza = zzaduVar.zza(zzenVar.zzN(), 0, 16384);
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
        int i;
        zzen zzenVar = new zzen(10);
        int i2 = 0;
        while (true) {
            zzadj zzadjVar = (zzadj) zzaduVar;
            zzadjVar.zzm(zzenVar.zzN(), 0, 10, false);
            zzenVar.zzL(0);
            if (zzenVar.zzo() != 4801587) {
                break;
            }
            zzenVar.zzM(3);
            int iZzl = zzenVar.zzl();
            i2 += iZzl + 10;
            zzadjVar.zzl(iZzl, false);
        }
        zzaduVar.zzj();
        zzadj zzadjVar2 = (zzadj) zzaduVar;
        zzadjVar2.zzl(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            zzadjVar2.zzm(zzenVar.zzN(), 0, 7, false);
            zzenVar.zzL(0);
            int iZzq = zzenVar.zzq();
            if (iZzq == 44096 || iZzq == 44097) {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArrZzN = zzenVar.zzN();
                int i6 = zzacx.zza;
                if (bArrZzN.length < 7) {
                    i = -1;
                } else {
                    int i7 = ((bArrZzN[2] & 255) << 8) | (bArrZzN[3] & 255);
                    if (i7 == 65535) {
                        i7 = ((bArrZzN[4] & 255) << 16) | ((bArrZzN[5] & 255) << 8) | (bArrZzN[6] & 255);
                    } else {
                        i5 = 4;
                    }
                    if (iZzq == 44097) {
                        i5 += 2;
                    }
                    i = i7 + i5;
                }
                if (i == -1) {
                    return false;
                }
                zzadjVar2.zzl(i - 7, false);
            } else {
                zzaduVar.zzj();
                i4++;
                if (i4 - i2 >= 8192) {
                    return false;
                }
                zzadjVar2.zzl(i4, false);
                i3 = 0;
            }
        }
    }

    public final /* synthetic */ List zzd() {
        return zzfyf.zzn();
    }
}
