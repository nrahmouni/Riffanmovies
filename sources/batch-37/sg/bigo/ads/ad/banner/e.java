package sg.bigo.ads.ad.banner;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.BannerAd;
import sg.bigo.ads.api.InnerBannerAd;
import sg.bigo.ads.api.core.i;
import sg.bigo.ads.core.mraid.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e extends sg.bigo.ads.ad.d<InnerBannerAd, i> implements InnerBannerAd {
    private final AtomicBoolean A;
    private boolean B;
    private AdError[] C;
    private boolean D;

    @Nullable
    private c<BannerAd> w;
    private FrameLayout x;
    private boolean y;
    private boolean z;

    public e(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        this.C = new AdError[1];
        this.D = false;
        this.A = new AtomicBoolean(false);
        if (gVar.a.w() == 3) {
            this.w = a(gVar, this.C);
        }
    }

    private boolean A() {
        try {
            return ((i) f()).ay();
        } catch (Exception unused) {
            return false;
        }
    }

    @Nullable
    private c<BannerAd> a(sg.bigo.ads.api.core.g gVar, @NonNull AdError[] adErrorArr) {
        try {
            i iVar = (i) f();
            this.y = iVar.au();
            Context context = ((sg.bigo.ads.ad.c) this).b.e;
            int iC = gVar.c.c();
            return new c<>(context, gVar, this, iVar, (iC == 3 || iC == 4) ? n.b : n.a, new g() { // from class: sg.bigo.ads.ad.banner.e.1
                public final void a() {
                }

                public final void a(String str) {
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "BannerAd onCustomJsOmImpression, adSessionId=".concat(String.valueOf(str)));
                    e.this.z();
                    sg.bigo.ads.core.d.b.a(e.this.f(), (String) e.this.b("show_proportion", ""), e.this.i(), ((Integer) e.this.b("render_style", 0)).intValue());
                }

                public final void a(sg.bigo.ads.common.i iVar2, sg.bigo.ads.api.core.e eVar) {
                    e.this.a(iVar2, eVar);
                }

                public final void b() {
                    e.b(e.this);
                    if (e.this.n()) {
                        e.this.z();
                    }
                }
            }, this.y);
        } catch (Exception unused) {
            adErrorArr[0] = new AdError(1200, "Unable to init banner ad due to invalid ad data");
            return null;
        }
    }

    private void a(boolean z) {
        if (this.w == null) {
            return;
        }
        final i iVar = (i) f();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final sg.bigo.ads.api.b.a.a aVar = new sg.bigo.ads.api.b.a.a() { // from class: sg.bigo.ads.ad.banner.e.3
            public final void a(sg.bigo.ads.api.core.d dVar) {
                sg.bigo.ads.core.d.b.a(iVar, "banner_load_cost", SystemClock.elapsedRealtime() - jElapsedRealtime, 0, (Map<String, String>) null);
                sg.bigo.ads.common.t.a.a(1, 5, "BannerAd", "Failed to load banner media.");
            }

            public final void b() {
                sg.bigo.ads.core.d.b.a(iVar, "banner_load_cost", SystemClock.elapsedRealtime() - jElapsedRealtime, 1, (Map<String, String>) null);
                sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "banner load success");
            }
        };
        if (z) {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Banner load when onAdLoaded() ");
            this.w.a(aVar);
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Banner load when adView() ");
            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.banner.e.4
                @Override // java.lang.Runnable
                public final void run() {
                    if (e.this.w.b(aVar)) {
                        return;
                    }
                    aVar.a(new sg.bigo.ads.api.core.d(3001, 10102, "Adx media load error when load"));
                }
            });
        }
    }

    public static /* synthetic */ boolean b(e eVar) {
        eVar.z = true;
        return true;
    }

    @Nullable
    private AdError x() {
        if (this.w == null) {
            AdError[] adErrorArr = this.C;
            AdError adError = adErrorArr[0];
            if (adError == null) {
                return new AdError(1201, "Failed to create html ads.");
            }
            adErrorArr[0] = null;
            return adError;
        }
        try {
            i iVar = (i) f();
            if (iVar.av() != null && !TextUtils.isEmpty(iVar.av().c())) {
                return null;
            }
            return new AdError(1202, "Empty content.");
        } catch (Exception unused) {
            return new AdError(1200, "BannerAd with invalid AdData class type.");
        }
    }

    private void y() {
        if (!this.B) {
            this.B = true;
        }
        sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.ad.banner.e.2
            @Override // java.lang.Runnable
            public final void run() {
                f.a.a().b(e.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        if (this.A.compareAndSet(false, true)) {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "BannerAd report impression AdEvent");
            super.l();
        }
    }

    public final void a(long j) {
        a("attach_render_cost", Long.valueOf(j));
    }

    @Nullable
    @UiThread
    public final View adView() {
        c<BannerAd> cVar = this.w;
        if (cVar == null) {
            return null;
        }
        if (!cVar.r) {
            a(false);
        }
        View viewC = this.w.c();
        if (this.x == null) {
            this.x = new FrameLayout(viewC.getContext());
        }
        this.x.removeAllViews();
        this.x.addView(viewC);
        t();
        a(this.x, this.D);
        return this.x;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final void destroyInMainThread() {
        super.destroyInMainThread();
        c<BannerAd> cVar = this.w;
        if (cVar != null) {
            cVar.a();
        }
        y();
        sg.bigo.ads.core.d.b.a(f(), SystemClock.elapsedRealtime() - ((sg.bigo.ads.ad.c) this).j);
    }

    @Nullable
    public final String getCreativeId() {
        c<BannerAd> cVar = this.w;
        return cVar != null ? cVar.d() : "";
    }

    public final int getHeight() {
        c<BannerAd> cVar = this.w;
        if (cVar == null) {
            return 0;
        }
        i iVar = cVar.k;
        return (iVar == null || iVar.av() == null || cVar.k.av().a() <= 0 || cVar.k.av().b() <= 0) ? cVar.i().getHeight() : cVar.k.av().b();
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final sg.bigo.ads.api.core.c getInnerBannerAdData() {
        return f();
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final WebView getWebView() {
        c<BannerAd> cVar = this.w;
        if (cVar == null) {
            return null;
        }
        return cVar.a;
    }

    public final int getWidth() {
        c<BannerAd> cVar = this.w;
        if (cVar == null) {
            return 0;
        }
        i iVar = cVar.k;
        return (iVar == null || iVar.av() == null || cVar.k.av().a() <= 0 || cVar.k.av().b() <= 0) ? cVar.i().getWidth() : cVar.k.av().a();
    }

    public final void h() {
        c<BannerAd> cVar = this.w;
        if (cVar != null) {
            b.g(cVar);
            Ad ad = cVar.j;
            if (ad instanceof e) {
                ((e) ad).a(b.i(cVar));
            }
        }
        super.h();
        c<BannerAd> cVar2 = this.w;
        if (cVar2 != null) {
            cVar2.f();
        }
        y();
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final void handleInnerBannerAdResponse(@NonNull sg.bigo.ads.api.b.d.a<InnerBannerAd> aVar) {
        String str;
        this.B = false;
        AdError adErrorX = x();
        if (adErrorX != null) {
            aVar.a(this, AdError.ERROR_CODE_INTERNAL_ERROR, adErrorX.getCode(), adErrorX.getMessage());
            return;
        }
        i.a aVarAw = this.w.k.aw();
        if ((aVarAw != null && aVarAw.a()) && !A()) {
            try {
                i iVar = (i) f();
                sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Banner load when onAdLoaded() ");
                if (f.a.a().a(this)) {
                    this.B = true;
                    iVar.az();
                    a(true);
                } else {
                    str = "Banner preload limit 3 BannerAds.";
                    sg.bigo.ads.common.t.a.a(0, 5, "BannerAd", str);
                }
            } catch (Exception unused) {
                str = "Banner preload, not BannerAdData type.";
            }
        }
        aVar.a(this);
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final boolean isInnerBannerAdFromAutoRefresh() {
        return A();
    }

    public final void l() {
        if (!this.y || this.z) {
            z();
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "BannerAd report impression AdEvent depend on om callback.");
        }
    }

    public final void m() {
        super.m();
        z();
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final void markFromAutoFresh(sg.bigo.ads.api.core.c cVar) {
        this.D = true;
        if (cVar instanceof i) {
            ((i) cVar).ax();
        }
        a();
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final int updateFormOpenTimes() {
        return b_();
    }
}
