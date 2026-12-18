package sg.bigo.ads.ad.e;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.d.m;
import sg.bigo.ads.ad.interstitial.i;
import sg.bigo.ads.ad.interstitial.k;
import sg.bigo.ads.ad.interstitial.s;
import sg.bigo.ads.ad.interstitial.t;
import sg.bigo.ads.ad.interstitial.w;
import sg.bigo.ads.ad.interstitial.y;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.core.BaseAdActivityImpl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
class g extends y {

    @Nullable
    public h H;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;

    public g(@NonNull Activity activity) {
        super(activity);
        this.L = true;
        this.M = false;
        this.N = false;
        this.O = false;
    }

    private void ar() {
        h hVar = this.H;
        if (hVar != null && !this.M) {
            this.M = true;
            hVar.H();
        } else if (hVar == null) {
            sg.bigo.ads.common.t.a.a(2, "", "Failed to claim reward because of null RewardVideoAd.");
        }
    }

    public static /* synthetic */ boolean f(g gVar) {
        gVar.O = true;
        return true;
    }

    public final void C() {
        if (G()) {
            F();
        }
    }

    public final void N() {
        super.N();
        k kVar = ((i) this).y;
        if (kVar == null) {
            return;
        }
        if (kVar instanceof h) {
            this.H = (h) kVar;
        }
        if (this.H == null || !ab()) {
            a("Illegal video content.");
        }
    }

    public final void W() {
        if (this.L && c() == 0) {
            d(true);
        }
    }

    public final int Y() {
        int i = ((sg.bigo.ads.ad.interstitial.a) this).b.a("interstitial_video_style.video_play_page.icon_strategy") != 2 ? 1 : 2;
        if (((sg.bigo.ads.ad.interstitial.a) this).p.get()) {
            return 3;
        }
        return i;
    }

    public final void a(boolean z, boolean z2) {
        super.a(z, z2);
        if (z || z2) {
            AdCountDownButton adCountDownButton = ((i) this).A;
            if (adCountDownButton != null) {
                adCountDownButton.d();
            }
            ar();
        }
    }

    public final void b(String str) {
        this.N = true;
        super.b(str);
    }

    public final boolean f(boolean z) {
        if (((sg.bigo.ads.ad.interstitial.a) this).p.get()) {
            AdCountDownButton adCountDownButton = ((i) this).A;
            if (adCountDownButton != null) {
                adCountDownButton.d();
            }
        } else if (!this.M && this.L && c() == 0 && !this.O) {
            final VideoController videoControllerAa = aa();
            new c(((BaseAdActivityImpl) this).I).a(new c.a() { // from class: sg.bigo.ads.ad.e.g.1
                private int c = -1;
                private boolean d = false;
                private boolean e = false;

                private void e() {
                    if (g.this.c() == 3) {
                        g.this.f(this.c);
                    }
                }

                public final void a() {
                    this.c = g.this.c();
                    g.this.f(3);
                    VideoController videoController = videoControllerAa;
                    if (videoController != null && videoController.isPlaying()) {
                        videoControllerAa.pause();
                        this.d = true;
                    }
                    h hVar = g.this.H;
                    if (hVar != null) {
                        sg.bigo.ads.core.d.b.a(hVar.E(), g.this.c(), 2);
                    }
                    g.this.Z().c();
                    ((y) g.this).G.b(false);
                }

                public final void b() {
                    VideoController videoController;
                    e();
                    if (!this.e && this.d && (videoController = videoControllerAa) != null && videoController.isPaused()) {
                        videoControllerAa.play();
                    }
                    g.this.Z().b();
                    ((y) g.this).G.a(false);
                }

                public final void c() {
                    this.e = true;
                    g.f(g.this);
                    if (g.this.K() || g.this.L()) {
                        g.this.T();
                        return;
                    }
                    if (((sg.bigo.ads.ad.interstitial.a) g.this).r != null && ((sg.bigo.ads.ad.interstitial.a) g.this).r.y.a()) {
                        e();
                    } else if (!((sg.bigo.ads.ad.interstitial.a) g.this).d && ((sg.bigo.ads.ad.interstitial.a) g.this).b.a("interstitial_video_style.video_play_page.skip_type") != 2) {
                        g.this.T();
                    } else {
                        e();
                        g.this.l(6);
                    }
                }

                public final void d() {
                    t tVarZ = g.this.Z();
                    if (tVarZ instanceof m) {
                        ((m) tVarZ).A();
                    }
                }
            });
            return false;
        }
        boolean zF = super.f(z);
        if (zF && (((sg.bigo.ads.ad.interstitial.a) this).p.get() || this.N)) {
            ar();
        }
        return zF;
    }

    public final void i(boolean z) {
        AdCountDownButton adCountDownButton;
        super.i(z);
        if (z || c() != 0 || this.L || (adCountDownButton = ((i) this).A) == null) {
            return;
        }
        adCountDownButton.setTakeoverTickEvent(false);
        ((i) this).A.a(15, null);
    }

    public final void m() {
        boolean z;
        super.m();
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.a) this).c;
        if (mVar != null) {
            z = this.L & (mVar.a("video_play_page.force_staying_time") != -1);
        } else {
            z = this.L & (((sg.bigo.ads.ad.interstitial.a) this).b.a("interstitial_video_style.style") != 2);
        }
        this.L = z;
        if (this.L) {
            return;
        }
        w wVar = ((sg.bigo.ads.ad.interstitial.a) this).h;
        wVar.b = 0;
        wVar.c = -1;
    }

    public final void q() {
        super.q();
        sg.bigo.ads.core.a.a aVarE = ((s) ((i) this).y).E();
        if (!((sg.bigo.ads.ad.interstitial.a) this).p.get() || aVarE.bg() == null || this.L) {
            return;
        }
        w wVar = ((sg.bigo.ads.ad.interstitial.a) this).h;
        wVar.b = 0;
        wVar.c = 15;
    }

    public final void x() {
        super.x();
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton != null) {
            adCountDownButton.setShowCloseButtonInCountdown(this.L);
        }
    }
}
