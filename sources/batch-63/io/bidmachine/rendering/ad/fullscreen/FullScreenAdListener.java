package io.bidmachine.rendering.ad.fullscreen;

import androidx.annotation.NonNull;
import io.bidmachine.rendering.ad.AdListener;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface FullScreenAdListener extends AdListener<FullScreenAd> {
    /* synthetic */ void onAdAppeared(@NonNull Object obj);

    /* synthetic */ void onAdClicked(@NonNull Object obj);

    /* synthetic */ void onAdDisappeared(@NonNull Object obj);

    /* synthetic */ void onAdExpired(@NonNull Object obj);

    /* synthetic */ void onAdFailToLoad(@NonNull Object obj, @NonNull Error error);

    /* synthetic */ void onAdFailToShow(@NonNull Object obj, @NonNull Error error);

    /* synthetic */ void onAdFinished(@NonNull Object obj);

    /* synthetic */ void onAdLoaded(@NonNull Object obj);

    /* synthetic */ void onAdShown(@NonNull Object obj);

    /* synthetic */ void onBrokenCreativeEvent(@NonNull Object obj, @NonNull BrokenCreativeEvent brokenCreativeEvent);

    /* synthetic */ void onOpenPrivacySheet(@NonNull Object obj, @NonNull PrivacySheetParams privacySheetParams);
}
