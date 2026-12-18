package bj;

import Lil.I1I;
import aj.j;
import android.app.Activity;
import android.view.View;
import com.yk.e.MainSDK;
import com.yk.e.callBack.MainNativeAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import j.l;
import org.json.JSONArray;

/* JADX INFO: compiled from: MainNativeBidLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d extends l {
    public Activity E;
    public MainNativeAdCallBack F;
    public int G;
    public int H;

    /* JADX INFO: compiled from: MainNativeBidLoader.java */
    public class a implements MainNativeAdCallBack {
        public a() {
        }

        public final void onAdLoaded(View view) {
        }

        public /* synthetic */ a(d dVar, int i) {
            this();
        }

        public final void onAdClick() {
            d.this.l("onAdClick");
            d.this.getClass();
            MainNativeAdCallBack mainNativeAdCallBack = d.this.F;
            if (mainNativeAdCallBack != null) {
                mainNativeAdCallBack.onAdClick();
            }
        }

        public final void onAdClose() {
            d.this.l("onAdClose");
            d.this.getClass();
            MainNativeAdCallBack mainNativeAdCallBack = d.this.F;
            if (mainNativeAdCallBack != null) {
                mainNativeAdCallBack.onAdClose();
            }
        }

        public final void onAdFail(int i, String str) {
            d.this.R(i, str);
        }

        public final void onAdShow(AdInfo adInfo) {
            d.this.l("onAdShow");
            d.this.getClass();
            MainNativeAdCallBack mainNativeAdCallBack = d.this.F;
            if (mainNativeAdCallBack != null) {
                mainNativeAdCallBack.onAdShow(adInfo);
            }
        }

        public final void onAdVideoComplete() {
            d.this.l("onAdVideoComplete");
            d.this.getClass();
            MainNativeAdCallBack mainNativeAdCallBack = d.this.F;
            if (mainNativeAdCallBack != null) {
                mainNativeAdCallBack.onAdVideoComplete();
            }
        }

        public final void onAdVideoStart() {
            d.this.l("onAdVideoStart");
            d.this.getClass();
            MainNativeAdCallBack mainNativeAdCallBack = d.this.F;
            if (mainNativeAdCallBack != null) {
                mainNativeAdCallBack.onAdVideoStart();
            }
        }
    }

    /* JADX INFO: compiled from: MainNativeBidLoader.java */
    public class b implements j.f {
        public final void IL1Iii(Object... objArr) {
            d.this.i(((Integer) objArr[0]).intValue(), (JSONArray) objArr[1], ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), (JSONArray) objArr[4]);
        }

        public b() {
        }

        public final void IL1Iii(int i, String str) {
            d.this.g(i, str);
        }
    }

    /* JADX INFO: compiled from: MainNativeBidLoader.java */
    public class c implements MainNativeAdCallBack {
        public j.a a = null;
        public j.g b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8c = false;
        public i.a d = new i.a();

        public final void onAdClick() {
        }

        public final void onAdClose() {
        }

        public final void onAdShow(AdInfo adInfo) {
        }

        public final void onAdVideoComplete() {
        }

        public final void onAdVideoStart() {
        }

        public c() {
        }

        public final void onAdFail(int i, String str) {
            i.a aVar = this.d;
            aVar.e = i;
            aVar.f = str;
            if (this.f8c) {
                d.this.G(aVar);
            } else {
                d.this.y(aVar);
            }
        }

        public final void onAdLoaded(View view) {
            double revenue = this.a.getRevenue();
            i.a aVar = this.d;
            aVar.a = revenue;
            aVar.b = this.a;
            aVar.c = this.b;
            aVar.d = view;
            if (this.f8c) {
                d.this.O(aVar);
            } else {
                d.this.U(aVar);
            }
        }
    }

    public final int d() {
        return 11;
    }

    public d(Activity activity, String str, MainNativeAdCallBack mainNativeAdCallBack) {
        super(activity, "信息流", str, mainNativeAdCallBack);
        this.E = activity;
        this.F = mainNativeAdCallBack;
    }

    public final a.a V() {
        if (a.f.c == null) {
            synchronized (a.f.class) {
                if (a.f.c == null) {
                    a.f.c = new a.f();
                }
            }
        }
        return a.f.c;
    }

    public final void W(int i, int i2) {
        this.G = i;
        this.H = i2;
    }

    public final I1I e(int i, Object... objArr) {
        c cVar = new c();
        j.j jVar = new j.j(((j.g) this).a, ((j.g) this).b, cVar);
        I1I i1i = new I1I();
        jVar.setLoadTimeOut(((j.g) this).w);
        jVar.loadAd();
        int i2 = this.G;
        int i3 = this.H;
        jVar.b = i2;
        jVar.c = i3;
        jVar.startLoadData(new Object[]{(Integer) objArr[0], (JSONArray) objArr[1]});
        jVar.setRefreshAdCache(((j.g) this).j);
        cVar.a = jVar;
        cVar.b = this;
        cVar.f8c = objArr.length >= 3 ? ((Boolean) objArr[2]).booleanValue() : false;
        return i1i;
    }

    public final void I(j.a aVar, i.b bVar) {
        super.I(aVar, bVar);
        try {
            ((j.j) aVar).a(new a(this, 0));
            View viewB = B(this.E, bVar.c(), 1056, 465, this.G, this.H);
            MainNativeAdCallBack mainNativeAdCallBack = this.F;
            if (mainNativeAdCallBack != null) {
                mainNativeAdCallBack.onAdLoaded(viewB);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage());
            k(e);
        }
    }

    public final void T(int i, String str) {
        super.T(i, str);
        MainNativeAdCallBack mainNativeAdCallBack = this.F;
        if (mainNativeAdCallBack != null) {
            mainNativeAdCallBack.onAdFail(i, str);
        }
    }

    public final void t() {
        super.t();
        MainSDK.getInstance().reqNaturalAd(((j.g) this).a, 11, ((j.g) this).d, ((j.g) this).b, new b());
    }
}
