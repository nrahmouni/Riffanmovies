package bj;

import Lil.I1I;
import aj.j;
import android.app.Activity;
import android.view.View;
import com.yk.e.MainSDK;
import com.yk.e.callBack.MainMaterialCallback;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import j.l;
import j.m;
import org.json.JSONArray;

/* JADX INFO: compiled from: MainPauseInterBidAdLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h extends l {
    public Activity E;
    public MainMaterialCallback F;
    public int G;
    public int H;
    public boolean I;
    public boolean J;

    /* JADX INFO: compiled from: MainPauseInterBidAdLoader.java */
    public class a implements MainMaterialCallback {
        public a() {
        }

        public final void onAdLoaded(View view) {
        }

        public /* synthetic */ a(h hVar, int i) {
            this();
        }

        public final void onAdClick() {
            h.this.l("onAdClick");
            h.this.getClass();
            MainMaterialCallback mainMaterialCallback = h.this.F;
            if (mainMaterialCallback != null) {
                mainMaterialCallback.onAdClick();
            }
        }

        public final void onAdClose() {
            h.this.l("onAdClose");
            h.this.getClass();
            MainMaterialCallback mainMaterialCallback = h.this.F;
            if (mainMaterialCallback != null) {
                mainMaterialCallback.onAdClose();
            }
        }

        public final void onAdFail(int i, String str) {
            h.this.R(i, str);
        }

        public final void onAdShow(AdInfo adInfo) {
            h.this.l("onAdShow");
            h.this.getClass();
            MainMaterialCallback mainMaterialCallback = h.this.F;
            if (mainMaterialCallback != null) {
                mainMaterialCallback.onAdShow(adInfo);
            }
        }

        public final void onAdVideoComplete() {
            h.this.l("onAdVideoComplete");
            h.this.getClass();
            MainMaterialCallback mainMaterialCallback = h.this.F;
            if (mainMaterialCallback != null) {
                mainMaterialCallback.onAdVideoComplete();
            }
        }

        public final void onAdVideoStart() {
            h.this.l("onAdVideoStart");
            h.this.getClass();
            MainMaterialCallback mainMaterialCallback = h.this.F;
            if (mainMaterialCallback != null) {
                mainMaterialCallback.onAdVideoStart();
            }
        }
    }

    /* JADX INFO: compiled from: MainPauseInterBidAdLoader.java */
    public class b implements j.f {
        public final void IL1Iii(Object... objArr) {
            h.this.i(((Integer) objArr[0]).intValue(), (JSONArray) objArr[1], ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), (JSONArray) objArr[4]);
        }

        public b() {
        }

        public final void IL1Iii(int i, String str) {
            h.this.g(i, str);
        }
    }

    /* JADX INFO: compiled from: MainPauseInterBidAdLoader.java */
    public class c implements MainMaterialCallback {
        public j.a a = null;
        public j.g b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public i.a f10c = new i.a();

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
            i.a aVar = this.f10c;
            aVar.e = i;
            aVar.f = str;
            h.this.y(aVar);
        }

        public final void onAdLoaded(View view) {
            double revenue = this.a.getRevenue();
            i.a aVar = this.f10c;
            aVar.a = revenue;
            aVar.b = this.a;
            aVar.c = this.b;
            aVar.d = view;
            h.this.U(aVar);
        }
    }

    public final int d() {
        return 28;
    }

    public h(Activity activity, String str, MainMaterialCallback mainMaterialCallback) {
        super(activity, "暂停插屏", str, mainMaterialCallback);
        this.I = false;
        this.J = true;
        this.E = activity;
        this.F = mainMaterialCallback;
    }

    public final a.a V() {
        if (a.h.c == null) {
            synchronized (a.h.class) {
                if (a.h.c == null) {
                    a.h.c = new a.h();
                }
            }
        }
        return a.h.c;
    }

    public final void W(int i, int i2) {
        this.G = i;
        this.H = i2;
    }

    public final void X(boolean z) {
        this.I = z;
    }

    public final void Y(boolean z) {
        this.J = z;
    }

    public final I1I e(int i, Object... objArr) {
        c cVar = new c();
        m mVar = new m(((j.g) this).a, ((j.g) this).b, cVar);
        I1I i1i = new I1I();
        mVar.setLoadTimeOut(((j.g) this).w);
        int i2 = this.G;
        int i3 = this.H;
        mVar.c = i2;
        mVar.d = i3;
        mVar.e = this.I;
        mVar.f = this.J;
        mVar.loadAd();
        mVar.startLoadData(new Object[]{(Integer) objArr[0], (JSONArray) objArr[1]});
        mVar.setRefreshAdCache(((j.g) this).j);
        cVar.a = mVar;
        cVar.b = this;
        return i1i;
    }

    public final void I(j.a aVar, i.b bVar) {
        super.I(aVar, bVar);
        try {
            ((m) aVar).b(new a(this, 0));
            View viewB = B(this.E, bVar.c(), 1000, 570, this.G, this.H);
            MainMaterialCallback mainMaterialCallback = this.F;
            if (mainMaterialCallback != null) {
                mainMaterialCallback.onAdLoaded(viewB);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            k(e);
        }
    }

    public final void T(int i, String str) {
        super.T(i, str);
        MainMaterialCallback mainMaterialCallback = this.F;
        if (mainMaterialCallback != null) {
            mainMaterialCallback.onAdFail(i, str);
        }
    }

    public final void Z() {
        try {
            if (p() != null) {
                ((m) p()).a();
            } else {
                AdLog.ad("destroyView, adLoader is null");
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public final void t() {
        super.t();
        MainSDK.getInstance().reqPauseInterstitialAd(((j.g) this).a, 28, ((j.g) this).d, ((j.g) this).b, new b());
    }
}
