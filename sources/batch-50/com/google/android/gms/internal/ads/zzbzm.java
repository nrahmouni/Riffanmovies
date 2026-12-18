package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzbzm extends com.google.android.gms.ads.internal.util.zzb {
    public final /* synthetic */ zzbzq zza;

    public zzbzm(zzbzq zzbzqVar) {
        this.zza = zzbzqVar;
    }

    public final void zza() {
        zzbzq zzbzqVar = this.zza;
        zzbdf zzbdfVar = new zzbdf(zzbzqVar.zze, zzbzqVar.zzf.afmaVersion);
        synchronized (zzbzqVar.zza) {
            try {
                com.google.android.gms.ads.internal.zzv.zze();
                zzbdi.zza(zzbzqVar.zzh, zzbdfVar);
            } catch (IllegalArgumentException e) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzk("Cannot config CSI reporter.", e);
            }
        }
    }
}
