package bj;

import Lil.I1I;
import aj.j;
import android.app.Activity;
import android.view.View;
import com.yk.e.MainSDK;
import com.yk.e.callBack.MainMRECCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import j.l;
import org.json.JSONArray;

/* JADX INFO: compiled from: MainMRECBidAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a extends l {
    public Activity E;
    public MainMRECCallBack F;
    public int G;
    public int H;

    /* JADX INFO: renamed from: bj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MainMRECBidAd.java */
    public class C0002a implements MainMRECCallBack {
        public C0002a() {
        }

        public final void onAdLoaded(View view) {
        }

        public /* synthetic */ C0002a(a aVar, int i) {
            this();
        }

        public final void onAdClick() {
            a.this.l("onAdClick");
            a.this.getClass();
            MainMRECCallBack mainMRECCallBack = a.this.F;
            if (mainMRECCallBack != null) {
                mainMRECCallBack.onAdClick();
            }
        }

        public final void onAdClose() {
            a.this.l("onAdClose");
            a.this.getClass();
            MainMRECCallBack mainMRECCallBack = a.this.F;
            if (mainMRECCallBack != null) {
                mainMRECCallBack.onAdClose();
            }
        }

        public final void onAdFail(int i, String str) {
            a.this.R(i, str);
        }

        public final void onAdShow(AdInfo adInfo) {
            a.this.l("onAdShow");
            a.this.getClass();
            MainMRECCallBack mainMRECCallBack = a.this.F;
            if (mainMRECCallBack != null) {
                mainMRECCallBack.onAdShow(adInfo);
            }
        }
    }

    /* JADX INFO: compiled from: MainMRECBidAd.java */
    public class b implements j.f {
        public final void IL1Iii(Object... objArr) {
            a.this.i(((Integer) objArr[0]).intValue(), (JSONArray) objArr[1], ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), (JSONArray) objArr[4]);
        }

        public b() {
        }

        public final void IL1Iii(int i, String str) {
            a.this.g(i, str);
        }
    }

    /* JADX INFO: compiled from: MainMRECBidAd.java */
    public class c implements MainMRECCallBack {
        public j.a a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public j.g f11b = null;
        public boolean c = false;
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
            if (this.c) {
                a.this.G(aVar);
            } else {
                a.this.y(aVar);
            }
        }

        public final void onAdLoaded(View view) {
            double revenue = this.a.getRevenue();
            i.a aVar = this.d;
            aVar.a = revenue;
            aVar.b = this.a;
            aVar.c = this.f11b;
            aVar.d = view;
            if (this.c) {
                a.this.O(aVar);
            } else {
                a.this.U(aVar);
            }
        }
    }

    public final int d() {
        return 31;
    }

    public a(Activity activity, String str, MainMRECCallBack mainMRECCallBack) {
        super(activity, "MREC", str, mainMRECCallBack);
        this.E = activity;
        this.F = mainMRECCallBack;
    }

    public final a.a V() {
        if (a.i.c == null) {
            synchronized (a.i.class) {
                if (a.i.c == null) {
                    a.i.c = new a.i();
                }
            }
        }
        return a.i.c;
    }

    public final void W(int i, int i2) {
        this.G = i;
        this.H = i2;
    }

    public final I1I e(int i, Object... objArr) {
        c cVar = new c();
        j.c cVar2 = new j.c(((j.g) this).a, ((j.g) this).b, cVar);
        I1I i1i = new I1I();
        cVar2.setLoadTimeOut(((j.g) this).w);
        cVar2.loadAd();
        int i2 = this.G;
        int i3 = this.H;
        cVar2.b = i2;
        cVar2.c = i3;
        cVar2.startLoadData(new Object[]{(Integer) objArr[0], (JSONArray) objArr[1]});
        cVar2.setRefreshAdCache(((j.g) this).j);
        cVar.a = cVar2;
        cVar.f11b = this;
        cVar.c = objArr.length >= 3 ? ((Boolean) objArr[2]).booleanValue() : false;
        return i1i;
    }

    public final void I(j.a aVar, i.b bVar) {
        super.I(aVar, bVar);
        try {
            j.c cVar = (j.c) aVar;
            cVar.b(new C0002a(this, 0));
            cVar.c();
            cVar.d();
            View viewB = B(this.E, bVar.c(), 1000, 570, this.G, this.H);
            MainMRECCallBack mainMRECCallBack = this.F;
            if (mainMRECCallBack != null) {
                mainMRECCallBack.onAdLoaded(viewB);
            }
            cVar.a();
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            k(e);
        }
    }

    public final void T(int i, String str) {
        super.T(i, str);
        MainMRECCallBack mainMRECCallBack = this.F;
        if (mainMRECCallBack != null) {
            mainMRECCallBack.onAdFail(i, str);
        }
    }

    public final void t() {
        super.t();
        MainSDK.getInstance().reqMrec(((j.g) this).a, 31, ((j.g) this).d, ((j.g) this).b, new b());
    }
}
