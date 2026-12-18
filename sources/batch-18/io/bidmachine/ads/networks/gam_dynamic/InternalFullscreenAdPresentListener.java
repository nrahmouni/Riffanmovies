package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface InternalFullscreenAdPresentListener extends InternalAdPresentListener {
    /* synthetic */ void onAdClicked();

    void onAdClosed();

    void onAdComplete();

    /* synthetic */ void onAdExpired();

    /* synthetic */ void onAdShowFailed(@NonNull BMError bMError);

    /* synthetic */ void onAdShown();
}
