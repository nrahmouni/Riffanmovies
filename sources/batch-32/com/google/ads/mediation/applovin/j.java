package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.google.ads.mediation.ironsource.IronSourceMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: AppLovinWaterfallRewardedRenderer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class j extends f {

    @VisibleForTesting
    public static final HashMap<String, WeakReference<j>> c = new HashMap<>();
    public String a;
    public boolean b;

    /* JADX INFO: compiled from: AppLovinWaterfallRewardedRenderer.java */
    public class a implements d.b {
        public final /* synthetic */ Bundle a;
        public final /* synthetic */ Context b;

        public a(Bundle bundle, Context context) {
            this.a = bundle;
            this.b = context;
        }

        public void onInitializeSuccess() {
            j.this.a = AppLovinUtils.retrieveZoneId(this.a);
            j jVar = j.this;
            ((f) jVar).appLovinSdk = ((f) jVar).appLovinInitializer.c(this.b);
            boolean z = true;
            String str = String.format("Requesting rewarded video for zone '%s'", j.this.a);
            String str2 = f.TAG;
            Log.d(str2, str);
            HashMap<String, WeakReference<j>> map = j.c;
            if (!map.containsKey(j.this.a)) {
                map.put(j.this.a, new WeakReference<>(j.this));
                z = false;
            }
            if (z) {
                AdError adError = new AdError(IronSourceMediationAdapter.ERROR_BANNER_SIZE_MISMATCH, "Cannot load multiple rewarded ads with the same Zone ID. Let the first ad finish loading before attempting to load another.", "com.google.ads.mediation.applovin");
                Log.e(str2, adError.toString());
                ((f) j.this).adLoadCallback.onFailure(adError);
                return;
            }
            if (Objects.equals(j.this.a, "")) {
                j jVar2 = j.this;
                ((f) jVar2).incentivizedInterstitial = ((f) jVar2).appLovinAdFactory.b(((f) jVar2).appLovinSdk);
            } else {
                j jVar3 = j.this;
                ((f) jVar3).incentivizedInterstitial = ((f) jVar3).appLovinAdFactory.c(jVar3.a, ((f) j.this).appLovinSdk);
            }
            j jVar4 = j.this;
            ((f) jVar4).incentivizedInterstitial.preload(jVar4);
        }
    }

    public void adHidden(@NonNull AppLovinAd appLovinAd) {
        c.remove(this.a);
        super.adHidden(appLovinAd);
    }

    public void adReceived(@NonNull AppLovinAd appLovinAd) {
        if (this.b) {
            c.remove(this.a);
        }
        super.adReceived(appLovinAd);
    }

    public void failedToReceiveAd(int i) {
        c.remove(this.a);
        super.failedToReceiveAd(i);
    }

    public void loadAd() {
        Context context = ((f) this).adConfiguration.getContext();
        Bundle serverParameters = ((f) this).adConfiguration.getServerParameters();
        String string = serverParameters.getString("sdkKey");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(110, "Missing or invalid SDK Key.", "com.applovin.sdk");
            Log.e(f.TAG, adError.toString());
            ((f) this).adLoadCallback.onFailure(adError);
        } else {
            if (AppLovinUtils.isMultiAdsEnabled()) {
                this.b = true;
            }
            ((f) this).appLovinInitializer.b(context, string, new a(serverParameters, context));
        }
    }

    public void showAd(@NonNull Context context) {
        ((f) this).appLovinSdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(((f) this).adConfiguration.getMediationExtras()));
        String str = this.a;
        if (str != null) {
            Log.d(f.TAG, String.format("Showing rewarded video for zone '%s'", str));
        }
        if (((f) this).incentivizedInterstitial.isAdReadyToDisplay()) {
            ((f) this).incentivizedInterstitial.show(context, this, this, this, this);
            return;
        }
        AdError adError = new AdError(IronSourceMediationAdapter.ERROR_SDK_NOT_INITIALIZED, "Ad not ready to show.", "com.google.ads.mediation.applovin");
        Log.e(f.TAG, adError.toString());
        ((f) this).rewardedAdCallback.onAdFailedToShow(adError);
    }

    public j(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback, @NonNull d dVar, @NonNull com.google.ads.mediation.applovin.a aVar, @NonNull g gVar) {
        super(mediationRewardedAdConfiguration, mediationAdLoadCallback, dVar, aVar, gVar);
        this.b = false;
    }
}
