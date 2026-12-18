package w2;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: compiled from: IronSourceInterstitialAdListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class f implements ISDemandOnlyInterstitialListener {
    public void onInterstitialAdClicked(@NonNull String str) {
        MediationInterstitialAdCallback mediationInterstitialAdCallbackB;
        Log.d(d.a, String.format("IronSource interstitial ad clicked for instance ID: %s", str));
        e eVarA = e.a(str);
        if (eVarA == null || (mediationInterstitialAdCallbackB = eVarA.b()) == null) {
            return;
        }
        mediationInterstitialAdCallbackB.reportAdClicked();
    }

    public void onInterstitialAdClosed(@NonNull String str) {
        MediationInterstitialAdCallback mediationInterstitialAdCallbackB;
        Log.d(d.a, String.format("IronSource interstitial ad closed for instance ID: %s", str));
        e eVarA = e.a(str);
        if (eVarA != null && (mediationInterstitialAdCallbackB = eVarA.b()) != null) {
            mediationInterstitialAdCallbackB.onAdClosed();
        }
        e.i(str);
    }

    public void onInterstitialAdLoadFailed(@NonNull String str, @NonNull IronSourceError ironSourceError) {
        AdError adError = new AdError(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), "com.ironsource.mediationsdk");
        Log.w(d.a, adError.toString());
        e eVarA = e.a(str);
        if (eVarA != null && eVarA.d() != null) {
            eVarA.d().onFailure(adError);
        }
        e.i(str);
    }

    public void onInterstitialAdOpened(@NonNull String str) {
        MediationInterstitialAdCallback mediationInterstitialAdCallbackB;
        Log.d(d.a, String.format("IronSource interstitial ad opened for instance ID: %s", str));
        e eVarA = e.a(str);
        if (eVarA == null || (mediationInterstitialAdCallbackB = eVarA.b()) == null) {
            return;
        }
        mediationInterstitialAdCallbackB.onAdOpened();
        mediationInterstitialAdCallbackB.reportAdImpression();
    }

    public void onInterstitialAdReady(@NonNull String str) {
        Log.d(d.a, String.format("IronSource interstitial ad is ready for instance ID: %s", str));
        e eVarA = e.a(str);
        if (eVarA == null || eVarA.d() == null) {
            return;
        }
        eVarA.j((MediationInterstitialAdCallback) eVarA.d().onSuccess(eVarA));
    }

    public void onInterstitialAdShowFailed(@NonNull String str, @NonNull IronSourceError ironSourceError) {
        MediationInterstitialAdCallback mediationInterstitialAdCallbackB;
        AdError adError = new AdError(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), "com.ironsource.mediationsdk");
        Log.w(d.a, adError.toString());
        e eVarA = e.a(str);
        if (eVarA != null && (mediationInterstitialAdCallbackB = eVarA.b()) != null) {
            mediationInterstitialAdCallbackB.onAdFailedToShow(adError);
        }
        e.i(str);
    }
}
