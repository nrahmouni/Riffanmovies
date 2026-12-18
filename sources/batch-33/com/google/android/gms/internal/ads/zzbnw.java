package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzbnw implements zzcak {
    public final /* synthetic */ zzbof zza;
    public final /* synthetic */ zzfhb zzb;
    public final /* synthetic */ zzbog zzc;

    public zzbnw(zzbog zzbogVar, zzbof zzbofVar, zzfhb zzfhbVar) {
        this.zza = zzbofVar;
        this.zzb = zzfhbVar;
        this.zzc = zzbogVar;
    }

    public final void zza() {
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (failure): Trying to acquire lock");
        zzbog zzbogVar = this.zzc;
        synchronized (zzbogVar.zza) {
            com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (failure): Lock acquired");
            zzbogVar.zzi = 1;
            com.google.android.gms.ads.internal.util.zze.zza("Failed loading new engine. Marking new engine destroyable.");
            this.zza.zzb();
            if (((Boolean) zzbev.zzd.zze()).booleanValue() && zzbogVar.zze != null) {
                zzfhp zzfhpVar = zzbogVar.zze;
                zzfhb zzfhbVar = this.zzb;
                zzfhbVar.zzc("Failed loading new engine");
                zzfhbVar.zzg(false);
                zzfhpVar.zzc(zzfhbVar.zzm());
            }
        }
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (failure): Lock released");
    }
}
