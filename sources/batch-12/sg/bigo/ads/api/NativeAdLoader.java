package sg.bigo.ads.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.controller.loader.AbstractAdLoader;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class NativeAdLoader extends AbstractAdLoader<NativeAd, NativeAdRequest> {

    public static class Builder implements AdLoader.Builder<NativeAd, Builder, NativeAdLoader> {
        private AdLoadListener<NativeAd> mAdLoadListener;
        private String mExt;

        @NonNull
        public NativeAdLoader build() {
            return new NativeAdLoader(this);
        }

        @NonNull
        public /* bridge */ /* synthetic */ AdLoader.Builder withAdLoadListener(@Nullable AdLoadListener adLoadListener) {
            return withAdLoadListener((AdLoadListener<NativeAd>) adLoadListener);
        }

        @NonNull
        public Builder withAdLoadListener(@Nullable AdLoadListener<NativeAd> adLoadListener) {
            this.mAdLoadListener = adLoadListener;
            return this;
        }

        @NonNull
        public Builder withExt(String str) {
            this.mExt = str;
            return this;
        }
    }

    public NativeAdLoader(Builder builder) {
        super(builder.mAdLoadListener, builder.mExt);
    }

    @Nullable
    public final /* synthetic */ Ad a(g gVar) {
        Map map;
        if (gVar.a.x() != 1) {
            return (NativeAd) super.a(gVar);
        }
        sg.bigo.ads.ad.b.c cVarA = sg.bigo.ads.ad.b.a.a(gVar);
        if (cVarA != null) {
            sg.bigo.ads.api.core.c cVar = (sg.bigo.ads.core.a.a) cVarA.f();
            if ((cVar instanceof sg.bigo.ads.controller.c.b) && cVar.al() && (map = ((sg.bigo.ads.controller.c.b) cVar).B) != null && !q.a("ctr") && !q.a("1") && !map.containsKey("ctr")) {
                map.put("ctr", "1");
            }
        }
        return cVarA;
    }
}
