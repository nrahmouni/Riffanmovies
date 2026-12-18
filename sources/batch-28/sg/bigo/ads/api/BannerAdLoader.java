package sg.bigo.ads.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.controller.loader.AbstractAdLoader;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class BannerAdLoader extends AbstractAdLoader<BannerAd, BannerAdRequest> {

    public static class Builder implements AdLoader.Builder<BannerAd, Builder, BannerAdLoader> {
        private AdLoadListener<BannerAd> mBannerAdLoader;
        private String mExt;

        @NonNull
        public BannerAdLoader build() {
            return new BannerAdLoader(this);
        }

        @NonNull
        public /* bridge */ /* synthetic */ AdLoader.Builder withAdLoadListener(@Nullable AdLoadListener adLoadListener) {
            return withAdLoadListener((AdLoadListener<BannerAd>) adLoadListener);
        }

        @NonNull
        public Builder withAdLoadListener(@Nullable AdLoadListener<BannerAd> adLoadListener) {
            this.mBannerAdLoader = adLoadListener;
            return this;
        }

        @NonNull
        public Builder withExt(String str) {
            this.mExt = str;
            return this;
        }
    }

    public BannerAdLoader(Builder builder) {
        super(builder.mBannerAdLoader, builder.mExt);
    }

    @Nullable
    public final /* synthetic */ Ad a(g gVar) {
        return gVar.a.x() == 2 ? sg.bigo.ads.ad.banner.d.a(gVar) : (BannerAd) super.a(gVar);
    }
}
