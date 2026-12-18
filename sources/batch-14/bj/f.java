package bj;

import Lil.I1I;
import aj.j;
import android.app.Activity;
import android.view.View;
import com.yk.e.MainSDK;
import com.yk.e.callBack.MainThirdBannerCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import j.l;
import org.json.JSONArray;

/* JADX INFO: compiled from: MainThirdBannerBidAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class f extends l {
    public Activity E;
    public MainThirdBannerCallBack F;
    public int G;
    public int H;

    /* JADX INFO: compiled from: MainThirdBannerBidAd.java */
    public class a implements MainThirdBannerCallBack {
        public a() {
        }

        public final void onAdLoaded(View view) {
        }

        public /* synthetic */ a(f fVar, int i) {
            this();
        }

        public final void onAdClick() {
            f.this.l("onAdClick");
            f.this.getClass();
            MainThirdBannerCallBack mainThirdBannerCallBack = f.this.F;
            if (mainThirdBannerCallBack != null) {
                mainThirdBannerCallBack.onAdClick();
            }
        }

        public final void onAdClose() {
            f.this.l("onAdClose");
            f.this.getClass();
            MainThirdBannerCallBack mainThirdBannerCallBack = f.this.F;
            if (mainThirdBannerCallBack != null) {
                mainThirdBannerCallBack.onAdClose();
            }
        }

        public final void onAdFail(int i, String str) {
            f.this.R(i, str);
        }

        public final void onAdShow(AdInfo adInfo) {
            f.this.l("onAdShow");
            f.this.getClass();
            MainThirdBannerCallBack mainThirdBannerCallBack = f.this.F;
            if (mainThirdBannerCallBack != null) {
                mainThirdBannerCallBack.onAdShow(adInfo);
            }
        }
    }

    /* JADX INFO: compiled from: MainThirdBannerBidAd.java */
    public class b implements j.f {
        public final void IL1Iii(Object... objArr) {
            f.this.i(((Integer) objArr[0]).intValue(), (JSONArray) objArr[1], ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), (JSONArray) objArr[4]);
        }

        public b() {
        }

        public final void IL1Iii(int i, String str) {
            f.this.g(i, str);
        }
    }

    /* JADX INFO: compiled from: MainThirdBannerBidAd.java */
    public class c implements MainThirdBannerCallBack {
        public j.a a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public j.g f20b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f21c = false;
        public i.a d = new i.a();

        public final void onAdClick() {
        }

        public final void onAdClose() {
        }

        public final void onAdShow(AdInfo adInfo) {
        }

        public c() {
        }

        public final void onAdFail(int i, String str) {
            i.a aVar = this.d;
            aVar.e = i;
            aVar.f = str;
            if (this.f21c) {
                f.this.G(aVar);
            } else {
                f.this.y(aVar);
            }
        }

        public final void onAdLoaded(View view) {
            double revenue = this.a.getRevenue();
            i.a aVar = this.d;
            aVar.a = revenue;
            aVar.b = this.a;
            aVar.c = this.f20b;
            aVar.d = view;
            if (this.f21c) {
                f.this.O(aVar);
            } else {
                f.this.U(aVar);
            }
        }
    }

    public final int d() {
        return 30;
    }

    public f(Activity activity, String str, MainThirdBannerCallBack mainThirdBannerCallBack) {
        super(activity, "ThirdBanner", str, mainThirdBannerCallBack);
        this.E = activity;
        this.F = mainThirdBannerCallBack;
    }

    public final a.a V() {
        if (a.g.c == null) {
            synchronized (a.g.class) {
                if (a.g.c == null) {
                    a.g.c = new a.g();
                }
            }
        }
        return a.g.c;
    }

    public final void W(int i, int i2) {
        this.G = i;
        this.H = i2;
    }

    public final I1I e(int i, Object... objArr) {
        c cVar = new c();
        j.i iVar = new j.i(((j.g) this).a, ((j.g) this).b, cVar);
        I1I i1i = new I1I();
        iVar.setLoadTimeOut(((j.g) this).w);
        iVar.loadAd();
        int i2 = this.G;
        int i3 = this.H;
        iVar.b = i2;
        iVar.c = i3;
        iVar.startLoadData(new Object[]{(Integer) objArr[0], (JSONArray) objArr[1]});
        iVar.setRefreshAdCache(((j.g) this).j);
        cVar.a = iVar;
        cVar.f20b = this;
        cVar.f21c = objArr.length >= 3 ? ((Boolean) objArr[2]).booleanValue() : false;
        return i1i;
    }

    public final void I(j.a aVar, i.b bVar) {
        int i;
        int i2;
        super.I(aVar, bVar);
        try {
            j.i iVar = (j.i) aVar;
            iVar.b(new a(this, 0));
            iVar.c();
            iVar.d();
            View viewC = bVar.c();
            i.e thirdParams = iVar.getThirdParams();
            if (thirdParams == null || (i = thirdParams.d) == 0) {
                i = 1000;
            }
            int i3 = i;
            if (thirdParams == null || (i2 = thirdParams.e) == 0) {
                i2 = 570;
            }
            View viewB = B(this.E, viewC, i3, i2, this.G, this.H);
            MainThirdBannerCallBack mainThirdBannerCallBack = this.F;
            if (mainThirdBannerCallBack != null) {
                mainThirdBannerCallBack.onAdLoaded(viewB);
            }
            iVar.a();
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            k(e);
        }
    }

    public final void T(int i, String str) {
        super.T(i, str);
        MainThirdBannerCallBack mainThirdBannerCallBack = this.F;
        if (mainThirdBannerCallBack != null) {
            mainThirdBannerCallBack.onAdFail(i, str);
        }
    }

    public final void t() {
        super.t();
        MainSDK.getInstance().reqThirdBanner(((j.g) this).a, 30, ((j.g) this).d, ((j.g) this).b, new b());
    }
}
