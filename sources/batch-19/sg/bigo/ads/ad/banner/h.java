package sg.bigo.ads.ad.banner;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.InnerBannerAd;
import sg.bigo.ads.api.a.l;
import sg.bigo.ads.api.core.q;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.utils.t;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.controller.loader.AbstractAdLoader;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class h extends sg.bigo.ads.ad.c<InnerBannerAd, sg.bigo.ads.api.core.c> implements InnerBannerAd {
    private sg.bigo.ads.api.b.d.a<InnerBannerAd> A;
    private a B;
    public InnerBannerAd v;
    private FrameLayout w;
    private sg.bigo.ads.api.core.g x;
    private b y;
    private AbstractAdLoader z;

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
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdError(adError);
            }
        }

        public final void onAdImpression() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdImpression();
            }
            if (h.this.y != null) {
                final b bVar = h.this.y;
                sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Start auto refreshing after " + (bVar.a / 1000) + " s");
                bVar.b.removeCallbacksAndMessages(null);
                bVar.b.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.banner.h.b.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.e(h.this);
                    }
                }, (long) bVar.a);
            }
        }

        public final void onAdOpened() {
        }
    }

    public class b {
        public int a = 20000;
        public final Handler b = new Handler(Looper.getMainLooper());

        public b() {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "Enable bigo adx banner auto refreshing");
        }
    }

    public h(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        this.B = new a();
        if (!gVar.b.w() && gVar.b.j()) {
            b bVar = new b();
            this.y = bVar;
            int iK = gVar.b.k();
            if (iK >= 10) {
                bVar.a = iK * 1000;
            }
        }
        InnerBannerAd innerBannerAdB = d.b(gVar);
        this.v = innerBannerAdB;
        if (innerBannerAdB == null) {
            throw new IllegalArgumentException("UnifiedBannerWrapper Illegal adx type.");
        }
    }

    public static /* synthetic */ void a(h hVar, final InnerBannerAd innerBannerAd) {
        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.banner.h.2
            @Override // java.lang.Runnable
            public final void run() {
                InnerBannerAd innerBannerAd2 = innerBannerAd;
                if (innerBannerAd2 != null) {
                    innerBannerAd2.destroy();
                }
            }
        });
    }

    public static /* synthetic */ void a(h hVar, sg.bigo.ads.api.core.c cVar, sg.bigo.ads.api.core.g gVar) {
        InnerBannerAd innerBannerAdB = d.b(gVar);
        if (innerBannerAdB != null) {
            hVar.x = gVar;
            innerBannerAdB.markFromAutoFresh(cVar);
            innerBannerAdB.handleInnerBannerAdResponse(hVar.A);
        }
    }

    public static /* synthetic */ void b(h hVar) {
        if (hVar.v != null) {
            hVar.a();
            ((sg.bigo.ads.ad.c) hVar).b = hVar.x;
            hVar.v.setAdInteractionListener(hVar.B);
            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.banner.h.3
                @Override // java.lang.Runnable
                public final void run() {
                    h.this.x();
                }
            });
        }
    }

    public static /* synthetic */ void e(h hVar) {
        sg.bigo.ads.api.b bVarA = ((sg.bigo.ads.ad.c) hVar).b.c.a();
        if (bVarA != null) {
            bVarA.c = 1;
            final sg.bigo.ads.controller.e.a.a[] aVarArr = new sg.bigo.ads.controller.e.a.a[1];
            aVarArr[0] = BigoAdSdk.a(bVarA, new sg.bigo.ads.controller.c() { // from class: sg.bigo.ads.ad.banner.h.4
                public final /* synthetic */ void a(int i, int i2, int i3, @NonNull String str, @Nullable Object obj) {
                    sg.bigo.ads.api.b bVar;
                    int i4;
                    q qVar;
                    q qVar2;
                    q qVar3;
                    q qVar4;
                    Pair pair = (Pair) obj;
                    sg.bigo.ads.common.t.a.a(2, "Banner", "Banner auto-refresh failed: ".concat(String.valueOf(str)));
                    String str2 = null;
                    if (pair != null) {
                        sg.bigo.ads.api.b bVar2 = (sg.bigo.ads.api.b) pair.first;
                        if (bVar2 != null) {
                            bVar2.g.a();
                        }
                        bVar = bVar2;
                    } else {
                        bVar = null;
                    }
                    sg.bigo.ads.controller.e.a.a aVar = aVarArr[0];
                    l lVar = pair != null ? (l) pair.second : null;
                    if (aVar == null || (qVar4 = aVar.g) == null) {
                        i4 = 3;
                    } else {
                        i4 = qVar4.a ? 1 : 0;
                    }
                    boolean z = (aVar == null || (qVar3 = aVar.g) == null || !qVar3.b) ? false : true;
                    int i5 = (aVar == null || (qVar2 = aVar.g) == null) ? 4 : qVar2.c;
                    if (aVar != null && (qVar = aVar.g) != null) {
                        str2 = qVar.d;
                    }
                    sg.bigo.ads.core.d.b.a(lVar, bVar, i2, i3, str, 1, 0, i4, z, i5, str2);
                }

                public final /* synthetic */ void a(int i, @NonNull Object obj, @NonNull Object[] objArr) {
                    int i2;
                    q qVar;
                    q qVar2;
                    q qVar3;
                    q qVar4;
                    sg.bigo.ads.api.core.g gVar = (sg.bigo.ads.api.core.g) k.b((sg.bigo.ads.api.core.g[]) objArr);
                    gVar.c.g.a();
                    sg.bigo.ads.controller.e.a.a aVar = aVarArr[0];
                    sg.bigo.ads.api.core.c[] cVarArr = {gVar.a};
                    sg.bigo.ads.api.b bVar = gVar.c;
                    boolean z = gVar.b.s() && gVar.a.ac();
                    if (aVar == null || (qVar4 = aVar.g) == null) {
                        i2 = 3;
                    } else {
                        i2 = qVar4.a ? 1 : 0;
                    }
                    sg.bigo.ads.core.d.b.a(cVarArr, bVar, z, 1, 0, i2, (aVar == null || (qVar3 = aVar.g) == null || !qVar3.b) ? false : true, (aVar == null || (qVar2 = aVar.g) == null) ? 4 : qVar2.c, (aVar == null || (qVar = aVar.g) == null) ? null : qVar.d);
                    h.a(h.this, gVar.a, gVar);
                }
            });
        }
        sg.bigo.ads.common.t.a.a(0, 3, "Banner", "Start auto refreshing for bigo adx banner");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View x() {
        if (this.w == null) {
            this.w = new FrameLayout(((sg.bigo.ads.ad.c) this).b.e);
        }
        if (this.v == null) {
            return null;
        }
        this.w.removeAllViews();
        u.a(this.v.adView(), this.w, null, -1);
        return this.w;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(Ad ad) {
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd != null) {
            return innerBannerAd.compareTo(ad);
        }
        return 0;
    }

    public final void a(@NonNull final sg.bigo.ads.api.b.d.a<InnerBannerAd> aVar) {
        super.a(aVar);
        if (this.z == null && (aVar instanceof AbstractAdLoader.b)) {
            this.z = ((AbstractAdLoader.b) aVar).a();
        }
        sg.bigo.ads.api.b.d.a<InnerBannerAd> aVar2 = new sg.bigo.ads.api.b.d.a<InnerBannerAd>() { // from class: sg.bigo.ads.ad.banner.h.1
            public final /* synthetic */ void a(@NonNull Ad ad) {
                InnerBannerAd innerBannerAd = (InnerBannerAd) ad;
                if (h.this.v != null && h.this.v != innerBannerAd) {
                    h.a(h.this, h.this.v);
                }
                h.this.v = innerBannerAd;
                if (!innerBannerAd.isInnerBannerAdFromAutoRefresh()) {
                    aVar.a(h.this);
                    return;
                }
                h.b(h.this);
                if (h.this.z != null) {
                    h.this.z.a(h.this, true);
                }
            }

            public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                InnerBannerAd innerBannerAd = (InnerBannerAd) ad;
                if (innerBannerAd == null || !innerBannerAd.isInnerBannerAdFromAutoRefresh()) {
                    aVar.a(h.this, i, i2, str);
                } else {
                    h.this.a(i, i2, str);
                }
            }

            public final /* bridge */ /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
                aVar.a(h.this, z, i, i2, str, z2);
            }
        };
        this.A = aVar2;
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd != null) {
            innerBannerAd.handleInnerBannerAdResponse(aVar2);
        } else {
            aVar.a(this, AnalyticsListener.EVENT_UPSTREAM_DISCARDED, 1200, "banner adx_type error");
        }
    }

    public final View adView() {
        String str;
        if (!sg.bigo.ads.common.n.d.b()) {
            t.a("adView() must run on UI thread");
        }
        if (isExpired()) {
            str = "The ad is expired.";
        } else {
            if (!((sg.bigo.ads.ad.c) this).h) {
                FrameLayout frameLayout = this.w;
                return frameLayout != null ? frameLayout : x();
            }
            str = "The ad is destroyed.";
        }
        b(2000, 1, str);
        return null;
    }

    public final int b_() {
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd != null) {
            return innerBannerAd.updateFormOpenTimes();
        }
        return 0;
    }

    public final void destroyInMainThread() {
        super.destroyInMainThread();
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd != null) {
            innerBannerAd.destroy();
        }
        b bVar = this.y;
        if (bVar != null) {
            sg.bigo.ads.common.t.a.a(0, 3, "BannerAd", "bigo adx banner auto refreshing stop");
            bVar.b.removeCallbacksAndMessages(null);
        }
    }

    @NonNull
    public final sg.bigo.ads.api.core.c f() {
        return getInnerBannerAdData();
    }

    @Nullable
    public final AdBid getBid() {
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd != null) {
            return innerBannerAd.getBid();
        }
        return null;
    }

    @Nullable
    public final String getCreativeId() {
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd != null) {
            return innerBannerAd.getCreativeId();
        }
        return null;
    }

    @Nullable
    public final String getExtraInfo(String str) {
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd != null) {
            return innerBannerAd.getExtraInfo(str);
        }
        return null;
    }

    public final int getHeight() {
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd != null) {
            return innerBannerAd.getHeight();
        }
        return 0;
    }

    public final sg.bigo.ads.api.core.c getInnerBannerAdData() {
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd != null) {
            return innerBannerAd.getInnerBannerAdData();
        }
        return null;
    }

    public final WebView getWebView() {
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd == null) {
            return null;
        }
        return innerBannerAd.getWebView();
    }

    public final int getWidth() {
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd != null) {
            return innerBannerAd.getWidth();
        }
        return 0;
    }

    public final void handleInnerBannerAdResponse(@NonNull sg.bigo.ads.api.b.d.a<InnerBannerAd> aVar) {
    }

    public final boolean isExpired() {
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd != null) {
            return innerBannerAd.isExpired();
        }
        return false;
    }

    public final boolean isInnerBannerAdFromAutoRefresh() {
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd != null) {
            return innerBannerAd.isInnerBannerAdFromAutoRefresh();
        }
        return false;
    }

    public final void markFromAutoFresh(sg.bigo.ads.api.core.c cVar) {
    }

    public final void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        super.setAdInteractionListener(adInteractionListener);
        a aVar = this.B;
        aVar.a = adInteractionListener;
        InnerBannerAd innerBannerAd = this.v;
        if (innerBannerAd != null) {
            innerBannerAd.setAdInteractionListener(aVar);
        }
    }

    public final int updateFormOpenTimes() {
        return 0;
    }
}
