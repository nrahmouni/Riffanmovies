package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class m extends i<n> {
    private RelativeLayout a;

    public m(@NonNull Activity activity) {
        super(activity);
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public void D() {
        super.D();
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public int R() {
        return R.layout.bigo_ad_activity_interstitial_banner;
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final boolean S() {
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final boolean f() {
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public void g(@LayoutRes int i) {
        T t3 = this.y;
        if (t3 == 0) {
            a("Illegal InterstitialAd.");
            return;
        }
        ((n) t3).y = new sg.bigo.ads.ad.banner.g() { // from class: sg.bigo.ads.ad.interstitial.m.1
            public final void a() {
                m.this.d(true);
            }

            public final void a(String str) {
            }

            public final void a(sg.bigo.ads.common.i iVar, sg.bigo.ads.api.core.e eVar) {
            }

            public final void b() {
            }
        };
        this.a = (RelativeLayout) this.z.findViewById(R.id.inter_banner_container);
        n nVar = (n) this.y;
        if (!sg.bigo.ads.common.n.d.b()) {
            sg.bigo.ads.common.utils.t.a("adView() must run on UI thread");
        }
        View viewC = nVar.x.c();
        nVar.a(viewC, false);
        if (viewC != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            sg.bigo.ads.common.utils.u.a(viewC, this.a, layoutParams, 0);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final void m() {
    }
}
