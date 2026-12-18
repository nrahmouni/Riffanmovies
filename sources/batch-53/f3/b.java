package f3;

import android.content.Context;
import com.vungle.ads.AdConfig;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.RewardedAd;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleBannerView;
import wh.p;

/* JADX INFO: compiled from: VungleFactory.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b {
    public final AdConfig a() {
        return new AdConfig();
    }

    public final VungleBannerView b(Context context, String str, VungleAdSize vungleAdSize) {
        p.g(context, "context");
        p.g(str, "placementId");
        p.g(vungleAdSize, "adSize");
        return new VungleBannerView(context, str, vungleAdSize);
    }

    public final InterstitialAd c(Context context, String str, AdConfig adConfig) {
        p.g(context, "context");
        p.g(str, "placementId");
        p.g(adConfig, "adConfig");
        return new InterstitialAd(context, str, adConfig);
    }

    public final NativeAd d(Context context, String str) {
        p.g(context, "context");
        p.g(str, "placementId");
        return new NativeAd(context, str);
    }

    public final RewardedAd e(Context context, String str, AdConfig adConfig) {
        p.g(context, "context");
        p.g(str, "placementId");
        p.g(adConfig, "adConfig");
        return new RewardedAd(context, str, adConfig);
    }
}
