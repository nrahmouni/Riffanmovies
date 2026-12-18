package sg.bigo.ads.ad.c;

import android.os.SystemClock;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.ad.c.b.AnonymousClass1;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.InnerBannerAd;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.i;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.p.e;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class d implements sg.bigo.ads.ad.b.c.b, InnerBannerAd {

    @Nullable
    private sg.bigo.ads.ad.b.c a;

    @Nullable
    private sg.bigo.ads.ad.c.b b;
    private Boolean c;
    private b d;
    private sg.bigo.ads.ad.c.a.a e;

    @Nullable
    private c f;
    private int g;
    private int h;
    private boolean i;
    private final g j;
    private long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private sg.bigo.ads.api.b.d.a<InnerBannerAd> f21l;
    private final a m;
    private sg.bigo.ads.ad.b.c.a n;

    public class a implements AdInteractionListener {

        @Nullable
        public AdInteractionListener a;

        public a() {
        }

        public final void onAdClicked() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdClicked();
            }
        }

        public final void onAdClosed() {
        }

        public final void onAdError(@NonNull AdError adError) {
            if (this.a != null) {
                if (adError.getCode() == 2002 && d.g(d.this)) {
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerNativeAd", "don't call onAdError when video has impressed");
                } else {
                    this.a.onAdError(adError);
                }
            }
        }

        public final void onAdImpression() {
            d.this.k = SystemClock.elapsedRealtime();
            if (d.this.e != null && d.this.f != null) {
                d.this.e.a(d.this.f.b);
            }
            if (d.this.a != null) {
                d.this.a.a(d.this.n);
            }
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdImpression();
            }
        }

        public final void onAdOpened() {
        }
    }

    public class b {
        public sg.bigo.ads.api.b.d.a<NativeAd> a;
        public sg.bigo.ads.api.b.d.a<NativeAd> b;

        public b(@NonNull final sg.bigo.ads.api.b.d.a<InnerBannerAd> aVar) {
            this.a = new sg.bigo.ads.api.b.d.a<NativeAd>() { // from class: sg.bigo.ads.ad.c.d.b.1
                public final /* synthetic */ void a(Ad ad) {
                    boolean z = false;
                    if (d.this.e == null) {
                        d.c(d.this);
                        d.this.a((sg.bigo.ads.api.b.d.a<InnerBannerAd>) aVar, 1, false);
                        return;
                    }
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerNativeAd", "native-banner icon load success");
                    d.d(d.this);
                    if (d.this.b != null) {
                        sg.bigo.ads.ad.c.a.a aVar2 = d.this.e;
                        ImageView imageView = d.this.b.a;
                        if (d.this.a != null && d.this.a.n()) {
                            z = true;
                        }
                        aVar2.a(imageView, z);
                    }
                    d.this.a(1, 3);
                    d.this.a((sg.bigo.ads.api.b.d.a<InnerBannerAd>) aVar, 1, true);
                }

                public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerNativeAd", "native-banner icon load failed");
                    d.c(d.this);
                    if (i2 == 10103) {
                        d.this.a(1, 1);
                    } else {
                        d.this.a(1, 4);
                    }
                    d.this.a((sg.bigo.ads.api.b.d.a<InnerBannerAd>) aVar, 1, false);
                }

                public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z3) {
                }
            };
            this.b = new sg.bigo.ads.api.b.d.a<NativeAd>() { // from class: sg.bigo.ads.ad.c.d.b.2
                public final /* synthetic */ void a(Ad ad) {
                    NativeAd nativeAd = (NativeAd) ad;
                    boolean z = false;
                    if (d.this.e == null) {
                        d.c(d.this);
                        d.this.a((sg.bigo.ads.api.b.d.a<InnerBannerAd>) aVar, 1, false);
                        return;
                    }
                    d.d(d.this);
                    b.a(b.this, nativeAd, 3);
                    sg.bigo.ads.ad.c.a.a aVar2 = d.this.e;
                    aVar2.a(new sg.bigo.ads.ad.c.a.a.2(aVar2), nativeAd instanceof sg.bigo.ads.ad.b.a.a);
                    sg.bigo.ads.ad.c.a.a aVar3 = d.this.e;
                    if (d.this.a != null && d.this.a.n()) {
                        z = true;
                    }
                    aVar3.a(z);
                    d.this.a((sg.bigo.ads.api.b.d.a<InnerBannerAd>) aVar, 1, true);
                }

                public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                    b bVar;
                    int i3;
                    NativeAd nativeAd = (NativeAd) ad;
                    sg.bigo.ads.common.t.a.a(0, 3, "BannerNativeAd", "native-banner main media load failed");
                    d.c(d.this);
                    if (i2 == 1401 || i2 == 10074 || i2 == 10103 || i2 == 1300) {
                        bVar = b.this;
                        i3 = 1;
                    } else {
                        bVar = b.this;
                        i3 = 4;
                    }
                    b.a(bVar, nativeAd, i3);
                    d.this.a((sg.bigo.ads.api.b.d.a<InnerBannerAd>) aVar, 1, false);
                }

                public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z3) {
                }
            };
        }

        public static /* synthetic */ void a(b bVar, NativeAd nativeAd, int i) {
            if (nativeAd instanceof sg.bigo.ads.ad.b.a.b) {
                d.this.a(3, i);
            } else if (nativeAd instanceof sg.bigo.ads.ad.b.a.a) {
                d.this.a(2, i);
            }
        }

        public final void a() {
            this.a = null;
            this.b = null;
        }
    }

    public d(@NonNull g gVar) {
        this.g = 0;
        this.h = 0;
        this.i = false;
        a aVar = new a();
        this.m = aVar;
        this.n = new sg.bigo.ads.ad.b.c.a() { // from class: sg.bigo.ads.ad.c.d.1
            public final void a() {
                if (d.this.e != null) {
                    d.this.e.f();
                }
            }
        };
        this.j = gVar;
        sg.bigo.ads.ad.b.c cVarA = sg.bigo.ads.ad.b.a.a(gVar);
        this.a = cVarA;
        if (cVarA != null) {
            cVarA.setAdInteractionListener(aVar);
            this.f = new c(gVar);
            this.b = new sg.bigo.ads.ad.c.b(this.a);
            i.b bVarAv = ((sg.bigo.ads.core.a.a) this.a.f()).av();
            sg.bigo.ads.ad.b.c cVar = this.a;
            this.e = cVar != null ? sg.bigo.ads.ad.c.a.a.a(cVar, ((sg.bigo.ads.ad.c) cVar).b.f, bVarAv) : null;
            this.c = Boolean.FALSE;
            this.d = null;
            this.g = 0;
            this.h = 0;
            this.i = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(sg.bigo.ads.api.b.d.a<InnerBannerAd> aVar, int i, boolean z) {
        int i2;
        String str;
        if (aVar == null) {
            return;
        }
        if (this.c.booleanValue()) {
            return;
        }
        c cVar = this.f;
        int i3 = 2;
        if (cVar != null && cVar.a == 2 && i == 2) {
            d();
            aVar.a(this);
            this.c = Boolean.TRUE;
            return;
        }
        sg.bigo.ads.ad.b.c cVar2 = this.a;
        if (cVar2 != null && ((sg.bigo.ads.core.a.a) cVar2.f()).aQ()) {
            i3 = 3;
        }
        if (!z) {
            if (this.h == i3 || this.i) {
                if (this.i) {
                    i2 = AdError.ERROR_CODE_ASSETS_ERROR;
                    str = "native banner VAST parse failed";
                } else {
                    i2 = 1253;
                    str = "native banner download icon & main resources all failed";
                }
                aVar.a(this, AdError.ERROR_CODE_INTERNAL_ERROR, i2, str);
            }
        }
        d();
        aVar.a(this);
        this.c = Boolean.TRUE;
    }

    public static /* synthetic */ int c(d dVar) {
        int i = dVar.h;
        dVar.h = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        b bVar = this.d;
        if (bVar != null) {
            bVar.a();
            this.d = null;
        }
        sg.bigo.ads.ad.c.a.a aVar = this.e;
        if (aVar != null) {
            aVar.h();
        }
        sg.bigo.ads.ad.c.b bVar2 = this.b;
        if (bVar2 != null) {
            bVar2.a();
        }
    }

    public static /* synthetic */ int d(d dVar) {
        int i = dVar.g;
        dVar.g = i + 1;
        return i;
    }

    private void d() {
        sg.bigo.ads.ad.c.b bVar;
        sg.bigo.ads.ad.c.a.a aVar = this.e;
        if (aVar == null || (bVar = this.b) == null) {
            return;
        }
        aVar.a(bVar.a, e());
    }

    private int e() {
        c cVar = this.f;
        return (cVar == null || cVar.c != 2) ? 3 : 1;
    }

    public static /* synthetic */ boolean g(d dVar) {
        sg.bigo.ads.ad.b.c cVar = dVar.a;
        return cVar != null && cVar.n();
    }

    public final void a() {
        a(this.f21l, 2, false);
        sg.bigo.ads.ad.c.b bVar = this.b;
        sg.bigo.ads.api.b.d.a<NativeAd> aVar = this.d.a;
        sg.bigo.ads.ad.b.c cVar = bVar.b;
        if (cVar != null) {
            sg.bigo.ads.core.a.a aVar2 = (sg.bigo.ads.core.a.a) cVar.f();
            if (aVar2.au() == null) {
                aVar.a(bVar.b, 3001, 10103, "banner icon is empty");
                return;
            }
            String strC = aVar2.au().c();
            if (q.a(strC)) {
                aVar.a(bVar.b, 3001, 10103, "banner icon url is empty");
            } else if (sg.bigo.ads.api.a.i.a.n().a(9) && URLUtil.isHttpUrl(strC)) {
                aVar.a(bVar.b, 3001, 10118, "Invalid http banner icon url");
            } else {
                e.b(((sg.bigo.ads.ad.c) bVar.b).b.e, sg.bigo.ads.common.u.a.e.j(), strC, aVar2.al(), bVar.new AnonymousClass1(aVar));
            }
        }
    }

    public final void a(int i, int i2) {
        Integer numValueOf;
        String str;
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar == null) {
            return;
        }
        if (i == 1) {
            numValueOf = Integer.valueOf(i2);
            str = "icon_sta";
        } else {
            if (i != 2) {
                if (i == 3 && (cVar instanceof sg.bigo.ads.ad.b.a.b)) {
                    cVar.a("vid_sta", Integer.valueOf(i2));
                    return;
                }
                return;
            }
            numValueOf = Integer.valueOf(i2);
            str = "img_sta";
        }
        cVar.a(str, numValueOf);
    }

    public final View adView() {
        if (!sg.bigo.ads.common.n.d.b()) {
            t.a("adView() must run on UI thread");
        }
        if (this.a == null) {
            return null;
        }
        if (isExpired()) {
            this.a.b(AdError.ERROR_CODE_AD_EXPIRED, 1, "The ad is expired.");
            return null;
        }
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (((sg.bigo.ads.ad.c) cVar).h) {
            cVar.b(AdError.ERROR_CODE_AD_EXPIRED, 1, "The ad is destroyed.");
            return null;
        }
        sg.bigo.ads.ad.c.a.a aVar = this.e;
        if (aVar != null) {
            return aVar.e();
        }
        cVar.a(AdError.ERROR_CODE_AD_EXPIRED, "mNativeBannerRender is null.");
        return null;
    }

    public final void b() {
        this.i = true;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        Ad ad = (Ad) obj;
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return cVar.a(ad);
        }
        return 0;
    }

    public final void destroy() {
        destroyInMainThread();
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final void destroyInMainThread() {
        if (sg.bigo.ads.common.n.d.b()) {
            c();
        } else {
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.c.d.2
                @Override // java.lang.Runnable
                public final void run() {
                    d.this.c();
                }
            });
        }
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            sg.bigo.ads.core.d.b.a(cVar.f(), SystemClock.elapsedRealtime() - this.k);
        }
    }

    @Nullable
    public final AdBid getBid() {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return cVar.getBid();
        }
        return null;
    }

    @Nullable
    public final String getCreativeId() {
        sg.bigo.ads.ad.b.c cVar = this.a;
        return cVar != null ? cVar.getCreativeId() : "";
    }

    @Nullable
    public final String getExtraInfo(String str) {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return cVar.getExtraInfo(str);
        }
        return null;
    }

    public final int getHeight() {
        sg.bigo.ads.ad.c.a.a aVar = this.e;
        if (aVar != null) {
            return aVar.j();
        }
        return 0;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final sg.bigo.ads.api.core.c getInnerBannerAdData() {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return cVar.f();
        }
        return null;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final WebView getWebView() {
        return null;
    }

    public final int getWidth() {
        sg.bigo.ads.ad.c.a.a aVar = this.e;
        if (aVar != null) {
            return aVar.i();
        }
        return 0;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final void handleInnerBannerAdResponse(@NonNull sg.bigo.ads.api.b.d.a<InnerBannerAd> aVar) {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar == null) {
            aVar.a(this, AdError.ERROR_CODE_INTERNAL_ERROR, 1253, "native banner mNativeAd is null");
            return;
        }
        cVar.b(true);
        this.f21l = aVar;
        if (this.d == null) {
            this.d = new b(aVar);
        }
        a(1, 2);
        a(2, 2);
        a(3, 2);
        sg.bigo.ads.ad.b.c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.a(this);
            this.a.a(this.d.b, 0);
        }
    }

    public final boolean isExpired() {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return cVar.isExpired();
        }
        return false;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final boolean isInnerBannerAdFromAutoRefresh() {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return ((sg.bigo.ads.core.a.a) cVar.f()).bk();
        }
        return false;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final void markFromAutoFresh(sg.bigo.ads.api.core.c cVar) {
        if (cVar instanceof o) {
            ((o) cVar).bj();
        }
        sg.bigo.ads.ad.b.c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.a();
        }
    }

    public final void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        this.m.a = adInteractionListener;
    }

    @Override // sg.bigo.ads.api.InnerBannerAd
    public final int updateFormOpenTimes() {
        sg.bigo.ads.ad.b.c cVar = this.a;
        if (cVar != null) {
            return cVar.b_();
        }
        return 0;
    }
}
