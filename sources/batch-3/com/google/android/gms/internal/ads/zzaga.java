package com.google.android.gms.internal.ads;

import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzaga implements zzadt {
    private zzadw zzf;
    private boolean zzh;
    private long zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private boolean zzn;
    private zzafz zzo;
    private zzage zzp;
    private final zzen zza = new zzen(4);
    private final zzen zzb = new zzen(9);
    private final zzen zzc = new zzen(11);
    private final zzen zzd = new zzen();
    private final zzagb zze = new zzagb();
    private int zzg = 1;

    @Override // com.google.android.gms.internal.ads.zzadt
    public final /* synthetic */ zzadt zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final void zze(zzadw zzadwVar) {
        this.zzf = zzadwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final void zzf(long j, long j2) {
        if (j == 0) {
            this.zzg = 1;
            this.zzh = false;
        } else {
            this.zzg = 3;
        }
        this.zzj = 0;
    }

    private final zzen zza(zzadu zzaduVar) throws IOException {
        zzen zzenVar = this.zzd;
        if (this.zzl > zzenVar.zzb()) {
            int iZzb = zzenVar.zzb();
            zzenVar.zzJ(new byte[Math.max(iZzb + iZzb, this.zzl)], 0);
        } else {
            zzenVar.zzL(0);
        }
        zzenVar.zzK(this.zzl);
        zzaduVar.zzi(zzenVar.zzN(), 0, this.zzl);
        return zzenVar;
    }

    private final void zzg() {
        if (this.zzn) {
            return;
        }
        this.zzf.zzP(new zzaer(-9223372036854775807L, 0L));
        this.zzn = true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0096 */
    /* JADX WARN: Code duplicated, block: B:40:0x00af */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd */
    /* JADX WARN: Code duplicated, block: B:80:0x0009 */
    @Override // com.google.android.gms.internal.ads.zzadt
    public final int zzb(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        long j;
        boolean zZzf;
        boolean z;
        long j2;
        zzdd.zzb(this.zzf);
        while (true) {
            int i = this.zzg;
            int i2 = 8;
            if (i == 1) {
                zzen zzenVar = this.zzb;
                if (!zzaduVar.zzn(zzenVar.zzN(), 0, 9, true)) {
                    return -1;
                }
                zzenVar.zzL(0);
                zzenVar.zzM(4);
                int iZzm = zzenVar.zzm();
                int i3 = iZzm & 4;
                int i4 = iZzm & 1;
                if (i3 != 0 && this.zzo == null) {
                    this.zzo = new zzafz(this.zzf.zzw(8, 1));
                }
                if (i4 != 0 && this.zzp == null) {
                    this.zzp = new zzage(this.zzf.zzw(9, 2));
                }
                this.zzf.zzG();
                this.zzj = zzenVar.zzg() - 5;
                this.zzg = 2;
            } else if (i == 2) {
                zzaduVar.zzk(this.zzj);
                this.zzj = 0;
                this.zzg = 3;
            } else if (i == 3) {
                zzen zzenVar2 = this.zzc;
                if (!zzaduVar.zzn(zzenVar2.zzN(), 0, 11, true)) {
                    return -1;
                }
                zzenVar2.zzL(0);
                this.zzk = zzenVar2.zzm();
                this.zzl = zzenVar2.zzo();
                this.zzm = zzenVar2.zzo();
                this.zzm = (((long) (zzenVar2.zzm() << 24)) | this.zzm) * 1000;
                zzenVar2.zzM(3);
                this.zzg = 4;
            } else {
                if (i != 4) {
                    throw new IllegalStateException();
                }
                if (this.zzh) {
                    j = this.zzi + this.zzm;
                } else {
                    j = this.zze.zzc() == -9223372036854775807L ? 0L : this.zzm;
                }
                int i5 = this.zzk;
                if (i5 == 8) {
                    if (this.zzo != null) {
                        zzg();
                        zZzf = this.zzo.zzf(zza(zzaduVar), j);
                    }
                    z = true;
                    if (!this.zzh && zZzf) {
                        this.zzh = true;
                        if (this.zze.zzc() == -9223372036854775807L) {
                            j2 = -this.zzm;
                        } else {
                            j2 = 0;
                        }
                        this.zzi = j2;
                    }
                    this.zzj = 4;
                    this.zzg = 2;
                    if (z) {
                        return 0;
                    }
                } else {
                    i2 = i5;
                }
                if (i2 == 9) {
                    if (this.zzp != null) {
                        zzg();
                        zZzf = this.zzp.zzf(zza(zzaduVar), j);
                        z = true;
                    } else {
                        zzaduVar.zzk(this.zzl);
                        zZzf = false;
                        z = false;
                    }
                } else if (i2 != 18 || this.zzn) {
                    zzaduVar.zzk(this.zzl);
                    zZzf = false;
                    z = false;
                } else {
                    zzagb zzagbVar = this.zze;
                    zZzf = zzagbVar.zzf(zza(zzaduVar), j);
                    long jZzc = zzagbVar.zzc();
                    if (jZzc != -9223372036854775807L) {
                        this.zzf.zzP(new zzaek(zzagbVar.zzd(), zzagbVar.zze(), jZzc));
                        this.zzn = true;
                    }
                    z = true;
                }
                if (!this.zzh) {
                    this.zzh = true;
                    if (this.zze.zzc() == -9223372036854775807L) {
                        j2 = -this.zzm;
                    } else {
                        j2 = 0;
                    }
                    this.zzi = j2;
                }
                this.zzj = 4;
                this.zzg = 2;
                if (z) {
                    return 0;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final boolean zzi(zzadu zzaduVar) throws IOException {
        zzen zzenVar = this.zza;
        zzadj zzadjVar = (zzadj) zzaduVar;
        zzadjVar.zzm(zzenVar.zzN(), 0, 3, false);
        zzenVar.zzL(0);
        if (zzenVar.zzo() != 4607062) {
            return false;
        }
        zzadjVar.zzm(zzenVar.zzN(), 0, 2, false);
        zzenVar.zzL(0);
        if ((zzenVar.zzq() & BaseTransientBottomBar.ANIMATION_DURATION) != 0) {
            return false;
        }
        zzadjVar.zzm(zzenVar.zzN(), 0, 4, false);
        zzenVar.zzL(0);
        int iZzg = zzenVar.zzg();
        zzaduVar.zzj();
        zzadj zzadjVar2 = (zzadj) zzaduVar;
        zzadjVar2.zzl(iZzg, false);
        zzadjVar2.zzm(zzenVar.zzN(), 0, 4, false);
        zzenVar.zzL(0);
        return zzenVar.zzg() == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final /* synthetic */ List zzd() {
        return zzfyf.zzn();
    }
}
