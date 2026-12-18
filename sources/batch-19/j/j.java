package j;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.yk.e.callBack.MainNativeAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import l.a0;
import l.r;
import l.t;
import l.x;
import org.json.JSONObject;

/* JADX INFO: compiled from: SubMainNativeLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class j extends j.a {
    public MainNativeAdCallBack a;
    public int b;
    public int c;
    public r d;
    public MainNativeAdCallBack e;

    /* JADX INFO: compiled from: SubMainNativeLoader.java */
    public class a implements MainNativeAdCallBack {
        public r a;
        public MainNativeAdCallBack b;

        /* JADX INFO: renamed from: j.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubMainNativeLoader.java */
        public class RunnableC0009a implements Runnable {
            public RunnableC0009a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainNativeAdCallBack mainNativeAdCallBack = a.this.b;
                if (mainNativeAdCallBack != null) {
                    mainNativeAdCallBack.onAdClick();
                }
                MainNativeAdCallBack mainNativeAdCallBack2 = j.this.e;
                if (mainNativeAdCallBack2 != null) {
                    mainNativeAdCallBack2.onAdClick();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainNativeLoader.java */
        public class b implements Runnable {
            public final /* synthetic */ View a;

            public b(View view) {
                this.a = view;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainNativeAdCallBack mainNativeAdCallBack = a.this.b;
                if (mainNativeAdCallBack != null) {
                    mainNativeAdCallBack.onAdLoaded(this.a);
                }
                MainNativeAdCallBack mainNativeAdCallBack2 = j.this.e;
                if (mainNativeAdCallBack2 != null) {
                    mainNativeAdCallBack2.onAdLoaded(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainNativeLoader.java */
        public class c implements Runnable {
            public final /* synthetic */ AdInfo a;

            public c(AdInfo adInfo) {
                this.a = adInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainNativeAdCallBack mainNativeAdCallBack = a.this.b;
                if (mainNativeAdCallBack != null) {
                    mainNativeAdCallBack.onAdShow(this.a);
                }
                MainNativeAdCallBack mainNativeAdCallBack2 = j.this.e;
                if (mainNativeAdCallBack2 != null) {
                    mainNativeAdCallBack2.onAdShow(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainNativeLoader.java */
        public class d implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public d(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                j.this.IL1Iii(this.a, this.b, aVar.b);
                MainNativeAdCallBack mainNativeAdCallBack = j.this.e;
                if (mainNativeAdCallBack != null) {
                    mainNativeAdCallBack.onAdFail(this.a, this.b);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainNativeLoader.java */
        public class e implements Runnable {
            public e() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainNativeAdCallBack mainNativeAdCallBack = a.this.b;
                if (mainNativeAdCallBack != null) {
                    mainNativeAdCallBack.onAdVideoComplete();
                }
                MainNativeAdCallBack mainNativeAdCallBack2 = j.this.e;
                if (mainNativeAdCallBack2 != null) {
                    mainNativeAdCallBack2.onAdVideoComplete();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainNativeLoader.java */
        public class f implements Runnable {
            public f() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainNativeAdCallBack mainNativeAdCallBack = a.this.b;
                if (mainNativeAdCallBack != null) {
                    mainNativeAdCallBack.onAdVideoStart();
                }
                MainNativeAdCallBack mainNativeAdCallBack2 = j.this.e;
                if (mainNativeAdCallBack2 != null) {
                    mainNativeAdCallBack2.onAdVideoStart();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainNativeLoader.java */
        public class g implements Runnable {
            public g() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainNativeAdCallBack mainNativeAdCallBack = a.this.b;
                if (mainNativeAdCallBack != null) {
                    mainNativeAdCallBack.onAdClose();
                }
                MainNativeAdCallBack mainNativeAdCallBack2 = j.this.e;
                if (mainNativeAdCallBack2 != null) {
                    mainNativeAdCallBack2.onAdClose();
                }
            }
        }

        public a(r rVar, MainNativeAdCallBack mainNativeAdCallBack) {
            this.a = rVar;
            this.b = mainNativeAdCallBack;
        }

        public final void onAdClick() {
            j jVar = j.this;
            if (jVar.ILL) {
                return;
            }
            jVar.ILL = true;
            this.a.h("onAdClick");
            this.a.d(2, null);
            j.this.IL1Iii.runOnUiThread(new RunnableC0009a());
        }

        public final void onAdClose() {
            j jVar = j.this;
            if (jVar.f4Ll1) {
                return;
            }
            jVar.f4Ll1 = true;
            this.a.h("onAdClose");
            this.a.d(5, null);
            j.this.IL1Iii.runOnUiThread(new g());
        }

        public final void onAdFail(int i, String str) {
            this.a.k();
            this.a.h("onAdFail = " + str);
            this.a.e(4, j.this.LL1IL);
            this.a.b(0);
            j.this.IL1Iii.runOnUiThread(new d(i, str));
        }

        public final void onAdLoaded(View view) {
            this.a.k();
            this.a.e(8, j.this.LL1IL);
            this.a.b(1);
            j.this.setRevenue(((j.f) this.a).x);
            j.this.getClass();
            j jVar = j.this;
            if (jVar.f11llL1ii) {
                return;
            }
            jVar.f11llL1ii = true;
            jVar.iIlLiL = false;
            this.a.h("onAdLoaded");
            j.this.ILil();
            j.this.IL1Iii.runOnUiThread(new b(view));
        }

        public final void onAdShow(AdInfo adInfo) {
            j jVar = j.this;
            if (jVar.f13il) {
                return;
            }
            jVar.f13il = true;
            this.a.h("onAdShow");
            this.a.g(adInfo, j.this.LL1IL);
            j.this.IL1Iii.runOnUiThread(new c(adInfo));
        }

        public final void onAdVideoComplete() {
            j jVar = j.this;
            if (jVar.Lil) {
                return;
            }
            jVar.Lil = true;
            this.a.h("onAdVideoComplete");
            j.this.IL1Iii.runOnUiThread(new e());
        }

        public final void onAdVideoStart() {
            j jVar = j.this;
            if (jVar.f10lIlii) {
                return;
            }
            jVar.f10lIlii = true;
            this.a.h("onAdVideoStart");
            j.this.IL1Iii.runOnUiThread(new f());
        }
    }

    @Override // j.a
    public final int getApiAdType() {
        return 11;
    }

    @Override // j.a
    public final void IL1Iii(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("platform");
            String strOptString2 = jSONObject.optString("offline_adv");
            switch (strOptString) {
                case "wx":
                    this.d = new t();
                    break;
                case "pangle":
                    this.d = new l.a();
                    break;
                case "vungle":
                    this.d = new a0();
                    break;
                case "applovin":
                    this.d = new x();
                    break;
                case "admob":
                    this.d = new l.c();
                    break;
                case "mintegral":
                    this.d = new l.b();
                    break;
                case "facebook":
                    this.d = new l.n();
                    break;
                case "bigo":
                    this.d = new l.o();
                    break;
                case "inMobi":
                    this.d = new l.l();
                    break;
                default:
                    if (!TextUtils.isEmpty(strOptString2)) {
                        this.d = new t();
                        break;
                    } else {
                        this.d = null;
                        break;
                    }
                    break;
            }
            r rVar = this.d;
            if (rVar == null) {
                IL1Iii(this.a);
                return;
            }
            rVar.f(this.IL1Iii);
            this.d.j(this.LL1IL);
            this.d.i(jSONObject, 4, this.curAdType, this.adPlcID, this.f7iILLL1);
            r rVar2 = this.d;
            a aVar = new a(rVar2, this.a);
            rVar2.r(getLoadTimeOut());
            this.d.t(aVar);
            this.d.L(this.IL1Iii, this.b, this.c, aVar);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            IL1Iii(this.a);
        }
    }

    public final void a(bj.d.a aVar) {
        this.e = aVar;
    }

    @Override // j.a
    public final String getSubPlatform() {
        r rVar = this.d;
        return rVar != null ? rVar.l() : "";
    }

    @Override // j.a
    public final boolean isExpired() {
        r rVar = this.d;
        if (rVar != null) {
            return rVar.E();
        }
        return true;
    }

    @Override // j.a
    public final boolean isSupportAdCache() {
        r rVar = this.d;
        if (rVar != null) {
            return rVar.C();
        }
        return false;
    }

    public j(Activity activity, String str, bj.d.c cVar) {
        this.curAdType = "信息流";
        this.IL1Iii = activity;
        this.adPlcID = str;
        this.a = cVar;
        this.f1IL = 4;
    }

    @Override // j.a
    public final void loadAd() {
        super.loadAd();
        this.d = null;
    }
}
