package j;

import android.app.Activity;
import android.text.TextUtils;
import c.b0;
import c.s;
import c.v;
import c.x;
import c.y;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import org.json.JSONObject;

/* JADX INFO: compiled from: SubMainRewardVideoLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e extends j.a {
    public MainRewardVideoAdCallBack a;
    public s b;
    public int c = 1;
    public String d = "";
    public String e = "";
    public MainRewardVideoAdCallBack f;

    /* JADX INFO: compiled from: SubMainRewardVideoLoader.java */
    public class a implements MainRewardVideoAdCallBack {
        public final s a;
        public final MainRewardVideoAdCallBack b;

        /* JADX INFO: renamed from: j.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubMainRewardVideoLoader.java */
        public class RunnableC0012a implements Runnable {
            public final /* synthetic */ AdInfo a;

            public RunnableC0012a(AdInfo adInfo) {
                this.a = adInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainRewardVideoAdCallBack mainRewardVideoAdCallBack = a.this.b;
                if (mainRewardVideoAdCallBack != null) {
                    mainRewardVideoAdCallBack.onAdShow(this.a);
                }
                MainRewardVideoAdCallBack mainRewardVideoAdCallBack2 = e.this.f;
                if (mainRewardVideoAdCallBack2 != null) {
                    mainRewardVideoAdCallBack2.onAdShow(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainRewardVideoLoader.java */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainRewardVideoAdCallBack mainRewardVideoAdCallBack = a.this.b;
                if (mainRewardVideoAdCallBack != null) {
                    mainRewardVideoAdCallBack.onAdVideoCache();
                }
                MainRewardVideoAdCallBack mainRewardVideoAdCallBack2 = e.this.f;
                if (mainRewardVideoAdCallBack2 != null) {
                    mainRewardVideoAdCallBack2.onAdVideoCache();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainRewardVideoLoader.java */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainRewardVideoAdCallBack mainRewardVideoAdCallBack = a.this.b;
                if (mainRewardVideoAdCallBack != null) {
                    mainRewardVideoAdCallBack.onAdVideoComplete();
                }
                MainRewardVideoAdCallBack mainRewardVideoAdCallBack2 = e.this.f;
                if (mainRewardVideoAdCallBack2 != null) {
                    mainRewardVideoAdCallBack2.onAdVideoComplete();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainRewardVideoLoader.java */
        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainRewardVideoAdCallBack mainRewardVideoAdCallBack = a.this.b;
                if (mainRewardVideoAdCallBack != null) {
                    mainRewardVideoAdCallBack.onAdClick();
                }
                MainRewardVideoAdCallBack mainRewardVideoAdCallBack2 = e.this.f;
                if (mainRewardVideoAdCallBack2 != null) {
                    mainRewardVideoAdCallBack2.onAdClick();
                }
            }
        }

        /* JADX INFO: renamed from: j.e$a$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubMainRewardVideoLoader.java */
        public class C0013e implements aj.j.f {

            /* JADX INFO: renamed from: j.e$a$e$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SubMainRewardVideoLoader.java */
            public class RunnableC0014a implements Runnable {
                public final /* synthetic */ Object[] a;

                public RunnableC0014a(Object[] objArr) {
                    this.a = objArr;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Object[] objArr = this.a;
                    String strA = objArr.length > 0 ? e.a(e.this, (String) objArr[0]) : "";
                    MainRewardVideoAdCallBack mainRewardVideoAdCallBack = a.this.b;
                    if (mainRewardVideoAdCallBack != null) {
                        mainRewardVideoAdCallBack.onReward(strA);
                    }
                    MainRewardVideoAdCallBack mainRewardVideoAdCallBack2 = e.this.f;
                    if (mainRewardVideoAdCallBack2 != null) {
                        mainRewardVideoAdCallBack2.onReward(strA);
                    }
                }
            }

            /* JADX INFO: renamed from: j.e$a$e$b */
            /* JADX INFO: compiled from: SubMainRewardVideoLoader.java */
            public class b implements Runnable {
                public b() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    MainRewardVideoAdCallBack mainRewardVideoAdCallBack = a.this.b;
                    if (mainRewardVideoAdCallBack != null) {
                        mainRewardVideoAdCallBack.onReward("");
                    }
                    MainRewardVideoAdCallBack mainRewardVideoAdCallBack2 = e.this.f;
                    if (mainRewardVideoAdCallBack2 != null) {
                        mainRewardVideoAdCallBack2.onReward("");
                    }
                }
            }

            public final void IL1Iii(Object... objArr) {
                ((j.a) e.this).IL1Iii.runOnUiThread(new RunnableC0014a(objArr));
            }

            public C0013e() {
            }

            public final void IL1Iii(int i, String str) {
                ((j.a) e.this).IL1Iii.runOnUiThread(new b());
            }
        }

        /* JADX INFO: compiled from: SubMainRewardVideoLoader.java */
        public class f implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public f(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                e eVar = e.this;
                if (!((j.a) eVar).IL丨丨l) {
                    eVar.IL1Iii(this.a, this.b, aVar.b);
                    return;
                }
                MainRewardVideoAdCallBack mainRewardVideoAdCallBack = aVar.b;
                if (mainRewardVideoAdCallBack != null) {
                    mainRewardVideoAdCallBack.onAdFail(this.a, this.b);
                }
                MainRewardVideoAdCallBack mainRewardVideoAdCallBack2 = e.this.f;
                if (mainRewardVideoAdCallBack2 != null) {
                    mainRewardVideoAdCallBack2.onAdFail(this.a, this.b);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainRewardVideoLoader.java */
        public class g implements Runnable {
            public g() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainRewardVideoAdCallBack mainRewardVideoAdCallBack = a.this.b;
                if (mainRewardVideoAdCallBack != null) {
                    mainRewardVideoAdCallBack.onAdClose();
                }
                MainRewardVideoAdCallBack mainRewardVideoAdCallBack2 = e.this.f;
                if (mainRewardVideoAdCallBack2 != null) {
                    mainRewardVideoAdCallBack2.onAdClose();
                }
            }
        }

        public a(s sVar, MainRewardVideoAdCallBack mainRewardVideoAdCallBack) {
            this.a = sVar;
            this.b = mainRewardVideoAdCallBack;
        }

        public final void onAdClick() {
            e eVar = e.this;
            if (((j.a) eVar).ILL) {
                return;
            }
            ((j.a) eVar).ILL = true;
            this.a.h("onAdClick");
            this.a.d(2, null);
            ((j.a) e.this).IL1Iii.runOnUiThread(new d());
        }

        public final void onAdClose() {
            e eVar = e.this;
            if (((j.a) eVar).Ll丨1) {
                return;
            }
            ((j.a) eVar).Ll丨1 = true;
            this.a.h("onAdClose");
            this.a.d(5, null);
            ((j.a) e.this).IL1Iii.runOnUiThread(new g());
        }

        public final void onAdFail(int i, String str) {
            this.a.k();
            this.a.h("onAdFail = " + str);
            this.a.e(4, ((j.a) e.this).LL1IL);
            this.a.b(0);
            ((j.a) e.this).IL1Iii.runOnUiThread(new f(i, str));
        }

        public final void onAdShow(AdInfo adInfo) {
            e eVar = e.this;
            if (((j.a) eVar).丨il) {
                return;
            }
            ((j.a) eVar).丨il = true;
            this.a.h("onAdShow");
            this.a.g(adInfo, ((j.a) e.this).LL1IL);
            ((j.a) e.this).IL1Iii.runOnUiThread(new RunnableC0012a(adInfo));
        }

        public final void onAdVideoCache() {
            this.a.k();
            e eVar = e.this;
            if (((j.a) eVar).IL丨丨l) {
                return;
            }
            ((j.a) eVar).IL丨丨l = true;
            this.a.h("onAdVideoCache");
            this.a.e(8, ((j.a) e.this).LL1IL);
            this.a.b(1);
            e.this.setRevenue(((j.f) this.a).x);
            e eVar2 = e.this;
            ((j.a) eVar2).iIlLiL = false;
            eVar2.b = this.a;
            eVar2.ILil();
            ((j.a) e.this).IL1Iii.runOnUiThread(new b());
        }

        public final void onAdVideoComplete() {
            e eVar = e.this;
            if (((j.a) eVar).Lil) {
                return;
            }
            ((j.a) eVar).Lil = true;
            this.a.h("onAdVideoComplete");
            this.a.d(1, null);
            ((j.a) e.this).IL1Iii.runOnUiThread(new c());
        }

        public final void onReward(String str) {
            e eVar = e.this;
            if (((j.a) eVar).LlLI1) {
                return;
            }
            ((j.a) eVar).LlLI1 = true;
            this.a.h("onReward");
            this.a.d(10, new C0013e());
        }
    }

    public final int getApiAdType() {
        return 14;
    }

    public static String a(e eVar, String str) {
        eVar.getClass();
        try {
            return new JSONObject(str).optString("info", "");
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            return "";
        }
    }

    public final void IL1Iii(JSONObject jSONObject) {
        s vVar;
        try {
            String strOptString = jSONObject.optString("platform");
            String strOptString2 = jSONObject.optString("offline_adv");
            switch (strOptString) {
                case "wx":
                    vVar = new v();
                    break;
                case "pangle":
                    vVar = new b0();
                    break;
                case "unity":
                    vVar = new c.p();
                    break;
                case "vungle":
                    vVar = new c.k();
                    break;
                case "applovin":
                    vVar = new y();
                    break;
                case "admob":
                    vVar = new c.f();
                    break;
                case "mintegral":
                    vVar = new c.a();
                    break;
                case "facebook":
                    vVar = new c.n();
                    break;
                case "bigo":
                    vVar = new c.o();
                    break;
                case "ironSource":
                    vVar = new x();
                    break;
                case "inMobi":
                    vVar = new c.h();
                    break;
                default:
                    if (!TextUtils.isEmpty(strOptString2)) {
                        vVar = new v();
                        break;
                    } else {
                        vVar = null;
                        break;
                    }
                    break;
            }
            if (vVar == null) {
                IL1Iii(this.a);
                return;
            }
            vVar.f(((j.a) this).IL1Iii);
            vVar.j(((j.a) this).LL1IL);
            vVar.i(jSONObject, 3, ((j.a) this).curAdType, ((j.a) this).adPlcID, ((j.a) this).iI丨LLL1);
            ((d) vVar).o = this.d;
            ((d) vVar).p = this.e;
            a aVar = new a(vVar, this.a);
            vVar.r(getLoadTimeOut());
            vVar.t(aVar);
            vVar.L(((j.a) this).IL1Iii, this.c, aVar);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            IL1Iii(this.a);
        }
    }

    public final void b(bj.g.a aVar) {
        this.f = aVar;
    }

    public final String getSubPlatform() {
        s sVar = this.b;
        return sVar != null ? sVar.l() : "";
    }

    public final boolean isExpired() {
        s sVar = this.b;
        if (sVar != null) {
            return sVar.E();
        }
        return true;
    }

    public final boolean isSupportAdCache() {
        s sVar = this.b;
        if (sVar != null) {
            return sVar.C();
        }
        return false;
    }

    public e(Activity activity, String str, bj.g.c cVar) {
        ((j.a) this).curAdType = "激励视频";
        ((j.a) this).IL1Iii = activity;
        ((j.a) this).adPlcID = str;
        this.a = cVar;
        ((j.a) this).I丨L = 3;
    }

    public final void loadAd() {
        super.loadAd();
        this.b = null;
    }

    public final void onAdBidLose() {
        super.onAdBidLose();
        s sVar = this.b;
        if (sVar != null) {
            sVar.I();
        }
    }

    public final void onAdBidWin() {
        super.onAdBidWin();
        s sVar = this.b;
        if (sVar != null) {
            sVar.H();
        }
    }
}
