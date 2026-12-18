package ed;

import androidx.annotation.NonNull;
import io.bidmachine.ads.networks.gam_dynamic.InternalAd;
import io.bidmachine.ads.networks.gam_dynamic.InternalFullscreenAdPresentListener;
import io.bidmachine.ads.networks.gam_dynamic.InternalRewardedAd;
import io.bidmachine.utils.BMError;

/* JADX INFO: compiled from: InternalRewardedAdListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface g0 extends c0<InternalRewardedAd>, InternalFullscreenAdPresentListener {
    /* synthetic */ void onAdClicked();

    /* synthetic */ void onAdClosed();

    /* synthetic */ void onAdComplete();

    /* synthetic */ void onAdExpired();

    /* synthetic */ void onAdLoadFailed(@NonNull BMError bMError);

    /* synthetic */ void onAdLoaded(@NonNull InternalAd internalAd);

    /* synthetic */ void onAdShowFailed(@NonNull BMError bMError);

    /* synthetic */ void onAdShown();
}
