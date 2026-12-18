package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzanx implements zzadt {
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private long zzh;

    @Nullable
    private zzanu zzi;
    private zzadw zzj;
    private boolean zzk;
    private final zzeu zza = new zzeu(0L);
    private final zzen zzc = new zzen(4096);
    private final SparseArray zzb = new SparseArray();
    private final zzanv zzd = new zzanv();

    public final /* synthetic */ zzadt zzc() {
        return this;
    }

    public final void zze(zzadw zzadwVar) {
        this.zzj = zzadwVar;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x013b */
    public final int zzb(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        zzamx zzamzVar;
        zzdd.zzb(this.zzj);
        long jZzd = zzaduVar.zzd();
        if (jZzd != -1) {
            zzanv zzanvVar = this.zzd;
            if (!zzanvVar.zze()) {
                return zzanvVar.zza(zzaduVar, zzaepVar);
            }
        }
        if (!this.zzk) {
            this.zzk = true;
            zzanv zzanvVar2 = this.zzd;
            if (zzanvVar2.zzb() != -9223372036854775807L) {
                zzanu zzanuVar = new zzanu(zzanvVar2.zzd(), zzanvVar2.zzb(), jZzd);
                this.zzi = zzanuVar;
                this.zzj.zzP(zzanuVar.zzb());
            } else {
                this.zzj.zzP(new zzaer(zzanvVar2.zzb(), 0L));
            }
        }
        zzanu zzanuVar2 = this.zzi;
        if (zzanuVar2 != null && zzanuVar2.zze()) {
            return zzanuVar2.zza(zzaduVar, zzaepVar);
        }
        zzaduVar.zzj();
        long jZze = jZzd != -1 ? jZzd - zzaduVar.zze() : -1L;
        if (jZze != -1 && jZze < 4) {
            return -1;
        }
        zzen zzenVar = this.zzc;
        if (!zzaduVar.zzm(zzenVar.zzN(), 0, 4, true)) {
            return -1;
        }
        zzenVar.zzL(0);
        int iZzg = zzenVar.zzg();
        if (iZzg == 441) {
            return -1;
        }
        if (iZzg == 442) {
            zzaduVar.zzh(zzenVar.zzN(), 0, 10);
            zzenVar.zzL(9);
            zzaduVar.zzk((zzenVar.zzm() & 7) + 14);
            return 0;
        }
        if (iZzg == 443) {
            zzaduVar.zzh(zzenVar.zzN(), 0, 2);
            zzenVar.zzL(0);
            zzaduVar.zzk(zzenVar.zzq() + 6);
            return 0;
        }
        if ((iZzg >> 8) != 1) {
            zzaduVar.zzk(1);
            return 0;
        }
        int i = iZzg & 255;
        SparseArray sparseArray = this.zzb;
        zzanw zzanwVar = (zzanw) sparseArray.get(i);
        if (!this.zze) {
            if (zzanwVar == null) {
                zzamx zzamxVar = null;
                if (i == 189) {
                    zzamzVar = new zzamp(null, 0, "video/mp2p");
                    this.zzf = true;
                    this.zzh = zzaduVar.zzf();
                } else if ((i & 224) == 192) {
                    zzamzVar = new zzanj(null, 0, "video/mp2p");
                    this.zzf = true;
                    this.zzh = zzaduVar.zzf();
                } else if ((i & 240) == 224) {
                    zzamzVar = new zzamz(null, "video/mp2p");
                    this.zzg = true;
                    this.zzh = zzaduVar.zzf();
                } else if (zzamxVar != null) {
                    zzamxVar.zzb(this.zzj, new zzaol(Integer.MIN_VALUE, i, 256));
                    zzanw zzanwVar2 = new zzanw(zzamxVar, this.zza);
                    sparseArray.put(i, zzanwVar2);
                    zzanwVar = zzanwVar2;
                }
                zzamxVar = zzamzVar;
                if (zzamxVar != null) {
                    zzamxVar.zzb(this.zzj, new zzaol(Integer.MIN_VALUE, i, 256));
                    zzanw zzanwVar3 = new zzanw(zzamxVar, this.zza);
                    sparseArray.put(i, zzanwVar3);
                    zzanwVar = zzanwVar3;
                }
            }
            long j = 1048576;
            if (this.zzf && this.zzg) {
                j = this.zzh + 8192;
            }
            if (zzaduVar.zzf() > j) {
                this.zze = true;
                this.zzj.zzG();
            }
        }
        zzaduVar.zzh(zzenVar.zzN(), 0, 2);
        zzenVar.zzL(0);
        int iZzq = zzenVar.zzq() + 6;
        if (zzanwVar == null) {
            zzaduVar.zzk(iZzq);
        } else {
            zzenVar.zzI(iZzq);
            zzaduVar.zzi(zzenVar.zzN(), 0, iZzq);
            zzenVar.zzL(6);
            zzanwVar.zza(zzenVar);
            zzenVar.zzK(zzenVar.zzb());
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021 */
    public final void zzf(long j, long j2) {
        zzeu zzeuVar = this.zza;
        if (zzeuVar.zzf() != -9223372036854775807L) {
            long jZzd = zzeuVar.zzd();
            if (jZzd != -9223372036854775807L && jZzd != 0 && jZzd != j2) {
                zzeuVar.zzi(j2);
            }
        } else {
            zzeuVar.zzi(j2);
        }
        zzanu zzanuVar = this.zzi;
        int i = 0;
        if (zzanuVar != null) {
            zzanuVar.zzd(j2);
        }
        while (true) {
            SparseArray sparseArray = this.zzb;
            if (i >= sparseArray.size()) {
                return;
            }
            ((zzanw) sparseArray.valueAt(i)).zzb();
            i++;
        }
    }

    public final boolean zzi(zzadu zzaduVar) throws IOException {
        byte[] bArr = new byte[14];
        zzadj zzadjVar = (zzadj) zzaduVar;
        zzadjVar.zzm(bArr, 0, 14, false);
        if ((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) != 442 || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        zzadjVar.zzl(bArr[13] & 7, false);
        zzadjVar.zzm(bArr, 0, 3, false);
        return ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255)) == 1;
    }

    public final /* synthetic */ List zzd() {
        return zzfyf.zzn();
    }
}
