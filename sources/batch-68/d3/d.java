package d3;

import androidx.annotation.NonNull;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.services.banners.BannerView;

/* JADX INFO: compiled from: UnityBannerViewWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class d {
    public final BannerView a;

    public BannerView a() {
        return this.a;
    }

    public void b(UnityAdsLoadOptions unityAdsLoadOptions) {
        this.a.load(unityAdsLoadOptions);
    }

    public void c(BannerView.IListener iListener) {
        this.a.setListener(iListener);
    }

    public d(@NonNull BannerView bannerView) {
        this.a = bannerView;
    }
}
