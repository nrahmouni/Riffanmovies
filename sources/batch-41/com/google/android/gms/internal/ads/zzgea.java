package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzgea extends zzgdj {
    public final /* synthetic */ zzgec zza;
    private final zzgch zzb;

    public zzgea(zzgec zzgecVar, zzgch zzgchVar) {
        this.zza = zzgecVar;
        this.zzb = zzgchVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final /* bridge */ /* synthetic */ Object zza() throws Exception {
        zzgch zzgchVar = this.zzb;
        o5.i iVarZza = zzgchVar.zza();
        zzfve.zzd(iVarZza, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgchVar);
        return iVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final String zzb() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final void zzd(Throwable th) {
        this.zza.zzd(th);
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final /* synthetic */ void zze(Object obj) {
        this.zza.zzn((o5.i) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final boolean zzg() {
        return this.zza.isDone();
    }
}
