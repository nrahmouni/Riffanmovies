package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: compiled from: AppLovinWaterfallInterstitialAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class i extends e {

    @VisibleForTesting
    public static final HashMap<String, WeakReference<i>> e = new HashMap<>();
    public AppLovinSdk a;
    public Context b;
    public Bundle c;
    public boolean d;

    /* JADX INFO: compiled from: AppLovinWaterfallInterstitialAd.java */
    public class a implements d.b {
        public final /* synthetic */ Bundle a;

        public a(Bundle bundle) {
            this.a = bundle;
        }

        public void onInitializeSuccess() {
            ((e) i.this).zoneId = AppLovinUtils.retrieveZoneId(this.a);
            HashMap<String, WeakReference<i>> map = i.e;
            if (map.containsKey(((e) i.this).zoneId) && map.get(((e) i.this).zoneId).get() != null) {
                AdError adError = new AdError(105, " Cannot load multiple interstitial ads with the same Zone ID. Let the first ad finish loading before attempting to load another. ", AppLovinMediationAdapter.ERROR_DOMAIN);
                Log.e(e.TAG, adError.getMessage());
                ((e) i.this).interstitialAdLoadCallback.onFailure(adError);
                return;
            }
            map.put(((e) i.this).zoneId, new WeakReference<>(i.this));
            i iVar = i.this;
            iVar.a = ((e) iVar).appLovinInitializer.c(iVar.b);
            i iVar2 = i.this;
            iVar2.c = iVar2.c;
            Log.d(e.TAG, "Requesting interstitial for zone: " + ((e) i.this).zoneId);
            if (TextUtils.isEmpty(((e) i.this).zoneId)) {
                i.this.a.getAdService().loadNextAd(AppLovinAdSize.INTERSTITIAL, i.this);
                return;
            }
            AppLovinAdService adService = i.this.a.getAdService();
            i iVar3 = i.this;
            adService.loadNextAdForZoneId(((e) iVar3).zoneId, iVar3);
        }
    }

    public void adReceived(AppLovinAd appLovinAd) {
        if (this.d) {
            f();
        }
        super.adReceived(appLovinAd);
    }

    public void f() {
        if (TextUtils.isEmpty(((e) this).zoneId)) {
            return;
        }
        HashMap<String, WeakReference<i>> map = e;
        if (map.containsKey(((e) this).zoneId) && equals(map.get(((e) this).zoneId).get())) {
            map.remove(((e) this).zoneId);
        }
    }

    public void loadAd() {
        this.b = ((e) this).interstitialAdConfiguration.getContext();
        Bundle serverParameters = ((e) this).interstitialAdConfiguration.getServerParameters();
        String string = serverParameters.getString("sdkKey");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(AppLovinMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, AppLovinMediationAdapter.ERROR_MSG_MISSING_SDK, AppLovinMediationAdapter.APPLOVIN_SDK_ERROR_DOMAIN);
            Log.e(e.TAG, adError.getMessage());
            ((e) this).interstitialAdLoadCallback.onFailure(adError);
        } else {
            if (AppLovinUtils.isMultiAdsEnabled()) {
                this.d = true;
            }
            ((e) this).appLovinInitializer.b(this.b, string, new a(serverParameters));
        }
    }

    public void showAd(Context context) {
        this.a.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.c));
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogD = ((e) this).appLovinAdFactory.d(this.a, context);
        appLovinInterstitialAdDialogD.setAdDisplayListener(this);
        appLovinInterstitialAdDialogD.setAdClickListener(this);
        appLovinInterstitialAdDialogD.setAdVideoPlaybackListener(this);
        if (((e) this).appLovinInterstitialAd == null) {
            String str = e.TAG;
            Log.d(str, "Attempting to show interstitial before one was loaded.");
            if (TextUtils.isEmpty(((e) this).zoneId)) {
                Log.d(str, "Showing interstitial preloaded by SDK.");
                appLovinInterstitialAdDialogD.show();
                return;
            }
            return;
        }
        Log.d(e.TAG, "Showing interstitial for zone: " + ((e) this).zoneId);
        appLovinInterstitialAdDialogD.showAndRender(((e) this).appLovinInterstitialAd);
    }

    public i(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback, @NonNull d dVar, @NonNull com.google.ads.mediation.applovin.a aVar) {
        super(mediationInterstitialAdConfiguration, mediationAdLoadCallback, dVar, aVar);
        this.d = false;
    }

    public void adHidden(AppLovinAd appLovinAd) {
        f();
        super.adHidden(appLovinAd);
    }

    public void failedToReceiveAd(int i) {
        f();
        super.failedToReceiveAd(i);
    }
}
