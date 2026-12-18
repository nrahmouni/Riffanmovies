package sg.bigo.ads.ad.interstitial.i;

import android.app.Activity;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.d.w;
import sg.bigo.ads.ad.interstitial.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b extends a {
    private w c;

    public b(@NonNull Activity activity) {
        super(activity);
    }

    private w b() {
        if (this.c == null) {
            this.c = sg.bigo.ads.ad.interstitial.d.a.a(((q) this).C, ((a) this).b, 0);
        }
        return this.c;
    }

    public final boolean O() {
        return true;
    }

    public final int R() {
        return R.layout.bigo_ad_activity_popup_vpaid;
    }

    public final void g(int i) {
        super.g(i);
        b().a(o(R.id.inter_container), o(R.id.media_layout));
        b().g(((q) this).D);
    }
}
