package io.bidmachine.banner;

import androidx.annotation.NonNull;
import io.bidmachine.AdListener;
import io.bidmachine.IAd;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface BannerListener extends AdListener<BannerView> {
    /* synthetic */ void onAdClicked(@NonNull IAd iAd);

    /* synthetic */ void onAdExpired(@NonNull IAd iAd);

    /* synthetic */ void onAdImpression(@NonNull IAd iAd);

    /* synthetic */ void onAdLoadFailed(@NonNull IAd iAd, @NonNull BMError bMError);

    /* synthetic */ void onAdLoaded(@NonNull IAd iAd);

    /* synthetic */ void onAdShowFailed(@NonNull IAd iAd, @NonNull BMError bMError);
}
