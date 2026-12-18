package j;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import bn.a0;
import bn.q;
import bn.u;
import bn.w;
import bn.y;
import com.yk.e.callBack.MainMaterialCallback;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import org.json.JSONObject;

/* JADX INFO: compiled from: SubMainPauseInterstitialAdLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m extends j.a {
    public MainMaterialCallback a;
    public int c;
    public int d;
    public MainMaterialCallback g;
    public q b = null;
    public boolean e = false;
    public boolean f = false;

    /* JADX INFO: compiled from: SubMainPauseInterstitialAdLoader.java */
    public class a implements MainMaterialCallback {
        public q a;
        public MainMaterialCallback b;

        /* JADX INFO: renamed from: j.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubMainPauseInterstitialAdLoader.java */
        public class RunnableC0003a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public RunnableC0003a(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                m.this.IL1Iii(this.a, this.b, aVar.b);
                MainMaterialCallback mainMaterialCallback = m.this.g;
                if (mainMaterialCallback != null) {
                    mainMaterialCallback.onAdFail(this.a, this.b);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainPauseInterstitialAdLoader.java */
        public class b implements Runnable {
            public final /* synthetic */ View a;

            public b(View view) {
                this.a = view;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainMaterialCallback mainMaterialCallback = a.this.b;
                if (mainMaterialCallback != null) {
                    mainMaterialCallback.onAdLoaded(this.a);
                }
                MainMaterialCallback mainMaterialCallback2 = m.this.g;
                if (mainMaterialCallback2 != null) {
                    mainMaterialCallback2.onAdLoaded(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainPauseInterstitialAdLoader.java */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainMaterialCallback mainMaterialCallback = a.this.b;
                if (mainMaterialCallback != null) {
                    mainMaterialCallback.onAdClick();
                }
                MainMaterialCallback mainMaterialCallback2 = m.this.g;
                if (mainMaterialCallback2 != null) {
                    mainMaterialCallback2.onAdClick();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainPauseInterstitialAdLoader.java */
        public class d implements Runnable {
            public final /* synthetic */ AdInfo a;

            public d(AdInfo adInfo) {
                this.a = adInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainMaterialCallback mainMaterialCallback = a.this.b;
                if (mainMaterialCallback != null) {
                    mainMaterialCallback.onAdShow(this.a);
                }
                MainMaterialCallback mainMaterialCallback2 = m.this.g;
                if (mainMaterialCallback2 != null) {
                    mainMaterialCallback2.onAdShow(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainPauseInterstitialAdLoader.java */
        public class e implements Runnable {
            public e() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainMaterialCallback mainMaterialCallback = a.this.b;
                if (mainMaterialCallback != null) {
                    mainMaterialCallback.onAdVideoComplete();
                }
                MainMaterialCallback mainMaterialCallback2 = m.this.g;
                if (mainMaterialCallback2 != null) {
                    mainMaterialCallback2.onAdVideoComplete();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainPauseInterstitialAdLoader.java */
        public class f implements Runnable {
            public f() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainMaterialCallback mainMaterialCallback = a.this.b;
                if (mainMaterialCallback != null) {
                    mainMaterialCallback.onAdVideoStart();
                }
                MainMaterialCallback mainMaterialCallback2 = m.this.g;
                if (mainMaterialCallback2 != null) {
                    mainMaterialCallback2.onAdVideoStart();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainPauseInterstitialAdLoader.java */
        public class g implements Runnable {
            public g() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainMaterialCallback mainMaterialCallback = a.this.b;
                if (mainMaterialCallback != null) {
                    mainMaterialCallback.onAdClose();
                }
                MainMaterialCallback mainMaterialCallback2 = m.this.g;
                if (mainMaterialCallback2 != null) {
                    mainMaterialCallback2.onAdClose();
                }
            }
        }

        public a(q qVar, MainMaterialCallback mainMaterialCallback) {
            this.a = qVar;
            this.b = mainMaterialCallback;
        }

        public final void onAdClick() {
            m mVar = m.this;
            if (((j.a) mVar).ILL) {
                return;
            }
            ((j.a) mVar).ILL = true;
            this.a.h("onAdClick");
            this.a.d(2, null);
            ((j.a) m.this).IL1Iii.runOnUiThread(new c());
        }

        public final void onAdClose() {
            m mVar = m.this;
            if (((j.a) mVar).Ll丨1) {
                return;
            }
            ((j.a) mVar).Ll丨1 = true;
            this.a.h("onAdClose");
            this.a.d(5, null);
            ((j.a) m.this).IL1Iii.runOnUiThread(new g());
        }

        public final void onAdFail(int i, String str) {
            this.a.k();
            this.a.h("onAdFail = " + str);
            this.a.e(4, ((j.a) m.this).LL1IL);
            this.a.b(0);
            ((j.a) m.this).IL1Iii.runOnUiThread(new RunnableC0003a(i, str));
        }

        public final void onAdLoaded(View view) {
            this.a.k();
            this.a.e(8, ((j.a) m.this).LL1IL);
            this.a.b(1);
            m.this.setRevenue(((j.f) this.a).x);
            m mVar = m.this;
            if (((j.a) mVar).ll丨L1ii) {
                return;
            }
            ((j.a) mVar).ll丨L1ii = true;
            ((j.a) mVar).iIlLiL = false;
            this.a.h("onAdLoaded");
            m.this.ILil();
            ((j.a) m.this).IL1Iii.runOnUiThread(new b(view));
        }

        public final void onAdShow(AdInfo adInfo) {
            m mVar = m.this;
            if (((j.a) mVar).丨il) {
                return;
            }
            ((j.a) mVar).丨il = true;
            this.a.h("onAdShow");
            this.a.g(adInfo, ((j.a) m.this).LL1IL);
            ((j.a) m.this).IL1Iii.runOnUiThread(new d(adInfo));
        }

        public final void onAdVideoComplete() {
            m mVar = m.this;
            if (((j.a) mVar).Lil) {
                return;
            }
            ((j.a) mVar).Lil = true;
            this.a.h("onAdVideoComplete");
            this.a.d(1, null);
            ((j.a) m.this).IL1Iii.runOnUiThread(new e());
        }

        public final void onAdVideoStart() {
            m mVar = m.this;
            if (((j.a) mVar).lI丨lii) {
                return;
            }
            ((j.a) mVar).lI丨lii = true;
            this.a.h("onAdVideoStart");
            ((j.a) m.this).IL1Iii.runOnUiThread(new f());
        }
    }

    public final int getApiAdType() {
        return 28;
    }

    public final void IL1Iii(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("platform");
            String strOptString2 = jSONObject.optString("offline_adv");
            switch (strOptString) {
                case "wx":
                    this.b = new bn.o();
                    break;
                case "pangle":
                    this.b = new u();
                    break;
                case "vungle":
                    this.b = new a0();
                    break;
                case "admob":
                    this.b = new bn.d();
                    break;
                case "applovin":
                    this.b = new w();
                    break;
                case "mintegral":
                    this.b = new y();
                    break;
                case "facebook":
                    this.b = new bn.e();
                    break;
                case "bigo":
                    this.b = new bn.n();
                    break;
                case "inMobi":
                    this.b = new bn.h();
                    break;
                default:
                    if (!TextUtils.isEmpty(strOptString2)) {
                        this.b = new bn.o();
                        break;
                    } else {
                        this.b = null;
                        break;
                    }
                    break;
            }
            q qVar = this.b;
            if (qVar == null) {
                IL1Iii(this.a);
                return;
            }
            qVar.f(((j.a) this).IL1Iii);
            this.b.j(((j.a) this).LL1IL);
            this.b.i(jSONObject, 28, ((j.a) this).curAdType, ((j.a) this).adPlcID, ((j.a) this).iI丨LLL1);
            this.b.L(this.c);
            this.b.O(this.d);
            this.b.P(this.e);
            this.b.M(this.f);
            q qVar2 = this.b;
            a aVar = new a(qVar2, this.a);
            qVar2.r(getLoadTimeOut());
            this.b.t(aVar);
            this.b.N(((j.a) this).IL1Iii, aVar);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            IL1Iii(this.a);
        }
    }

    public final void a() {
        q qVar = this.b;
        if (qVar != null) {
            qVar.Q();
        }
    }

    public final void b(bj.h.a aVar) {
        this.g = aVar;
    }

    public final String getSubPlatform() {
        q qVar = this.b;
        return qVar != null ? qVar.l() : "";
    }

    public final boolean isExpired() {
        q qVar = this.b;
        if (qVar != null) {
            return qVar.E();
        }
        return true;
    }

    public final boolean isSupportAdCache() {
        q qVar = this.b;
        if (qVar != null) {
            return qVar.C();
        }
        return false;
    }

    public m(Activity activity, String str, bj.h.c cVar) {
        ((j.a) this).curAdType = "pauseInterstitial";
        ((j.a) this).IL1Iii = activity;
        ((j.a) this).adPlcID = str;
        ((j.a) this).I丨L = 28;
        this.a = cVar;
    }

    public final void loadAd() {
        super.loadAd();
        this.b = null;
    }
}
