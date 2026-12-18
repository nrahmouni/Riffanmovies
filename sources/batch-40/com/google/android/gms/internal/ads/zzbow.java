package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzbow implements zzcak {
    public final /* synthetic */ zzcai zza;
    public final /* synthetic */ zzboa zzb;

    public zzbow(zzboy zzboyVar, zzcai zzcaiVar, zzboa zzboaVar) {
        this.zza = zzcaiVar;
        this.zzb = zzboaVar;
    }

    public final void zza() {
        com.google.android.gms.ads.internal.util.zze.zza("callJs > getEngine: Promise rejected");
        this.zza.zzd(new zzboj("Unable to obtain a JavascriptEngine."));
        this.zzb.zzb();
    }
}
