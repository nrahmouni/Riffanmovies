package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzbsy extends zzbhq {
    public final /* synthetic */ zzbtb zza;

    public /* synthetic */ zzbsy(zzbtb zzbtbVar, zzbta zzbtaVar) {
        this.zza = zzbtbVar;
    }

    public final void zze(zzbhh zzbhhVar, String str) {
        zzbtb zzbtbVar = this.zza;
        if (zzbtbVar.zzb == null) {
            return;
        }
        zzbtbVar.zzb.onCustomClick(zzbtbVar.zzf(zzbhhVar), str);
    }
}
