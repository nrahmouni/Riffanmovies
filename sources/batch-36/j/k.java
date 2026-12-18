package j;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.yk.e.callBack.MainBannerCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import f.q;
import f.r;
import org.json.JSONObject;

/* JADX INFO: compiled from: SubMainBannerAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class k extends j.a {
    public MainBannerCallBack a;
    public int b;
    public int c;
    public f.l d;
    public MainBannerCallBack e;

    /* JADX INFO: compiled from: SubMainBannerAd.java */
    public class a implements MainBannerCallBack {
        public f.l a;
        public MainBannerCallBack b;

        /* JADX INFO: renamed from: j.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubMainBannerAd.java */
        public class RunnableC0015a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public RunnableC0015a(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                k.this.IL1Iii(this.a, this.b, aVar.b);
                MainBannerCallBack mainBannerCallBack = k.this.e;
                if (mainBannerCallBack != null) {
                    mainBannerCallBack.onAdFail(this.a, this.b);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainBannerAd.java */
        public class b implements Runnable {
            public final /* synthetic */ View a;

            public b(View view) {
                this.a = view;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainBannerCallBack mainBannerCallBack = a.this.b;
                if (mainBannerCallBack != null) {
                    mainBannerCallBack.onAdLoaded(this.a);
                }
                MainBannerCallBack mainBannerCallBack2 = k.this.e;
                if (mainBannerCallBack2 != null) {
                    mainBannerCallBack2.onAdLoaded(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainBannerAd.java */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainBannerCallBack mainBannerCallBack = a.this.b;
                if (mainBannerCallBack != null) {
                    mainBannerCallBack.onAdClick();
                }
                MainBannerCallBack mainBannerCallBack2 = k.this.e;
                if (mainBannerCallBack2 != null) {
                    mainBannerCallBack2.onAdClick();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainBannerAd.java */
        public class d implements Runnable {
            public final /* synthetic */ AdInfo a;

            public d(AdInfo adInfo) {
                this.a = adInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainBannerCallBack mainBannerCallBack = a.this.b;
                if (mainBannerCallBack != null) {
                    mainBannerCallBack.onAdShow(this.a);
                }
                MainBannerCallBack mainBannerCallBack2 = k.this.e;
                if (mainBannerCallBack2 != null) {
                    mainBannerCallBack2.onAdShow(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainBannerAd.java */
        public class e implements Runnable {
            public e() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainBannerCallBack mainBannerCallBack = a.this.b;
                if (mainBannerCallBack != null) {
                    mainBannerCallBack.onAdClose();
                }
                MainBannerCallBack mainBannerCallBack2 = k.this.e;
                if (mainBannerCallBack2 != null) {
                    mainBannerCallBack2.onAdClose();
                }
            }
        }

        public a(f.l lVar, MainBannerCallBack mainBannerCallBack) {
            this.a = lVar;
            this.b = mainBannerCallBack;
        }

        public final void onAdClick() {
            k kVar = k.this;
            if (((j.a) kVar).ILL) {
                return;
            }
            ((j.a) kVar).ILL = true;
            this.a.h("onAdClick");
            this.a.d(2, null);
            ((j.a) k.this).IL1Iii.runOnUiThread(new c());
        }

        public final void onAdClose() {
            k kVar = k.this;
            if (((j.a) kVar).Ll丨1) {
                return;
            }
            ((j.a) kVar).Ll丨1 = true;
            this.a.h("onAdClose");
            this.a.d(5, null);
            ((j.a) k.this).IL1Iii.runOnUiThread(new e());
        }

        public final void onAdFail(int i, String str) {
            this.a.k();
            this.a.h("onAdFail = " + str);
            this.a.e(4, ((j.a) k.this).LL1IL);
            this.a.b(0);
            ((j.a) k.this).IL1Iii.runOnUiThread(new RunnableC0015a(i, str));
        }

        public final void onAdLoaded(View view) {
            this.a.k();
            this.a.e(8, ((j.a) k.this).LL1IL);
            this.a.b(1);
            k kVar = k.this;
            if (((j.a) kVar).ll丨L1ii) {
                return;
            }
            ((j.a) kVar).ll丨L1ii = true;
            ((j.a) kVar).iIlLiL = false;
            this.a.h("onAdLoaded");
            k.this.setRevenue(((f) this.a).x);
            k.this.ILil();
            ((j.a) k.this).IL1Iii.runOnUiThread(new b(view));
        }

        public final void onAdShow(AdInfo adInfo) {
            k kVar = k.this;
            if (((j.a) kVar).丨il) {
                return;
            }
            ((j.a) kVar).丨il = true;
            this.a.h("onAdShow");
            this.a.g(adInfo, ((j.a) k.this).LL1IL);
            ((j.a) k.this).IL1Iii.runOnUiThread(new d(adInfo));
        }
    }

    public final int getApiAdType() {
        return 18;
    }

    public final void IL1Iii(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("platform");
            String strOptString2 = jSONObject.optString("offline_adv");
            switch (strOptString) {
                case "wx":
                    this.d = new f.e();
                    break;
                case "pangle":
                    this.d = new f.j();
                    break;
                case "vungle":
                    this.d = new f.d();
                    break;
                case "admob":
                    this.d = new f.i();
                    break;
                case "applovin":
                    this.d = new f.p();
                    break;
                case "mintegral":
                    this.d = new q();
                    break;
                case "facebook":
                    this.d = new r();
                    break;
                case "bigo":
                    this.d = new f.b();
                    break;
                case "inMobi":
                    this.d = new f.k();
                    break;
                default:
                    if (!TextUtils.isEmpty(strOptString2)) {
                        this.d = new f.e();
                        break;
                    } else {
                        this.d = null;
                        break;
                    }
                    break;
            }
            f.l lVar = this.d;
            if (lVar == null) {
                IL1Iii(this.a);
                return;
            }
            lVar.f(((j.a) this).IL1Iii);
            this.d.j(((j.a) this).LL1IL);
            this.d.i(jSONObject, 7, ((j.a) this).curAdType, ((j.a) this).adPlcID, ((j.a) this).iI丨LLL1);
            this.d.L(this.b);
            this.d.N(this.c);
            f.l lVar2 = this.d;
            a aVar = new a(lVar2, this.a);
            lVar2.t(aVar);
            this.d.r(getLoadTimeOut());
            this.d.M(((j.a) this).IL1Iii, aVar);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            IL1Iii(this.a);
        }
    }

    public final void a(bj.b.a aVar) {
        this.e = aVar;
    }

    public final String getSubPlatform() {
        f.l lVar = this.d;
        return lVar != null ? lVar.l() : "";
    }

    public final boolean isExpired() {
        f.l lVar = this.d;
        if (lVar != null) {
            return lVar.E();
        }
        return true;
    }

    public final boolean isSupportAdCache() {
        f.l lVar = this.d;
        if (lVar != null) {
            return lVar.C();
        }
        return false;
    }

    public k(Activity activity, String str, bj.b.c cVar) {
        ((j.a) this).curAdType = "banner";
        ((j.a) this).IL1Iii = activity;
        ((j.a) this).adPlcID = str;
        ((j.a) this).I丨L = 7;
        this.a = cVar;
    }

    public final void loadAd() {
        super.loadAd();
        this.d = null;
    }
}
