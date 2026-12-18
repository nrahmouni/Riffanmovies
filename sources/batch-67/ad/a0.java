package ad;

import androidx.annotation.NonNull;
import io.bidmachine.ads.networks.gam.InternalGAMAd;
import io.bidmachine.ads.networks.gam.InternalGAMFullscreenAdPresentListener;
import io.bidmachine.ads.networks.gam.InternalGAMInterstitialAd;
import io.bidmachine.utils.BMError;

/* JADX INFO: compiled from: InternalGAMInterstitialAdListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface a0 extends x<InternalGAMInterstitialAd>, InternalGAMFullscreenAdPresentListener {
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
