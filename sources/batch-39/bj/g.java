package bj;

import Lil.I1I;
import aj.j;
import android.app.Activity;
import c.s;
import com.yk.e.MainSDK;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import j.l;
import org.json.JSONArray;

/* JADX INFO: compiled from: MainRewardVideoBidLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g extends l {
    public MainRewardVideoAdCallBack E;
    public int F;
    public String G;
    public String H;

    /* JADX INFO: compiled from: MainRewardVideoBidLoader.java */
    public class a implements MainRewardVideoAdCallBack {
        public a() {
        }

        public final void onAdVideoCache() {
        }

        public /* synthetic */ a(g gVar, int i) {
            this();
        }

        public final void onAdClick() {
            g.this.l("onAdClick");
            g.this.getClass();
            MainRewardVideoAdCallBack mainRewardVideoAdCallBack = g.this.E;
            if (mainRewardVideoAdCallBack != null) {
                mainRewardVideoAdCallBack.onAdClick();
            }
        }

        public final void onAdClose() {
            g.this.l("onAdClose");
            g.this.getClass();
            MainRewardVideoAdCallBack mainRewardVideoAdCallBack = g.this.E;
            if (mainRewardVideoAdCallBack != null) {
                mainRewardVideoAdCallBack.onAdClose();
            }
        }

        public final void onAdFail(int i, String str) {
            g.this.R(i, str);
        }

        public final void onAdShow(AdInfo adInfo) {
            g.this.l("onAdShow");
            g.this.getClass();
            MainRewardVideoAdCallBack mainRewardVideoAdCallBack = g.this.E;
            if (mainRewardVideoAdCallBack != null) {
                mainRewardVideoAdCallBack.onAdShow(adInfo);
            }
        }

        public final void onAdVideoComplete() {
            g.this.l("onAdVideoComplete");
            g.this.getClass();
            MainRewardVideoAdCallBack mainRewardVideoAdCallBack = g.this.E;
            if (mainRewardVideoAdCallBack != null) {
                mainRewardVideoAdCallBack.onAdVideoComplete();
            }
        }

        @Override // com.yk.e.callBack.MainRewardVideoAdCallBack
        public final void onReward(String str) {
            g.this.l("onReward");
            g.this.getClass();
            MainRewardVideoAdCallBack mainRewardVideoAdCallBack = g.this.E;
            if (mainRewardVideoAdCallBack != null) {
                mainRewardVideoAdCallBack.onReward(str);
            }
        }
    }

    /* JADX INFO: compiled from: MainRewardVideoBidLoader.java */
    public class b implements j.f {
        public final void IL1Iii(Object... objArr) {
            g.this.i(((Integer) objArr[0]).intValue(), (JSONArray) objArr[1], ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), (JSONArray) objArr[4]);
        }

        public b() {
        }

        public final void IL1Iii(int i, String str) {
            g.this.g(i, str);
        }
    }

    /* JADX INFO: compiled from: MainRewardVideoBidLoader.java */
    public class c implements MainRewardVideoAdCallBack {
        public j.a a = null;
        public j.g b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f9c = false;
        public i.a d = new i.a();

        public final void onAdClick() {
        }

        public final void onAdClose() {
        }

        public final void onAdShow(AdInfo adInfo) {
        }

        public final void onAdVideoComplete() {
        }

        @Override // com.yk.e.callBack.MainRewardVideoAdCallBack
        public final void onReward(String str) {
        }

        public c() {
        }

        public final void onAdFail(int i, String str) {
            i.a aVar = this.d;
            aVar.e = i;
            aVar.f = str;
            if (this.f9c) {
                g.this.G(aVar);
            } else {
                g.this.y(aVar);
            }
        }

        public final void onAdVideoCache() {
            double revenue = this.a.getRevenue();
            i.a aVar = this.d;
            aVar.a = revenue;
            aVar.b = this.a;
            aVar.c = this.b;
            if (this.f9c) {
                g.this.O(aVar);
            } else {
                g.this.U(aVar);
            }
        }
    }

    public final int d() {
        return 14;
    }

    public g(Activity activity, String str, MainRewardVideoAdCallBack mainRewardVideoAdCallBack) {
        super(activity, "激励视频", str, mainRewardVideoAdCallBack);
        this.F = 1;
        this.G = "";
        this.H = "";
        this.E = mainRewardVideoAdCallBack;
    }

    public final a.a V() {
        if (a.l.c == null) {
            synchronized (a.l.class) {
                if (a.l.c == null) {
                    a.l.c = new a.l();
                }
            }
        }
        return a.l.c;
    }

    public final void W(int i) {
        this.F = i;
    }

    public final void X(String str) {
        this.G = str;
    }

    public final void Y() {
        try {
            j.e eVar = (j.e) ((l) this).y;
            if (eVar != null) {
                s sVar = eVar.b;
                if (sVar != null) {
                    sVar.M();
                }
            } else {
                q("Sub AdLoader is null!");
            }
        } catch (Exception e) {
            k(e);
        }
    }

    public final void Z(String str) {
        this.H = str;
    }

    public final I1I e(int i, Object... objArr) {
        c cVar = new c();
        j.e eVar = new j.e(((j.g) this).a, ((j.g) this).b, cVar);
        I1I i1i = new I1I();
        eVar.setLoadTimeOut(((j.g) this).w);
        eVar.loadAd();
        eVar.d = this.G;
        eVar.e = this.H;
        eVar.c = this.F;
        eVar.startLoadData(new Object[]{(Integer) objArr[0], (JSONArray) objArr[1]});
        eVar.setRefreshAdCache(((j.g) this).j);
        cVar.a = eVar;
        cVar.b = this;
        cVar.f9c = objArr.length >= 3 ? ((Boolean) objArr[2]).booleanValue() : false;
        return i1i;
    }

    public final void I(j.a aVar, i.b bVar) {
        super.I(aVar, bVar);
        try {
            ((j.e) aVar).b(new a(this, 0));
            MainRewardVideoAdCallBack mainRewardVideoAdCallBack = this.E;
            if (mainRewardVideoAdCallBack != null) {
                mainRewardVideoAdCallBack.onAdVideoCache();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            k(e);
        }
    }

    public final void T(int i, String str) {
        super.T(i, str);
        MainRewardVideoAdCallBack mainRewardVideoAdCallBack = this.E;
        if (mainRewardVideoAdCallBack != null) {
            mainRewardVideoAdCallBack.onAdFail(i, str);
        }
    }

    public final void t() {
        super.t();
        MainSDK.getInstance().reqRewardVideoAd(((j.g) this).a, 14, ((j.g) this).d, ((j.g) this).b, 1, new b());
    }
}
