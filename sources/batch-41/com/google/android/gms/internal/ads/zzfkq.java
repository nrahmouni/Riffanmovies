package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzfkq implements Runnable {
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zzea zza;
    public final /* synthetic */ zzfkv zzb;

    public zzfkq(zzfkv zzfkvVar, com.google.android.gms.ads.internal.client.zzea zzeaVar) {
        this.zza = zzeaVar;
        this.zzb = zzfkvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfkv.zzr(this.zzb, this.zza);
    }
}
