package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzaot implements zzadt {
    private zzadw zza;
    private zzaez zzb;
    private zzaor zze;
    private int zzc = 0;
    private long zzd = -1L;
    private int zzf = -1;
    private long zzg = -1L;

    public final /* synthetic */ zzadt zzc() {
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f3 */
    public final int zzb(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        int i;
        zzdd.zzb(this.zzb);
        String str = zzex.zza;
        int i2 = this.zzc;
        int iZzn = 4;
        if (i2 == 0) {
            zzdd.zzf(zzaduVar.zzf() == 0);
            int i3 = this.zzf;
            if (i3 != -1) {
                zzaduVar.zzk(i3);
                this.zzc = 4;
            } else {
                if (!zzaow.zzc(zzaduVar)) {
                    throw zzaz.zza("Unsupported or unrecognized wav file type.", null);
                }
                zzaduVar.zzk((int) (zzaduVar.zze() - zzaduVar.zzf()));
                this.zzc = 1;
            }
            return 0;
        }
        long jZzr = -1;
        if (i2 == 1) {
            zzen zzenVar = new zzen(8);
            zzaov zzaovVarZza = zzaov.zza(zzaduVar, zzenVar);
            if (zzaovVarZza.zza != 1685272116) {
                zzaduVar.zzj();
            } else {
                zzaduVar.zzg(8);
                zzenVar.zzL(0);
                zzaduVar.zzh(zzenVar.zzN(), 0, 8);
                jZzr = zzenVar.zzr();
                zzaduVar.zzk(((int) zzaovVarZza.zzb) + 8);
            }
            this.zzd = jZzr;
            this.zzc = 2;
            return 0;
        }
        if (i2 == 2) {
            zzaou zzaouVarZzb = zzaow.zzb(zzaduVar);
            int i4 = zzaouVarZzb.zza;
            if (i4 == 17) {
                this.zze = new zzaoq(this.zza, this.zzb, zzaouVarZzb);
            } else if (i4 == 6) {
                this.zze = new zzaos(this.zza, this.zzb, zzaouVarZzb, "audio/g711-alaw", -1);
            } else if (i4 == 7) {
                this.zze = new zzaos(this.zza, this.zzb, zzaouVarZzb, "audio/g711-mlaw", -1);
            } else {
                int i5 = zzaouVarZzb.zze;
                if (i4 == 1) {
                    iZzn = zzex.zzn(i5);
                    i = iZzn;
                } else {
                    if (i4 != 3) {
                        if (i4 == 65534) {
                            iZzn = zzex.zzn(i5);
                            i = iZzn;
                        }
                    } else if (i5 == 32) {
                        i = iZzn;
                    }
                    i = 0;
                }
                if (i == 0) {
                    throw zzaz.zzc("Unsupported WAV format type: " + i4);
                }
                this.zze = new zzaos(this.zza, this.zzb, zzaouVarZzb, "audio/raw", i);
            }
            this.zzc = 3;
            return 0;
        }
        if (i2 != 3) {
            zzdd.zzf(this.zzg != -1);
            long jZzf = this.zzg - zzaduVar.zzf();
            zzaor zzaorVar = this.zze;
            zzaorVar.getClass();
            return zzaorVar.zzc(zzaduVar, jZzf) ? -1 : 0;
        }
        Pair pairZza = zzaow.zza(zzaduVar);
        this.zzf = ((Long) pairZza.first).intValue();
        long jLongValue = ((Long) pairZza.second).longValue();
        long j = this.zzd;
        if (j != -1 && jLongValue == 4294967295L) {
            jLongValue = j;
        }
        long j2 = ((long) this.zzf) + jLongValue;
        this.zzg = j2;
        long jZzd = zzaduVar.zzd();
        if (jZzd != -1 && j2 > jZzd) {
            zzea.zzf("WavExtractor", "Data exceeds input length: " + j2 + ", " + jZzd);
            this.zzg = jZzd;
            j2 = jZzd;
        }
        zzaor zzaorVar2 = this.zze;
        zzaorVar2.getClass();
        zzaorVar2.zza(this.zzf, j2);
        this.zzc = 4;
        return 0;
    }

    public final void zze(zzadw zzadwVar) {
        this.zza = zzadwVar;
        this.zzb = zzadwVar.zzw(0, 1);
        zzadwVar.zzG();
    }

    public final void zzf(long j, long j2) {
        this.zzc = j == 0 ? 0 : 4;
        zzaor zzaorVar = this.zze;
        if (zzaorVar != null) {
            zzaorVar.zzb(j2);
        }
    }

    public final /* synthetic */ List zzd() {
        return zzfyf.zzn();
    }

    public final boolean zzi(zzadu zzaduVar) throws IOException {
        return zzaow.zzc(zzaduVar);
    }
}
