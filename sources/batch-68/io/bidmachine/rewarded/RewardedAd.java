package io.bidmachine.rewarded;

import android.content.Context;
import androidx.annotation.NonNull;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.AdsType;
import io.bidmachine.ContextProvider;
import io.bidmachine.FullScreenAd;
import io.bidmachine.FullScreenAdObject;
import io.bidmachine.NetworkAdapter;
import io.bidmachine.models.AdObjectParams;
import io.bidmachine.unified.UnifiedFullscreenAd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class RewardedAd extends FullScreenAd<RewardedAd, RewardedRequest, FullScreenAdObject<RewardedRequest>, RewardedListener> {
    public RewardedAd(@NonNull Context context) {
        super(context, AdsType.Rewarded);
    }

    public FullScreenAdObject<RewardedRequest> createAdObject(@NonNull ContextProvider contextProvider, @NonNull RewardedRequest rewardedRequest, @NonNull NetworkAdapter networkAdapter, @NonNull AdObjectParams adObjectParams, @NonNull AdProcessCallback adProcessCallback) {
        UnifiedFullscreenAd unifiedFullscreenAdCreateRewarded = networkAdapter.createRewarded();
        if (unifiedFullscreenAdCreateRewarded == null) {
            return null;
        }
        return new FullScreenAdObject<>(contextProvider, adProcessCallback, rewardedRequest, adObjectParams, unifiedFullscreenAdCreateRewarded);
    }
}
