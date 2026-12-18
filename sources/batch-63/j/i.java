package j;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.yk.e.callBack.MainThirdBannerCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import org.json.JSONObject;

/* JADX INFO: compiled from: SubMainThirdBannerAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class i extends j.a {
    public MainThirdBannerCallBack a;
    public int b;
    public int c;
    public zi.i d;
    public MainThirdBannerCallBack e;

    /* JADX INFO: compiled from: SubMainThirdBannerAd.java */
    public class a implements MainThirdBannerCallBack {
        public zi.i a;
        public MainThirdBannerCallBack b;

        /* JADX INFO: renamed from: j.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubMainThirdBannerAd.java */
        public class RunnableC0000a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public RunnableC0000a(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                i.this.IL1Iii(this.a, this.b, aVar.b);
                MainThirdBannerCallBack mainThirdBannerCallBack = i.this.e;
                if (mainThirdBannerCallBack != null) {
                    mainThirdBannerCallBack.onAdFail(this.a, this.b);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainThirdBannerAd.java */
        public class b implements Runnable {
            public final /* synthetic */ View a;

            public b(View view) {
                this.a = view;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainThirdBannerCallBack mainThirdBannerCallBack = a.this.b;
                if (mainThirdBannerCallBack != null) {
                    mainThirdBannerCallBack.onAdLoaded(this.a);
                }
                MainThirdBannerCallBack mainThirdBannerCallBack2 = i.this.e;
                if (mainThirdBannerCallBack2 != null) {
                    mainThirdBannerCallBack2.onAdLoaded(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainThirdBannerAd.java */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainThirdBannerCallBack mainThirdBannerCallBack = a.this.b;
                if (mainThirdBannerCallBack != null) {
                    mainThirdBannerCallBack.onAdClick();
                }
                MainThirdBannerCallBack mainThirdBannerCallBack2 = i.this.e;
                if (mainThirdBannerCallBack2 != null) {
                    mainThirdBannerCallBack2.onAdClick();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainThirdBannerAd.java */
        public class d implements Runnable {
            public final /* synthetic */ AdInfo a;

            public d(AdInfo adInfo) {
                this.a = adInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainThirdBannerCallBack mainThirdBannerCallBack = a.this.b;
                if (mainThirdBannerCallBack != null) {
                    mainThirdBannerCallBack.onAdShow(this.a);
                }
                MainThirdBannerCallBack mainThirdBannerCallBack2 = i.this.e;
                if (mainThirdBannerCallBack2 != null) {
                    mainThirdBannerCallBack2.onAdShow(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainThirdBannerAd.java */
        public class e implements Runnable {
            public e() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainThirdBannerCallBack mainThirdBannerCallBack = a.this.b;
                if (mainThirdBannerCallBack != null) {
                    mainThirdBannerCallBack.onAdClose();
                }
                MainThirdBannerCallBack mainThirdBannerCallBack2 = i.this.e;
                if (mainThirdBannerCallBack2 != null) {
                    mainThirdBannerCallBack2.onAdClose();
                }
            }
        }

        public a(zi.i iVar, MainThirdBannerCallBack mainThirdBannerCallBack) {
            this.a = iVar;
            this.b = mainThirdBannerCallBack;
        }

        public final void onAdClick() {
            i iVar = i.this;
            if (((j.a) iVar).ILL) {
                return;
            }
            ((j.a) iVar).ILL = true;
            this.a.h("onAdClick");
            this.a.d(2, null);
            ((j.a) i.this).IL1Iii.runOnUiThread(new c());
        }

        public final void onAdClose() {
            i iVar = i.this;
            if (((j.a) iVar).Ll丨1) {
                return;
            }
            ((j.a) iVar).Ll丨1 = true;
            this.a.h("onAdClose");
            this.a.d(5, null);
            ((j.a) i.this).IL1Iii.runOnUiThread(new e());
        }

        public final void onAdFail(int i, String str) {
            this.a.k();
            this.a.h("onAdFail = " + str);
            this.a.e(4, ((j.a) i.this).LL1IL);
            this.a.b(0);
            ((j.a) i.this).IL1Iii.runOnUiThread(new RunnableC0000a(i, str));
        }

        public final void onAdLoaded(View view) {
            this.a.k();
            this.a.e(8, ((j.a) i.this).LL1IL);
            this.a.b(1);
            i iVar = i.this;
            if (((j.a) iVar).ll丨L1ii) {
                return;
            }
            ((j.a) iVar).ll丨L1ii = true;
            ((j.a) iVar).iIlLiL = false;
            this.a.h("onAdLoaded");
            i.this.setRevenue(((f) this.a).x);
            i.this.ILil();
            ((j.a) i.this).IL1Iii.runOnUiThread(new b(view));
        }

        public final void onAdShow(AdInfo adInfo) {
            i iVar = i.this;
            if (((j.a) iVar).丨il) {
                return;
            }
            ((j.a) iVar).丨il = true;
            this.a.h("onAdShow");
            this.a.g(adInfo, ((j.a) i.this).LL1IL);
            ((j.a) i.this).IL1Iii.runOnUiThread(new d(adInfo));
        }
    }

    public final int getApiAdType() {
        return 30;
    }

    public final void IL1Iii(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("platform");
            String strOptString2 = jSONObject.optString("offline_adv");
            byte b = -1;
            int iHashCode = strOptString.hashCode();
            if (iHashCode != 3809) {
                if (iHashCode != 92668925) {
                    if (iHashCode == 1179703863 && strOptString.equals("applovin")) {
                        b = 1;
                    }
                } else if (strOptString.equals("admob")) {
                    b = 2;
                }
            } else if (strOptString.equals("wx")) {
                b = 0;
            }
            if (b == 0) {
                this.d = new zi.h();
            } else if (b == 1) {
                this.d = new zi.g();
            } else if (b == 2) {
                this.d = new zi.a();
            } else if (TextUtils.isEmpty(strOptString2)) {
                this.d = null;
            } else {
                this.d = new zi.h();
            }
            zi.i iVar = this.d;
            if (iVar == null) {
                IL1Iii(this.a);
                return;
            }
            iVar.f(((j.a) this).IL1Iii);
            this.d.j(((j.a) this).LL1IL);
            this.d.i(jSONObject, 30, ((j.a) this).curAdType, ((j.a) this).adPlcID, ((j.a) this).iI丨LLL1);
            this.d.L(this.b);
            this.d.N(this.c);
            zi.i iVar2 = this.d;
            a aVar = new a(iVar2, this.a);
            iVar2.t(aVar);
            this.d.r(getLoadTimeOut());
            this.d.M(((j.a) this).IL1Iii, aVar);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            IL1Iii(this.a);
        }
    }

    public final void a() {
        zi.i iVar = this.d;
        if (iVar != null) {
            iVar.P();
        }
    }

    public final void b(bj.f.a aVar) {
        this.e = aVar;
    }

    public final void c() {
        zi.i iVar = this.d;
        if (iVar != null) {
            iVar.C = false;
        }
    }

    public final void d() {
        zi.i iVar = this.d;
        if (iVar != null) {
            iVar.O();
        }
    }

    public final String getSubPlatform() {
        zi.i iVar = this.d;
        return iVar != null ? iVar.l() : kf.b.ANONYMOUS_REGION_ID;
    }

    public final boolean isExpired() {
        return this.d == null;
    }

    public final boolean isSupportAdCache() {
        zi.i iVar = this.d;
        if (iVar != null) {
            return iVar.C();
        }
        return false;
    }

    public i(Activity activity, String str, bj.f.c cVar) {
        ((j.a) this).curAdType = "thirdBanner";
        ((j.a) this).IL1Iii = activity;
        ((j.a) this).adPlcID = str;
        ((j.a) this).I丨L = 30;
        this.a = cVar;
    }

    public final void loadAd() {
        super.loadAd();
        this.d = null;
    }
}
