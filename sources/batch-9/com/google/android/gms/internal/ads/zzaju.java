package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzaju implements zzaka {
    private final zzajz zza;
    private final long zzb;
    private final long zzc;
    private final zzakf zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    @Override // com.google.android.gms.internal.ads.zzaka
    @Nullable
    public final /* bridge */ /* synthetic */ zzaes zze() {
        zzajt zzajtVar = null;
        if (this.zzf != 0) {
            return new zzajs(this, zzajtVar);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e */
    @Override // com.google.android.gms.internal.ads.zzaka
    public final long zzd(zzadu zzaduVar) throws IOException {
        long jMax;
        int i = this.zze;
        if (i == 0) {
            long jZzf = zzaduVar.zzf();
            this.zzg = jZzf;
            this.zze = 1;
            long j = this.zzc - 65307;
            if (j > jZzf) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long j2 = this.zzi;
                long j3 = this.zzj;
                if (j2 == j3) {
                    jMax = -1;
                } else {
                    long jZzf2 = zzaduVar.zzf();
                    zzajz zzajzVar = this.zza;
                    if (zzajzVar.zzc(zzaduVar, j3)) {
                        zzajzVar.zzb(zzaduVar, false);
                        zzaduVar.zzj();
                        long j4 = this.zzh;
                        long j5 = zzajzVar.zzb;
                        long j6 = j4 - j5;
                        int i2 = zzajzVar.zzd + zzajzVar.zze;
                        if (j6 < 0 || j6 >= 72000) {
                            if (j6 < 0) {
                                this.zzj = jZzf2;
                                this.zzl = j5;
                            } else {
                                this.zzi = ((long) i2) + zzaduVar.zzf();
                                this.zzk = j5;
                            }
                            long j7 = this.zzj;
                            long j8 = this.zzi;
                            long j9 = j7 - j8;
                            if (j9 < 100000) {
                                this.zzj = j8;
                                jMax = j8;
                            } else {
                                long j10 = i2;
                                long j11 = j6 <= 0 ? 2L : 1L;
                                String str = zzex.zza;
                                jMax = Math.max(j8, Math.min((zzaduVar.zzf() - (j10 * j11)) + ((j6 * j9) / (this.zzl - this.zzk)), j7 - 1));
                            }
                        } else {
                            jMax = -1;
                        }
                    } else {
                        jMax = this.zzi;
                        if (jMax == jZzf2) {
                            throw new IOException("No ogg page can be found.");
                        }
                    }
                }
                if (jMax != -1) {
                    return jMax;
                }
                this.zze = 3;
            } else if (i != 3) {
                return -1L;
            }
            while (true) {
                zzajz zzajzVar2 = this.zza;
                zzajzVar2.zzc(zzaduVar, -1L);
                zzajzVar2.zzb(zzaduVar, false);
                if (zzajzVar2.zzb > this.zzh) {
                    zzaduVar.zzj();
                    this.zze = 4;
                    return -(this.zzk + 2);
                }
                zzaduVar.zzk(zzajzVar2.zzd + zzajzVar2.zze);
                this.zzi = zzaduVar.zzf();
                this.zzk = zzajzVar2.zzb;
            }
        }
        zzajz zzajzVar3 = this.zza;
        zzajzVar3.zza();
        if (!zzajzVar3.zzc(zzaduVar, -1L)) {
            throw new EOFException();
        }
        zzajzVar3.zzb(zzaduVar, false);
        zzaduVar.zzk(zzajzVar3.zzd + zzajzVar3.zze);
        long j12 = zzajzVar3.zzb;
        while ((zzajzVar3.zza & 4) != 4 && zzajzVar3.zzc(zzaduVar, -1L) && zzaduVar.zzf() < this.zzc && zzajzVar3.zzb(zzaduVar, true) && zzadx.zze(zzaduVar, zzajzVar3.zzd + zzajzVar3.zze)) {
            j12 = zzajzVar3.zzb;
        }
        this.zzf = j12;
        this.zze = 4;
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzaka
    public final void zzg(long j) {
        long j2 = this.zzf - 1;
        String str = zzex.zza;
        this.zzh = Math.max(0L, Math.min(j, j2));
        this.zze = 2;
        this.zzi = this.zzb;
        this.zzj = this.zzc;
        this.zzk = 0L;
        this.zzl = this.zzf;
    }

    public zzaju(zzakf zzakfVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        zzdd.zzd(z2);
        this.zzd = zzakfVar;
        this.zzb = j;
        this.zzc = j2;
        if (j3 != j2 - j && !z) {
            this.zze = 0;
        } else {
            this.zzf = j4;
            this.zze = 4;
        }
        this.zza = new zzajz();
    }
}
