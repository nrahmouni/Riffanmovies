package io.bidmachine.rewarded;

import androidx.annotation.NonNull;
import io.bidmachine.AdFullScreenListener;
import io.bidmachine.AdListener;
import io.bidmachine.AdRewardedListener;
import io.bidmachine.IAd;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface RewardedListener extends AdListener<RewardedAd>, AdFullScreenListener<RewardedAd>, AdRewardedListener<RewardedAd> {
    /* synthetic */ void onAdClicked(@NonNull IAd iAd);

    /* synthetic */ void onAdClosed(@NonNull IAd iAd, boolean z);

    /* synthetic */ void onAdExpired(@NonNull IAd iAd);

    /* synthetic */ void onAdImpression(@NonNull IAd iAd);

    /* synthetic */ void onAdLoadFailed(@NonNull IAd iAd, @NonNull BMError bMError);

    /* synthetic */ void onAdLoaded(@NonNull IAd iAd);

    @Override // io.bidmachine.AdRewardedListener
    /* synthetic */ void onAdRewarded(@NonNull IAd iAd);

    /* synthetic */ void onAdShowFailed(@NonNull IAd iAd, @NonNull BMError bMError);
}
