package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzfbo implements zzelf {
    public final /* synthetic */ zzfbq zza;

    public zzfbo(zzfbq zzfbqVar) {
        this.zza = zzfbqVar;
    }

    public final void zza() {
        zzfbq zzfbqVar = this.zza;
        synchronized (zzfbqVar) {
            zzfbqVar.zzd = null;
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfbq zzfbqVar = this.zza;
        zzdog zzdogVar = (zzdog) obj;
        synchronized (zzfbqVar) {
            zzfbqVar.zzd = zzdogVar;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdN)).booleanValue()) {
                zzdogVar.zzd().zza = zzfbqVar.zzc;
            }
            zzfbqVar.zzd.zzk();
        }
    }
}
