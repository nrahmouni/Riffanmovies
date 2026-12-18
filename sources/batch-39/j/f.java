package j;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.mediation.MaxAd;
import com.yk.e.I1I;
import com.yk.e.callBack.MainAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.object.AdSdkStateCode;
import com.yk.e.object.MainParams;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import org.json.JSONObject;

/* JADX INFO: compiled from: BaseMainAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class f extends d {
    public int t;
    public MainAdCallBack v;
    public final Object s = new Object();
    public boolean u = false;
    public long w = 90000L;
    public double x = 0.0d;
    public String y = "";
    public final a z = new a(Looper.getMainLooper());

    /* JADX INFO: compiled from: BaseMainAd.java */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            synchronized (f.this.s) {
                f fVar = f.this;
                int i = fVar.t + 1;
                fVar.t = i;
                if (i == 2) {
                    fVar.u = true;
                    fVar.K();
                }
            }
        }
    }

    public boolean C() {
        return this instanceof f.i;
    }

    public boolean E() {
        return false;
    }

    public void K() {
    }

    public final String y(String str) {
        return String.format("platform:%s, msg:%s", ((d) this).g, IDUtil.getString(((d) this).q, str));
    }

    public static String o(Object obj) {
        String str = "";
        if (obj == null) {
            return "";
        }
        try {
            if (obj instanceof MaxAd) {
                str = ((MaxAd) obj).getNetworkName() + ", " + ((MaxAd) obj).getNetworkPlacement();
            }
            return obj instanceof AdInfo ? ((AdInfo) obj).getNetworkName() : str;
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            return "";
        }
    }

    public void B(String str) {
        q(AdSdkStateCode.THIRD_RENDER_FAILED, y("main_ad_render_fail") + ", " + str);
    }

    public final void D(String str) {
        q(AdSdkStateCode.THIRD_LOGIC_ERROR, y("main_ad_load_err") + ", " + str);
    }

    public final void F() {
        AdLog.d("BaseMainAd", "onCheckUrlFinish");
        this.z.sendEmptyMessage(0);
    }

    public final void G() {
        AdLog.d("BaseMainAd", "onLoadDataFinish");
        this.z.sendEmptyMessage(0);
    }

    public final void H() {
        StringBuilder sbIL1Iii = I1I.IL1Iii("adBidWin, ");
        sbIL1Iii.append(((d) this).h);
        sbIL1Iii.append(", platform = ");
        sbIL1Iii.append(((d) this).g);
        sbIL1Iii.append(", revenue = ");
        sbIL1Iii.append(this.x);
        AdLog.i("BaseMainAd", sbIL1Iii.toString());
    }

    public final void I() {
        StringBuilder sbIL1Iii = I1I.IL1Iii("adBidLose, ");
        sbIL1Iii.append(((d) this).h);
        sbIL1Iii.append(", platform = ");
        sbIL1Iii.append(((d) this).g);
        sbIL1Iii.append(", revenue = ");
        sbIL1Iii.append(this.x);
        AdLog.i("BaseMainAd", sbIL1Iii.toString());
    }

    public final void J(String str) {
        this.y = str;
    }

    public final String l() {
        return TextUtils.isEmpty(this.y) ? ((d) this).g : this.y;
    }

    public final void m(String str) {
        q(AdSdkStateCode.MAIN_RENDER_FAILED, y("main_ad_render_fail") + ", " + str);
    }

    public final AdInfo n(AdInfo adInfo) {
        return aj.l.f(adInfo, ((d) this).e);
    }

    public final void p(double d) {
        StringBuilder sbIL1Iii = I1I.IL1Iii("setRevenue ");
        sbIL1Iii.append(((d) this).h);
        sbIL1Iii.append(", platform = ");
        sbIL1Iii.append(((d) this).g);
        sbIL1Iii.append(", revenue = ");
        sbIL1Iii.append(d);
        AdLog.i("BaseMainAd", sbIL1Iii.toString());
        this.x = d;
    }

    public final void q(int i, String str) {
        MainAdCallBack mainAdCallBack = this.v;
        if (mainAdCallBack == null) {
            AdLog.e("onAdLoadFailed baseAdCallBack is null");
        } else {
            mainAdCallBack.onAdFail(i, str);
        }
    }

    public final void r(long j2) {
        if (j2 <= 0) {
            return;
        }
        this.w = j2 * 1000;
    }

    public final void t(MainAdCallBack mainAdCallBack) {
        this.v = mainAdCallBack;
    }

    public final void v(Exception exc) {
        q(AdSdkStateCode.MAIN_LOGIC_ERROR, y("main_ad_load_err") + ", " + Log.getStackTraceString(exc));
    }

    public final void w(Runnable runnable) {
        aj.l.j(((d) this).f, ((d) this).q, ((d) this).i, runnable, ((d) this).e);
    }

    public final void x() {
        q(AdSdkStateCode.MAIN_OWN_FAILED, y("main_app_exist"));
    }

    public final void z(Exception exc) {
        q(AdSdkStateCode.THIRD_LOGIC_ERROR, y("main_ad_load_err") + ", " + Log.getStackTraceString(exc));
    }

    public static void u(f fVar, String str) {
        fVar.getClass();
        AdLog.d("BaseMainAd", "TaskFinish, platform = " + ((d) fVar).g + ", task = " + str);
    }

    public final void A(Object obj) {
        try {
            AdLog.i("FsAdInfo, platform = " + ((d) this).g + ", adPlcID = " + ((d) this).e + ", AdNetWork = " + o(obj));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public final void i(JSONObject jSONObject, int i, String str, String str2, String str3) {
        String str4;
        super.i(jSONObject, i, str, str2, str3);
        Activity activity = ((d) this).q;
        if (TextUtils.isEmpty(((d) this).i.webUrl)) {
            AdLog.d("BaseMainAd", "checkClickUrl 备用地址为空 不进行检测！");
            MainParams mainParams = ((d) this).i;
            mainParams.isUserWebUrl = false;
            mainParams.realClickUlr = mainParams.clickUrl;
            F();
        } else if (!aj.l.c(((d) this).i.clickUrl)) {
            AdLog.d("BaseMainAd", "checkClickUrl 地址非谷歌商店详情页 不进行检测！");
            MainParams mainParams2 = ((d) this).i;
            mainParams2.isUserWebUrl = false;
            mainParams2.realClickUlr = mainParams2.clickUrl;
            F();
        } else if (Constant.clickUrlHashMap.containsKey(((d) this).i.clickUrl)) {
            AdLog.d("BaseMainAd", "checkClickUrl 本地缓存中存在数据，无需再次检测！");
            boolean zEquals = Boolean.TRUE.equals(Constant.clickUrlHashMap.get(((d) this).i.clickUrl));
            MainParams mainParams3 = ((d) this).i;
            if (zEquals) {
                str4 = mainParams3.clickUrl;
            } else {
                str4 = mainParams3.webUrl;
            }
            mainParams3.realClickUlr = str4;
            mainParams3.isUserWebUrl = zEquals;
            F();
        } else {
            aj.l.k(activity, ((d) this).i.clickUrl, new o(this));
        }
        i.e eVar = ((d) this).j;
        if (eVar != null) {
            p(aj.l.w(eVar.g));
        }
    }

    public final void s(Activity activity, int i) {
        aj.h.a().c(activity, i, ((d) this).i, ((d) this).e, false);
    }
}
