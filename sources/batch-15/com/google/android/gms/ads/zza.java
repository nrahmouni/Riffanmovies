package com.google.android.gms.ads;

import com.google.android.gms.ads.internal.client.zzek;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class zza implements Runnable {
    public final /* synthetic */ AdLoader zza;
    public final /* synthetic */ zzek zzb;

    public /* synthetic */ zza(AdLoader adLoader, zzek zzekVar) {
        this.zza = adLoader;
        this.zzb = zzekVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdLoader.zza(this.zza, this.zzb);
    }
}
