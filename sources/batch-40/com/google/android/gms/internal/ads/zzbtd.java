package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nativead.NativeAd;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbtd extends zzbia {
    private final NativeAd.OnNativeAdLoadedListener zza;

    public final void zze(zzbih zzbihVar) {
        this.zza.onNativeAdLoaded(new zzbsx(zzbihVar));
    }

    public zzbtd(NativeAd.OnNativeAdLoadedListener onNativeAdLoadedListener) {
        this.zza = onNativeAdLoadedListener;
    }
}
