package sg.bigo.ads.ad.e;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.i;
import sg.bigo.ads.ad.interstitial.k;
import sg.bigo.ads.ad.interstitial.s;
import sg.bigo.ads.ad.interstitial.w;
import sg.bigo.ads.ad.interstitial.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
class e extends x {

    @Nullable
    public h H;
    private boolean L;
    private boolean M;

    public e(@NonNull Activity activity) {
        super(activity);
        this.L = true;
        this.M = false;
    }

    public static /* synthetic */ boolean d(e eVar) {
        eVar.M = true;
        return true;
    }

    public static /* synthetic */ boolean h(e eVar) {
        ((sg.bigo.ads.ad.interstitial.a) eVar).e = true;
        return true;
    }

    public final void C() {
        if (G()) {
            F();
        }
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void N() {
        super.N();
        k kVar = ((i) this).y;
        if (kVar == null) {
            return;
        }
        if (kVar instanceof h) {
            this.H = (h) kVar;
        }
        if (this.H == null) {
            a("Illegal static content.");
        }
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void W() {
        if (this.L && c() == 0) {
            d(true);
        }
    }

    public final int Y() {
        return ((sg.bigo.ads.ad.interstitial.a) this).b.a("interstitial_video_style.video_play_page.icon_strategy") == 2 ? 2 : 1;
    }

    @NonNull
    public final w b() {
        w wVarB = super.b();
        if (!this.L) {
            wVarB.b = 0;
            wVarB.c = -1;
        }
        return wVarB;
    }

    public final boolean f(boolean z) {
        if (((sg.bigo.ads.ad.interstitial.a) this).p.get() && !this.M) {
            AdCountDownButton adCountDownButton = ((i) this).A;
            if (adCountDownButton != null) {
                adCountDownButton.d();
            }
            h hVar = this.H;
            if (hVar != null) {
                this.M = true;
                hVar.H();
            }
        }
        return super.f(z);
    }

    public final void x() {
        super.x();
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton != null) {
            adCountDownButton.setShowCloseButtonInCountdown(this.L);
        }
    }

    public final void y() {
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton == null) {
            return;
        }
        if (adCountDownButton.getVisibility() != 0) {
            ((i) this).A.setVisibility(0);
            sg.bigo.ads.ad.interstitial.c.b(((i) this).A);
        }
        if (c() == 0) {
            int i = ((sg.bigo.ads.ad.interstitial.a) this).h.c;
            if (i < 0 && ((s) ((i) this).y).E().x() != 4) {
                i = 15;
            }
            ((i) this).A.a(i, new AdCountDownButton.b() { // from class: sg.bigo.ads.ad.e.e.1
                public final void a() {
                    sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.e.e.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (((i) e.this).A != null) {
                                ((i) e.this).A.d();
                            }
                            e eVar = e.this;
                            if (eVar.H == null || eVar.M) {
                                sg.bigo.ads.common.t.a.a(2, "", "Failed to claim reward because of null RewardVideoAd.");
                            } else {
                                e.d(e.this);
                                e.this.H.H();
                            }
                            if (((sg.bigo.ads.ad.interstitial.a) e.this).r != null) {
                                ((sg.bigo.ads.ad.interstitial.a) e.this).r.y.a(null);
                            }
                            if (((sg.bigo.ads.ad.interstitial.a) e.this).h.j == 3) {
                                e.h(e.this);
                                sg.bigo.ads.common.t.a.a(0, 4, "Interstitial Static", "auto click when force staying finish");
                                ((s) ((i) e.this).y).x.a(8, 22);
                            }
                        }
                    });
                }
            });
        }
    }
}
