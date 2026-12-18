package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzbil extends zzbhq {
    public final /* synthetic */ zzbio zza;

    public /* synthetic */ zzbil(zzbio zzbioVar, zzbin zzbinVar) {
        this.zza = zzbioVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbhr
    public final void zze(zzbhh zzbhhVar, String str) {
        zzbio zzbioVar = this.zza;
        if (zzbioVar.zzb == null) {
            return;
        }
        zzbioVar.zzb.zzb(zzbioVar.zzf(zzbhhVar), str);
    }
}
