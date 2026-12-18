package bj;

import Lil.I1I;
import aj.j;
import android.app.Activity;
import android.view.ViewGroup;
import com.yk.e.MainSDK;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import j.l;
import org.json.JSONArray;

/* JADX INFO: compiled from: MainSplashBidAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class e extends l {
    public MainSplashAdCallBack E;
    public ViewGroup F;
    public boolean G;

    /* JADX INFO: compiled from: MainSplashBidAd.java */
    public class a implements MainSplashAdCallBack {
        public a() {
        }

        public final void onAdLoaded() {
        }

        public /* synthetic */ a(e eVar, int i) {
            this();
        }

        public final void onAdClick() {
            e.this.l("onAdClick");
            e.this.getClass();
            MainSplashAdCallBack mainSplashAdCallBack = e.this.E;
            if (mainSplashAdCallBack != null) {
                mainSplashAdCallBack.onAdClick();
            }
        }

        public final void onAdClose() {
            e.this.l("onAdClose");
            e.this.getClass();
            MainSplashAdCallBack mainSplashAdCallBack = e.this.E;
            if (mainSplashAdCallBack != null) {
                mainSplashAdCallBack.onAdClose();
            }
        }

        public final void onAdComplete() {
            e.this.l("onAdVideoComplete");
            e.this.getClass();
            MainSplashAdCallBack mainSplashAdCallBack = e.this.E;
            if (mainSplashAdCallBack != null) {
                mainSplashAdCallBack.onAdComplete();
            }
        }

        public final void onAdFail(int i, String str) {
            e.this.R(i, str);
        }

        public final void onAdShow(AdInfo adInfo) {
            e.this.l("onAdShow");
            e.this.getClass();
            MainSplashAdCallBack mainSplashAdCallBack = e.this.E;
            if (mainSplashAdCallBack != null) {
                mainSplashAdCallBack.onAdShow(adInfo);
            }
        }

        public final void onAdSkipped() {
            e.this.l("onAdSkipped");
            e.this.getClass();
            MainSplashAdCallBack mainSplashAdCallBack = e.this.E;
            if (mainSplashAdCallBack != null) {
                mainSplashAdCallBack.onAdSkipped();
            }
        }
    }

    /* JADX INFO: compiled from: MainSplashBidAd.java */
    public class b implements j.f {
        public final void IL1Iii(Object... objArr) {
            e.this.i(((Integer) objArr[0]).intValue(), (JSONArray) objArr[1], ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), (JSONArray) objArr[4]);
        }

        public b() {
        }

        public final void IL1Iii(int i, String str) {
            e.this.g(i, str);
        }
    }

    /* JADX INFO: compiled from: MainSplashBidAd.java */
    public class c implements MainSplashAdCallBack {
        public j.a a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public j.g f12b = null;
        public boolean c = false;
        public i.a d = new i.a();

        public final void onAdClick() {
        }

        public final void onAdClose() {
        }

        public final void onAdComplete() {
        }

        public final void onAdShow(AdInfo adInfo) {
        }

        public final void onAdSkipped() {
        }

        public c() {
        }

        public final void onAdFail(int i, String str) {
            i.a aVar = this.d;
            aVar.e = i;
            aVar.f = str;
            if (this.c) {
                e.this.G(aVar);
            } else {
                e.this.y(aVar);
            }
        }

        public final void onAdLoaded() {
            double revenue = this.a.getRevenue();
            i.a aVar = this.d;
            aVar.a = revenue;
            aVar.b = this.a;
            aVar.c = this.f12b;
            if (this.c) {
                e.this.O(aVar);
            } else {
                e.this.U(aVar);
            }
        }
    }

    public final void Y() {
        ((j.g) this).v = true;
        AdLog.i("BaseSliceLoader", "splash onDestroy");
    }

    public final int d() {
        return 13;
    }

    public e(Activity activity, String str, ViewGroup viewGroup, MainSplashAdCallBack mainSplashAdCallBack) {
        super(activity, "开屏", str, mainSplashAdCallBack);
        this.G = true;
        this.F = viewGroup;
        this.E = mainSplashAdCallBack;
    }

    public final a.a V() {
        if (a.c.b == null) {
            synchronized (a.c.class) {
                if (a.c.b == null) {
                    a.c.b = new a.c();
                }
            }
        }
        return a.c.b;
    }

    public final void W(boolean z) {
        this.G = z;
    }

    public final void X() {
        try {
            if (((j.g) this).v) {
                q("SplashAd is destroyed!");
                return;
            }
            j.h hVar = (j.h) ((l) this).y;
            if (hVar != null) {
                hVar.a();
            } else {
                q("Sub AdLoader is null!");
            }
        } catch (Exception e) {
            k(e);
        }
    }

    public final I1I e(int i, Object... objArr) {
        c cVar = new c();
        j.h hVar = new j.h(((j.g) this).a, ((j.g) this).b, this.F, cVar);
        I1I i1i = new I1I();
        hVar.setLoadTimeOut(((j.g) this).w);
        hVar.d = this.G;
        hVar.loadAd();
        hVar.startLoadData(new Object[]{(Integer) objArr[0], (JSONArray) objArr[1]});
        hVar.setRefreshAdCache(((j.g) this).j);
        cVar.a = hVar;
        cVar.f12b = this;
        cVar.c = objArr.length >= 3 ? ((Boolean) objArr[2]).booleanValue() : false;
        return i1i;
    }

    public final void I(j.a aVar, i.b bVar) {
        super.I(aVar, bVar);
        try {
            ((j.h) aVar).b(new a(this, 0));
            MainSplashAdCallBack mainSplashAdCallBack = this.E;
            if (mainSplashAdCallBack != null) {
                mainSplashAdCallBack.onAdLoaded();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            k(e);
        }
    }

    public final void T(int i, String str) {
        super.T(i, str);
        MainSplashAdCallBack mainSplashAdCallBack = this.E;
        if (mainSplashAdCallBack != null) {
            mainSplashAdCallBack.onAdFail(i, str);
        }
    }

    public final void t() {
        super.t();
        MainSDK.getInstance().reqSplashAd(((j.g) this).a, 13, ((j.g) this).d, ((j.g) this).b, 1, new b());
    }
}
