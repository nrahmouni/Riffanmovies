package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzaec implements zzaes {
    private final zzaee zza;
    private final long zzb;

    public zzaec(zzaee zzaeeVar, long j) {
        this.zza = zzaeeVar;
        this.zzb = j;
    }

    public final boolean zzh() {
        return true;
    }

    private final zzaet zzb(long j, long j2) {
        return new zzaet((j * 1000000) / ((long) this.zza.zze), this.zzb + j2);
    }

    public final long zza() {
        return this.zza.zza();
    }

    public final zzaeq zzg(long j) {
        zzaee zzaeeVar = this.zza;
        zzaed zzaedVar = zzaeeVar.zzk;
        zzdd.zzb(zzaedVar);
        long[] jArr = zzaedVar.zza;
        long[] jArr2 = zzaedVar.zzb;
        int iZzd = zzex.zzd(jArr, zzaeeVar.zzb(j), true, false);
        zzaet zzaetVarZzb = zzb(iZzd == -1 ? 0L : jArr[iZzd], iZzd != -1 ? jArr2[iZzd] : 0L);
        if (zzaetVarZzb.zzb == j || iZzd == jArr.length - 1) {
            return new zzaeq(zzaetVarZzb, zzaetVarZzb);
        }
        int i = iZzd + 1;
        return new zzaeq(zzaetVarZzb, zzb(jArr[i], jArr2[i]));
    }
}
