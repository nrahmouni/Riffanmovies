package sg.bigo.ads.ad.d;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.d.w;
import sg.bigo.ads.ad.interstitial.i;
import sg.bigo.ads.ad.interstitial.p;
import sg.bigo.ads.ad.interstitial.q;
import sg.bigo.ads.ad.interstitial.r;
import sg.bigo.ads.ad.interstitial.s;
import sg.bigo.ads.ad.interstitial.y;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.api.core.BaseAdActivityImpl;
import sg.bigo.ads.common.utils.n;
import sg.bigo.ads.controller.landing.LandingPageStyleConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class h extends y implements f.a {
    private w H;
    private sg.bigo.ads.ad.interstitial.c.w L;

    public h(@NonNull Activity activity) {
        super(activity);
        activity.overridePendingTransition(0, 0);
    }

    private boolean ar() {
        sg.bigo.ads.core.a.a aVarE = ((s) ((i) this).y).E();
        sg.bigo.ads.ad.interstitial.a.b bVar = ((s) ((i) this).y).y;
        return (aVarE.bg() == null) && (bVar == null || !bVar.b());
    }

    private w as() {
        if (this.H == null) {
            this.H = sg.bigo.ads.ad.interstitial.d.a.a(((q) this).C, this.c, n());
        }
        return this.H;
    }

    private sg.bigo.ads.ad.interstitial.c.w at() {
        if (this.L == null) {
            this.L = sg.bigo.ads.ad.interstitial.d.a.b(((q) this).C, this.c, n());
        }
        return this.L;
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final void I() {
        MediaView mediaView;
        ViewGroup viewGroup = ((q) this).D;
        if (viewGroup == null || (mediaView = (MediaView) viewGroup.findViewById(R.id.inter_media)) == null) {
            return;
        }
        as().a((ViewGroup) mediaView);
    }

    public final boolean O() {
        return true;
    }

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

    @CallSuper
    public final void X() {
        super.X();
        ((BaseAdActivityImpl) this).I.overridePendingTransition(0, 0);
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final void a(@NonNull ViewGroup viewGroup) {
        as().c(viewGroup);
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final void a(boolean z) {
    }

    @Override // sg.bigo.ads.ad.interstitial.b.a.InterfaceC0016a
    public final void a(boolean z, boolean z2) {
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton != null) {
            adCountDownButton.d();
        }
        if (z2 && c() == 0) {
            a(((y) this).G, new Runnable() { // from class: sg.bigo.ads.ad.d.h.1
                @Override // java.lang.Runnable
                public final void run() {
                    h.this.ag();
                    if (h.this.J()) {
                        h.this.l(1);
                        return;
                    }
                    VideoController videoControllerAa = h.this.aa();
                    if (videoControllerAa != null) {
                        videoControllerAa.play();
                    }
                }
            });
        }
    }

    public final boolean ad() {
        at().i();
        return false;
    }

    public final boolean aj() {
        return !this.p.get();
    }

    public final LandingPageStyleConfig an() {
        int iN = at().n();
        int iO = at().o();
        ViewGroup viewGroup = ((q) this).D;
        return new LandingPageStyleConfig(sg.bigo.ads.ad.interstitial.f.e.class, 1, iN, iO, viewGroup != null ? viewGroup.getMeasuredHeight() : 0, r.a(((q) this).C, 0), 0.8f);
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    @NonNull
    public final sg.bigo.ads.ad.interstitial.w b() {
        sg.bigo.ads.ad.interstitial.w wVar = new sg.bigo.ads.ad.interstitial.w();
        m mVar = this.c;
        if (mVar != null) {
            wVar.f = mVar.c("video_play_page.media_view_clickable_switch");
            wVar.h = this.c.c("video_play_page.ad_component_clickable_switch");
            wVar.g = this.c.c("video_play_page.other_space_clickable_switch");
            wVar.i = this.c.a("video_play_page.click_type");
            wVar.k = this.c.c("layer.other_space_clickable_switch");
            wVar.l = this.c.a("layer.click_type");
            wVar.c = this.c.a("video_play_page.force_staying_time");
            wVar.e = this.c.a("layer.force_staying_time");
            wVar.j = this.c.a("video_play_page.auto_click");
            wVar.m = this.c.a("video_play_page.time_for_auto_click", -1);
            wVar.n = this.c.a("video_play_page.time_for_show_backup", -1);
            this.d = true;
            wVar.a = false;
            wVar.b = 0;
            wVar.d = false;
        }
        return wVar;
    }

    public final void d_() {
        e(true);
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final boolean f(boolean z) {
        int iC = c();
        if (!J() || iC != 0) {
            return z;
        }
        b(true);
        l(3);
        return c() == 0;
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final void g(@LayoutRes int i) {
        super.g(i);
        if (((q) this).D == null) {
            return;
        }
        p pVar = this.r;
        if (pVar != null) {
            pVar.b();
        }
        as().g(((q) this).D);
        as().h(((q) this).D);
        as().d(((q) this).D);
        as().a(o(R.id.inter_container), ((q) this).D.findViewById(R.id.media_layout));
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final void h() {
        super.h();
        if (((i) this).A == null) {
            as().q();
            at().q();
        }
    }

    public final void i(boolean z) {
        super.i(z);
        ae();
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final void j() {
        super.j();
        if (((i) this).A == null) {
            as().p();
            at().p();
        }
    }

    public final void k(int i) {
        as();
        w.a(((q) this).D, this.f43l);
        n nVarE = as().e(((q) this).D);
        this.u = nVarE;
        if (nVarE == null) {
            as().f(((q) this).D);
        }
    }

    public final void l(int i) {
        int iA;
        if (((q) this).D == null) {
            return;
        }
        if (c() != 0) {
            sg.bigo.ads.common.t.a.a(0, "PopupVideoActivityImpl", "end page can be shown but current page is not main");
            return;
        }
        if (this.p.get() && ar()) {
            return;
        }
        View viewFindViewById = ((q) this).D.findViewById(R.id.inter_btn_cta);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(this.n);
        }
        View viewFindViewById2 = ((q) this).D.findViewById(R.id.inter_btn_mute);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(4);
        }
        MediaView mediaView = (MediaView) ((q) this).D.findViewById(R.id.inter_media);
        if (mediaView == null || (iA = at().a(mediaView, (s) ((i) this).y, this.p.get())) == 0) {
            return;
        }
        at().g(((q) this).D);
        at().c(((q) this).D);
        at().f(((q) this).D);
        at().a(((i) this).A, ((q) this).D, this);
        at().d(((q) this).D);
        f(iA);
        sg.bigo.ads.core.d.b.a(((s) ((i) this).y).E(), c(), i);
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final void p() {
        as().a(((i) this).A, ((q) this).D, this);
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final void s() {
        e(true);
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final void u() {
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final void x() {
        super.x();
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton != null) {
            adCountDownButton.setShowCloseButtonInCountdown(false);
            ((i) this).A.setTakeoverTickEvent(false);
        }
    }
}
