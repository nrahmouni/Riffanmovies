package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class zzagh implements zzadt {
    private zzadw zzb;
    private int zzc;
    private int zzd;
    private int zze;

    @Nullable
    private zzahk zzg;
    private zzadu zzh;
    private zzagk zzi;

    @Nullable
    private zzajh zzj;
    private final zzen zza = new zzen(6);
    private long zzf = -1L;

    @Override // com.google.android.gms.internal.ads.zzadt
    public final /* synthetic */ zzadt zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final void zze(zzadw zzadwVar) {
        this.zzb = zzadwVar;
    }

    private final int zza(zzadu zzaduVar) throws IOException {
        zzen zzenVar = this.zza;
        zzenVar.zzI(2);
        ((zzadj) zzaduVar).zzm(zzenVar.zzN(), 0, 2, false);
        return zzenVar.zzq();
    }

    private final void zzg() {
        zzadw zzadwVar = this.zzb;
        zzadwVar.getClass();
        zzadwVar.zzG();
        this.zzb.zzP(new zzaer(-9223372036854775807L, 0L));
        this.zzc = 6;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x010b */
    @Override // com.google.android.gms.internal.ads.zzadt
    public final int zzb(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        int i;
        String strZzy;
        zzagj zzagjVarZza;
        zzahk zzahkVar;
        long j;
        int i2 = this.zzc;
        if (i2 == 0) {
            zzen zzenVar = this.zza;
            zzenVar.zzI(2);
            zzaduVar.zzi(zzenVar.zzN(), 0, 2);
            int iZzq = zzenVar.zzq();
            this.zzd = iZzq;
            if (iZzq == 65498) {
                if (this.zzf != -1) {
                    this.zzc = 4;
                    return 0;
                }
                zzg();
                return 0;
            }
            if ((iZzq >= 65488 && iZzq <= 65497) || iZzq == 65281) {
                return 0;
            }
            this.zzc = 1;
            return 0;
        }
        if (i2 == 1) {
            zzen zzenVar2 = this.zza;
            zzenVar2.zzI(2);
            zzaduVar.zzi(zzenVar2.zzN(), 0, 2);
            this.zze = zzenVar2.zzq() - 2;
            this.zzc = 2;
            return 0;
        }
        if (i2 != 2) {
            if (i2 != 4) {
                if (i2 != 5) {
                    if (i2 == 6) {
                        return -1;
                    }
                    throw new IllegalStateException();
                }
                if (this.zzi == null || zzaduVar != this.zzh) {
                    this.zzh = zzaduVar;
                    this.zzi = new zzagk(zzaduVar, this.zzf);
                }
                zzajh zzajhVar = this.zzj;
                zzajhVar.getClass();
                int iZzb = zzajhVar.zzb(this.zzi, zzaepVar);
                if (iZzb == 1) {
                    zzaepVar.zza += this.zzf;
                }
                return iZzb;
            }
            long jZzf = zzaduVar.zzf();
            long j2 = this.zzf;
            if (jZzf != j2) {
                zzaepVar.zza = j2;
                return 1;
            }
            if (zzaduVar.zzm(this.zza.zzN(), 0, 1, true)) {
                zzaduVar.zzj();
                if (this.zzj == null) {
                    this.zzj = new zzajh(zzakp.zza, 8);
                }
                zzagk zzagkVar = new zzagk(zzaduVar, this.zzf);
                this.zzi = zzagkVar;
                if (this.zzj.zzi(zzagkVar)) {
                    zzajh zzajhVar2 = this.zzj;
                    long j3 = this.zzf;
                    zzadw zzadwVar = this.zzb;
                    zzadwVar.getClass();
                    zzajhVar2.zze(new zzagm(j3, zzadwVar));
                    zzahk zzahkVar2 = this.zzg;
                    zzahkVar2.getClass();
                    zzadw zzadwVar2 = this.zzb;
                    zzadwVar2.getClass();
                    zzaez zzaezVarZzw = zzadwVar2.zzw(1024, 4);
                    zzx zzxVar = new zzx();
                    zzxVar.zzG("image/jpeg");
                    zzxVar.zzaa(new zzav(-9223372036854775807L, new zzau[]{zzahkVar2}));
                    zzaezVarZzw.zzm(zzxVar.zzan());
                    this.zzc = 5;
                } else {
                    zzg();
                }
            } else {
                zzg();
            }
            return 0;
        }
        if (this.zzd == 65505) {
            zzen zzenVar3 = new zzen(this.zze);
            zzaduVar.zzi(zzenVar3.zzN(), 0, this.zze);
            if (this.zzg == null && "http://ns.adobe.com/xap/1.0/".equals(zzenVar3.zzy((char) 0)) && (strZzy = zzenVar3.zzy((char) 0)) != null) {
                long jZzd = zzaduVar.zzd();
                if (jZzd == -1 || (zzagjVarZza = zzagn.zza(strZzy)) == null) {
                    zzahkVar = null;
                } else {
                    List list = zzagjVarZza.zzb;
                    if (list.size() < 2) {
                        zzahkVar = null;
                    } else {
                        int size = list.size() - 1;
                        long j4 = -1;
                        long j5 = -1;
                        long j6 = -1;
                        long j7 = -1;
                        boolean z = false;
                        while (size >= 0) {
                            zzagi zzagiVar = (zzagi) list.get(size);
                            boolean zEquals = "video/mp4".equals(zzagiVar.zza) | z;
                            if (size == 0) {
                                jZzd -= zzagiVar.zzc;
                                j = 0;
                            } else {
                                j = jZzd - zzagiVar.zzb;
                            }
                            long j8 = jZzd;
                            jZzd = j;
                            if (zEquals && jZzd != j8) {
                                j7 = j8 - jZzd;
                                j6 = jZzd;
                                zEquals = false;
                            }
                            if (size == 0) {
                                j5 = j8;
                            }
                            if (size == 0) {
                                j4 = jZzd;
                            }
                            size--;
                            z = zEquals;
                        }
                        if (j6 == -1 || j7 == -1 || j4 == -1 || j5 == -1) {
                            zzahkVar = null;
                        } else {
                            zzahkVar = new zzahk(j4, j5, zzagjVarZza.zza, j6, j7);
                        }
                    }
                }
                this.zzg = zzahkVar;
                if (zzahkVar != null) {
                    this.zzf = zzahkVar.zzd;
                }
            } else {
                i = 0;
            }
            this.zzc = i;
            return i;
        }
        zzaduVar.zzk(this.zze);
        i = 0;
        this.zzc = i;
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final void zzf(long j, long j2) {
        if (j == 0) {
            this.zzc = 0;
            this.zzj = null;
        } else if (this.zzc == 5) {
            zzajh zzajhVar = this.zzj;
            zzajhVar.getClass();
            zzajhVar.zzf(j, j2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final /* synthetic */ List zzd() {
        return zzfyf.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final boolean zzi(zzadu zzaduVar) throws IOException {
        if (zza(zzaduVar) != 65496) {
            return false;
        }
        int iZza = zza(zzaduVar);
        this.zzd = iZza;
        if (iZza == 65504) {
            zzen zzenVar = this.zza;
            zzenVar.zzI(2);
            zzadj zzadjVar = (zzadj) zzaduVar;
            zzadjVar.zzm(zzenVar.zzN(), 0, 2, false);
            zzadjVar.zzl(zzenVar.zzq() - 2, false);
            iZza = zza(zzaduVar);
            this.zzd = iZza;
        }
        if (iZza == 65505) {
            zzadj zzadjVar2 = (zzadj) zzaduVar;
            zzadjVar2.zzl(2, false);
            zzen zzenVar2 = this.zza;
            zzenVar2.zzI(6);
            zzadjVar2.zzm(zzenVar2.zzN(), 0, 6, false);
            if (zzenVar2.zzu() == 1165519206 && zzenVar2.zzq() == 0) {
                return true;
            }
        }
        return false;
    }
}
