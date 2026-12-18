package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.ads.mediation.unity.UnityMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;

/* JADX INFO: compiled from: AppLovinBannerAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class c implements MediationBannerAd, AppLovinAdLoadListener, AppLovinAdDisplayListener, AppLovinAdClickListener, AppLovinAdViewEventListener {
    public static final String j = "c";
    public b a;
    public AppLovinSdk b;
    public Context c;
    public String d;
    public final d e;
    public final com.google.ads.mediation.applovin.a f;
    public final MediationBannerAdConfiguration g;
    public final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> h;
    public MediationBannerAdCallback i;

    /* JADX INFO: compiled from: AppLovinBannerAd.java */
    public class a implements d.b {
        public final /* synthetic */ Bundle a;
        public final /* synthetic */ AppLovinAdSize b;

        public a(Bundle bundle, AppLovinAdSize appLovinAdSize) {
            this.a = bundle;
            this.b = appLovinAdSize;
        }

        @Override // com.google.ads.mediation.applovin.d.b
        public void onInitializeSuccess() {
            c cVar = c.this;
            cVar.b = cVar.e.c(c.this.c);
            c.this.d = AppLovinUtils.retrieveZoneId(this.a);
            Log.d(c.j, "Requesting banner of size " + this.b + " for zone: " + c.this.d);
            c cVar2 = c.this;
            cVar2.a = cVar2.f.a(c.this.b, this.b, c.this.c);
            c.this.a.e(c.this);
            c.this.a.d(c.this);
            c.this.a.f(c.this);
            if (TextUtils.isEmpty(c.this.d)) {
                c.this.b.getAdService().loadNextAd(this.b, c.this);
            } else {
                c.this.b.getAdService().loadNextAdForZoneId(c.this.d, c.this);
            }
        }
    }

    public static c l(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback, @NonNull d dVar, @NonNull com.google.ads.mediation.applovin.a aVar) {
        return new c(mediationBannerAdConfiguration, mediationAdLoadCallback, dVar, aVar);
    }

    public void adClicked(AppLovinAd appLovinAd) {
        Log.d(j, "Banner clicked.");
        MediationBannerAdCallback mediationBannerAdCallback = this.i;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
        }
    }

    public void adClosedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        Log.d(j, "Banner closed fullscreen.");
        MediationBannerAdCallback mediationBannerAdCallback = this.i;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdClosed();
        }
    }

    public void adDisplayed(AppLovinAd appLovinAd) {
        Log.d(j, "Banner displayed.");
        MediationBannerAdCallback mediationBannerAdCallback = this.i;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdOpened();
        }
    }

    public void adFailedToDisplay(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
        Log.w(j, "Banner failed to display: " + appLovinAdViewDisplayErrorCode);
    }

    public void adHidden(AppLovinAd appLovinAd) {
        Log.d(j, "Banner dismissed.");
    }

    public void adLeftApplication(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        Log.d(j, "Banner left application.");
        MediationBannerAdCallback mediationBannerAdCallback = this.i;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdLeftApplication();
        }
    }

    public void adOpenedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        Log.d(j, "Banner opened fullscreen.");
        MediationBannerAdCallback mediationBannerAdCallback = this.i;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdOpened();
        }
    }

    public void adReceived(AppLovinAd appLovinAd) {
        Log.d(j, "Banner did load ad for zone: " + this.d);
        this.a.c(appLovinAd);
        this.i = (MediationBannerAdCallback) this.h.onSuccess(this);
    }

    @NonNull
    public View getView() {
        return this.a.a();
    }

    public void k() {
        this.c = this.g.getContext();
        Bundle serverParameters = this.g.getServerParameters();
        AdSize adSize = this.g.getAdSize();
        String string = serverParameters.getString("sdkKey");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(UnityMediationAdapter.ERROR_BANNER_SIZE_MISMATCH, "Missing or invalid SDK Key.", "com.google.ads.mediation.applovin");
            Log.e(j, adError.getMessage());
            this.h.onFailure(adError);
            return;
        }
        AppLovinAdSize appLovinAdSizeAppLovinAdSizeFromAdMobAdSize = AppLovinUtils.appLovinAdSizeFromAdMobAdSize(this.c, adSize);
        if (appLovinAdSizeAppLovinAdSizeFromAdMobAdSize != null) {
            this.e.b(this.c, string, new a(serverParameters, appLovinAdSizeAppLovinAdSizeFromAdMobAdSize));
            return;
        }
        AdError adError2 = new AdError(UnityMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, "Failed to request banner with unsupported size.", "com.google.ads.mediation.applovin");
        Log.e(j, adError2.getMessage());
        this.h.onFailure(adError2);
    }

    public c(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback, @NonNull d dVar, @NonNull com.google.ads.mediation.applovin.a aVar) {
        this.g = mediationBannerAdConfiguration;
        this.h = mediationAdLoadCallback;
        this.e = dVar;
        this.f = aVar;
    }

    public void failedToReceiveAd(int i) {
        AdError adError = AppLovinUtils.getAdError(i);
        Log.w(j, "Failed to load banner ad with error: " + i);
        this.h.onFailure(adError);
    }
}
