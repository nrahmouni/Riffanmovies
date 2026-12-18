package sg.bigo.ads.ad.interstitial.g;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.q;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.common.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends a {
    public TextView s;
    public TextView t;

    public b(@NonNull sg.bigo.ads.ad.b.c cVar, @NonNull m mVar, @NonNull p pVar) {
        super(cVar, mVar, pVar);
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public final void d(@NonNull q qVar) {
        ViewGroup viewGroup = this.k;
        if (viewGroup == null || qVar == null) {
            return;
        }
        this.s = (TextView) viewGroup.findViewById(R.id.inter_title);
        this.t = (TextView) this.k.findViewById(R.id.inter_description);
        sg.bigo.ads.ad.interstitial.d.a(this.s, -234881024);
        sg.bigo.ads.ad.interstitial.d.a(this.t, -234881024);
    }

    public final boolean d() {
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public final boolean g() {
        p pVar = this.h;
        return pVar != null && pVar.c > 960;
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public final int h() {
        return R.layout.bigo_ad_view_click_guide_1;
    }
}
