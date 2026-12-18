package c3;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;

/* JADX INFO: compiled from: PangleRewardedAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f implements MediationRewardedAd {
    public final MediationRewardedAdConfiguration a;
    public final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> b;
    public final com.google.ads.mediation.pangle.a c;
    public final b3.d d;
    public final b3.b e;
    public MediationRewardedAdCallback f;
    public PAGRewardedAd g;

    /* JADX INFO: compiled from: PangleRewardedAd.java */
    public class a implements com.google.ads.mediation.pangle.a.a {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c3.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PangleRewardedAd.java */
        public class C0009a implements PAGRewardedAdLoadListener {
            public C0009a() {
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
                f fVar = f.this;
                fVar.f = (MediationRewardedAdCallback) fVar.b.onSuccess(f.this);
                f.this.g = pAGRewardedAd;
            }

            public void onError(int i, String str) {
                AdError adErrorC = b3.a.c(i, str);
                Log.w(PangleMediationAdapter.TAG, adErrorC.toString());
                f.this.b.onFailure(adErrorC);
            }
        }

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public void onInitializeError(@NonNull AdError adError) {
            Log.w(PangleMediationAdapter.TAG, adError.toString());
            f.this.b.onFailure(adError);
        }

        public void onInitializeSuccess() {
            PAGRewardedRequest pAGRewardedRequestF = f.this.e.f();
            pAGRewardedRequestF.setAdString(this.a);
            b3.c.a(pAGRewardedRequestF, this.a, f.this.a);
            f.this.d.i(this.b, pAGRewardedRequestF, new C0009a());
        }
    }

    /* JADX INFO: compiled from: PangleRewardedAd.java */
    public class b implements PAGRewardedAdInteractionListener {
        public void onUserEarnedRewardFail(int i, String str) {
            Log.d(PangleMediationAdapter.TAG, b3.a.c(i, String.format("Failed to reward user: %s", str)).toString());
        }

        public b() {
        }

        public void onAdClicked() {
            if (f.this.f != null) {
                f.this.f.reportAdClicked();
            }
        }

        public void onAdDismissed() {
            if (f.this.f != null) {
                f.this.f.onAdClosed();
            }
        }

        public void onAdShowed() {
            if (f.this.f != null) {
                f.this.f.onAdOpened();
                f.this.f.reportAdImpression();
            }
        }

        public void onUserEarnedReward(PAGRewardItem pAGRewardItem) {
            if (f.this.f != null) {
                f.this.f.onUserEarnedReward();
            }
        }
    }

    public void h() {
        Bundle serverParameters = this.a.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorA = b3.a.a(101, "Failed to load rewarded ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, adErrorA.toString());
            this.b.onFailure(adErrorA);
        } else {
            String bidResponse = this.a.getBidResponse();
            this.c.b(this.a.getContext(), serverParameters.getString("appid"), new a(bidResponse, string));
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

    public f(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback, @NonNull com.google.ads.mediation.pangle.a aVar, b3.d dVar, b3.b bVar) {
        this.a = mediationRewardedAdConfiguration;
        this.b = mediationAdLoadCallback;
        this.c = aVar;
        this.d = dVar;
        this.e = bVar;
    }
}
