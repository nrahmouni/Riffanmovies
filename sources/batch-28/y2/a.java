package y2;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.mbridge.msdk.out.MBSplashLoadWithCodeListener;
import com.mbridge.msdk.out.MBSplashShowListener;
import com.mbridge.msdk.out.MBridgeIds;

/* JADX INFO: compiled from: MintegralAppOpenAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class a extends MBSplashLoadWithCodeListener implements MediationAppOpenAd, MBSplashShowListener {
    public final MediationAppOpenAdConfiguration a;
    public final MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> b;
    public MediationAppOpenAdCallback c;
    public x2.f d;

    public void isSupportZoomOut(MBridgeIds mBridgeIds, boolean z) {
    }

    public void onAdTick(MBridgeIds mBridgeIds, long j) {
    }

    public void onZoomOutPlayFinish(MBridgeIds mBridgeIds) {
    }

    public void onZoomOutPlayStart(MBridgeIds mBridgeIds) {
    }

    public void onAdClicked(MBridgeIds mBridgeIds) {
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.c;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.reportAdClicked();
        }
    }

    public void onDismiss(MBridgeIds mBridgeIds, int i) {
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.c;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.onAdClosed();
        }
        x2.f fVar = this.d;
        if (fVar != null) {
            fVar.onDestroy();
        }
    }

    public void onLoadSuccessed(MBridgeIds mBridgeIds, int i) {
        this.c = (MediationAppOpenAdCallback) this.b.onSuccess(this);
    }

    public void onShowFailed(MBridgeIds mBridgeIds, String str) {
        if (this.c != null) {
            AdError adErrorB = x2.b.b(100, str);
            Log.w(MintegralMediationAdapter.TAG, adErrorB.toString());
            this.c.onAdFailedToShow(adErrorB);
        }
    }

    public void onShowSuccessed(MBridgeIds mBridgeIds) {
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.c;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.onAdOpened();
            this.c.reportAdImpression();
        }
    }

    public a(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        this.a = mediationAppOpenAdConfiguration;
        this.b = mediationAdLoadCallback;
    }

    public void onLoadFailedWithCode(MBridgeIds mBridgeIds, int i, String str, int i2) {
        AdError adErrorB = x2.b.b(i, str);
        Log.d(MintegralMediationAdapter.TAG, adErrorB.toString());
        this.b.onFailure(adErrorB);
    }
}
