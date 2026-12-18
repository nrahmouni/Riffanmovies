package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.InterstitialAd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class n extends k<sg.bigo.ads.api.core.i> {
    private boolean A;
    private final AtomicBoolean B;

    @NonNull
    public final sg.bigo.ads.ad.banner.c<n> x;
    public sg.bigo.ads.ad.banner.g y;
    private final boolean z;

    public n(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        try {
            sg.bigo.ads.api.core.i iVar = (sg.bigo.ads.api.core.i) f();
            this.B = new AtomicBoolean(false);
            boolean zAu = iVar.au();
            this.z = zAu;
            sg.bigo.ads.ad.banner.c<n> cVar = new sg.bigo.ads.ad.banner.c<>(((sg.bigo.ads.ad.c) this).b.e, gVar, this, iVar, B(), new sg.bigo.ads.ad.banner.g() { // from class: sg.bigo.ads.ad.interstitial.n.1
                public final void a() {
                    if (n.this.y != null) {
                        n.this.y.a();
                    }
                }

                public final void a(String str) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialBannerAd", "InterstitialBannerAd onCustomJsOmImpression, adSessionId=".concat(String.valueOf(str)));
                    n.this.C();
                    sg.bigo.ads.core.d.b.a(((sg.bigo.ads.ad.c) n.this).b.a, (String) n.this.b("show_proportion", ""), n.this.i(), ((Integer) n.this.b("render_style", 0)).intValue());
                }

                public final void a(sg.bigo.ads.common.i iVar2, sg.bigo.ads.api.core.e eVar) {
                    n.this.a(iVar2, eVar);
                }

                public final void b() {
                    n.d(n.this);
                    if (n.this.n()) {
                        n.this.C();
                    }
                }
            }, zAu);
            this.x = cVar;
            cVar.b = 0;
        } catch (Exception unused) {
            throw new IllegalArgumentException("Error data type for ad!");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        if (this.B.compareAndSet(false, true)) {
            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialBannerAd", "InterstitialBannerAd report impression AdEvent");
            super.l();
        }
    }

    public static /* synthetic */ boolean d(n nVar) {
        nVar.A = true;
        return true;
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public Class<? extends sg.bigo.ads.controller.e.b<?>> A() {
        return m.class;
    }

    public sg.bigo.ads.core.mraid.n B() {
        return sg.bigo.ads.core.mraid.n.b;
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public final void b(@NonNull Activity activity) {
        super.b(activity);
        sg.bigo.ads.ad.banner.c<n> cVar = this.x;
        if (cVar != null) {
            cVar.n = new WeakReference(activity);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public void b(@NonNull sg.bigo.ads.api.b.d.a<InterstitialAd> aVar) {
        sg.bigo.ads.api.core.c cVar = ((sg.bigo.ads.ad.c) this).b.a;
        if (!(cVar instanceof sg.bigo.ads.api.core.i)) {
            aVar.a(this, 1021, 1250, "InterstitialBannerAd with invalid AdData class type.");
            return;
        }
        sg.bigo.ads.api.core.i iVar = (sg.bigo.ads.api.core.i) cVar;
        if (iVar.av() == null || TextUtils.isEmpty(iVar.av().c())) {
            aVar.a(this, 1022, 1252, "Empty content.");
        } else {
            this.x.a(new sg.bigo.ads.api.b.a.a() { // from class: sg.bigo.ads.ad.interstitial.n.2
                public final void a(sg.bigo.ads.api.core.d dVar) {
                }

                public final void b() {
                }
            });
            aVar.a(this);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public void destroyInMainThread() {
        this.y = null;
        super.destroyInMainThread();
        this.x.a();
    }

    @Nullable
    public String getCreativeId() {
        sg.bigo.ads.ad.banner.c<n> cVar = this.x;
        return cVar != null ? cVar.d() : "";
    }

    public final void h() {
        super.h();
        sg.bigo.ads.ad.banner.c<n> cVar = this.x;
        if (cVar != null) {
            cVar.f();
        }
    }

    public final void l() {
        if (!this.z || this.A) {
            C();
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialBannerAd", "BannerAd report impression AdEvent depend on om callback.");
        }
    }

    public final void m() {
        super.m();
        C();
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public final boolean y() {
        return false;
    }
}
