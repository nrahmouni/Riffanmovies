package bj;

import Lil.I1I;
import aj.j;
import android.app.Activity;
import android.view.View;
import com.yk.e.MainSDK;
import com.yk.e.callBack.MainBannerCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import j.k;
import j.l;
import org.json.JSONArray;

/* JADX INFO: compiled from: MainBannerBidAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b extends l {
    public Activity E;
    public MainBannerCallBack F;
    public int G;
    public int H;

    /* JADX INFO: compiled from: MainBannerBidAd.java */
    public class a implements MainBannerCallBack {
        public a() {
        }

        @Override // com.yk.e.callBack.MainBannerCallBack
        public final void onAdLoaded(View view) {
        }

        public /* synthetic */ a(b bVar, int i) {
            this();
        }

        public final void onAdClick() {
            b.this.l("onAdClick");
            b.this.getClass();
            MainBannerCallBack mainBannerCallBack = b.this.F;
            if (mainBannerCallBack != null) {
                mainBannerCallBack.onAdClick();
            }
        }

        @Override // com.yk.e.callBack.MainBannerCallBack
        public final void onAdClose() {
            b.this.l("onAdClose");
            b.this.getClass();
            MainBannerCallBack mainBannerCallBack = b.this.F;
            if (mainBannerCallBack != null) {
                mainBannerCallBack.onAdClose();
            }
        }

        public final void onAdFail(int i, String str) {
            b.this.n(i, str);
        }

        @Override // com.yk.e.callBack.MainBannerCallBack
        public final void onAdShow(AdInfo adInfo) {
            b.this.l("onAdShow");
            b.this.getClass();
            MainBannerCallBack mainBannerCallBack = b.this.F;
            if (mainBannerCallBack != null) {
                mainBannerCallBack.onAdShow(adInfo);
            }
        }
    }

    /* JADX INFO: renamed from: bj.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MainBannerBidAd.java */
    public class C0002b implements j.f {
        public final void IL1Iii(Object... objArr) {
            b.this.i(((Integer) objArr[0]).intValue(), (JSONArray) objArr[1], ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), (JSONArray) objArr[4]);
        }

        public C0002b() {
        }

        public final void IL1Iii(int i, String str) {
            b.this.g(i, str);
        }
    }

    /* JADX INFO: compiled from: MainBannerBidAd.java */
    public class c implements MainBannerCallBack {
        public j.a a = null;
        public j.g b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f6c = false;
        public i.a d = new i.a();

        public final void onAdClick() {
        }

        @Override // com.yk.e.callBack.MainBannerCallBack
        public final void onAdClose() {
        }

        @Override // com.yk.e.callBack.MainBannerCallBack
        public final void onAdShow(AdInfo adInfo) {
        }

        public c() {
        }

        public final void onAdFail(int i, String str) {
            i.a aVar = this.d;
            aVar.e = i;
            aVar.f = str;
            if (this.f6c) {
                b.this.G(aVar);
            } else {
                b.this.y(aVar);
            }
        }

        @Override // com.yk.e.callBack.MainBannerCallBack
        public final void onAdLoaded(View view) {
            double revenue = this.a.getRevenue();
            i.a aVar = this.d;
            aVar.a = revenue;
            aVar.b = this.a;
            aVar.c = this.b;
            aVar.d = view;
            if (this.f6c) {
                b.this.O(aVar);
            } else {
                b.this.U(aVar);
            }
        }
    }

    public final int d() {
        return 18;
    }

    public b(Activity activity, String str, MainBannerCallBack mainBannerCallBack) {
        super(activity, "Banner", str, mainBannerCallBack);
        this.E = activity;
        this.F = mainBannerCallBack;
    }

    public final a.a V() {
        if (a.e.c == null) {
            synchronized (a.e.class) {
                if (a.e.c == null) {
                    a.e.c = new a.e();
                }
            }
        }
        return a.e.c;
    }

    public final void W(int i, int i2) {
        this.G = i;
        this.H = i2;
    }

    public final I1I e(int i, Object... objArr) {
        c cVar = new c();
        k kVar = new k(((j.g) this).a, ((j.g) this).b, cVar);
        I1I i1i = new I1I();
        kVar.setLoadTimeOut(((j.g) this).w);
        kVar.loadAd();
        int i2 = this.G;
        int i3 = this.H;
        kVar.b = i2;
        kVar.c = i3;
        kVar.startLoadData(new Object[]{(Integer) objArr[0], (JSONArray) objArr[1]});
        kVar.setRefreshAdCache(((j.g) this).j);
        cVar.a = kVar;
        cVar.b = this;
        cVar.f6c = objArr.length >= 3 ? ((Boolean) objArr[2]).booleanValue() : false;
        return i1i;
    }

    public final void I(j.a aVar, i.b bVar) {
        super.I(aVar, bVar);
        try {
            ((k) aVar).a(new a(this, 0));
            View viewB = B(this.E, bVar.c(), 1000, 570, this.G, this.H);
            MainBannerCallBack mainBannerCallBack = this.F;
            if (mainBannerCallBack != null) {
                mainBannerCallBack.onAdLoaded(viewB);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            k(e);
        }
    }

    public final void T(int i, String str) {
        super.T(i, str);
        MainBannerCallBack mainBannerCallBack = this.F;
        if (mainBannerCallBack != null) {
            mainBannerCallBack.onAdFail(i, str);
        }
    }

    public final void t() {
        super.t();
        MainSDK.getInstance().reqBannerAd(((j.g) this).a, 18, ((j.g) this).d, ((j.g) this).b, new C0002b());
    }
}
