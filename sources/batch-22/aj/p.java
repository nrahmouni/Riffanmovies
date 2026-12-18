package aj;

import android.app.Activity;
import android.os.Handler;
import android.view.View;
import androidx.annotation.Nullable;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.inf.IComCallback;
import com.yk.e.object.AdInfo;
import com.yk.e.object.ThirdAdLifeListener;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.UsLocalSaveHelper;

/* JADX INFO: compiled from: OktMaxNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class p {
    public Activity a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5b;
    public String c;
    public i.e d;
    public int e;
    public int f;
    public int g;
    public int h;
    public long i;
    public f j;
    public d.d k;
    public View.OnClickListener l;
    public final e o;
    public MaxNativeAdLoader p;
    public MaxAd r;
    public String w;
    public boolean m = false;
    public boolean n = false;
    public int q = 0;
    public boolean s = false;
    public boolean t = false;
    public boolean u = false;
    public boolean v = false;
    public d x = new d();

    /* JADX INFO: compiled from: OktMaxNative.java */
    public class a extends ThirdAdLifeListener {
        public a() {
        }

        public final void onDestroy() {
            p.this.getClass();
            if (p.this.p != null) {
                p.this.p.destroy(p.this.r);
                p.this.p.destroy();
            }
            u.a().b(p.this.f5b);
        }
    }

    /* JADX INFO: compiled from: OktMaxNative.java */
    public class b implements IComCallback {
        public final /* synthetic */ Activity a;

        /* JADX INFO: compiled from: OktMaxNative.java */
        public class a implements MaxAdRevenueListener {
            public a() {
            }

            public final void onAdRevenuePaid(MaxAd maxAd) {
                p pVar = p.this;
                pVar.o.onAdShow(l.f(maxAd, pVar.f5b));
            }
        }

        /* JADX INFO: renamed from: aj.p$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OktMaxNative.java */
        public class C0001b implements MaxAdRevenueListener {
            public C0001b() {
            }

            public final void onAdRevenuePaid(MaxAd maxAd) {
                p pVar = p.this;
                pVar.o.onAdShow(l.f(maxAd, pVar.f5b));
            }
        }

        public b(Activity activity) {
            this.a = activity;
        }

        public final void onFailed(int i, String str) {
            p.s(p.this, str);
        }

        public final void onSuccess() {
            boolean zIsExpired;
            u.a aVarD = u.a().d(p.this.f5b);
            p pVar = p.this;
            StringBuilder sbIL1Iii = I1I.IL1Iii("useNativeCache ");
            sbIL1Iii.append(UsLocalSaveHelper.getInstance().useNativeCache());
            pVar.n(sbIL1Iii.toString());
            if (aVarD != null && UsLocalSaveHelper.getInstance().useNativeCache()) {
                p.this.p = aVarD.b();
                p.this.r = aVarD.f();
                if (p.this.r.getNativeAd() == null) {
                    zIsExpired = true;
                } else {
                    zIsExpired = p.this.r.getNativeAd().isExpired();
                }
                p.this.n("nativeCache isExpired = " + zIsExpired);
                if (p.this.p != null && !zIsExpired) {
                    p.this.p.setRevenueListener(new a());
                    p.this.p.setNativeAdListener(p.this.x);
                    p.this.x.onNativeAdLoaded(aVarD.a(), aVarD.f());
                    return;
                }
            }
            p pVar2 = p.this;
            pVar2.p = new MaxNativeAdLoader(pVar2.w, this.a);
            p.this.p.setRevenueListener(new C0001b());
            p.this.p.setNativeAdListener(p.this.x);
            p.this.p.setPlacement(p.this.f5b);
            p.this.p.loadAd(p.C(p.this).b());
        }
    }

    /* JADX INFO: compiled from: OktMaxNative.java */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            p pVar = p.this;
            if (pVar.s) {
                return;
            }
            p.s(pVar, "load ad time out!");
            p.this.t = true;
        }
    }

    /* JADX INFO: compiled from: OktMaxNative.java */
    public class d extends MaxNativeAdListener {
        public d() {
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public final void onNativeAdClicked(MaxAd maxAd) {
            super.onNativeAdClicked(maxAd);
            p.this.o.onAdClick();
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public final void onNativeAdExpired(MaxAd maxAd) {
            super.onNativeAdExpired(maxAd);
            p.s(p.this, "onNativeAdExpired");
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public final void onNativeAdLoadFailed(String str, MaxError maxError) {
            super.onNativeAdLoadFailed(str, maxError);
            if (p.this.q == 0) {
                p.this.n("applovin native retry");
                p pVar = p.this;
                pVar.l(pVar.a);
                p.D(p.this);
                return;
            }
            p.s(p.this, maxError.getCode() + ", " + maxError.getMessage());
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public final void onNativeAdLoaded(@Nullable MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            super.onNativeAdLoaded(maxNativeAdView, maxAd);
            try {
                if (!p.this.t) {
                    p.this.s = true;
                    if (maxAd.getNativeAd() != null && maxAd.getNativeAd().isExpired()) {
                        p.this.p.destroy(maxAd);
                        p.this.p.loadAd(p.C(p.this).b());
                        return;
                    }
                    if (p.this.u) {
                        u.a aVar = new u.a();
                        aVar.d(p.this.p);
                        aVar.c(maxAd);
                        aVar.e(maxNativeAdView);
                        u.a().c(p.this.f5b, aVar);
                        p.this.u = false;
                        return;
                    }
                    p.h(p.this, maxAd);
                    p.this.r = maxAd;
                    p.g(p.this, maxAd.getRevenue());
                    w.a(maxNativeAdView);
                    p.this.o.onAdLoaded(maxNativeAdView);
                    if (UsLocalSaveHelper.getInstance().useNativeCache() && !UsLocalSaveHelper.getInstance().isClientBidding()) {
                        p.this.n("load next max native ad");
                        p.this.p.loadAd(p.C(p.this).b());
                        p.this.u = true;
                    }
                }
            } catch (Exception e) {
                AdLog.e(e.getMessage(), e);
                p.s(p.this, e.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: OktMaxNative.java */
    public interface e {
        void onAdClick();

        void onAdLoaded(View view);

        void onAdShow(AdInfo adInfo);
    }

    /* JADX INFO: compiled from: OktMaxNative.java */
    public interface f {
        void a(String str);

        void b(MaxAd maxAd);

        void c(double d);
    }

    public final void a() {
        this.n = true;
    }

    public final void w() {
        this.m = true;
    }

    public static d.d C(p pVar) {
        int i;
        int i2;
        i.e eVar;
        i.e eVar2;
        boolean z = pVar.n;
        if (z || (eVar2 = pVar.d) == null || (i = eVar2.d) == 0) {
            i = pVar.e;
        }
        int i3 = i;
        if (z || (eVar = pVar.d) == null || (i2 = eVar.e) == 0) {
            i2 = pVar.f;
        }
        d.d dVar = new d.d(pVar.a, i3, i2, pVar.g, pVar.h);
        pVar.k = dVar;
        View.OnClickListener onClickListener = pVar.l;
        if (onClickListener != null) {
            dVar.d(onClickListener);
        }
        if (pVar.m) {
            pVar.k.e();
        }
        return pVar.k;
    }

    public static /* synthetic */ void D(p pVar) {
        pVar.q++;
    }

    public static void g(p pVar, double d2) {
        f fVar = pVar.j;
        if (fVar != null) {
            fVar.c(d2);
        }
    }

    public static void h(p pVar, MaxAd maxAd) {
        f fVar = pVar.j;
        if (fVar != null) {
            fVar.b(maxAd);
        }
    }

    public final MaxAd c() {
        return this.r;
    }

    public final void e(int i, int i2, int i3, int i4) {
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public final void f(f fVar) {
        this.j = fVar;
    }

    public final void l(Activity activity) {
        StringBuilder sbIL1Iii = I1I.IL1Iii("unitID ");
        sbIL1Iii.append(this.w);
        n(sbIL1Iii.toString());
        ILil.ILil(activity.getApplicationContext(), new b(activity));
        if (this.v) {
            n("refreshAdCache, do not turn on the countdown");
        } else {
            new Handler().postDelayed(new c(), this.i);
        }
        Constant.addFragmentListener(activity, new a());
    }

    public final void m(bn.w.a aVar) {
        this.l = aVar;
    }

    public final void n(String str) {
        StringBuilder sbIL1Iii = I1I.IL1Iii("adType = ");
        sbIL1Iii.append(this.c);
        sbIL1Iii.append(", adPlcID = ");
        sbIL1Iii.append(this.f5b);
        sbIL1Iii.append(", msg = ");
        sbIL1Iii.append(str);
        AdLog.i("OktMaxNative", sbIL1Iii.toString());
    }

    public final void o(boolean z) {
        this.v = z;
    }

    public final d.d q() {
        return this.k;
    }

    public p(Activity activity, String str, String str2, String str3, i.e eVar, long j, e eVar2) {
        this.f5b = "";
        this.c = "";
        this.w = "";
        this.a = activity;
        this.c = str;
        this.f5b = str2;
        this.w = str3;
        this.d = eVar;
        this.i = j;
        this.o = eVar2;
    }

    public static void s(p pVar, String str) {
        pVar.getClass();
        pVar.n("onThirdAdLoadFailed4Render, msg = " + str);
        if (!pVar.t && !pVar.u) {
            pVar.t = true;
            f fVar = pVar.j;
            if (fVar != null) {
                fVar.a(str);
            }
        }
    }
}
