package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface InternalAdListener {
    void onAdDestroyed(@NonNull InternalAd internalAd, boolean z);

    void onAdExpired(@NonNull InternalAd internalAd);

    void onAdShown(@NonNull InternalAd internalAd);

    void onPaidEvent(@NonNull InternalAd internalAd);
}
