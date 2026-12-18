package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzfks implements Runnable {
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zze zza;
    public final /* synthetic */ zzfkv zzb;

    public zzfks(zzfkv zzfkvVar, com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zza = zzeVar;
        this.zzb = zzfkvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzJ(this.zza);
    }
}
