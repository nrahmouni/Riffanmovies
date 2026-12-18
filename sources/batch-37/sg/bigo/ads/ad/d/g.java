package sg.bigo.ads.ad.d;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.d.w;
import sg.bigo.ads.ad.interstitial.p;
import sg.bigo.ads.ad.interstitial.x;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.core.BaseAdActivityImpl;
import sg.bigo.ads.common.utils.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class g extends x implements f.a {
    private w H;

    public g(@NonNull Activity activity) {
        super(activity);
        activity.overridePendingTransition(0, 0);
    }

    private w ae() {
        if (this.H == null) {
            this.H = sg.bigo.ads.ad.interstitial.d.a.a(this.C, ((sg.bigo.ads.ad.interstitial.a) this).c, n());
        }
        return this.H;
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final boolean O() {
        return true;
    }

    @Override // sg.bigo.ads.ad.interstitial.x, sg.bigo.ads.ad.interstitial.i
    public final int R() {
        int iN = n();
        if (iN == 2) {
            return R.layout.bigo_ad_activity_pop_up_style_2;
        }
        if (iN == 3) {
            return R.layout.bigo_ad_activity_pop_up_style_3;
        }
        if (iN == 4) {
            return R.layout.bigo_ad_activity_pop_up_style_4;
        }
        if (iN != 5) {
            return iN != 6 ? R.layout.bigo_ad_activity_pop_up_style_1 : R.layout.bigo_ad_activity_pop_up_style_6;
        }
        return R.layout.bigo_ad_activity_pop_up_style_5;
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    @CallSuper
    public final void X() {
        super.X();
        ((BaseAdActivityImpl) this).I.overridePendingTransition(0, 0);
    }

    public final void a(@NonNull ViewGroup viewGroup) {
        ae().c(viewGroup);
    }

    public final void a(boolean z) {
    }

    @Override // sg.bigo.ads.ad.interstitial.x
    public final void ad() {
        MediaView mediaView;
        ViewGroup viewGroup = this.D;
        if (viewGroup == null || (mediaView = (MediaView) viewGroup.findViewById(R.id.inter_media)) == null) {
            return;
        }
        if (!this.G) {
            mediaView.setMediaAreaClickable(false);
        }
        ae().a(mediaView);
    }

    @Override // sg.bigo.ads.ad.d.f.a
    public final void d_() {
        e(true);
    }

    @Override // sg.bigo.ads.ad.interstitial.x
    public final boolean f(boolean z) {
        b(true);
        return true;
    }

    @Override // sg.bigo.ads.ad.interstitial.x, sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.i
    public final void g(@LayoutRes int i) {
        super.g(i);
        if (this.D == null) {
            return;
        }
        p pVar = ((sg.bigo.ads.ad.interstitial.a) this).r;
        if (pVar != null) {
            pVar.b();
        }
        ae().g(this.D);
        ae().h(this.D);
        ae().d(this.D);
        ae().a(o(R.id.inter_container), this.D.findViewById(R.id.media_layout));
    }

    @Override // sg.bigo.ads.ad.interstitial.x, sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.i
    public final void h() {
        super.h();
        if (this.A == null) {
            ae().q();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.x, sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.i
    public final void j() {
        super.j();
        if (this.A == null) {
            ae().p();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.x
    public final void k(int i) {
        ae();
        w.a(this.D, ((sg.bigo.ads.ad.interstitial.a) this).l);
        n nVarE = ae().e(this.D);
        ((sg.bigo.ads.ad.interstitial.a) this).u = nVarE;
        if (nVarE == null) {
            ae().f(this.D);
        } else {
            nVarE.c();
        }
    }

    public final void p() {
        ae().a(this.A, this.D, this);
    }

    public final void u() {
    }
}
