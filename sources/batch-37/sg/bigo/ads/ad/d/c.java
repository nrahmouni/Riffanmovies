package sg.bigo.ads.ad.d;

import android.content.Context;
import androidx.annotation.NonNull;
import sg.bigo.ads.ad.interstitial.n;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.popup.PopupAd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c extends n implements PopupAd {
    public c(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
    }

    @Override // sg.bigo.ads.ad.interstitial.n, sg.bigo.ads.ad.interstitial.k
    public final Class<? extends sg.bigo.ads.controller.e.b<?>> A() {
        return b.class;
    }

    @Override // sg.bigo.ads.ad.interstitial.n
    public final sg.bigo.ads.core.mraid.n B() {
        return sg.bigo.ads.core.mraid.n.c;
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public final void a(Context context) {
        if (sg.bigo.ads.controller.landing.d.a(context, b.class, this)) {
            return;
        }
        a(AdError.ERROR_CODE_FULLSCREEN_AD_FAILED_TO_OPEN, "This ad cannot be open");
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public final int x() {
        return ((sg.bigo.ads.ad.c) this).b.b.c();
    }
}
