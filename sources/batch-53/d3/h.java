package d3;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.unity.UnityAdsAdapterUtils;
import com.google.ads.mediation.unity.UnityMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import java.util.UUID;

/* JADX INFO: compiled from: UnityRewardedAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class h implements MediationRewardedAd {
    public final MediationRewardedAdConfiguration a;
    public final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> b;
    public final e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d3.a f68d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public MediationRewardedAdCallback f69e;

    @Nullable
    public String f;

    @Nullable
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    public final IUnityAdsLoadListener f70h = new a();

    @VisibleForTesting
    public final IUnityAdsShowListener i = new b();

    /* JADX INFO: compiled from: UnityRewardedAd.java */
    public class a implements IUnityAdsLoadListener {
        public void onUnityAdsAdLoaded(String str) {
            Log.d(UnityMediationAdapter.TAG, String.format("Unity Ads rewarded ad successfully loaded placement ID: %s", str));
            h.this.f = str;
            h hVar = h.this;
            hVar.f69e = (MediationRewardedAdCallback) hVar.b.onSuccess(h.this);
        }

        public a() {
        }

        public void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
            h.this.f = str;
            AdError adErrorD = UnityAdsAdapterUtils.d(unityAdsLoadError, str2);
            Log.w(UnityMediationAdapter.TAG, adErrorD.toString());
            h.this.b.onFailure(adErrorD);
        }
    }

    /* JADX INFO: compiled from: UnityRewardedAd.java */
    public class b implements IUnityAdsShowListener {
        public b() {
        }

        public void onUnityAdsShowClick(String str) {
            if (h.this.f69e != null) {
                h.this.f69e.reportAdClicked();
            }
        }

        public void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
            if (h.this.f69e == null) {
                return;
            }
            if (unityAdsShowCompletionState == UnityAds.UnityAdsShowCompletionState.COMPLETED) {
                h.this.f69e.onVideoComplete();
                h.this.f69e.onUserEarnedReward();
            }
            h.this.f69e.onAdClosed();
        }

        public void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
            if (h.this.f69e != null) {
                h.this.f69e.onAdFailedToShow(UnityAdsAdapterUtils.e(unityAdsShowError, str2));
            }
        }

        public void onUnityAdsShowStart(String str) {
            if (h.this.f69e == null) {
                return;
            }
            h.this.f69e.onAdOpened();
            h.this.f69e.reportAdImpression();
            h.this.f69e.onVideoStart();
        }
    }

    /* JADX INFO: compiled from: UnityRewardedAd.java */
    public class c implements IUnityAdsInitializationListener {
        public final Context a;
        public final String b;
        public final String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final String f71d;

        public void onInitializationComplete() {
            Log.d(UnityMediationAdapter.TAG, String.format("Unity Ads is initialized for game ID '%s' and can now load rewarded ad with placement ID: %s", this.b, this.c));
            UnityAdsAdapterUtils.l(h.this.a.taggedForChildDirectedTreatment(), this.a);
            h.this.g = UUID.randomUUID().toString();
            UnityAdsLoadOptions unityAdsLoadOptionsA = h.this.f68d.a(h.this.g);
            String str = this.f71d;
            if (str != null) {
                unityAdsLoadOptionsA.setAdMarkup(str);
            }
            h.this.f68d.c(this.c, unityAdsLoadOptionsA, h.this.f70h);
        }

        public void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
            AdError adErrorC = UnityAdsAdapterUtils.c(unityAdsInitializationError, String.format("Unity Ads initialization failed for game ID '%s' with error message: %s", this.b, str));
            Log.w(UnityMediationAdapter.TAG, adErrorC.toString());
            h.this.b.onFailure(adErrorC);
        }

        public c(Context context, String str, @Nullable String str2, String str3) {
            this.a = context;
            this.b = str;
            this.c = str2;
            this.f71d = str3;
        }
    }

    public void i() {
        Context context = this.a.getContext();
        Bundle serverParameters = this.a.getServerParameters();
        String string = serverParameters.getString("gameId");
        String string2 = serverParameters.getString("zoneId");
        if (UnityAdsAdapterUtils.a(string, string2)) {
            this.c.b(context, string, new c(context, string, string2, this.a.getBidResponse()));
        } else {
            AdError adError = new AdError(101, "Missing or invalid server parameters.", "com.google.ads.mediation.unity");
            Log.w(UnityMediationAdapter.TAG, adError.toString());
            this.b.onFailure(adError);
        }
    }

    public void showAd(@NonNull Context context) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (this.f == null) {
                Log.w(UnityMediationAdapter.TAG, "Unity Ads received call to show before successfully loading an ad.");
            }
            UnityAdsShowOptions unityAdsShowOptionsB = this.f68d.b(this.g);
            unityAdsShowOptionsB.set("watermark", this.a.getWatermark());
            this.f68d.d(activity, this.f, unityAdsShowOptionsB, this.i);
            return;
        }
        AdError adError = new AdError(105, "Unity Ads requires an Activity context to load ads.", "com.google.ads.mediation.unity");
        Log.e(UnityMediationAdapter.TAG, adError.toString());
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f69e;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdFailedToShow(adError);
        }
    }

    public h(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback, @NonNull e eVar, @NonNull d3.a aVar) {
        this.a = mediationRewardedAdConfiguration;
        this.b = mediationAdLoadCallback;
        this.c = eVar;
        this.f68d = aVar;
    }
}
