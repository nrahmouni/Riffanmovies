package c3;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;

/* JADX INFO: compiled from: PangleInterstitialAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class c implements MediationInterstitialAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediationInterstitialAdConfiguration f35a;
    public final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> b;
    public final com.google.ads.mediation.pangle.a c;
    public final b3.d d;
    public final b3.b e;
    public MediationInterstitialAdCallback f;
    public PAGInterstitialAd g;

    /* JADX INFO: compiled from: PangleInterstitialAd.java */
    public class a implements com.google.ads.mediation.pangle.a.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f36a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c3.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PangleInterstitialAd.java */
        public class C0001a implements PAGInterstitialAdLoadListener {
            public C0001a() {
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
                c cVar = c.this;
                cVar.f = (MediationInterstitialAdCallback) cVar.b.onSuccess(c.this);
                c.this.g = pAGInterstitialAd;
            }

            public void onError(int i, String str) {
                AdError adErrorC = b3.a.c(i, str);
                Log.w(PangleMediationAdapter.TAG, adErrorC.toString());
                c.this.b.onFailure(adErrorC);
            }
        }

        public a(String str, String str2) {
            this.f36a = str;
            this.b = str2;
        }

        public void onInitializeError(@NonNull AdError adError) {
            Log.w(PangleMediationAdapter.TAG, adError.toString());
            c.this.b.onFailure(adError);
        }

        public void onInitializeSuccess() {
            PAGInterstitialRequest pAGInterstitialRequestD = c.this.e.d();
            pAGInterstitialRequestD.setAdString(this.f36a);
            b3.c.a(pAGInterstitialRequestD, this.f36a, c.this.f35a);
            c.this.d.g(this.b, pAGInterstitialRequestD, new C0001a());
        }
    }

    /* JADX INFO: compiled from: PangleInterstitialAd.java */
    public class b implements PAGInterstitialAdInteractionListener {
        public b() {
        }

        public void onAdClicked() {
            if (c.this.f != null) {
                c.this.f.reportAdClicked();
            }
        }

        public void onAdDismissed() {
            if (c.this.f != null) {
                c.this.f.onAdClosed();
            }
        }

        public void onAdShowed() {
            if (c.this.f != null) {
                c.this.f.onAdOpened();
                c.this.f.reportAdImpression();
            }
        }
    }

    public void h() {
        Bundle serverParameters = this.f35a.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorA = b3.a.a(101, "Failed to load interstitial ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, adErrorA.toString());
            this.b.onFailure(adErrorA);
        } else {
            String bidResponse = this.f35a.getBidResponse();
            this.c.b(this.f35a.getContext(), serverParameters.getString("appid"), new a(bidResponse, string));
        }
    }

    public void showAd(@NonNull Context context) {
        this.g.setAdInteractionListener(new b());
        if (context instanceof Activity) {
            this.g.show((Activity) context);
        } else {
            this.g.show(null);
        }
    }

    public c(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback, @NonNull com.google.ads.mediation.pangle.a aVar, b3.d dVar, b3.b bVar) {
        this.f35a = mediationInterstitialAdConfiguration;
        this.b = mediationAdLoadCallback;
        this.c = aVar;
        this.d = dVar;
        this.e = bVar;
    }
}
