package j;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import k.b0;
import k.c0;
import k.g0;
import k.t;
import k.u;
import k.w;
import k.x;
import okhttp3.HttpUrl;
import org.json.JSONObject;

/* JADX INFO: compiled from: SubMainSplashAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h extends j.a {
    public ViewGroup a;
    public MainSplashAdCallBack b;
    public t c;
    public boolean d = false;
    public MainSplashAdCallBack e;

    /* JADX INFO: compiled from: SubMainSplashAd.java */
    public class a implements MainSplashAdCallBack {
        public final t a;
        public MainSplashAdCallBack b;

        /* JADX INFO: renamed from: j.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubMainSplashAd.java */
        public class RunnableC0003a implements Runnable {
            public RunnableC0003a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainSplashAdCallBack mainSplashAdCallBack = a.this.b;
                if (mainSplashAdCallBack != null) {
                    mainSplashAdCallBack.onAdComplete();
                }
                MainSplashAdCallBack mainSplashAdCallBack2 = h.this.e;
                if (mainSplashAdCallBack2 != null) {
                    mainSplashAdCallBack2.onAdComplete();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainSplashAd.java */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainSplashAdCallBack mainSplashAdCallBack = a.this.b;
                if (mainSplashAdCallBack != null) {
                    mainSplashAdCallBack.onAdLoaded();
                }
                MainSplashAdCallBack mainSplashAdCallBack2 = h.this.e;
                if (mainSplashAdCallBack2 != null) {
                    mainSplashAdCallBack2.onAdLoaded();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainSplashAd.java */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainSplashAdCallBack mainSplashAdCallBack = a.this.b;
                if (mainSplashAdCallBack != null) {
                    mainSplashAdCallBack.onAdSkipped();
                }
                MainSplashAdCallBack mainSplashAdCallBack2 = h.this.e;
                if (mainSplashAdCallBack2 != null) {
                    mainSplashAdCallBack2.onAdSkipped();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainSplashAd.java */
        public class d implements Runnable {
            public final /* synthetic */ AdInfo a;

            public d(AdInfo adInfo) {
                this.a = adInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainSplashAdCallBack mainSplashAdCallBack = a.this.b;
                if (mainSplashAdCallBack != null) {
                    mainSplashAdCallBack.onAdShow(this.a);
                }
                MainSplashAdCallBack mainSplashAdCallBack2 = h.this.e;
                if (mainSplashAdCallBack2 != null) {
                    mainSplashAdCallBack2.onAdShow(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainSplashAd.java */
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
                h.this.IL1Iii(this.a, this.b, aVar.b);
                MainSplashAdCallBack mainSplashAdCallBack = h.this.e;
                if (mainSplashAdCallBack != null) {
                    mainSplashAdCallBack.onAdFail(this.a, this.b);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainSplashAd.java */
        public class f implements Runnable {
            public f() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainSplashAdCallBack mainSplashAdCallBack = a.this.b;
                if (mainSplashAdCallBack != null) {
                    mainSplashAdCallBack.onAdClose();
                }
                MainSplashAdCallBack mainSplashAdCallBack2 = h.this.e;
                if (mainSplashAdCallBack2 != null) {
                    mainSplashAdCallBack2.onAdClose();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainSplashAd.java */
        public class g implements Runnable {
            public g() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainSplashAdCallBack mainSplashAdCallBack = a.this.b;
                if (mainSplashAdCallBack != null) {
                    mainSplashAdCallBack.onAdClick();
                }
                MainSplashAdCallBack mainSplashAdCallBack2 = h.this.e;
                if (mainSplashAdCallBack2 != null) {
                    mainSplashAdCallBack2.onAdClick();
                }
            }
        }

        public /* synthetic */ a(h hVar, t tVar, MainSplashAdCallBack mainSplashAdCallBack, int i) {
            this(tVar, mainSplashAdCallBack);
        }

        public a(t tVar, MainSplashAdCallBack mainSplashAdCallBack) {
            this.a = tVar;
            this.b = mainSplashAdCallBack;
        }

        public final void onAdClick() {
            h hVar = h.this;
            if (((j.a) hVar).ILL) {
                return;
            }
            ((j.a) hVar).ILL = true;
            this.a.h("onAdClick");
            this.a.d(2, null);
            ((j.a) h.this).IL1Iii.runOnUiThread(new g());
        }

        public final void onAdClose() {
            h hVar = h.this;
            if (((j.a) hVar).Ll丨1) {
                return;
            }
            ((j.a) hVar).Ll丨1 = true;
            this.a.h("onAdClose");
            this.a.d(5, null);
            ((j.a) h.this).IL1Iii.runOnUiThread(new f());
        }

        public final void onAdComplete() {
            h hVar = h.this;
            if (((j.a) hVar).L丨1丨1丨I) {
                return;
            }
            ((j.a) hVar).L丨1丨1丨I = true;
            this.a.h("onAdComplete");
            this.a.d(1, null);
            ((j.a) h.this).IL1Iii.runOnUiThread(new RunnableC0003a());
        }

        public final void onAdFail(int i, String str) {
            this.a.k();
            this.a.h("onAdFail = " + str);
            this.a.e(4, ((j.a) h.this).LL1IL);
            this.a.b(0);
            ((j.a) h.this).IL1Iii.runOnUiThread(new e(i, str));
        }

        public final void onAdLoaded() {
            this.a.k();
            this.a.e(8, ((j.a) h.this).LL1IL);
            this.a.b(1);
            h hVar = h.this;
            if (((j.a) hVar).ll丨L1ii) {
                return;
            }
            ((j.a) hVar).ll丨L1ii = true;
            ((j.a) hVar).iIlLiL = false;
            this.a.h("onAdLoaded");
            h.this.ILil();
            h.this.setRevenue(((j.f) this.a).x);
            ((j.a) h.this).IL1Iii.runOnUiThread(new b());
        }

        public final void onAdShow(AdInfo adInfo) {
            h hVar = h.this;
            if (((j.a) hVar).丨il) {
                return;
            }
            ((j.a) hVar).丨il = true;
            this.a.h("onAdShow");
            this.a.g(adInfo, ((j.a) h.this).LL1IL);
            ((j.a) h.this).IL1Iii.runOnUiThread(new d(adInfo));
        }

        public final void onAdSkipped() {
            h hVar = h.this;
            if (((j.a) hVar).I丨iL) {
                return;
            }
            ((j.a) hVar).I丨iL = true;
            this.a.h("onAdSkipped");
            this.a.d(3, null);
            ((j.a) h.this).IL1Iii.runOnUiThread(new c());
        }
    }

    public final int getApiAdType() {
        return 13;
    }

    public final void IL1Iii(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("platform");
            String strOptString2 = jSONObject.optString("offline_adv");
            int i = 0;
            switch (strOptString) {
                case "wx":
                    this.c = new x();
                    break;
                case "pangle":
                    this.c = new k.k();
                    break;
                case "unity":
                    this.c = new g0();
                    break;
                case "vungle":
                    this.c = new u();
                    break;
                case "applovin":
                    this.c = new c0();
                    break;
                case "admob":
                    this.c = new k.g();
                    break;
                case "mintegral":
                    this.c = new w();
                    break;
                case "facebook":
                    this.c = new k.o();
                    break;
                case "bigo":
                    this.c = new k.p();
                    break;
                case "ironSource":
                    this.c = new b0();
                    break;
                case "inMobi":
                    this.c = new k.h();
                    break;
                default:
                    if (!TextUtils.isEmpty(strOptString2)) {
                        this.c = new x();
                        break;
                    } else {
                        this.c = null;
                        break;
                    }
                    break;
            }
            t tVar = this.c;
            if (tVar == null) {
                IL1Iii(this.b);
                return;
            }
            tVar.f(((j.a) this).IL1Iii);
            this.c.j(((j.a) this).LL1IL);
            this.c.i(jSONObject, 1, ((j.a) this).curAdType, ((j.a) this).adPlcID, ((j.a) this).iI丨LLL1);
            this.c.M(this.d);
            t tVar2 = this.c;
            a aVar = new a(this, tVar2, this.b, i);
            tVar2.r(getLoadTimeOut());
            this.c.t(aVar);
            this.c.L(((j.a) this).IL1Iii, this.a, aVar);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            IL1Iii(this.b);
        }
    }

    public final void a() {
        try {
            t tVar = this.c;
            if (tVar != null) {
                tVar.N();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public final void b(bj.e.a aVar) {
        this.e = aVar;
    }

    public final String getSubPlatform() {
        t tVar = this.c;
        return tVar != null ? tVar.l() : HttpUrl.FRAGMENT_ENCODE_SET;
    }

    public final boolean isExpired() {
        t tVar = this.c;
        if (tVar != null) {
            return tVar.E();
        }
        return true;
    }

    public final boolean isSupportAdCache() {
        t tVar = this.c;
        if (tVar != null) {
            return tVar instanceof f.i;
        }
        return false;
    }

    public h(Activity activity, String str, ViewGroup viewGroup, bj.e.c cVar) {
        ((j.a) this).curAdType = "开屏";
        ((j.a) this).IL1Iii = activity;
        ((j.a) this).adPlcID = str;
        this.a = viewGroup;
        this.b = cVar;
        ((j.a) this).I丨L = 1;
    }

    public final void loadAd() {
        super.loadAd();
        this.c = null;
    }

    public final void onAdBidLose() {
        super.onAdBidLose();
        t tVar = this.c;
        if (tVar != null) {
            tVar.I();
        }
    }

    public final void onAdBidWin() {
        super.onAdBidWin();
        t tVar = this.c;
        if (tVar != null) {
            tVar.H();
        }
    }
}
