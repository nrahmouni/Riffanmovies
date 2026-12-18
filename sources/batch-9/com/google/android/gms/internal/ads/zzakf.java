package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
abstract class zzakf {
    private zzaez zzb;
    private zzadw zzc;
    private zzaka zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private long zzk;
    private boolean zzl;
    private boolean zzm;
    private final zzajy zza = new zzajy();
    private zzakc zzj = new zzakc();

    public abstract long zza(zzen zzenVar);

    public void zzb(boolean z) {
        int i;
        if (z) {
            this.zzj = new zzakc();
            this.zzf = 0L;
            i = 0;
        } else {
            i = 1;
        }
        this.zzh = i;
        this.zze = -1L;
        this.zzg = 0L;
    }

    public abstract boolean zzc(zzen zzenVar, long j, zzakc zzakcVar) throws IOException;

    public final long zzg(long j) {
        return (((long) this.zzi) * j) / 1000000;
    }

    public void zzi(long j) {
        this.zzg = j;
    }

    public final int zze(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        zzdd.zzb(this.zzb);
        String str = zzex.zza;
        int i = this.zzh;
        if (i == 0) {
            while (true) {
                zzajy zzajyVar = this.zza;
                if (!zzajyVar.zze(zzaduVar)) {
                    this.zzh = 3;
                    return -1;
                }
                long jZzf = zzaduVar.zzf();
                long j = this.zzf;
                this.zzk = jZzf - j;
                if (!zzc(zzajyVar.zza(), j, this.zzj)) {
                    zzz zzzVar = this.zzj.zza;
                    this.zzi = zzzVar.zzH;
                    if (!this.zzm) {
                        this.zzb.zzm(zzzVar);
                        this.zzm = true;
                    }
                    zzaka zzakaVar = this.zzj.zzb;
                    if (zzakaVar != null) {
                        this.zzd = zzakaVar;
                    } else if (zzaduVar.zzd() == -1) {
                        this.zzd = new zzakd(null);
                    } else {
                        zzajz zzajzVarZzb = zzajyVar.zzb();
                        this.zzd = new zzaju(this, this.zzf, zzaduVar.zzd(), zzajzVarZzb.zzd + zzajzVarZzb.zze, zzajzVarZzb.zzb, (zzajzVarZzb.zza & 4) != 0);
                    }
                    this.zzh = 2;
                    zzajyVar.zzd();
                    break;
                }
                this.zzf = zzaduVar.zzf();
            }
        } else {
            if (i == 1) {
                zzaduVar.zzk((int) this.zzf);
                this.zzh = 2;
                return 0;
            }
            if (i != 2) {
                return -1;
            }
            long jZzd = this.zzd.zzd(zzaduVar);
            if (jZzd >= 0) {
                zzaepVar.zza = jZzd;
                return 1;
            }
            if (jZzd < -1) {
                zzi(-(jZzd + 2));
            }
            if (!this.zzl) {
                zzaes zzaesVarZze = this.zzd.zze();
                zzdd.zzb(zzaesVarZze);
                this.zzc.zzP(zzaesVarZze);
                this.zzb.zzl(zzaesVarZze.zza());
                this.zzl = true;
            }
            if (this.zzk <= 0 && !this.zza.zze(zzaduVar)) {
                this.zzh = 3;
                return -1;
            }
            this.zzk = 0L;
            zzen zzenVarZza = this.zza.zza();
            long jZza = zza(zzenVarZza);
            if (jZza >= 0) {
                long j2 = this.zzg;
                if (j2 + jZza >= this.zze) {
                    long jZzf2 = zzf(j2);
                    this.zzb.zzr(zzenVarZza, zzenVarZza.zzd());
                    this.zzb.zzt(jZzf2, 1, zzenVarZza.zzd(), 0, null);
                    this.zze = -1L;
                }
            }
            this.zzg += jZza;
        }
        return 0;
    }

    public final long zzf(long j) {
        return (j * 1000000) / ((long) this.zzi);
    }

    public final void zzh(zzadw zzadwVar, zzaez zzaezVar) {
        this.zzc = zzadwVar;
        this.zzb = zzaezVar;
        zzb(true);
    }

    public final void zzj(long j, long j2) {
        this.zza.zzc();
        if (j == 0) {
            zzb(!this.zzl);
            return;
        }
        if (this.zzh != 0) {
            long jZzg = zzg(j2);
            this.zze = jZzg;
            zzaka zzakaVar = this.zzd;
            String str = zzex.zza;
            zzakaVar.zzg(jZzg);
            this.zzh = 2;
        }
    }
}
