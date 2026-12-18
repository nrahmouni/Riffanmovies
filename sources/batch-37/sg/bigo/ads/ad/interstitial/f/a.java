package sg.bigo.ads.ad.interstitial.f;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;
import sg.bigo.ads.api.core.BaseAdActivityImpl;
import sg.bigo.ads.controller.landing.LandingPageStyleConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a extends d {
    public a(@NonNull Activity activity) {
        super(activity);
    }

    public final int a() {
        return R.layout.bigo_ad_activity_interstitial_landingpage_7_8;
    }

    @Override // sg.bigo.ads.ad.interstitial.f.d, sg.bigo.ads.controller.landing.c
    public final void b() {
        super.b();
        View viewO = o(R.id.inter_webview_close);
        LandingPageStyleConfig landingPageStyleConfig = ((d) this).a;
        if (landingPageStyleConfig == null || viewO == null || landingPageStyleConfig.a != 8) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewO.getLayoutParams();
        layoutParams.gravity = 8388661;
        layoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(((BaseAdActivityImpl) this).I, 20);
    }
}
