package j;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.yk.e.callBack.MainWdNativeAdCallback;
import com.yk.e.object.AdInfo;
import com.yk.e.object.WorldNativeImgParams;
import com.yk.e.object.WorldNativeLyParams;
import com.yk.e.object.WorldNativeTagParams;
import com.yk.e.object.WorldNativeTvParams;
import com.yk.e.util.AdLog;
import e.q;
import e.s;
import e.w;
import e.z;
import org.json.JSONObject;

/* JADX INFO: compiled from: SubMainWdNativeAdLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class n extends j.a {
    public MainWdNativeAdCallback a;
    public q b = null;
    public int c;
    public int d;
    public MainWdNativeAdCallback e;
    public WorldNativeTvParams f;
    public WorldNativeTvParams g;
    public WorldNativeTvParams h;
    public WorldNativeImgParams i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public WorldNativeLyParams f25j;
    public WorldNativeLyParams k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WorldNativeLyParams f26l;
    public WorldNativeTagParams m;

    /* JADX INFO: compiled from: SubMainWdNativeAdLoader.java */
    public class a implements MainWdNativeAdCallback {
        public q a;
        public MainWdNativeAdCallback b;

        /* JADX INFO: renamed from: j.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubMainWdNativeAdLoader.java */
        public class RunnableC0010a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public RunnableC0010a(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                n.this.IL1Iii(this.a, this.b, aVar.b);
                MainWdNativeAdCallback mainWdNativeAdCallback = n.this.e;
                if (mainWdNativeAdCallback != null) {
                    mainWdNativeAdCallback.onAdFail(this.a, this.b);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainWdNativeAdLoader.java */
        public class b implements Runnable {
            public final /* synthetic */ View a;

            public b(View view) {
                this.a = view;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainWdNativeAdCallback mainWdNativeAdCallback = a.this.b;
                if (mainWdNativeAdCallback != null) {
                    mainWdNativeAdCallback.onAdLoaded(this.a);
                }
                MainWdNativeAdCallback mainWdNativeAdCallback2 = n.this.e;
                if (mainWdNativeAdCallback2 != null) {
                    mainWdNativeAdCallback2.onAdLoaded(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainWdNativeAdLoader.java */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainWdNativeAdCallback mainWdNativeAdCallback = a.this.b;
                if (mainWdNativeAdCallback != null) {
                    mainWdNativeAdCallback.onAdClick();
                }
                MainWdNativeAdCallback mainWdNativeAdCallback2 = n.this.e;
                if (mainWdNativeAdCallback2 != null) {
                    mainWdNativeAdCallback2.onAdClick();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainWdNativeAdLoader.java */
        public class d implements Runnable {
            public final /* synthetic */ AdInfo a;

            public d(AdInfo adInfo) {
                this.a = adInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainWdNativeAdCallback mainWdNativeAdCallback = a.this.b;
                if (mainWdNativeAdCallback != null) {
                    mainWdNativeAdCallback.onAdShow(this.a);
                }
                MainWdNativeAdCallback mainWdNativeAdCallback2 = n.this.e;
                if (mainWdNativeAdCallback2 != null) {
                    mainWdNativeAdCallback2.onAdShow(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainWdNativeAdLoader.java */
        public class e implements Runnable {
            public e() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainWdNativeAdCallback mainWdNativeAdCallback = a.this.b;
                if (mainWdNativeAdCallback != null) {
                    mainWdNativeAdCallback.onAdClose();
                }
                MainWdNativeAdCallback mainWdNativeAdCallback2 = n.this.e;
                if (mainWdNativeAdCallback2 != null) {
                    mainWdNativeAdCallback2.onAdClose();
                }
            }
        }

        public a(q qVar, MainWdNativeAdCallback mainWdNativeAdCallback) {
            this.a = qVar;
            this.b = mainWdNativeAdCallback;
        }

        public final void onAdClick() {
            n nVar = n.this;
            if (nVar.ILL) {
                return;
            }
            nVar.ILL = true;
            this.a.h("onAdClick");
            this.a.d(2, null);
            n.this.IL1Iii.runOnUiThread(new c());
        }

        public final void onAdClose() {
            n nVar = n.this;
            if (nVar.f4Ll1) {
                return;
            }
            nVar.f4Ll1 = true;
            this.a.h("onAdClose");
            this.a.d(5, null);
            n.this.IL1Iii.runOnUiThread(new e());
        }

        public final void onAdFail(int i, String str) {
            this.a.k();
            this.a.h("onAdFail = " + str);
            this.a.e(4, n.this.LL1IL);
            this.a.b(0);
            n.this.IL1Iii.runOnUiThread(new RunnableC0010a(i, str));
        }

        public final void onAdLoaded(View view) {
            this.a.k();
            this.a.e(8, n.this.LL1IL);
            this.a.b(1);
            n nVar = n.this;
            if (nVar.f11llL1ii) {
                return;
            }
            nVar.f11llL1ii = true;
            nVar.iIlLiL = false;
            this.a.h("onAdLoaded");
            n.this.ILil();
            n.this.setRevenue(((f) this.a).x);
            n.this.IL1Iii.runOnUiThread(new b(view));
        }

        public final void onAdShow(AdInfo adInfo) {
            n nVar = n.this;
            if (nVar.f13il) {
                return;
            }
            nVar.f13il = true;
            this.a.h("onAdShow");
            this.a.g(adInfo, n.this.LL1IL);
            n.this.IL1Iii.runOnUiThread(new d(adInfo));
        }
    }

    @Override // j.a
    public final int getApiAdType() {
        return 29;
    }

    @Override // j.a
    public final void IL1Iii(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("platform");
            String strOptString2 = jSONObject.optString("offline_adv");
            switch (strOptString) {
                case "wx":
                    this.b = new s();
                    break;
                case "pangle":
                    this.b = new e.a();
                    break;
                case "vungle":
                    this.b = new z();
                    break;
                case "applovin":
                    this.b = new w();
                    break;
                case "admob":
                    this.b = new e.d();
                    break;
                case "mintegral":
                    this.b = new e.b();
                    break;
                case "facebook":
                    this.b = new e.m();
                    break;
                case "bigo":
                    this.b = new e.n();
                    break;
                case "inMobi":
                    this.b = new e.k();
                    break;
                default:
                    if (!TextUtils.isEmpty(strOptString2)) {
                        this.b = new s();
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
            qVar.f(this.IL1Iii);
            this.b.j(this.LL1IL);
            this.b.i(jSONObject, 29, this.curAdType, this.adPlcID, this.f7iILLL1);
            this.b.L(this.c);
            this.b.T(this.d);
            this.b.Q(this.k);
            this.b.R(this.m);
            this.b.M(this.f26l);
            this.b.U(this.f25j);
            this.b.S(this.h);
            this.b.P(this.i);
            this.b.V(this.g);
            this.b.N(this.f);
            q qVar2 = this.b;
            a aVar = new a(qVar2, this.a);
            qVar2.r(getLoadTimeOut());
            this.b.t(aVar);
            this.b.O(this.IL1Iii, aVar);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            IL1Iii(this.a);
        }
    }

    public final void a(bj.i.a aVar) {
        this.e = aVar;
    }

    @Override // j.a
    public final String getSubPlatform() {
        q qVar = this.b;
        return qVar != null ? qVar.l() : "";
    }

    @Override // j.a
    public final boolean isExpired() {
        q qVar = this.b;
        if (qVar != null) {
            return qVar.E();
        }
        return true;
    }

    @Override // j.a
    public final boolean isSupportAdCache() {
        q qVar = this.b;
        if (qVar != null) {
            return qVar.C();
        }
        return false;
    }

    public n(Activity activity, String str, bj.i.c cVar) {
        this.curAdType = "wdNative";
        this.IL1Iii = activity;
        this.adPlcID = str;
        this.f1IL = 29;
        this.a = cVar;
    }

    @Override // j.a
    public final void loadAd() {
        super.loadAd();
    }
}
