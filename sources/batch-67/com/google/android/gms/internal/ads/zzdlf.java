package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
final class zzdlf implements zzgcx {
    public final /* synthetic */ zzdrk zza;
    public final /* synthetic */ zzdlg zzb;

    public zzdlf(zzdlg zzdlgVar, zzdrk zzdrkVar) {
        this.zza = zzdrkVar;
        this.zzb = zzdlgVar;
    }

    public final void zza(Throwable th) {
    }

    public final void zzb(Object obj) {
        this.zzb.zzd.zza().putLong(this.zza.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
    }
}
