package w2;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.banner.BannerAdLoader;
import com.unity3d.ironsourceads.banner.BannerAdLoaderListener;
import com.unity3d.ironsourceads.banner.BannerAdRequest;
import com.unity3d.ironsourceads.banner.BannerAdView;
import com.unity3d.ironsourceads.banner.BannerAdViewListener;

/* JADX INFO: compiled from: IronSourceRtbBannerAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class i implements MediationBannerAd, BannerAdLoaderListener, BannerAdViewListener {

    @VisibleForTesting
    public MediationBannerAdCallback a;
    public final Context b;
    public final String c;
    public final String d;
    public final AdSize e;
    public final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> f;
    public final String g;
    public FrameLayout h;

    public void a() {
        if (TextUtils.isEmpty(this.c)) {
            this.f.onFailure(a.a(101, "Missing or invalid instance ID."));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("google_watermark", this.g);
        Context context = this.b;
        BannerAdRequest bannerAdRequestBuild = new BannerAdRequest.Builder(context, this.c, this.d, a.d(context, this.e)).withExtraParams(bundle).build();
        this.h = new FrameLayout(this.b);
        BannerAdLoader.loadAd(bannerAdRequestBuild, this);
    }

    @NonNull
    public View getView() {
        return this.h;
    }

    public void onBannerAdClicked(@NonNull BannerAdView bannerAdView) {
        MediationBannerAdCallback mediationBannerAdCallback = this.a;
        if (mediationBannerAdCallback == null) {
            return;
        }
        mediationBannerAdCallback.onAdOpened();
        this.a.reportAdClicked();
    }

    public void onBannerAdLoadFailed(@NonNull IronSourceError ironSourceError) {
        if (this.f == null) {
            return;
        }
        this.f.onFailure(new AdError(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), "com.ironsource.mediationsdk"));
    }

    public void onBannerAdLoaded(@NonNull BannerAdView bannerAdView) {
        if (this.h == null || this.f == null) {
            return;
        }
        bannerAdView.setListener(this);
        this.h.addView(bannerAdView);
        this.a = (MediationBannerAdCallback) this.f.onSuccess(this);
    }

    public void onBannerAdShown(@NonNull BannerAdView bannerAdView) {
        MediationBannerAdCallback mediationBannerAdCallback = this.a;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdImpression();
        }
    }

    public i(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        this.c = mediationBannerAdConfiguration.getServerParameters().getString("instanceId", "");
        this.b = mediationBannerAdConfiguration.getContext();
        this.e = mediationBannerAdConfiguration.getAdSize();
        this.f = mediationAdLoadCallback;
        this.g = mediationBannerAdConfiguration.getWatermark();
        this.d = mediationBannerAdConfiguration.getBidResponse();
    }
}
