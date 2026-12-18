package com.google.android.gms.internal.ads;

import java.math.BigInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzajs implements zzaes {
    public final /* synthetic */ zzaju zza;

    public /* synthetic */ zzajs(zzaju zzajuVar, zzajt zzajtVar) {
        this.zza = zzajuVar;
    }

    public final boolean zzh() {
        return true;
    }

    public final long zza() {
        zzaju zzajuVar = this.zza;
        return zzajuVar.zzd.zzf(zzajuVar.zzf);
    }

    public final zzaeq zzg(long j) {
        zzaju zzajuVar = this.zza;
        long jLongValue = zzajuVar.zzb + BigInteger.valueOf(zzajuVar.zzd.zzg(j)).multiply(BigInteger.valueOf(zzajuVar.zzc - zzajuVar.zzb)).divide(BigInteger.valueOf(zzajuVar.zzf)).longValue();
        long j2 = zzajuVar.zzb;
        long j3 = zzajuVar.zzc - 1;
        String str = zzex.zza;
        zzaet zzaetVar = new zzaet(j, Math.max(j2, Math.min(jLongValue - 30000, j3)));
        return new zzaeq(zzaetVar, zzaetVar);
    }
}
