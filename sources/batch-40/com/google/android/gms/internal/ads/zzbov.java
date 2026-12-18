package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzbov implements zzcam {
    public final /* synthetic */ zzboa zza;
    public final /* synthetic */ Object zzb;
    public final /* synthetic */ zzcai zzc;
    public final /* synthetic */ zzboy zzd;

    public zzbov(zzboy zzboyVar, zzboa zzboaVar, Object obj, zzcai zzcaiVar) {
        this.zza = zzboaVar;
        this.zzb = obj;
        this.zzc = zzcaiVar;
        this.zzd = zzboyVar;
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        com.google.android.gms.ads.internal.util.zze.zza("callJs > getEngine: Promise fulfilled");
        Object obj2 = this.zzb;
        zzcai zzcaiVar = this.zzc;
        zzboy.zzd(this.zzd, this.zza, (zzboh) obj, obj2, zzcaiVar);
    }
}
