package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzbnv implements zzcam {
    public final /* synthetic */ zzbof zza;
    public final /* synthetic */ zzfhb zzb;
    public final /* synthetic */ zzbog zzc;

    public zzbnv(zzbog zzbogVar, zzbof zzbofVar, zzfhb zzfhbVar) {
        this.zza = zzbofVar;
        this.zzb = zzfhbVar;
        this.zzc = zzbogVar;
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (success): Trying to acquire lock");
        zzbog zzbogVar = this.zzc;
        synchronized (zzbogVar.zza) {
            com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (success): Lock acquired");
            zzbogVar.zzi = 0;
            if (zzbogVar.zzh != null && this.zza != zzbogVar.zzh) {
                com.google.android.gms.ads.internal.util.zze.zza("New JS engine is loaded, marking previous one as destroyable.");
                zzbogVar.zzh.zzb();
            }
            zzbogVar.zzh = this.zza;
            if (((Boolean) zzbev.zzd.zze()).booleanValue() && zzbogVar.zze != null) {
                zzfhp zzfhpVar = zzbogVar.zze;
                zzfhb zzfhbVar = this.zzb;
                zzfhbVar.zzg(true);
                zzfhpVar.zzc(zzfhbVar.zzm());
            }
        }
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (success): Lock released");
    }
}
