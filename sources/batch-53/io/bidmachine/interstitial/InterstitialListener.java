package io.bidmachine.interstitial;

import androidx.annotation.NonNull;
import io.bidmachine.AdFullScreenListener;
import io.bidmachine.AdListener;
import io.bidmachine.IAd;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface InterstitialListener extends AdListener<InterstitialAd>, AdFullScreenListener<InterstitialAd> {
    /* synthetic */ void onAdClicked(@NonNull IAd iAd);

    /* synthetic */ void onAdClosed(@NonNull IAd iAd, boolean z);

    /* synthetic */ void onAdExpired(@NonNull IAd iAd);

    /* synthetic */ void onAdImpression(@NonNull IAd iAd);

    /* synthetic */ void onAdLoadFailed(@NonNull IAd iAd, @NonNull BMError bMError);

    /* synthetic */ void onAdLoaded(@NonNull IAd iAd);

    /* synthetic */ void onAdShowFailed(@NonNull IAd iAd, @NonNull BMError bMError);
}
