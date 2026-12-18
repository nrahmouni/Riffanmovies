package sg.bigo.ads.ad.e;

import android.app.Activity;
import androidx.annotation.NonNull;
import okhttp3.HttpUrl;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.i;
import sg.bigo.ads.ad.interstitial.k;
import sg.bigo.ads.api.core.BaseAdActivityImpl;
import sg.bigo.ads.common.utils.n;
import sg.bigo.ads.common.utils.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d extends sg.bigo.ads.ad.interstitial.h.a {
    private h e;
    private boolean f;
    private boolean g;
    private n h;

    public d(@NonNull Activity activity) {
        super(activity);
        this.f = false;
        this.g = false;
    }

    public static /* synthetic */ boolean e(d dVar) {
        dVar.f = true;
        return true;
    }

    public static /* synthetic */ void h(d dVar) {
        n nVar = dVar.h;
        if (nVar != null) {
            nVar.d();
        }
        AdCountDownButton adCountDownButton = ((i) dVar).A;
        if (adCountDownButton != null) {
            adCountDownButton.b();
        }
    }

    public static /* synthetic */ boolean i(d dVar) {
        dVar.g = true;
        return true;
    }

    public static /* synthetic */ void k(d dVar) {
        n nVar = dVar.h;
        if (nVar != null) {
            nVar.c();
        }
        AdCountDownButton adCountDownButton = ((i) dVar).A;
        if (adCountDownButton != null) {
            adCountDownButton.c();
        }
    }

    public final void N() {
        super.N();
        k kVar = ((i) this).y;
        if (kVar == null) {
            return;
        }
        if (kVar instanceof h) {
            this.e = (h) kVar;
        } else {
            a("Illegal SAB content.");
        }
        if (((i) this).A != null) {
            this.h = new n(r.a.a(1)) { // from class: sg.bigo.ads.ad.e.d.1
                public final void a() {
                    sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.e.d.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (d.this.e == null || d.this.f) {
                                sg.bigo.ads.common.t.a.a(2, HttpUrl.FRAGMENT_ENCODE_SET, "Failed to claim reward because of null RewardVideoAd.");
                            } else {
                                d.e(d.this);
                                d.this.e.H();
                            }
                            if (((i) d.this).A != null) {
                                ((i) d.this).A.d();
                            }
                        }
                    });
                }

                public final void a(long j2) {
                    if (((i) d.this).A != null) {
                        ((i) d.this).A.a(j2);
                    }
                }
            };
            ((i) this).A.setVisibility(0);
            ((i) this).A.setTakeoverTickEvent(true);
            ((i) this).A.setShowCloseButtonInCountdown(true);
            ((i) this).A.a(1, null);
            this.h.c();
        }
    }

    public final void d(boolean z) {
        if (((i) this).A.getVisibility() != 0) {
            return;
        }
        if (!this.f) {
            new c(((BaseAdActivityImpl) this).I).a(new c.a() { // from class: sg.bigo.ads.ad.e.d.2
                public final void a() {
                    d.h(d.this);
                }

                public final void b() {
                }

                public final void c() {
                    d.i(d.this);
                    d.this.T();
                }

                public final void d() {
                    d.k(d.this);
                }
            });
            return;
        }
        n nVar = this.h;
        if (nVar != null) {
            nVar.b();
            this.h = null;
        }
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton != null) {
            adCountDownButton.d();
        }
        super.d(true);
    }

    public final boolean e() {
        return true;
    }

    public final boolean k() {
        return this.f;
    }
}
