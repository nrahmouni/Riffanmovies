package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzbjr implements zzgcx {
    public final /* synthetic */ zzcfe zza;

    public zzbjr(zzcfe zzcfeVar) {
        this.zza = zzcfeVar;
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        String str = (String) obj;
        zzcfe zzcfeVar = this.zza;
        new com.google.android.gms.ads.internal.util.zzbw(zzcfeVar.getContext(), zzcfeVar.zzm().afmaVersion, str, null, zzcfeVar.zzD() != null ? zzcfeVar.zzD().zzax : null).zzb();
    }

    public final void zza(Throwable th) {
        com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "DefaultGmsgHandlers.attributionReportingManager");
    }
}
