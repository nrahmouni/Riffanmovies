package io.bidmachine.rendering.ad;

import androidx.annotation.NonNull;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface AdListener<Ad> {
    void onAdAppeared(@NonNull Ad ad);

    void onAdClicked(@NonNull Ad ad);

    void onAdDisappeared(@NonNull Ad ad);

    void onAdExpired(@NonNull Ad ad);

    void onAdFailToLoad(@NonNull Ad ad, @NonNull Error error);

    void onAdFailToShow(@NonNull Ad ad, @NonNull Error error);

    void onAdFinished(@NonNull Ad ad);

    void onAdLoaded(@NonNull Ad ad);

    void onAdShown(@NonNull Ad ad);

    void onBrokenCreativeEvent(@NonNull Ad ad, @NonNull BrokenCreativeEvent brokenCreativeEvent);

    void onOpenPrivacySheet(@NonNull Ad ad, @NonNull PrivacySheetParams privacySheetParams);
}
