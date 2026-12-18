package j;

import android.app.Activity;
import android.text.TextUtils;
import com.yk.e.callBack.MainInterstitialAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import org.json.JSONObject;
import yc.a0;
import yc.c0;
import yc.e0;
import yc.q;
import yc.u;
import yc.w;
import yc.y;
import yc.z;

/* JADX INFO: compiled from: SubMainInterstitialAdLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class p extends j.a {
    public MainInterstitialAdCallBack a;
    public u b;
    public boolean c = false;
    public MainInterstitialAdCallBack d;

    /* JADX INFO: compiled from: SubMainInterstitialAdLoader.java */
    public class a implements MainInterstitialAdCallBack {
        public u a;
        public MainInterstitialAdCallBack b;

        /* JADX INFO: renamed from: j.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubMainInterstitialAdLoader.java */
        public class RunnableC0001a implements Runnable {
            public RunnableC0001a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainInterstitialAdCallBack mainInterstitialAdCallBack = a.this.b;
                if (mainInterstitialAdCallBack != null) {
                    mainInterstitialAdCallBack.onAdClick();
                }
                MainInterstitialAdCallBack mainInterstitialAdCallBack2 = p.this.d;
                if (mainInterstitialAdCallBack2 != null) {
                    mainInterstitialAdCallBack2.onAdClick();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainInterstitialAdLoader.java */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainInterstitialAdCallBack mainInterstitialAdCallBack = a.this.b;
                if (mainInterstitialAdCallBack != null) {
                    mainInterstitialAdCallBack.onAdLoaded();
                }
                MainInterstitialAdCallBack mainInterstitialAdCallBack2 = p.this.d;
                if (mainInterstitialAdCallBack2 != null) {
                    mainInterstitialAdCallBack2.onAdLoaded();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainInterstitialAdLoader.java */
        public class c implements Runnable {
            public final /* synthetic */ AdInfo a;

            public c(AdInfo adInfo) {
                this.a = adInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainInterstitialAdCallBack mainInterstitialAdCallBack = a.this.b;
                if (mainInterstitialAdCallBack != null) {
                    mainInterstitialAdCallBack.onAdShow(this.a);
                }
                MainInterstitialAdCallBack mainInterstitialAdCallBack2 = p.this.d;
                if (mainInterstitialAdCallBack2 != null) {
                    mainInterstitialAdCallBack2.onAdShow(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainInterstitialAdLoader.java */
        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainInterstitialAdCallBack mainInterstitialAdCallBack = a.this.b;
                if (mainInterstitialAdCallBack != null) {
                    mainInterstitialAdCallBack.onAdClose();
                }
                MainInterstitialAdCallBack mainInterstitialAdCallBack2 = p.this.d;
                if (mainInterstitialAdCallBack2 != null) {
                    mainInterstitialAdCallBack2.onAdClose();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainInterstitialAdLoader.java */
        public class e implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public e(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                p pVar = p.this;
                if (!((j.a) pVar).iIi1) {
                    ((j.a) pVar).iIi1 = true;
                    pVar.IL1Iii(this.a, this.b, aVar.b);
                }
                MainInterstitialAdCallBack mainInterstitialAdCallBack = p.this.d;
                if (mainInterstitialAdCallBack != null) {
                    mainInterstitialAdCallBack.onAdFail(this.a, this.b);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainInterstitialAdLoader.java */
        public class f implements Runnable {
            public f() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainInterstitialAdCallBack mainInterstitialAdCallBack = a.this.b;
                if (mainInterstitialAdCallBack != null) {
                    mainInterstitialAdCallBack.onAdVideoComplete();
                }
                MainInterstitialAdCallBack mainInterstitialAdCallBack2 = p.this.d;
                if (mainInterstitialAdCallBack2 != null) {
                    mainInterstitialAdCallBack2.onAdVideoComplete();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainInterstitialAdLoader.java */
        public class g implements Runnable {
            public g() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainInterstitialAdCallBack mainInterstitialAdCallBack = a.this.b;
                if (mainInterstitialAdCallBack != null) {
                    mainInterstitialAdCallBack.onAdVideoStart();
                }
                MainInterstitialAdCallBack mainInterstitialAdCallBack2 = p.this.d;
                if (mainInterstitialAdCallBack2 != null) {
                    mainInterstitialAdCallBack2.onAdVideoStart();
                }
            }
        }

        public a(u uVar, MainInterstitialAdCallBack mainInterstitialAdCallBack) {
            this.a = uVar;
            this.b = mainInterstitialAdCallBack;
        }

        public final void onAdClick() {
            p pVar = p.this;
            if (((j.a) pVar).ILL) {
                return;
            }
            ((j.a) pVar).ILL = true;
            this.a.h("onAdClick");
            this.a.d(2, null);
            ((j.a) p.this).IL1Iii.runOnUiThread(new RunnableC0001a());
        }

        public final void onAdClose() {
            p pVar = p.this;
            if (((j.a) pVar).Ll丨1) {
                return;
            }
            ((j.a) pVar).Ll丨1 = true;
            this.a.h("onAdClose");
            this.a.d(5, null);
            ((j.a) p.this).IL1Iii.runOnUiThread(new d());
        }

        public final void onAdFail(int i, String str) {
            this.a.k();
            this.a.h("onAdFail = " + str);
            this.a.e(4, ((j.a) p.this).LL1IL);
            this.a.b(0);
            ((j.a) p.this).IL1Iii.runOnUiThread(new e(i, str));
        }

        public final void onAdLoaded() {
            this.a.k();
            p pVar = p.this;
            if (((j.a) pVar).ll丨L1ii) {
                return;
            }
            ((j.a) pVar).ll丨L1ii = true;
            this.a.h("onAdLoaded");
            this.a.e(8, ((j.a) p.this).LL1IL);
            this.a.b(1);
            p.this.setRevenue(((j.f) this.a).x);
            p pVar2 = p.this;
            ((j.a) pVar2).iIlLiL = false;
            pVar2.ILil();
            p pVar3 = p.this;
            pVar3.b = this.a;
            ((j.a) pVar3).IL1Iii.runOnUiThread(new b());
        }

        public final void onAdShow(AdInfo adInfo) {
            p pVar = p.this;
            if (((j.a) pVar).丨il) {
                return;
            }
            ((j.a) pVar).丨il = true;
            this.a.h("onAdShow");
            this.a.g(adInfo, ((j.a) p.this).LL1IL);
            ((j.a) p.this).IL1Iii.runOnUiThread(new c(adInfo));
        }

        public final void onAdVideoComplete() {
            p pVar = p.this;
            if (((j.a) pVar).Lil) {
                return;
            }
            ((j.a) pVar).Lil = true;
            this.a.h("onAdVideoComplete");
            this.a.d(1, null);
            ((j.a) p.this).IL1Iii.runOnUiThread(new f());
        }

        public final void onAdVideoStart() {
            p pVar = p.this;
            if (((j.a) pVar).lI丨lii) {
                return;
            }
            ((j.a) pVar).lI丨lii = true;
            this.a.h("onAdVideoStart");
            ((j.a) p.this).IL1Iii.runOnUiThread(new g());
        }
    }

    public final int getApiAdType() {
        return 16;
    }

    public final void IL1Iii(JSONObject jSONObject) {
        u c0Var;
        try {
            String strOptString = jSONObject.optString("platform");
            String strOptString2 = jSONObject.optString("offline_adv");
            switch (strOptString) {
                case "wx":
                    c0Var = new c0();
                    break;
                case "pangle":
                    c0Var = new e0();
                    break;
                case "unity":
                    c0Var = new w();
                    break;
                case "vungle":
                    c0Var = new yc.k();
                    break;
                case "applovin":
                    c0Var = new a0();
                    break;
                case "admob":
                    c0Var = new yc.g();
                    break;
                case "mintegral":
                    c0Var = new y();
                    break;
                case "facebook":
                    c0Var = new yc.p();
                    break;
                case "bigo":
                    c0Var = new q();
                    break;
                case "ironSource":
                    c0Var = new z();
                    break;
                case "inMobi":
                    c0Var = new yc.h();
                    break;
                default:
                    if (!TextUtils.isEmpty(strOptString2)) {
                        c0Var = new c0();
                        break;
                    } else {
                        c0Var = null;
                        break;
                    }
                    break;
            }
            if (c0Var == null) {
                IL1Iii(this.a);
                return;
            }
            c0Var.f(((j.a) this).IL1Iii);
            c0Var.j(((j.a) this).LL1IL);
            c0Var.i(jSONObject, 6, ((j.a) this).curAdType, ((j.a) this).adPlcID, ((j.a) this).iI丨LLL1);
            c0Var.M(this.c);
            a aVar = new a(c0Var, this.a);
            c0Var.r(getLoadTimeOut());
            c0Var.t(aVar);
            c0Var.L(((j.a) this).IL1Iii, aVar);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            IL1Iii(this.a);
        }
    }

    public final void a(bj.c.a aVar) {
        this.d = aVar;
    }

    public final String getSubPlatform() {
        u uVar = this.b;
        return uVar != null ? uVar.l() : kf.b.ANONYMOUS_REGION_ID;
    }

    public final boolean isExpired() {
        u uVar = this.b;
        if (uVar != null) {
            return uVar.E();
        }
        return true;
    }

    public final boolean isSupportAdCache() {
        u uVar = this.b;
        if (uVar != null) {
            return uVar.C();
        }
        return false;
    }

    public p(Activity activity, String str, bj.c.c cVar) {
        ((j.a) this).curAdType = "插屏";
        ((j.a) this).IL1Iii = activity;
        ((j.a) this).adPlcID = str;
        ((j.a) this).I丨L = 6;
        this.a = cVar;
    }

    public final void loadAd() {
        super.loadAd();
        this.b = null;
    }

    public final void onAdBidLose() {
        super.onAdBidLose();
        u uVar = this.b;
        if (uVar != null) {
            uVar.I();
        }
    }

    public final void onAdBidWin() {
        super.onAdBidWin();
        u uVar = this.b;
        if (uVar != null) {
            uVar.H();
        }
    }
}
