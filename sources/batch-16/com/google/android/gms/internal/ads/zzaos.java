package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.math.RoundingMode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class zzaos implements zzaor {
    private final zzadw zza;
    private final zzaez zzb;
    private final zzaou zzc;
    private final zzz zzd;
    private final int zze;
    private long zzf;
    private int zzg;
    private long zzh;

    @Override // com.google.android.gms.internal.ads.zzaor
    public final void zza(int i, long j) {
        zzaox zzaoxVar = new zzaox(this.zzc, 1, i, j);
        this.zza.zzP(zzaoxVar);
        zzaez zzaezVar = this.zzb;
        zzaezVar.zzm(this.zzd);
        zzaezVar.zzl(zzaoxVar.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzaor
    public final void zzb(long j) {
        this.zzf = j;
        this.zzg = 0;
        this.zzh = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzaor
    public final boolean zzc(zzadu zzaduVar, long j) throws IOException {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.zzg) < (i2 = this.zze)) {
            int iZzf = this.zzb.zzf(zzaduVar, (int) Math.min(i2 - i, j2), true);
            if (iZzf == -1) {
                j2 = 0;
            } else {
                this.zzg += iZzf;
                j2 -= (long) iZzf;
            }
        }
        zzaou zzaouVar = this.zzc;
        int i3 = this.zzg;
        int i4 = zzaouVar.zzd;
        int i5 = i3 / i4;
        if (i5 > 0) {
            long jZzu = this.zzf + zzex.zzu(this.zzh, 1000000L, zzaouVar.zzc, RoundingMode.DOWN);
            int i6 = i5 * i4;
            int i7 = this.zzg - i6;
            this.zzb.zzt(jZzu, 1, i6, i7, null);
            this.zzh += (long) i5;
            this.zzg = i7;
        }
        return j2 <= 0;
    }

    public zzaos(zzadw zzadwVar, zzaez zzaezVar, zzaou zzaouVar, String str, int i) throws zzaz {
        this.zza = zzadwVar;
        this.zzb = zzaezVar;
        this.zzc = zzaouVar;
        int i2 = zzaouVar.zzb * zzaouVar.zze;
        int i3 = zzaouVar.zzd;
        int i4 = i2 / 8;
        if (i3 == i4) {
            int i5 = zzaouVar.zzc * i4;
            int i6 = i5 * 8;
            int iMax = Math.max(i4, i5 / 10);
            this.zze = iMax;
            zzx zzxVar = new zzx();
            zzxVar.zzG("audio/wav");
            zzxVar.zzah(str);
            zzxVar.zzC(i6);
            zzxVar.zzac(i6);
            zzxVar.zzX(iMax);
            zzxVar.zzD(zzaouVar.zzb);
            zzxVar.zzai(zzaouVar.zzc);
            zzxVar.zzab(i);
            this.zzd = zzxVar.zzan();
            return;
        }
        throw zzaz.zza("Expected block size: " + i4 + "; got: " + i3, null);
    }
}
