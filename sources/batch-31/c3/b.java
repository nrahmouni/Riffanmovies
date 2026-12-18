package c3;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;

/* JADX INFO: compiled from: PangleBannerAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b implements MediationBannerAd, PAGBannerAdInteractionListener {
    public final MediationBannerAdConfiguration a;
    public final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.ads.mediation.pangle.a f39c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b3.d f40d;
    public final b3.b e;
    public MediationBannerAdCallback f;

    @VisibleForTesting
    public FrameLayout g;

    /* JADX INFO: compiled from: PangleBannerAd.java */
    public class a implements com.google.ads.mediation.pangle.a.a {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f41c;

        /* JADX INFO: renamed from: c3.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PangleBannerAd.java */
        public class C0006a implements PAGBannerAdLoadListener {
            public C0006a() {
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public void onAdLoaded(PAGBannerAd pAGBannerAd) {
                pAGBannerAd.setAdInteractionListener(b.this);
                b.this.g.addView(pAGBannerAd.getBannerView());
                b bVar = b.this;
                bVar.f = (MediationBannerAdCallback) bVar.b.onSuccess(b.this);
            }

            public void onError(int i, String str) {
                AdError adErrorC = b3.a.c(i, str);
                Log.w(PangleMediationAdapter.TAG, adErrorC.toString());
                b.this.b.onFailure(adErrorC);
            }
        }

        public a(Context context, String str, String str2) {
            this.a = context;
            this.b = str;
            this.f41c = str2;
        }

        public void onInitializeError(@NonNull AdError adError) {
            Log.w(PangleMediationAdapter.TAG, adError.toString());
            b.this.b.onFailure(adError);
        }

        public void onInitializeSuccess() {
            PAGBannerSize pAGBannerSizeF = b.f(this.a, b.this.a.getAdSize());
            if (pAGBannerSizeF == null) {
                AdError adErrorA = b3.a.a(102, "Failed to request banner ad from Pangle. Invalid banner size.");
                Log.w(PangleMediationAdapter.TAG, adErrorA.toString());
                b.this.b.onFailure(adErrorA);
            } else {
                b.this.g = new FrameLayout(this.a);
                PAGBannerRequest pAGBannerRequestC = b.this.e.c(pAGBannerSizeF);
                pAGBannerRequestC.setAdString(this.b);
                b3.c.a(pAGBannerRequestC, this.b, b.this.a);
                b.this.f40d.f(this.f41c, pAGBannerRequestC, new C0006a());
            }
        }
    }

    public void onAdDismissed() {
    }

    public static PAGBannerSize f(Context context, AdSize adSize) {
        if (adSize == null) {
            return null;
        }
        int width = adSize.getWidth();
        PAGBannerSize pAGBannerSize = PAGBannerSize.BANNER_W_320_H_50;
        if (width == pAGBannerSize.getWidth() && adSize.getHeight() == pAGBannerSize.getHeight()) {
            return pAGBannerSize;
        }
        int width2 = adSize.getWidth();
        PAGBannerSize pAGBannerSize2 = PAGBannerSize.BANNER_W_300_H_250;
        if (width2 == pAGBannerSize2.getWidth() && adSize.getHeight() == pAGBannerSize2.getHeight()) {
            return pAGBannerSize2;
        }
        int width3 = adSize.getWidth();
        PAGBannerSize pAGBannerSize3 = PAGBannerSize.BANNER_W_728_H_90;
        if (width3 == pAGBannerSize3.getWidth() && adSize.getHeight() == pAGBannerSize3.getHeight()) {
            return pAGBannerSize3;
        }
        PAGBannerSize currentOrientationAnchoredAdaptiveBannerAdSize = PAGBannerSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, adSize.getWidth());
        return (adSize.getWidth() == currentOrientationAnchoredAdaptiveBannerAdSize.getWidth() && adSize.getHeight() == currentOrientationAnchoredAdaptiveBannerAdSize.getHeight()) ? currentOrientationAnchoredAdaptiveBannerAdSize : PAGBannerSize.getInlineAdaptiveBannerAdSize(adSize.getWidth(), adSize.getHeight());
    }

    public void g() {
        Bundle serverParameters = this.a.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorA = b3.a.a(101, "Failed to load banner ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, adErrorA.toString());
            this.b.onFailure(adErrorA);
        } else {
            String bidResponse = this.a.getBidResponse();
            Context context = this.a.getContext();
            this.f39c.b(context, serverParameters.getString("appid"), new a(context, bidResponse, string));
        }
    }

    @NonNull
    public View getView() {
        return this.g;
    }

    public void onAdClicked() {
        MediationBannerAdCallback mediationBannerAdCallback = this.f;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
        }
    }

    public void onAdShowed() {
        MediationBannerAdCallback mediationBannerAdCallback = this.f;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdImpression();
        }
    }

    public b(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback, @NonNull com.google.ads.mediation.pangle.a aVar, @NonNull b3.d dVar, @NonNull b3.b bVar) {
        this.a = mediationBannerAdConfiguration;
        this.b = mediationAdLoadCallback;
        this.f39c = aVar;
        this.f40d = dVar;
        this.e = bVar;
    }
}
