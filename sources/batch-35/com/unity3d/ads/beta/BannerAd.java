package com.unity3d.ads.beta;

import com.unity3d.ads.core.data.model.AdObject;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: BannerAd.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class BannerAd {
    public static final Companion Companion = new Companion(null);
    private final AdObject adObject;
    private final BannerLoadOptions loadOptions;

    /* JADX INFO: compiled from: BannerAd.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final void load(BannerLoadOptions bannerLoadOptions, LoadListener<BannerAd> loadListener) {
            p.g(bannerLoadOptions, "options");
            p.g(loadListener, "listener");
        }
    }

    public static final void load(BannerLoadOptions bannerLoadOptions, LoadListener<BannerAd> loadListener) {
        Companion.load(bannerLoadOptions, loadListener);
    }

    public BannerAd(AdObject adObject, BannerLoadOptions bannerLoadOptions) {
        p.g(adObject, "adObject");
        p.g(bannerLoadOptions, "loadOptions");
        this.adObject = adObject;
        this.loadOptions = bannerLoadOptions;
    }
}
