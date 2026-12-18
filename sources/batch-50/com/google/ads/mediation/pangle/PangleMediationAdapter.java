package com.google.ads.mediation.pangle;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import b3.d;
import c3.c;
import c3.f;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class PangleMediationAdapter extends RtbAdapter {
    public static final String TAG = "PangleMediationAdapter";
    public static int i = -1;
    public final com.google.ads.mediation.pangle.a a = com.google.ads.mediation.pangle.a.a();
    public final d b = new d();
    public final b3.b c = new b3.b();
    public c3.a d;
    public c3.b e;
    public c f;
    public c3.d g;
    public f h;

    public class a implements BiddingTokenCallback {
        public final /* synthetic */ SignalCallbacks a;

        public a(SignalCallbacks signalCallbacks) {
            this.a = signalCallbacks;
        }

        public void onBiddingTokenCollected(String str) {
            this.a.onSuccess(str);
        }
    }

    public class b implements com.google.ads.mediation.pangle.a.a {
        public final /* synthetic */ InitializationCompleteCallback a;

        public b(InitializationCompleteCallback initializationCompleteCallback) {
            this.a = initializationCompleteCallback;
        }

        public void onInitializeError(@NonNull AdError adError) {
            Log.w(PangleMediationAdapter.TAG, adError.toString());
            this.a.onInitializationFailed(adError.getMessage());
        }

        public void onInitializeSuccess() {
            this.a.onInitializationSucceeded();
        }
    }

    @VisibleForTesting
    public static void a(@PAGConstant.PAGGDPRConsentType int i2, d dVar) {
        if (i2 != 1 && i2 != 0 && i2 != -1) {
            Log.w(TAG, "Invalid GDPR value. Pangle SDK only accepts -1, 0 or 1.");
            return;
        }
        if (dVar.d() && !b3.a.d()) {
            dVar.j(i2);
        }
        i = i2;
    }

    @VisibleForTesting
    public static void b(@PAGConstant.PAGPAConsentType int i2, d dVar) {
        if (i2 == 1 || i2 == 0) {
            dVar.k(i2);
        } else {
            Log.w(TAG, "Invalid PA value. Pangle SDK only accepts 0 or 1.");
        }
    }

    @NonNull
    public VersionInfo getVersionInfo() {
        return getVersionInfo("7.2.0.6.0");
    }

    public static int getGDPRConsent() {
        return i;
    }

    public static void setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i2) {
        a(i2, new d());
    }

    public static void setPAConsent(@PAGConstant.PAGPAConsentType int i2) {
        b(i2, new d());
    }

    @NonNull
    public VersionInfo getSDKVersionInfo() {
        String strB = this.b.b();
        String[] strArrSplit = strB.split("\\.");
        if (strArrSplit.length < 3) {
            Log.w(TAG, String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", strB));
            return new VersionInfo(0, 0, 0);
        }
        int i2 = Integer.parseInt(strArrSplit[0]);
        int i3 = Integer.parseInt(strArrSplit[1]);
        int i4 = Integer.parseInt(strArrSplit[2]);
        if (strArrSplit.length >= 4) {
            i4 = (i4 * 100) + Integer.parseInt(strArrSplit[3]);
        }
        return new VersionInfo(i2, i3, i4);
    }

    @NonNull
    @VisibleForTesting
    public VersionInfo getVersionInfo(String str) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length < 4) {
            Log.w(TAG, String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", str));
            return new VersionInfo(0, 0, 0);
        }
        int i2 = Integer.parseInt(strArrSplit[0]);
        int i3 = Integer.parseInt(strArrSplit[1]);
        int i4 = (Integer.parseInt(strArrSplit[2]) * 100) + Integer.parseInt(strArrSplit[3]);
        if (strArrSplit.length >= 5) {
            i4 = (i4 * 100) + Integer.parseInt(strArrSplit[4]);
        }
        return new VersionInfo(i2, i3, i4);
    }

    public static int getPAConsent() {
        return PAGConfig.getPAConsent();
    }

    public void collectSignals(@NonNull RtbSignalData rtbSignalData, @NonNull SignalCallbacks signalCallbacks) {
        if (b3.a.d()) {
            signalCallbacks.onFailure(b3.a.b());
            return;
        }
        Bundle networkExtras = rtbSignalData.getNetworkExtras();
        if (networkExtras != null && networkExtras.containsKey("user_data")) {
            this.b.l(networkExtras.getString("user_data", ""));
        }
        PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
        pAGBiddingRequest.setAdxId("207");
        this.b.a(rtbSignalData.getContext(), pAGBiddingRequest, new a(signalCallbacks));
    }

    public void initialize(@NonNull Context context, @NonNull InitializationCompleteCallback initializationCompleteCallback, @NonNull List<MediationConfiguration> list) {
        if (b3.a.d()) {
            initializationCompleteCallback.onInitializationFailed("MobileAds.getRequestConfiguration() indicates the user is a child. Pangle SDK V71 or higher does not support child users.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<MediationConfiguration> it = list.iterator();
        while (it.hasNext()) {
            String string = it.next().getServerParameters().getString("appid");
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
        }
        int size = hashSet.size();
        if (size <= 0) {
            AdError adErrorA = b3.a.a(101, "Missing or invalid App ID.");
            Log.w(TAG, adErrorA.toString());
            initializationCompleteCallback.onInitializationFailed(adErrorA.toString());
        } else {
            String str = (String) hashSet.iterator().next();
            if (size > 1) {
                Log.w(TAG, String.format("Found multiple app IDs in %s. Using %s to initialize Pangle SDK.", hashSet, str));
            }
            this.a.b(context, str, new b(initializationCompleteCallback));
        }
    }

    public void loadAppOpenAd(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        if (b3.a.d()) {
            mediationAdLoadCallback.onFailure(b3.a.b());
            return;
        }
        c3.a aVarG = this.c.g(mediationAppOpenAdConfiguration, mediationAdLoadCallback, this.a, this.b);
        this.d = aVarG;
        aVarG.h();
    }

    public void loadBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        if (b3.a.d()) {
            mediationAdLoadCallback.onFailure(b3.a.b());
            return;
        }
        c3.b bVarH = this.c.h(mediationBannerAdConfiguration, mediationAdLoadCallback, this.a, this.b);
        this.e = bVarH;
        bVarH.g();
    }

    public void loadInterstitialAd(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        if (b3.a.d()) {
            mediationAdLoadCallback.onFailure(b3.a.b());
            return;
        }
        c cVarI = this.c.i(mediationInterstitialAdConfiguration, mediationAdLoadCallback, this.a, this.b);
        this.f = cVarI;
        cVarI.h();
    }

    public void loadNativeAd(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        if (b3.a.d()) {
            mediationAdLoadCallback.onFailure(b3.a.b());
            return;
        }
        c3.d dVarJ = this.c.j(mediationNativeAdConfiguration, mediationAdLoadCallback, this.a, this.b);
        this.g = dVarJ;
        dVarJ.j();
    }

    public void loadRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        if (b3.a.d()) {
            mediationAdLoadCallback.onFailure(b3.a.b());
            return;
        }
        f fVarK = this.c.k(mediationRewardedAdConfiguration, mediationAdLoadCallback, this.a, this.b);
        this.h = fVarK;
        fVarK.h();
    }
}
