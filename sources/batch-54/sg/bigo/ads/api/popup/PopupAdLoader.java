package sg.bigo.ads.api.popup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.ad.d.a;
import sg.bigo.ads.ad.interstitial.k;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.AdLoader;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.controller.loader.AbstractAdLoader;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class PopupAdLoader extends AbstractAdLoader<PopupAd, PopupAdRequest> {

    public static class Builder implements AdLoader.Builder<PopupAd, Builder, PopupAdLoader> {
        private AdLoadListener<PopupAd> mAdLoadListener;
        private String mExt;

        @NonNull
        public PopupAdLoader build() {
            return new PopupAdLoader(this);
        }

        @NonNull
        public /* bridge */ /* synthetic */ AdLoader.Builder withAdLoadListener(@Nullable AdLoadListener adLoadListener) {
            return withAdLoadListener((AdLoadListener<PopupAd>) adLoadListener);
        }

        @NonNull
        public Builder withAdLoadListener(@Nullable AdLoadListener<PopupAd> adLoadListener) {
            this.mAdLoadListener = adLoadListener;
            return this;
        }

        @NonNull
        public Builder withExt(String str) {
            this.mExt = str;
            return this;
        }
    }

    public PopupAdLoader(Builder builder) {
        super(builder.mAdLoadListener, builder.mExt);
    }

    @Override // sg.bigo.ads.controller.loader.AbstractAdLoader
    @Nullable
    public final /* synthetic */ Ad a(g gVar) {
        Ad adInstance;
        if (gVar.a.x() != 20) {
            return (PopupAd) super.a(gVar);
        }
        if (gVar.a.x() != 20) {
            return null;
        }
        int iW = gVar.a.w();
        if (iW == 1 || iW == 2) {
            if (a.a == null) {
                a.a = (k.a) sg.bigo.ads.common.r.a.a("sg.bigo.ads.api.INAdCreator", k.a.class);
            }
            k.a aVar = a.a;
            if (aVar == null) {
                return null;
            }
            adInstance = aVar.getAdInstance(gVar);
            if (!(adInstance instanceof PopupAd)) {
                return null;
            }
        } else {
            if (iW != 3) {
                return null;
            }
            if (a.b == null) {
                a.b = (k.a) sg.bigo.ads.common.r.a.a("sg.bigo.ads.api.IBAdCreator", k.a.class);
            }
            k.a aVar2 = a.b;
            if (aVar2 == null) {
                return null;
            }
            adInstance = aVar2.getAdInstance(gVar);
            if (!(adInstance instanceof PopupAd)) {
                return null;
            }
        }
        return (PopupAd) adInstance;
    }
}
