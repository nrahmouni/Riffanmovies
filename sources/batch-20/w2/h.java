package w2;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: compiled from: IronSourceRewardedAdListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class h implements ISDemandOnlyRewardedVideoListener {
    public void onRewardedVideoAdClicked(@NonNull String str) {
        MediationRewardedAdCallback mediationRewardedAdCallbackD;
        Log.d(d.a, String.format("IronSource rewarded ad clicked for instance ID: %s", str));
        g gVarA = g.a(str);
        if (gVarA == null || (mediationRewardedAdCallbackD = gVarA.d()) == null) {
            return;
        }
        mediationRewardedAdCallbackD.reportAdClicked();
    }

    public void onRewardedVideoAdClosed(@NonNull String str) {
        MediationRewardedAdCallback mediationRewardedAdCallbackD;
        Log.d(d.a, String.format("IronSource rewarded ad closed for instance ID: %s", str));
        g gVarA = g.a(str);
        if (gVarA != null && (mediationRewardedAdCallbackD = gVarA.d()) != null) {
            mediationRewardedAdCallbackD.onAdClosed();
        }
        g.i(str);
    }

    public void onRewardedVideoAdLoadFailed(@NonNull String str, @NonNull IronSourceError ironSourceError) {
        AdError adError = new AdError(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), "com.ironsource.mediationsdk");
        Log.e(d.a, adError.toString());
        g gVarA = g.a(str);
        if (gVarA != null && gVarA.c() != null) {
            gVarA.c().onFailure(adError);
        }
        g.i(str);
    }

    public void onRewardedVideoAdLoadSuccess(@NonNull String str) {
        Log.d(d.a, String.format("IronSource rewarded ad loaded for instance ID: %s", str));
        g gVarA = g.a(str);
        if (gVarA == null || gVarA.c() == null) {
            return;
        }
        gVarA.j((MediationRewardedAdCallback) gVarA.c().onSuccess(gVarA));
    }

    public void onRewardedVideoAdOpened(@NonNull String str) {
        MediationRewardedAdCallback mediationRewardedAdCallbackD;
        Log.d(d.a, String.format("IronSource rewarded ad opened for instance ID: %s", str));
        g gVarA = g.a(str);
        if (gVarA == null || (mediationRewardedAdCallbackD = gVarA.d()) == null) {
            return;
        }
        mediationRewardedAdCallbackD.onAdOpened();
        mediationRewardedAdCallbackD.onVideoStart();
        mediationRewardedAdCallbackD.reportAdImpression();
    }

    public void onRewardedVideoAdRewarded(@NonNull String str) {
        MediationRewardedAdCallback mediationRewardedAdCallbackD;
        Log.d(d.a, String.format("IronSource rewarded ad received reward for instance ID: %s", str));
        g gVarA = g.a(str);
        if (gVarA == null || (mediationRewardedAdCallbackD = gVarA.d()) == null) {
            return;
        }
        mediationRewardedAdCallbackD.onVideoComplete();
        mediationRewardedAdCallbackD.onUserEarnedReward();
    }

    public void onRewardedVideoAdShowFailed(@NonNull String str, @NonNull IronSourceError ironSourceError) {
        MediationRewardedAdCallback mediationRewardedAdCallbackD;
        AdError adError = new AdError(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), "com.ironsource.mediationsdk");
        Log.e(d.a, adError.toString());
        g gVarA = g.a(str);
        if (gVarA != null && (mediationRewardedAdCallbackD = gVarA.d()) != null) {
            mediationRewardedAdCallbackD.onAdFailedToShow(adError);
        }
        g.i(str);
    }
}
