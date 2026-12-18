package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
final class zzdlu implements zzgcx {
    public final /* synthetic */ zzcai zza;

    public zzdlu(zzdlv zzdlvVar, zzcai zzcaiVar) {
        this.zza = zzcaiVar;
    }

    public final void zza(Throwable th) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzg("Failed to load media data due to video view load failure.");
        this.zza.zzd(th);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.zzdlt] */
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcfe zzcfeVar = (zzcfe) obj;
        if (zzcfeVar == null) {
            this.zza.zzd(new zzegx(1, "Missing webview from video view future."));
            return;
        }
        final zzcai zzcaiVar = this.zza;
        zzcfeVar.zzag("/video", new zzccx(new Object() { // from class: com.google.android.gms.internal.ads.zzdlt
        }));
        zzcfeVar.zzaa();
    }
}
