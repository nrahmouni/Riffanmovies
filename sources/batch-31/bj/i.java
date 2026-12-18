package bj;

import Lil.I1I;
import aj.j;
import android.app.Activity;
import android.view.View;
import com.yk.e.MainSDK;
import com.yk.e.callBack.MainWdNativeAdCallback;
import com.yk.e.object.AdInfo;
import com.yk.e.object.WorldNativeImgParams;
import com.yk.e.object.WorldNativeLyParams;
import com.yk.e.object.WorldNativeTagParams;
import com.yk.e.object.WorldNativeTvParams;
import com.yk.e.util.AdLog;
import com.yk.e.util.IDUtil;
import j.l;
import j.n;
import org.json.JSONArray;

/* JADX INFO: compiled from: MainWdNativeBidAdLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class i extends l {
    public Activity E;
    public MainWdNativeAdCallback F;
    public int G;
    public int H;
    public WorldNativeTvParams I;
    public WorldNativeTvParams J;
    public WorldNativeTvParams K;
    public WorldNativeImgParams L;
    public WorldNativeLyParams M;
    public WorldNativeLyParams N;
    public WorldNativeLyParams O;
    public WorldNativeTagParams P;

    /* JADX INFO: compiled from: MainWdNativeBidAdLoader.java */
    public class a implements MainWdNativeAdCallback {
        public a() {
        }

        public final void onAdLoaded(View view) {
        }

        public /* synthetic */ a(i iVar, int i) {
            this();
        }

        public final void onAdClick() {
            i.this.l("onAdClick");
            i.this.getClass();
            MainWdNativeAdCallback mainWdNativeAdCallback = i.this.F;
            if (mainWdNativeAdCallback != null) {
                mainWdNativeAdCallback.onAdClick();
            }
        }

        public final void onAdClose() {
            i.this.l("onAdClose");
            i.this.getClass();
            MainWdNativeAdCallback mainWdNativeAdCallback = i.this.F;
            if (mainWdNativeAdCallback != null) {
                mainWdNativeAdCallback.onAdClose();
            }
        }

        public final void onAdFail(int i, String str) {
            i.this.R(i, str);
        }

        public final void onAdShow(AdInfo adInfo) {
            i.this.l("onAdShow");
            i.this.getClass();
            MainWdNativeAdCallback mainWdNativeAdCallback = i.this.F;
            if (mainWdNativeAdCallback != null) {
                mainWdNativeAdCallback.onAdShow(adInfo);
            }
        }
    }

    /* JADX INFO: compiled from: MainWdNativeBidAdLoader.java */
    public class b implements j.f {
        public final void IL1Iii(Object... objArr) {
            i.this.i(((Integer) objArr[0]).intValue(), (JSONArray) objArr[1], ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), (JSONArray) objArr[4]);
        }

        public b() {
        }

        public final void IL1Iii(int i, String str) {
            i.this.g(i, str);
        }
    }

    /* JADX INFO: compiled from: MainWdNativeBidAdLoader.java */
    public class c implements MainWdNativeAdCallback {
        public j.a a = null;
        public j.g b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public i.a f33c = new i.a();

        public final void onAdClick() {
        }

        public final void onAdClose() {
        }

        public final void onAdShow(AdInfo adInfo) {
        }

        public c() {
        }

        public final void onAdFail(int i, String str) {
            i.a aVar = this.f33c;
            aVar.e = i;
            aVar.f = str;
            i.this.y(aVar);
        }

        public final void onAdLoaded(View view) {
            double revenue = this.a.getRevenue();
            i.a aVar = this.f33c;
            aVar.a = revenue;
            aVar.b = this.a;
            aVar.c = this.b;
            aVar.d = view;
            i.this.U(aVar);
        }
    }

    public final int d() {
        return 29;
    }

    public i(Activity activity, String str, MainWdNativeAdCallback mainWdNativeAdCallback) {
        super(activity, "文案信息流", str, mainWdNativeAdCallback);
        this.E = activity;
        this.F = mainWdNativeAdCallback;
    }

    public final a.a V() {
        if (a.j.c == null) {
            synchronized (a.j.class) {
                if (a.j.c == null) {
                    a.j.c = new a.j();
                }
            }
        }
        return a.j.c;
    }

    public final void W(WorldNativeLyParams worldNativeLyParams) {
        this.O = worldNativeLyParams;
    }

    public final void X(WorldNativeTvParams worldNativeTvParams) {
        this.I = worldNativeTvParams;
    }

    public final void Y(int i, int i2) {
        this.G = i;
        this.H = i2;
    }

    public final void Z(WorldNativeImgParams worldNativeImgParams) {
        this.L = worldNativeImgParams;
    }

    public final void a0(WorldNativeLyParams worldNativeLyParams) {
        this.N = worldNativeLyParams;
    }

    public final void b0(WorldNativeTagParams worldNativeTagParams) {
        this.P = worldNativeTagParams;
    }

    public final void c0(WorldNativeTvParams worldNativeTvParams) {
        this.K = worldNativeTvParams;
    }

    public final void d0(WorldNativeLyParams worldNativeLyParams) {
        this.M = worldNativeLyParams;
    }

    public final I1I e(int i, Object... objArr) {
        c cVar = new c();
        n nVar = new n(((j.g) this).a, ((j.g) this).b, cVar);
        I1I i1i = new I1I();
        nVar.setLoadTimeOut(((j.g) this).w);
        nVar.loadAd();
        int i2 = this.G;
        int i3 = this.H;
        nVar.c = i2;
        nVar.d = i3;
        nVar.k = this.N;
        nVar.m = this.P;
        nVar.l = this.O;
        nVar.j = this.M;
        nVar.h = this.K;
        nVar.i = this.L;
        nVar.g = this.J;
        nVar.f = this.I;
        nVar.startLoadData(new Object[]{(Integer) objArr[0], (JSONArray) objArr[1]});
        nVar.setRefreshAdCache(((j.g) this).j);
        cVar.a = nVar;
        cVar.b = this;
        return i1i;
    }

    public final void e0(WorldNativeTvParams worldNativeTvParams) {
        this.J = worldNativeTvParams;
    }

    public final void I(j.a aVar, i.b bVar) {
        super.I(aVar, bVar);
        try {
            ((n) aVar).a(new a(this, 0));
            View viewC = bVar.c();
            int dimensionPixelOffset = this.E.getResources().getDimensionPixelOffset(IDUtil.getDimen(this.E, "dp_135"));
            View viewC2 = C(this.E, viewC, -1, dimensionPixelOffset, -1, dimensionPixelOffset, true);
            MainWdNativeAdCallback mainWdNativeAdCallback = this.F;
            if (mainWdNativeAdCallback != null) {
                mainWdNativeAdCallback.onAdLoaded(viewC2);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            k(e);
        }
    }

    public final void T(int i, String str) {
        super.T(i, str);
        MainWdNativeAdCallback mainWdNativeAdCallback = this.F;
        if (mainWdNativeAdCallback != null) {
            mainWdNativeAdCallback.onAdFail(i, str);
        }
    }

    public final void t() {
        super.t();
        MainSDK.getInstance().reqWorldNativeAd(((j.g) this).a, 29, ((j.g) this).d, ((j.g) this).b, new b());
    }
}
