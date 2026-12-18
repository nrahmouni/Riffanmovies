package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class zzafi implements zzaes {
    public final /* synthetic */ zzafl zza;
    private final long zzb;

    public zzafi(zzafl zzaflVar, long j) {
        this.zza = zzaflVar;
        this.zzb = j;
    }

    @Override // com.google.android.gms.internal.ads.zzaes
    public final long zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzaes
    public final boolean zzh() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzaes
    public final zzaeq zzg(long j) {
        zzafl zzaflVar = this.zza;
        zzaeq zzaeqVarZza = zzaflVar.zzi[0].zza(j);
        for (int i = 1; i < zzaflVar.zzi.length; i++) {
            zzaeq zzaeqVarZza2 = zzaflVar.zzi[i].zza(j);
            if (zzaeqVarZza2.zza.zzc < zzaeqVarZza.zza.zzc) {
                zzaeqVarZza = zzaeqVarZza2;
            }
        }
        return zzaeqVarZza;
    }
}
