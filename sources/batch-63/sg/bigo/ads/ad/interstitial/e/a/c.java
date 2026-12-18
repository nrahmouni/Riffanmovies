package sg.bigo.ads.ad.interstitial.e.a;

import androidx.annotation.NonNull;
import sg.bigo.ads.api.AdTag;
import sg.bigo.ads.api.a.m;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c extends b {
    public final boolean a;

    public c(@NonNull m mVar, boolean z) {
        super(mVar.a("icon_ads.is_display_layer", 0), mVar.a("icon_ads.ad_component_layout_layer", 1), mVar.a("icon_ads.cta_color_layer", 1), mVar.a("icon_ads.icon_color_layer", 1), mVar.a("icon_ads.icon_num_layer", 20), mVar.a("icon_ads.ad_component_show_time_layer", 0), mVar.a("icon_ads.rotate_time_layer", 2), mVar.a("icon_ads.click_type_layer", 3));
        this.a = z;
    }

    @Override // sg.bigo.ads.ad.interstitial.e.a.b
    public final int c() {
        if (!this.a) {
            return super.c();
        }
        int i = this.c;
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case AdTag.MEDIA_VIEW /* 5 */:
            case AdTag.DESCRIPTION /* 6 */:
                return i;
            default:
                return 1;
        }
    }
}
