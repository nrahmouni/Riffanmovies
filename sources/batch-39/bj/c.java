package bj;

import Lil.I1I;
import a.k;
import aj.j;
import android.app.Activity;
import com.yk.e.MainSDK;
import com.yk.e.callBack.MainInterstitialAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import j.l;
import j.p;
import org.json.JSONArray;
import yc.u;

/* JADX INFO: compiled from: MainInterstitialBidAdLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c extends l {
    public MainInterstitialAdCallBack E;
    public boolean F;

    /* JADX INFO: compiled from: MainInterstitialBidAdLoader.java */
    public class a implements MainInterstitialAdCallBack {
        public a() {
        }

        public final void onAdLoaded() {
        }

        public /* synthetic */ a(c cVar, int i) {
            this();
        }

        public final void onAdClick() {
            c.this.l("onAdClick");
            c.this.getClass();
            MainInterstitialAdCallBack mainInterstitialAdCallBack = c.this.E;
            if (mainInterstitialAdCallBack != null) {
                mainInterstitialAdCallBack.onAdClick();
            }
        }

        public final void onAdClose() {
            c.this.l("onAdClose");
            c.this.getClass();
            MainInterstitialAdCallBack mainInterstitialAdCallBack = c.this.E;
            if (mainInterstitialAdCallBack != null) {
                mainInterstitialAdCallBack.onAdClose();
            }
        }

        public final void onAdFail(int i, String str) {
            c.this.R(i, str);
        }

        public final void onAdShow(AdInfo adInfo) {
            c.this.l("onAdShow");
            c.this.getClass();
            MainInterstitialAdCallBack mainInterstitialAdCallBack = c.this.E;
            if (mainInterstitialAdCallBack != null) {
                mainInterstitialAdCallBack.onAdShow(adInfo);
            }
        }

        public final void onAdVideoComplete() {
            c.this.l("onAdVideoComplete");
            c.this.getClass();
            MainInterstitialAdCallBack mainInterstitialAdCallBack = c.this.E;
            if (mainInterstitialAdCallBack != null) {
                mainInterstitialAdCallBack.onAdVideoComplete();
            }
        }

        public final void onAdVideoStart() {
            c.this.l("onAdVideoStart");
            c.this.getClass();
            MainInterstitialAdCallBack mainInterstitialAdCallBack = c.this.E;
            if (mainInterstitialAdCallBack != null) {
                mainInterstitialAdCallBack.onAdVideoStart();
            }
        }
    }

    /* JADX INFO: compiled from: MainInterstitialBidAdLoader.java */
    public class b implements j.f {
        public final void IL1Iii(Object... objArr) {
            c.this.i(((Integer) objArr[0]).intValue(), (JSONArray) objArr[1], ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), (JSONArray) objArr[4]);
        }

        public b() {
        }

        public final void IL1Iii(int i, String str) {
            c.this.g(i, str);
        }
    }

    /* JADX INFO: renamed from: bj.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MainInterstitialBidAdLoader.java */
    public class C0003c implements MainInterstitialAdCallBack {
        public j.a a = null;
        public j.g b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f7c = false;
        public i.a d = new i.a();

        public final void onAdClick() {
        }

        public final void onAdClose() {
        }

        public final void onAdShow(AdInfo adInfo) {
        }

        public final void onAdVideoComplete() {
        }

        public final void onAdVideoStart() {
        }

        public C0003c() {
        }

        public final void onAdFail(int i, String str) {
            i.a aVar = this.d;
            aVar.e = i;
            aVar.f = str;
            if (this.f7c) {
                c.this.G(aVar);
            } else {
                c.this.y(aVar);
            }
        }

        public final void onAdLoaded() {
            double revenue = this.a.getRevenue();
            i.a aVar = this.d;
            aVar.a = revenue;
            aVar.b = this.a;
            aVar.c = this.b;
            if (this.f7c) {
                c.this.O(aVar);
            } else {
                c.this.U(aVar);
            }
        }
    }

    public final int d() {
        return 16;
    }

    public c(Activity activity, String str, MainInterstitialAdCallBack mainInterstitialAdCallBack) {
        super(activity, "插屏", str, mainInterstitialAdCallBack);
        this.F = true;
        this.E = mainInterstitialAdCallBack;
    }

    public final a.a V() {
        if (k.c == null) {
            synchronized (k.class) {
                if (k.c == null) {
                    k.c = new k();
                }
            }
        }
        return k.c;
    }

    public final void W(boolean z) {
        this.F = z;
    }

    public final void X() {
        try {
            p pVar = (p) ((l) this).y;
            if (pVar != null) {
                u uVar = pVar.b;
                if (uVar != null) {
                    uVar.N();
                }
            } else {
                q("Sub AdLoader is null!");
            }
        } catch (Exception e) {
            k(e);
        }
    }

    public final I1I e(int i, Object... objArr) {
        C0003c c0003c = new C0003c();
        p pVar = new p(((j.g) this).a, ((j.g) this).b, c0003c);
        I1I i1i = new I1I();
        pVar.setLoadTimeOut(((j.g) this).w);
        pVar.c = this.F;
        pVar.loadAd();
        pVar.startLoadData(new Object[]{(Integer) objArr[0], (JSONArray) objArr[1]});
        pVar.setRefreshAdCache(((j.g) this).j);
        c0003c.a = pVar;
        c0003c.b = this;
        c0003c.f7c = objArr.length >= 3 ? ((Boolean) objArr[2]).booleanValue() : false;
        return i1i;
    }

    public final void I(j.a aVar, i.b bVar) {
        super.I(aVar, bVar);
        try {
            ((p) aVar).a(new a(this, 0));
            MainInterstitialAdCallBack mainInterstitialAdCallBack = this.E;
            if (mainInterstitialAdCallBack != null) {
                mainInterstitialAdCallBack.onAdLoaded();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            k(e);
        }
    }

    public final void T(int i, String str) {
        super.T(i, str);
        MainInterstitialAdCallBack mainInterstitialAdCallBack = this.E;
        if (mainInterstitialAdCallBack != null) {
            mainInterstitialAdCallBack.onAdFail(i, str);
        }
    }

    public final void t() {
        super.t();
        MainSDK.getInstance().reqInterstitialAd(((j.g) this).a, 16, ((j.g) this).d, ((j.g) this).b, new b());
    }
}
