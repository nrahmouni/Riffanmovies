package ad;

import androidx.annotation.NonNull;
import io.bidmachine.ads.networks.gam.InternalGAMAd;
import io.bidmachine.ads.networks.gam.InternalGAMAdPresentListener;
import io.bidmachine.ads.networks.gam.InternalGAMBannerAd;
import io.bidmachine.utils.BMError;

/* JADX INFO: compiled from: InternalGAMBannerAdListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface y extends x<InternalGAMBannerAd>, InternalGAMAdPresentListener {
    /* synthetic */ void onAdClicked();

    /* synthetic */ void onAdExpired();

    @Override // ad.x
    /* synthetic */ void onAdLoadFailed(@NonNull BMError bMError);

    @Override // 
    /* synthetic */ void onAdLoaded(@NonNull InternalGAMAd internalGAMAd);

    /* synthetic */ void onAdShowFailed(@NonNull BMError bMError);

    /* synthetic */ void onAdShown();
}
