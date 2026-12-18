package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzgbm extends zzgbo {
    @Override // com.google.android.gms.internal.ads.zzgbo
    public final /* bridge */ /* synthetic */ Object zze(Object obj, Throwable th) throws Exception {
        zzgci zzgciVar = (zzgci) obj;
        o5.i iVarZza = zzgciVar.zza(th);
        zzfve.zzd(iVarZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgciVar);
        return iVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final /* synthetic */ void zzf(Object obj) {
        zzn((o5.i) obj);
    }

    public zzgbm(o5.i iVar, Class cls, zzgci zzgciVar) {
        super(iVar, cls, zzgciVar);
    }
}
