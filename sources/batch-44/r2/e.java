package r2;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveFullScreenAdRewardedListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.google.ads.mediation.fyber.FyberMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;

/* JADX INFO: compiled from: FyberRewardedVideoRenderer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e implements MediationRewardedAd, InneractiveAdSpot.RequestListener, InneractiveFullscreenAdEventsListener, InneractiveFullScreenAdRewardedListener {
    public final MediationRewardedAdConfiguration a;
    public final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> b;
    public MediationRewardedAdCallback c;
    public InneractiveAdSpot d;
    public InneractiveFullscreenUnitController e;

    public void onAdEnteredErrorState(@NonNull InneractiveAdSpot inneractiveAdSpot, @NonNull InneractiveUnitController.AdDisplayError adDisplayError) {
    }

    public void onAdWillCloseInternalBrowser(@NonNull InneractiveAdSpot inneractiveAdSpot) {
    }

    public void onAdWillOpenExternalApp(@NonNull InneractiveAdSpot inneractiveAdSpot) {
    }

    public final boolean b(InneractiveFullscreenUnitController inneractiveFullscreenUnitController) {
        return (inneractiveFullscreenUnitController == null || inneractiveFullscreenUnitController.getSelectedContentController() == null || !(inneractiveFullscreenUnitController.getSelectedContentController() instanceof InneractiveFullscreenVideoContentController)) ? false : true;
    }

    public void c() {
        String bidResponse = this.a.getBidResponse();
        a();
        this.d.loadAd(bidResponse);
    }

    public void d() {
        String string = this.a.getServerParameters().getString("spotId");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Spot ID is null or empty.", "com.google.ads.mediation.dtexchange");
            Log.w(FyberMediationAdapter.k, adError.getMessage());
            this.b.onFailure(adError);
        } else {
            a();
            this.d.requestAd(new InneractiveAdRequest(string));
        }
    }

    public final void e() {
        this.e.setEventsListener(this);
        this.e.setRewardedListener(this);
        this.e.addContentController(new InneractiveFullscreenVideoContentController());
    }

    public void onAdClicked(@NonNull InneractiveAdSpot inneractiveAdSpot) {
        this.c.reportAdClicked();
    }

    public void onAdDismissed(@NonNull InneractiveAdSpot inneractiveAdSpot) {
        this.c.onAdClosed();
    }

    public void onAdImpression(@NonNull InneractiveAdSpot inneractiveAdSpot) {
        this.c.onAdOpened();
        if (b(this.e)) {
            this.c.onVideoStart();
        }
        this.c.reportAdImpression();
    }

    public void onAdRewarded(@NonNull InneractiveAdSpot inneractiveAdSpot) {
        this.c.onUserEarnedReward();
        this.c.onVideoComplete();
    }

    public void onInneractiveSuccessfulAdRequest(@NonNull InneractiveAdSpot inneractiveAdSpot) {
        this.c = (MediationRewardedAdCallback) this.b.onSuccess(this);
        e();
    }

    public void showAd(@NonNull Context context) {
        if (!(context instanceof Activity)) {
            AdError adError = new AdError(107, "Cannot show a rewarded ad without an activity context.", "com.google.ads.mediation.dtexchange");
            Log.w(FyberMediationAdapter.k, adError.getMessage());
            MediationRewardedAdCallback mediationRewardedAdCallback = this.c;
            if (mediationRewardedAdCallback != null) {
                mediationRewardedAdCallback.onAdFailedToShow(adError);
                return;
            }
            return;
        }
        InneractiveAdSpot inneractiveAdSpot = this.d;
        if (inneractiveAdSpot != null && this.e != null && inneractiveAdSpot.isReady()) {
            this.e.show((Activity) context);
        } else if (this.c != null) {
            AdError adError2 = new AdError(106, "DT Exchange's rewarded spot is not ready.", "com.google.ads.mediation.dtexchange");
            Log.w(FyberMediationAdapter.k, adError2.getMessage());
            this.c.onAdFailedToShow(adError2);
        }
    }

    public e(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        this.a = mediationRewardedAdConfiguration;
        this.b = mediationAdLoadCallback;
    }

    public final void a() {
        this.d = d.b();
        InneractiveFullscreenUnitController inneractiveFullscreenUnitControllerA = d.a();
        this.e = inneractiveFullscreenUnitControllerA;
        this.d.addUnitController(inneractiveFullscreenUnitControllerA);
        this.d.setRequestListener(this);
        c.e(this.a.getMediationExtras());
    }

    public void onInneractiveFailedAdRequest(@NonNull InneractiveAdSpot inneractiveAdSpot, @NonNull InneractiveErrorCode inneractiveErrorCode) {
        AdError adErrorA = c.a(inneractiveErrorCode);
        Log.w(FyberMediationAdapter.k, adErrorA.getMessage());
        this.b.onFailure(adErrorA);
    }
}
