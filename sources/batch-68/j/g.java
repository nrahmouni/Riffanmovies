package j;

import Lil.I1I;
import android.app.Activity;
import android.util.Log;
import com.yk.e.callBack.MainAdCallBack;
import com.yk.e.callBack.MainRefreshCallback;
import com.yk.e.object.AdSdkStateCode;
import com.yk.e.util.AdLog;
import com.yk.e.util.CoreUtils;
import com.yk.e.util.IDUtil;
import com.yk.e.util.UsLocalSaveHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BaseSliceLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class g {
    public Activity a;
    public String b;
    public MainAdCallBack c;
    public String d;
    public MainRefreshCallback k;
    public int e = 1;
    public int f = 1;
    public String g = "";
    public List<JSONArray> h = new ArrayList();
    public HashMap i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f37j = false;
    public boolean l = true;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public int q = 0;
    public long r = 0L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f38s = 0L;
    public long t = 0L;
    public long u = 0L;
    public boolean v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f39w = 0;

    public final boolean c(int i, String str) {
        try {
            int i3 = this.o + 1;
            this.o = i3;
            if (i3 >= this.e) {
                this.o = 0;
            } else if (this.n != this.h.size() - 1 || this.o != this.h.get(this.n).length()) {
                return false;
            }
            if (this.n >= this.h.size() - 1) {
                AdLog.i("BaseSliceLoader", "onLoadSubAdFailed, onAllAdFailed");
                return false;
            }
            this.n++;
            u();
            h(this.f, this.h.get(this.n));
            return true;
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            k(e);
            return false;
        }
    }

    public abstract int d();

    public abstract I1I e(int i, Object... objArr);

    public abstract a p();

    public abstract void u();

    public final void x() {
        this.f37j = true;
    }

    public final int a() {
        return this.h.get(this.n).length();
    }

    public final void b(String str) {
        if (this.f37j) {
            return;
        }
        AdLog.ad(str);
    }

    public final void f(int i) {
        this.f39w = i;
    }

    public final void h(int i, JSONArray jSONArray) {
        if (this.t == 0) {
            this.t = System.currentTimeMillis();
            b("开始加载广告");
        }
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONObjectOptJSONObject);
            this.i.put(Integer.valueOf(this.m), e(this.m, Integer.valueOf(i), jSONArray2));
            this.m++;
        }
    }

    public void i(int i, JSONArray jSONArray, int i3, int i4, JSONArray jSONArray2) {
        try {
            if (jSONArray != null && jSONArray.length() != 0) {
                this.f38s = System.currentTimeMillis();
                b("FloorSize = " + jSONArray.length() + ", SliceSize = " + i4);
                long j2 = this.r;
                o("连接服务器耗时：" + (this.f38s - j2) + "ms");
                long j3 = this.r;
                UsLocalSaveHelper.getInstance().putAdApiCostTimeMap(this.b, j3 != 0 ? this.f38s - j3 : 0L);
                jSONArray.length();
                this.f = i;
                this.e = i4;
                this.l = aj.l.i(jSONArray).length() > 0;
                List<JSONArray> listSliceJsonArray = CoreUtils.sliceJsonArray(jSONArray, i4);
                this.h = listSliceJsonArray;
                if (listSliceJsonArray.size() != 0) {
                    h(i, this.h.get(0));
                    return;
                }
                o("onAdFail, code = " + AdSdkStateCode.MAIN_RENDER_FAILED + ", msg = SliceJsonArrays is empty!");
                n(AdSdkStateCode.MAIN_RENDER_FAILED, String.format("platform:%s, msg:%s", this.g, IDUtil.getString(this.a, "main_ad_render_fail")) + ", SliceJsonArrays is empty!");
                return;
            }
            o("onAdFail, code = " + AdSdkStateCode.MAIN_RENDER_FAILED + ", msg = AdList is empty!");
            n(AdSdkStateCode.MAIN_RENDER_FAILED, String.format("platform:%s, msg:%s", this.g, IDUtil.getString(this.a, "main_ad_render_fail")) + ", AdList is empty!");
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            s("AdData slice failed，msg = " + e.getMessage());
        }
    }

    public final void j(a.b bVar) {
        this.k = bVar;
    }

    public final void k(Exception exc) {
        n(AdSdkStateCode.MAIN_LOGIC_ERROR, String.format("platform:%s, msg:%s", this.g, IDUtil.getString(this.a, "main_ad_load_err")) + ", " + Log.getStackTraceString(exc));
    }

    public final void l(String str) {
        if (this.f37j) {
            return;
        }
        AdLog.ad(this.d + " platform = " + this.g + " , " + str);
    }

    public final Activity m() {
        return this.a;
    }

    public final void n(int i, String str) {
        Activity activity = this.a;
        String str2 = i + ", " + str;
        AdLog.w("errMsg " + str2);
        aj.l.m(activity, this.b, this.g, str2);
        MainAdCallBack mainAdCallBack = this.c;
        if (mainAdCallBack != null) {
            mainAdCallBack.onAdFail(i, str);
            return;
        }
        b("Ad callback is null, msg = " + str);
    }

    public final void o(String str) {
        if (this.f37j) {
            return;
        }
        AdLog.ad(this.d + " " + str);
    }

    public final void q(String str) {
        n(AdSdkStateCode.MAIN_RENDER_FAILED, String.format("platform:%s, msg:%s", this.g, IDUtil.getString(this.a, "main_ad_render_fail")) + ", " + str);
    }

    public final int r() {
        return this.f39w;
    }

    public final void s(String str) {
        n(AdSdkStateCode.THIRD_LOGIC_ERROR, String.format("platform:%s, msg:%s", this.g, IDUtil.getString(this.a, "main_ad_load_err")) + ", " + str);
    }

    public final boolean v() {
        return this.f37j;
    }

    public g(Activity activity, String str, String str2, MainAdCallBack mainAdCallBack) {
        this.b = "";
        this.d = "";
        this.a = activity;
        this.d = str;
        this.b = str2;
        this.c = mainAdCallBack;
    }

    public final void g(int i, String str) {
        this.f38s = System.currentTimeMillis();
        b(this.d + " sdk获取数据失败, msg = " + str);
        long j2 = this.r;
        long j3 = this.f38s;
        StringBuilder sbIL1Iii = com.yk.e.I1I.IL1Iii("连接服务器耗时：");
        sbIL1Iii.append(j3 - j2);
        sbIL1Iii.append("ms");
        o(sbIL1Iii.toString());
        UsLocalSaveHelper.getInstance().putAdApiCostTimeMap(this.b, this.f38s - this.r);
        MainAdCallBack mainAdCallBack = this.c;
        if (mainAdCallBack != null) {
            mainAdCallBack.onAdFail(i, str);
        }
    }

    public void t() {
        this.r = System.currentTimeMillis();
        b(this.d + " 连接sdk获取数据");
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.t = 0L;
        this.p = 0;
        this.q = 0;
        this.v = false;
    }

    public final boolean w() {
        if (p() != null) {
            boolean zIsExpired = p().isExpired();
            AdLog.i("BaseSliceLoader", this.d + " adPlcID = " + this.b + ", adIsExpired = " + zIsExpired);
            return zIsExpired;
        }
        AdLog.d("BaseSliceLoader", "isExpired, adLoader is null!");
        return true;
    }
}
