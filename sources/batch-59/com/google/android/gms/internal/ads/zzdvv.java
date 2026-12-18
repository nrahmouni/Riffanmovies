package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzdvv extends AdListener {
    public final /* synthetic */ String zza;
    public final /* synthetic */ zzdvy zzb;

    public zzdvv(zzdvy zzdvyVar, String str) {
        this.zza = str;
        this.zzb = zzdvyVar;
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        zzdvy.zzd(this.zzb, zzdvy.zzc(loadAdError), this.zza);
    }
}
