package c3;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;

/* JADX INFO: compiled from: PangleAppOpenAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a implements MediationAppOpenAd {
    public final MediationAppOpenAdConfiguration a;
    public final MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> b;
    public final com.google.ads.mediation.pangle.a c;
    public final b3.d d;
    public final b3.b e;
    public MediationAppOpenAdCallback f;
    public PAGAppOpenAd g;

    /* JADX INFO: renamed from: c3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PangleAppOpenAd.java */
    public class C0005a implements com.google.ads.mediation.pangle.a.a {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c3.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PangleAppOpenAd.java */
        public class C0006a implements PAGAppOpenAdLoadListener {
            public C0006a() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public void onAdLoaded(PAGAppOpenAd pAGAppOpenAd) {
                a aVar = a.this;
                aVar.f = (MediationAppOpenAdCallback) aVar.b.onSuccess(a.this);
                a.this.g = pAGAppOpenAd;
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            public void onError(int i, String str) {
                AdError adErrorC = b3.a.c(i, str);
                Log.w(PangleMediationAdapter.TAG, adErrorC.toString());
                a.this.b.onFailure(adErrorC);
            }
        }

        public C0005a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public void onInitializeError(@NonNull AdError adError) {
            Log.w(PangleMediationAdapter.TAG, adError.toString());
            a.this.b.onFailure(adError);
        }

        public void onInitializeSuccess() {
            PAGAppOpenRequest pAGAppOpenRequestB = a.this.e.b();
            pAGAppOpenRequestB.setAdString(this.a);
            b3.c.a(pAGAppOpenRequestB, this.a, a.this.a);
            a.this.d.e(this.b, pAGAppOpenRequestB, new C0006a());
        }
    }

    /* JADX INFO: compiled from: PangleAppOpenAd.java */
    public class b implements PAGAppOpenAdInteractionListener {
        public b() {
        }

        public void onAdClicked() {
            if (a.this.f != null) {
                a.this.f.reportAdClicked();
            }
        }

        public void onAdDismissed() {
            if (a.this.f != null) {
                a.this.f.onAdClosed();
            }
        }

        public void onAdShowed() {
            if (a.this.f != null) {
                a.this.f.onAdOpened();
                a.this.f.reportAdImpression();
            }
        }
    }

    public void h() {
        Bundle serverParameters = this.a.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorA = b3.a.a(101, "Failed to load app open ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, adErrorA.toString());
            this.b.onFailure(adErrorA);
        } else {
            String bidResponse = this.a.getBidResponse();
            this.c.b(this.a.getContext(), serverParameters.getString("appid"), new C0005a(bidResponse, string));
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

    public a(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback, @NonNull com.google.ads.mediation.pangle.a aVar, @NonNull b3.d dVar, @NonNull b3.b bVar) {
        this.a = mediationAppOpenAdConfiguration;
        this.b = mediationAdLoadCallback;
        this.c = aVar;
        this.d = dVar;
        this.e = bVar;
    }
}
