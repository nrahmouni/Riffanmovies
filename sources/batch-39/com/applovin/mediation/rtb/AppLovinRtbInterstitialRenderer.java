package com.applovin.mediation.rtb;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinSdk;
import com.google.ads.mediation.applovin.a;
import com.google.ads.mediation.applovin.d;
import com.google.ads.mediation.applovin.e;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AppLovinRtbInterstitialRenderer extends e {

    @Nullable
    private AppLovinInterstitialAdDialog interstitialAd;
    private final AppLovinSdk sdk;

    public void loadAd() {
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogD = ((e) this).appLovinAdFactory.d(this.sdk, ((e) this).interstitialAdConfiguration.getContext());
        this.interstitialAd = appLovinInterstitialAdDialogD;
        appLovinInterstitialAdDialogD.setAdDisplayListener(this);
        this.interstitialAd.setAdClickListener(this);
        this.interstitialAd.setAdVideoPlaybackListener(this);
        this.interstitialAd.setExtraInfo("google_watermark", ((e) this).interstitialAdConfiguration.getWatermark());
        this.sdk.getAdService().loadNextAdForAdToken(((e) this).interstitialAdConfiguration.getBidResponse(), this);
    }

    public void showAd(@NonNull Context context) {
        this.sdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(((e) this).interstitialAdConfiguration.getMediationExtras()));
        this.interstitialAd.showAndRender(((e) this).appLovinInterstitialAd);
    }

    public AppLovinRtbInterstitialRenderer(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback, @NonNull d dVar, @NonNull a aVar) {
        super(mediationInterstitialAdConfiguration, mediationAdLoadCallback, dVar, aVar);
        this.sdk = dVar.c(mediationInterstitialAdConfiguration.getContext());
    }
}
