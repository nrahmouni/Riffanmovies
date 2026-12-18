package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzbnr implements zzbkd {
    public final /* synthetic */ long zza;
    public final /* synthetic */ zzbof zzb;
    public final /* synthetic */ zzbnb zzc;
    public final /* synthetic */ zzbog zzd;

    public zzbnr(zzbog zzbogVar, long j, zzbof zzbofVar, zzbnb zzbnbVar) {
        this.zza = j;
        this.zzb = zzbofVar;
        this.zzc = zzbnbVar;
        this.zzd = zzbogVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        com.google.android.gms.ads.internal.util.zze.zza("onGmsg /jsLoaded. JsLoaded latency is " + (com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() - this.zza) + " ms.");
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /jsLoaded handler: Trying to acquire lock");
        zzbog zzbogVar = this.zzd;
        synchronized (zzbogVar.zza) {
            com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /jsLoaded handler: Lock acquired");
            zzbof zzbofVar = this.zzb;
            if (zzbofVar.zze() != -1 && zzbofVar.zze() != 1) {
                zzbogVar.zzi = 0;
                zzbnb zzbnbVar = this.zzc;
                zzbnbVar.zzq("/log", zzbkc.zzg);
                zzbnbVar.zzq("/result", zzbkc.zzo);
                zzbofVar.zzi(zzbnbVar);
                zzbogVar.zzh = zzbofVar;
                com.google.android.gms.ads.internal.util.zze.zza("Successfully loaded JS Engine.");
                com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /jsLoaded handler: Lock released");
                return;
            }
            com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /jsLoaded handler: Lock released, the promise is already settled");
        }
    }
}
