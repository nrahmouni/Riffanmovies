package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzaek implements zzaes {
    private final zzeb zza;
    private final zzeb zzb;
    private long zzc;

    public final long zza() {
        return this.zzc;
    }

    public final boolean zzh() {
        return this.zzb.zza() > 0;
    }

    public final zzaeq zzg(long j) {
        zzeb zzebVar = this.zzb;
        if (zzebVar.zza() == 0) {
            zzaet zzaetVar = zzaet.zza;
            return new zzaeq(zzaetVar, zzaetVar);
        }
        int iZzb = zzex.zzb(zzebVar, j, true, true);
        long jZzb = zzebVar.zzb(iZzb);
        zzeb zzebVar2 = this.zza;
        zzaet zzaetVar2 = new zzaet(jZzb, zzebVar2.zzb(iZzb));
        if (zzaetVar2.zzb == j || iZzb == zzebVar.zza() - 1) {
            return new zzaeq(zzaetVar2, zzaetVar2);
        }
        int i = iZzb + 1;
        return new zzaeq(zzaetVar2, new zzaet(zzebVar.zzb(i), zzebVar2.zzb(i)));
    }

    public zzaek(long[] jArr, long[] jArr2, long j) {
        boolean z;
        int length = jArr.length;
        int length2 = jArr2.length;
        if (length == length2) {
            z = true;
        } else {
            z = false;
        }
        zzdd.zzd(z);
        if (length2 > 0 && jArr2[0] > 0) {
            int i = length2 + 1;
            zzeb zzebVar = new zzeb(i);
            this.zza = zzebVar;
            zzeb zzebVar2 = new zzeb(i);
            this.zzb = zzebVar2;
            zzebVar.zzc(0L);
            zzebVar2.zzc(0L);
        } else {
            this.zza = new zzeb(length2);
            this.zzb = new zzeb(length2);
        }
        this.zza.zzd(jArr);
        this.zzb.zzd(jArr2);
        this.zzc = j;
    }
}
