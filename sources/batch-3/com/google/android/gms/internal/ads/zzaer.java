package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class zzaer implements zzaes {
    private final long zza;
    private final zzaeq zzb;

    @Override // com.google.android.gms.internal.ads.zzaes
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzaes
    public final zzaeq zzg(long j) {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzaes
    public final boolean zzh() {
        return false;
    }

    public zzaer(long j, long j2) {
        zzaet zzaetVar;
        this.zza = j;
        if (j2 == 0) {
            zzaetVar = zzaet.zza;
        } else {
            zzaetVar = new zzaet(0L, j2);
        }
        this.zzb = new zzaeq(zzaetVar, zzaetVar);
    }
}
