package io.bidmachine.unified;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.nativead.NativeNetworkAdapter;
import io.bidmachine.utils.BMError;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface UnifiedNativeAdCallback extends UnifiedAdCallback {
    /* synthetic */ void onAdClicked();

    /* synthetic */ void onAdExpired();

    /* synthetic */ void onAdLoadFailed(@NonNull BMError bMError);

    void onAdLoaded(@NonNull NativeNetworkAdapter nativeNetworkAdapter);

    /* synthetic */ void onAdShowFailed(@NonNull BMError bMError);

    /* synthetic */ void onAdShown();

    /* synthetic */ void onBrokenCreativeEvent(@Nullable Map<String, Object> map);

    /* synthetic */ void setVisibilitySource(@NonNull VisibilitySource visibilitySource);
}
