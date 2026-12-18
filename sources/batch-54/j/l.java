package j;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.yk.e.I1I;
import com.yk.e.callBack.MainAdCallBack;
import com.yk.e.callBack.MainRefreshCallback;
import com.yk.e.object.AdSdkStateCode;
import com.yk.e.util.AdLog;
import com.yk.e.util.IL1Iii;
import com.yk.e.util.ScreenUtil;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BaseSliceBidLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class l extends g {
    public i.b A;
    public ArrayList B;
    public int C;
    public final b D;
    public final Object x;
    public j.a y;
    public i.b z;

    /* JADX INFO: compiled from: BaseSliceBidLoader.java */
    public class a implements IL1Iii.ILil {
        public final void ILil() {
        }

        public a() {
        }

        public final void IL1Iii() {
            if (l.this.L()) {
                return;
            }
            if (l.this.v()) {
                AdLog.i("BaseSliceLoader", "bid time out from refresh");
                return;
            }
            a.d dVarB = a.d.b();
            int iD = l.this.d();
            String str = ((g) l.this).b;
            dVarB.getClass();
            boolean zN = a.d.n(iD, str);
            if (l.this.z == null && !zN && l.this.A == null) {
                AdLog.i("BaseSliceLoader", "ad cache is null");
            }
            l.z(l.this);
            l lVar = l.this;
            i.b bVarA = ((g) lVar).l ? lVar.V().a(((g) l.this).b) : null;
            StringBuilder sbIL1Iii = I1I.IL1Iii("is read cache list, state = ");
            sbIL1Iii.append(((g) l.this).l);
            AdLog.i("BaseSliceLoader", sbIL1Iii.toString());
            l lVar2 = l.this;
            i.b bVarE = l.E(l.this, l.F(lVar2, bVarA, lVar2.z));
            if (bVarE == null) {
                l.this.T(AdSdkStateCode.THIRD_RENDER_FAILED, "load bidding ad time out!");
            } else {
                l.P(l.this, bVarE);
            }
        }
    }

    /* JADX INFO: compiled from: BaseSliceBidLoader.java */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            synchronized (l.this.x) {
                try {
                    l lVar = l.this;
                    ((g) lVar).p++;
                    i.a aVar = (i.a) message.obj;
                    if (message.what == AdSdkStateCode.SUCCESS) {
                        l.J(lVar, aVar);
                    } else if (l.Q(lVar, aVar)) {
                        return;
                    }
                    if (l.this.L()) {
                        AdLog.i("BaseSliceLoader", "bid finish has callback");
                        return;
                    }
                    if (!l.this.v()) {
                        l.A(l.this, aVar);
                        return;
                    }
                    AdLog.i("BaseSliceLoader", "bid finish from refresh");
                    MainRefreshCallback mainRefreshCallback = ((g) l.this).k;
                    if (mainRefreshCallback != null) {
                        mainRefreshCallback.onFinish();
                    }
                } catch (Exception e) {
                    AdLog.e(e.getMessage(), e);
                    l.this.k(e);
                }
            }
        }
    }

    public static void z(l lVar) {
        synchronized (lVar) {
            ((g) lVar).q++;
        }
    }

    public final View B(Activity activity, View view, int i, int i2, int i3, int i4) {
        return C(activity, view, i, i2, i3, i4, false);
    }

    public final synchronized void G(i.a aVar) {
        AdLog.i("BaseSliceLoader", "onBackstopTaskLoadFailed");
        int i = this.C;
        if (i != -1) {
            this.C = i + 1;
        } else {
            int i2 = aVar.e;
            if (i2 == 0) {
                i2 = AdSdkStateCode.THIRD_LOGIC_ERROR;
            }
            T(i2, TextUtils.isEmpty(aVar.f) ? "load bidding ad error!" : aVar.f);
            AdLog.i("bid failed callback from backstop");
        }
    }

    public final synchronized boolean L() {
        return ((g) this).q > 0;
    }

    public final synchronized void O(i.a aVar) {
        AdLog.i("BaseSliceLoader", "onBackstopTaskLoadSuccess");
        if (this.A == null) {
            i.b bVar = new i.b();
            bVar.a = aVar.a;
            bVar.b = aVar.b;
            bVar.c = aVar.c;
            bVar.d = aVar.d;
            this.A = bVar;
        }
        int i = this.C;
        if (i != -1) {
            this.C = i + 1;
        } else {
            i.b bVar2 = new i.b();
            bVar2.a = aVar.a;
            bVar2.b = aVar.b;
            bVar2.c = aVar.c;
            bVar2.d = aVar.d;
            H(bVar2, "finish");
            AdLog.i("bid success callback from backstop");
        }
    }

    public final synchronized void U(i.a aVar) {
        Message message = new Message();
        message.obj = aVar;
        message.what = 0;
        this.D.sendMessage(message);
    }

    public abstract a.a V();

    public final synchronized void y(i.a aVar) {
        Message message = new Message();
        message.obj = aVar;
        message.what = 1;
        this.D.sendMessage(message);
    }

    public static void A(l lVar, i.a aVar) {
        if (((g) lVar).p == lVar.a()) {
            synchronized (lVar) {
                ((g) lVar).q++;
            }
            i.b bVarA = ((g) lVar).l ? lVar.V().a(((g) lVar).b) : null;
            StringBuilder sbIL1Iii = I1I.IL1Iii("is read cache list, state = ");
            sbIL1Iii.append(((g) lVar).l);
            AdLog.i("BaseSliceLoader", sbIL1Iii.toString());
            i.b bVar = lVar.z;
            if (bVarA == null && bVar == null) {
                bVarA = null;
            } else if (bVarA == null || (bVar != null && bVarA.a <= bVar.a)) {
                bVarA = bVar;
            }
            if (bVarA == null && lVar.C == 0) {
                lVar.C = -1;
                AdLog.i("BaseSliceLoader", "wait backstop ad callback");
                return;
            }
            if (bVarA == null) {
                bVarA = lVar.A;
                AdLog.i("BaseSliceLoader", "set backstopCacheData");
            } else {
                lVar.A = null;
                AdLog.i("BaseSliceLoader", "destroy backstopCacheData");
            }
            if (bVarA != null) {
                lVar.H(bVarA, "finish");
                return;
            }
            int i = aVar.e;
            if (i == 0) {
                i = AdSdkStateCode.THIRD_LOGIC_ERROR;
            }
            lVar.T(i, TextUtils.isEmpty(aVar.f) ? "load bidding ad error!" : aVar.f);
        }
    }

    public static i.b E(l lVar, i.b bVar) {
        if (bVar == null) {
            i.b bVar2 = lVar.A;
            AdLog.i("BaseSliceLoader", "set backstopCacheData");
            return bVar2;
        }
        lVar.A = null;
        AdLog.i("BaseSliceLoader", "destroy backstopCacheData");
        return bVar;
    }

    public static void P(l lVar, i.b bVar) {
        lVar.H(bVar, "time out");
    }

    public final View C(Activity activity, View view, int i, int i2, int i3, int i4, boolean z) {
        int i5;
        int i6;
        try {
            i.e eVar = this.y.thirdParams;
            if (!z && eVar != null && (i5 = eVar.d) != 0) {
                i = i5;
            }
            if (!z && eVar != null && (i6 = eVar.e) != 0) {
                i2 = i6;
            }
            if (i3 == 0) {
                i3 = (i * i4) / i2;
            } else if (i4 == 0) {
                i4 = (i2 * i3) / i;
            } else {
                i3 = (int) (i * (i4 / i2));
            }
            int screenWidth = ScreenUtil.getScreenWidth(activity);
            if (i3 == 0 && i4 == 0) {
                i4 = (i2 * screenWidth) / i;
                i3 = screenWidth;
            }
            if (i3 >= screenWidth) {
                i4 = (i2 * screenWidth) / i;
            } else {
                screenWidth = i3;
            }
            int screenHeight = ScreenUtil.getScreenHeight(activity);
            if (i4 >= screenHeight) {
                screenWidth = (i * screenHeight) / i2;
                i4 = screenHeight;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = screenWidth;
                layoutParams.height = i4;
                view.setLayoutParams(layoutParams);
            } else {
                AdLog.w("resetNativeViewWH, contentParams is null");
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
        return view;
    }

    public final void K(JSONArray jSONArray) {
        StringBuilder sbIL1Iii = I1I.IL1Iii("createAdLoader4Backstop, size = ");
        sbIL1Iii.append(jSONArray.length());
        AdLog.i("BaseSliceLoader", sbIL1Iii.toString());
        this.C = -2;
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONObjectOptJSONObject);
            this.C = 0;
            e(0, new Object[]{1, jSONArray2, Boolean.TRUE});
        }
    }

    public final void N(int i) {
        try {
            AdLog.i("BaseSliceLoader", "setBidCountDown, time = " + i);
            new IL1Iii(i, new a()).IL1Iii();
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("setBidCountDown, errMsg = "), e);
        }
    }

    public final j.a p() {
        return this.y;
    }

    public final void u() {
        AdLog.i("BaseSliceLoader", "onLoadNextSubSliceAd");
        ((g) this).p = 0;
    }

    public l(Activity activity, String str, String str2, MainAdCallBack mainAdCallBack) {
        super(activity, str, str2, mainAdCallBack);
        this.x = new Object();
        this.y = null;
        this.A = null;
        this.B = new ArrayList();
        this.C = -2;
        this.D = new b(Looper.getMainLooper());
    }

    public static i.b F(l lVar, i.b bVar, i.b bVar2) {
        lVar.getClass();
        if (bVar == null && bVar2 == null) {
            return null;
        }
        if (bVar == null || (bVar2 != null && bVar.a <= bVar2.a)) {
            return bVar2;
        }
        return bVar;
    }

    public static void J(l lVar, i.a aVar) {
        lVar.getClass();
        i.b bVar = new i.b();
        bVar.a = aVar.a;
        bVar.b = aVar.b;
        bVar.c = aVar.c;
        bVar.d = aVar.d;
        lVar.B.add(bVar);
        if (aVar.b.isSupportAdCache()) {
            lVar.V().c(((g) lVar).a, ((g) lVar).b, bVar);
            return;
        }
        if (!lVar.L()) {
            i.b bVar2 = lVar.z;
            if (bVar2 == null || bVar2.a() < aVar.d()) {
                lVar.z = bVar;
            }
            StringBuilder sbIL1Iii = I1I.IL1Iii("no support adCache, platform = ");
            sbIL1Iii.append(aVar.b().platform);
            sbIL1Iii.append(", revenue = ");
            sbIL1Iii.append(aVar.b().getRevenue());
            sbIL1Iii.append(" ");
            sbIL1Iii.append(aVar.b());
            AdLog.i("BaseSliceLoader", sbIL1Iii.toString());
        }
    }

    public static boolean Q(l lVar, i.a aVar) {
        if (!lVar.L() && lVar.c(aVar.c(), aVar.a())) {
            AdLog.i("BaseSliceLoader", "load sub ad 4 bid");
            return true;
        }
        return false;
    }

    public final void H(i.b bVar, String str) {
        this.y = bVar.b();
        bVar.d().g = bVar.b().platform;
        I(this.y, bVar);
        AdLog.i("BaseSliceLoader", "bid " + str + ", type = " + ((g) this).d + ", win platform = " + ((g) this).g + ", revenue = " + this.y.getRevenue());
    }

    public void I(j.a aVar, i.b bVar) {
        ((g) this).u = System.currentTimeMillis();
        j.a aVar2 = this.y;
        if (aVar2 != null) {
            ((g) this).g = aVar2.platform;
        }
        b("AdLoaderIndex = forAdCache");
        long j4 = ((g) this).t;
        long j5 = ((g) this).u;
        StringBuilder sbIL1Iii = I1I.IL1Iii("加载sdk内容耗时：");
        sbIL1Iii.append(j5 - j4);
        sbIL1Iii.append("ms");
        l(sbIL1Iii.toString());
        l("onAdLoaded");
        try {
            bVar.b().onAdBidWin();
            if (this.B.size() > 0) {
                this.B.remove(bVar);
                Iterator it = this.B.iterator();
                while (it.hasNext()) {
                    ((i.b) it.next()).b().onAdBidLose();
                }
                this.B.clear();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
        if (!v() && aVar.isSupportAdCache()) {
            V().d(bVar, ((g) this).b);
            AdLog.i("BaseSliceLoader", "loadNextAd, adPlcID = " + ((g) this).b);
            a.d.b().r(d(), ((g) this).b);
        }
        if (this.z != null) {
            this.z = null;
        }
    }

    public final void R(int i, String str) {
        n(i, str);
    }

    public void T(int i, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((g) this).u = jCurrentTimeMillis;
        long j4 = ((g) this).t;
        StringBuilder sbIL1Iii = I1I.IL1Iii("加载sdk内容耗时：");
        sbIL1Iii.append(jCurrentTimeMillis - j4);
        sbIL1Iii.append("ms");
        o(sbIL1Iii.toString());
        o("onAdFail, code = " + i + ", msg = " + str);
    }

    public final void i(int i, JSONArray jSONArray, int i2, int i3, JSONArray jSONArray2) {
        super.i(i, jSONArray, i2, i3, jSONArray2);
        try {
            int iR = r();
            if (iR != 0) {
                i2 = iR;
            }
            AdLog.i("BaseSliceLoader", "bid, isUseClientBid = true, realBidTime = " + i2);
            if (i2 > 0) {
                N(i2);
            }
            K(jSONArray2);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            s("AdData slice failed，msg = " + e.getMessage());
        }
    }
}
