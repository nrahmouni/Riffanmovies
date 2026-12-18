package ad;

import androidx.annotation.NonNull;
import io.bidmachine.ads.networks.gam.InternalGAMAd;
import io.bidmachine.ads.networks.gam.InternalGAMFullscreenAdPresentListener;
import io.bidmachine.ads.networks.gam.InternalGAMRewardedAd;
import io.bidmachine.utils.BMError;

/* JADX INFO: compiled from: InternalGAMRewardedAdListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface b0 extends x<InternalGAMRewardedAd>, InternalGAMFullscreenAdPresentListener {
    /* synthetic */ void onAdClicked();

    /* synthetic */ void onAdClosed();

    /* synthetic */ void onAdComplete();

    /* synthetic */ void onAdExpired();

    @Override // ad.x
    /* synthetic */ void onAdLoadFailed(@NonNull BMError bMError);

    @Override // ad.x, ad.y
    /* synthetic */ void onAdLoaded(@NonNull InternalGAMAd internalGAMAd);

    /* synthetic */ void onAdShowFailed(@NonNull BMError bMError);

    /* synthetic */ void onAdShown();
}
