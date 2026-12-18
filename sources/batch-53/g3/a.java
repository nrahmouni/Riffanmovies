package g3;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.InterstitialAdListener;
import com.vungle.ads.VungleError;
import f3.b;
import wh.p;

/* JADX INFO: compiled from: VungleAppOpenAd.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class a implements MediationAppOpenAd, InterstitialAdListener {
    public final MediationAppOpenAdConfiguration a;
    public final MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> b;
    public final b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterstitialAd f120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MediationAppOpenAdCallback f121e;

    /* JADX INFO: renamed from: g3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VungleAppOpenAd.kt */
    public static final class C0006a implements com.google.ads.mediation.vungle.a.a {
        public final /* synthetic */ Bundle b;
        public final /* synthetic */ Context c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f122d;

        public C0006a(Bundle bundle, Context context, String str) {
            this.b = bundle;
            this.c = context;
            this.f122d = str;
        }

        public void onInitializeError(AdError adError) {
            p.g(adError, "error");
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            a.this.b.onFailure(adError);
        }

        public void onInitializeSuccess() {
            AdConfig adConfigA = a.this.c.a();
            if (this.b.containsKey("adOrientation")) {
                adConfigA.setAdOrientation(this.b.getInt("adOrientation", 2));
            }
            a aVar = a.this;
            aVar.g(adConfigA, aVar.a);
            a aVar2 = a.this;
            b bVar = aVar2.c;
            Context context = this.c;
            String str = this.f122d;
            p.d(str);
            aVar2.f120d = bVar.c(context, str, adConfigA);
            InterstitialAd interstitialAd = a.this.f120d;
            InterstitialAd interstitialAd2 = null;
            if (interstitialAd == null) {
                p.y("appOpenAd");
                interstitialAd = null;
            }
            interstitialAd.setAdListener(a.this);
            InterstitialAd interstitialAd3 = a.this.f120d;
            if (interstitialAd3 == null) {
                p.y("appOpenAd");
            } else {
                interstitialAd2 = interstitialAd3;
            }
            a aVar3 = a.this;
            interstitialAd2.load(aVar3.f(aVar3.a));
        }
    }

    public abstract String f(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration);

    public abstract void g(AdConfig adConfig, MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration);

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLeftApplication(BaseAd baseAd) {
        p.g(baseAd, "baseAd");
    }

    public a(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback, b bVar) {
        p.g(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
        p.g(mediationAdLoadCallback, "mediationAdLoadCallback");
        p.g(bVar, "vungleFactory");
        this.a = mediationAppOpenAdConfiguration;
        this.b = mediationAdLoadCallback;
        this.c = bVar;
    }

    public final void h() {
        Bundle mediationExtras = this.a.getMediationExtras();
        p.f(mediationExtras, "getMediationExtras(...)");
        Bundle serverParameters = this.a.getServerParameters();
        p.f(serverParameters, "getServerParameters(...)");
        String string = serverParameters.getString("appid");
        if (string == null || string.length() == 0) {
            AdError adError = new AdError(101, "Failed to load app open ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            this.b.onFailure(adError);
            return;
        }
        String string2 = serverParameters.getString("placementID");
        if (string2 == null || string2.length() == 0) {
            AdError adError2 = new AdError(101, "Failed to load app open ad from Liftoff Monetize. Missing or Invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
            Log.w(VungleMediationAdapter.TAG, adError2.toString());
            this.b.onFailure(adError2);
        } else {
            Context context = this.a.getContext();
            p.f(context, "getContext(...)");
            com.google.ads.mediation.vungle.a aVarA = com.google.ads.mediation.vungle.a.a();
            p.d(string);
            aVarA.b(string, context, new C0006a(mediationExtras, context, string2));
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdClicked(BaseAd baseAd) {
        p.g(baseAd, "baseAd");
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.f121e;
        if (mediationAppOpenAdCallback == null || mediationAppOpenAdCallback == null) {
            return;
        }
        mediationAppOpenAdCallback.reportAdClicked();
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdEnd(BaseAd baseAd) {
        p.g(baseAd, "baseAd");
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.f121e;
        if (mediationAppOpenAdCallback == null || mediationAppOpenAdCallback == null) {
            return;
        }
        mediationAppOpenAdCallback.onAdClosed();
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
        p.g(baseAd, "baseAd");
        p.g(vungleError, "adError");
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        p.f(adError, "getAdError(...)");
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        this.b.onFailure(adError);
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
        p.g(baseAd, "baseAd");
        p.g(vungleError, "adError");
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        p.f(adError, "getAdError(...)");
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.f121e;
        if (mediationAppOpenAdCallback == null || mediationAppOpenAdCallback == null) {
            return;
        }
        mediationAppOpenAdCallback.onAdFailedToShow(adError);
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdImpression(BaseAd baseAd) {
        p.g(baseAd, "baseAd");
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.f121e;
        if (mediationAppOpenAdCallback == null || mediationAppOpenAdCallback == null) {
            return;
        }
        mediationAppOpenAdCallback.reportAdImpression();
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLoaded(BaseAd baseAd) {
        p.g(baseAd, "baseAd");
        this.f121e = (MediationAppOpenAdCallback) this.b.onSuccess(this);
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdStart(BaseAd baseAd) {
        p.g(baseAd, "baseAd");
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.f121e;
        if (mediationAppOpenAdCallback == null || mediationAppOpenAdCallback == null) {
            return;
        }
        mediationAppOpenAdCallback.onAdOpened();
    }

    public void showAd(Context context) {
        p.g(context, "context");
        InterstitialAd interstitialAd = this.f120d;
        InterstitialAd interstitialAd2 = null;
        if (interstitialAd == null) {
            p.y("appOpenAd");
            interstitialAd = null;
        }
        if (interstitialAd.canPlayAd().booleanValue()) {
            InterstitialAd interstitialAd3 = this.f120d;
            if (interstitialAd3 == null) {
                p.y("appOpenAd");
            } else {
                interstitialAd2 = interstitialAd3;
            }
            interstitialAd2.play(context);
            return;
        }
        AdError adError = new AdError(107, "Failed to show app open ad from Liftoff Monetize.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.f121e;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.onAdFailedToShow(adError);
        }
    }
}
