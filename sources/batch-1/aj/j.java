package aj;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bumptech.glide.disklrucache.DiskLruCache;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainInitSdkCallback;
import com.yk.e.inf.IComCallback;
import com.yk.e.net.NetRequest;
import com.yk.e.net.TaskThreadPool;
import com.yk.e.object.AdSdkStateCode;
import com.yk.e.object.ErrMsgParams;
import com.yk.e.util.AdLog;
import com.yk.e.util.AppUtil;
import com.yk.e.util.Base64Utils;
import com.yk.e.util.Constant;
import com.yk.e.util.CoreUtils;
import com.yk.e.util.IDUtil;
import com.yk.e.util.LogUtil;
import com.yk.e.util.ScreenUtil;
import com.yk.e.util.StringUtil;
import com.yk.e.util.UsLocalSaveHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: SDKUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j {
    public static String l = "";
    public static String m = "";
    public static j n;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public Context k;
    public int a = 1001;
    public boolean b = false;
    public int c = 9999;
    public String d = DiskLruCache.VERSION_1;
    public String j = "";

    /* JADX INFO: compiled from: SDKUtil.java */
    public class b implements aj.b.b {
        public final /* synthetic */ Context a;
        public final /* synthetic */ MainInitSdkCallback b;

        public b(Context context, MainInitSdkCallback mainInitSdkCallback) {
            this.a = context;
            this.b = mainInitSdkCallback;
        }

        public final void a(String str) {
            j.l = l.u(this.a);
            j.m = l.B(this.a);
            j jVar = j.this;
            if (!TextUtils.isEmpty(jVar.g)) {
                str = j.this.g;
            }
            jVar.g = str;
            j.this.h = AppUtil.getAppName(this.a);
            j.this.e = this.a.getPackageName();
            j.this.f = AppUtil.getAppSHA1(this.a);
            j.this.i = AppUtil.getAppVersionName(this.a);
            j.this.j = l.y(this.a);
            AdLog.ad("initSdk appID = " + j.l);
            AdLog.ad("CommonApi " + Constant.commonApi);
            AdLog.ad("ApiVersion " + Constant.apiVersion);
            AdLog.ad("DebugFlag " + Constant.debugFlag);
            l.C(this.a);
            l.z(this.a);
            CoreUtils.initCacheAdsID(this.a);
            j.h(j.this, this.a, Constant.ReqInitPath, this.b);
        }
    }

    /* JADX INFO: compiled from: SDKUtil.java */
    public class c implements i.f {
        public final /* synthetic */ JSONArray a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Context c;
        public final /* synthetic */ IComCallback d;

        /* JADX INFO: compiled from: SDKUtil.java */
        public class a implements NetRequest.NetCallBack {

            /* JADX INFO: renamed from: aj.j$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SDKUtil.java */
            public class C0004a extends e0.b {
                public C0004a() {
                }

                public final void b() {
                    c cVar = c.this;
                    j.this.r(cVar.c, cVar.b, cVar.a, cVar.d);
                }
            }

            public a() {
            }

            public final void execute(String str) {
                if (!TextUtils.isEmpty(str) && !"HostException".equals(str)) {
                    e0.d(c.this.c).f(c.this.c, Constant.commonApi);
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int iOptInt = jSONObject.optInt(NotificationCompat.CATEGORY_STATUS);
                        c cVar = c.this;
                        if (iOptInt == j.this.a) {
                            UsLocalSaveHelper.getInstance().setTimerCacheList(CoreUtils.parsePreloadCacheList(jSONObject.getJSONObject("data").optJSONArray("adv_cache")));
                            c.this.d.onSuccess();
                        } else {
                            cVar.d.onFailed(-1, "status is not right");
                        }
                        return;
                    } catch (Exception e) {
                        b.d.a(e, I1I.IL1Iii("api init parse error, msg = "), e);
                        c.this.d.onFailed(-1, e.getMessage());
                        return;
                    }
                }
                if ("HostException".equals(str)) {
                    e0.d(c.this.c).e(new C0004a());
                }
            }
        }

        public final void IL1Iii(Object... objArr) {
            JSONObject jSONObject = (JSONObject) objArr[0];
            try {
                jSONObject.put("adids", this.a.toString());
                StringBuilder sb = new StringBuilder();
                sb.append(j.this.g);
                j.this.getClass();
                sb.append(j.f(jSONObject));
                sb.append(j.m);
                jSONObject.put("sign", StringUtil.encryptToMD5(sb.toString()));
                TaskThreadPool.connect(this.b, jSONObject, new a());
            } catch (Exception e) {
                StringBuilder sbIL1Iii = I1I.IL1Iii("reqTimer error, msg = ");
                sbIL1Iii.append(e.getMessage());
                String string = sbIL1Iii.toString();
                AdLog.ad(string);
                AdLog.e(string, e);
                this.d.onFailed(-1, string);
            }
        }

        public c(JSONArray jSONArray, String str, Context context, IComCallback iComCallback) {
            this.a = jSONArray;
            this.b = str;
            this.c = context;
            this.d = iComCallback;
        }
    }

    /* JADX INFO: compiled from: SDKUtil.java */
    public class d implements NetRequest.NetCallBack {
        public final /* synthetic */ f a;
        public final /* synthetic */ i.d b;

        /* JADX INFO: compiled from: SDKUtil.java */
        public class a extends e0.b {
            public a() {
            }

            public final void b() {
                d dVar = d.this;
                j.this.s(dVar.b, dVar.a);
            }
        }

        public d(f fVar, i.d dVar) {
            this.a = fVar;
            this.b = dVar;
        }

        public final void execute(String str) {
            if (!TextUtils.isEmpty(str) && !"HostException".equals(str)) {
                e0.d(j.this.k).f(j.this.k, Constant.commonApi);
                f fVar = this.a;
                if (fVar != null) {
                    fVar.IL1Iii(str);
                    return;
                }
                return;
            }
            if ("HostException".equals(str)) {
                e0.d(j.this.k).e(new a());
            }
        }
    }

    /* JADX INFO: compiled from: SDKUtil.java */
    public class e implements IComCallback {
        public MainInitSdkCallback a;

        public final void onFailed(int i, String str) {
            AdLog.ad("3rdFsPartySdk init failed, code = " + i + ", msg = " + str);
            this.a.onInitFailed(i, str);
        }

        public final void onSuccess() {
            AdLog.ad("3rdFsPartySdk init success");
            this.a.onInitSuccess();
        }

        public e(MainInitSdkCallback mainInitSdkCallback) {
            this.a = mainInitSdkCallback;
        }
    }

    /* JADX INFO: compiled from: SDKUtil.java */
    public interface f {
        void IL1Iii(int i, String str);

        void IL1Iii(Object... objArr);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006f */
    /* JADX WARN: Code duplicated, block: B:32:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:33:0x00e5 */
    public final void y(Context context, int i, String str, String str2, int i2, String str3, f fVar) {
        Exception e2;
        boolean z;
        JSONObject jSONObjectV;
        ErrMsgParams errMsgParams;
        Exception e3;
        String str4;
        JSONObject jSONObjectOptJSONObject;
        try {
            try {
                try {
                    try {
                        JSONObject jSONObjectD = i.a().d(context, i, str2);
                        if (jSONObjectD == null || (jSONObjectOptJSONObject = jSONObjectD.optJSONObject("data")) == null) {
                            z = false;
                        } else {
                            int iOptInt = jSONObjectOptJSONObject.optInt("loadNumber", 1);
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("adList");
                            Object objOptJSONArray = jSONObjectOptJSONObject.optJSONArray("bottomAdList");
                            int iOptInt2 = jSONObjectOptJSONObject.optInt("biddingTime", 1);
                            int iOptInt3 = jSONObjectOptJSONObject.optInt("waterfall", 1);
                            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                                z = false;
                            } else {
                                try {
                                    fVar.IL1Iii(Integer.valueOf(iOptInt), jSONArrayOptJSONArray, Integer.valueOf(iOptInt2), Integer.valueOf(iOptInt3), objOptJSONArray);
                                    AdLog.i("ac from cache");
                                    z = true;
                                } catch (Exception e4) {
                                    e2 = e4;
                                    b.d.a(e2, I1I.IL1Iii("getApiCacheError, msg="), e2);
                                    z = false;
                                }
                            }
                        }
                    } catch (Exception e5) {
                        e2 = e5;
                        b.d.a(e2, I1I.IL1Iii("getApiCacheError, msg="), e2);
                        z = false;
                        jSONObjectV = v();
                        errMsgParams = new ErrMsgParams();
                        UsLocalSaveHelper.getInstance().addErrMsgParams(str2, errMsgParams);
                        try {
                            jSONObjectV.put("adPlcID", str2);
                            jSONObjectV.put("sw", ScreenUtil.getScreenWidth(context));
                            jSONObjectV.put("sh", ScreenUtil.getScreenHeight(context));
                            try {
                                jSONObjectV.put("orientation", i2);
                                jSONObjectV.put("historyMid", g(str2).toString());
                                jSONObjectV.put("show_limit", l.r(context, str).toString());
                                jSONObjectV.put("adAreaType", l.h(context, str).toString());
                                if (TextUtils.isEmpty(this.j)) {
                                    str4 = "en-us";
                                } else {
                                    str4 = this.j;
                                }
                                jSONObjectV.put("phoneLang", str4);
                                jSONObjectV.put("sign", StringUtil.encryptToMD5(this.g + f(jSONObjectV) + m));
                                errMsgParams.setReqData(jSONObjectV.toString());
                                errMsgParams.setApiUrl(str3);
                            } catch (Exception e6) {
                                e3 = e6;
                                LogUtil.printException(e3);
                            }
                        } catch (Exception e7) {
                            e3 = e7;
                        }
                        TaskThreadPool.connect(str3, jSONObjectV, new a(context, errMsgParams, z, fVar, str2, i, str, i2, str3));
                    }
                } catch (Exception e8) {
                    e2 = e8;
                }
                jSONObjectV.put("orientation", i2);
                jSONObjectV.put("historyMid", g(str2).toString());
                jSONObjectV.put("show_limit", l.r(context, str).toString());
                jSONObjectV.put("adAreaType", l.h(context, str).toString());
                if (TextUtils.isEmpty(this.j)) {
                    str4 = "en-us";
                } else {
                    str4 = this.j;
                }
                jSONObjectV.put("phoneLang", str4);
                jSONObjectV.put("sign", StringUtil.encryptToMD5(this.g + f(jSONObjectV) + m));
                errMsgParams.setReqData(jSONObjectV.toString());
                errMsgParams.setApiUrl(str3);
            } catch (Exception e9) {
                e3 = e9;
                LogUtil.printException(e3);
            }
            jSONObjectV.put("adPlcID", str2);
            jSONObjectV.put("sw", ScreenUtil.getScreenWidth(context));
            jSONObjectV.put("sh", ScreenUtil.getScreenHeight(context));
        } catch (Exception e10) {
            e3 = e10;
        }
        jSONObjectV = v();
        errMsgParams = new ErrMsgParams();
        UsLocalSaveHelper.getInstance().addErrMsgParams(str2, errMsgParams);
        TaskThreadPool.connect(str3, jSONObjectV, new a(context, errMsgParams, z, fVar, str2, i, str, i2, str3));
    }

    /* JADX INFO: compiled from: SDKUtil.java */
    public class a implements NetRequest.NetCallBack {
        public final /* synthetic */ Context a;
        public final /* synthetic */ ErrMsgParams b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ f d;
        public final /* synthetic */ String e;
        public final /* synthetic */ int f;
        public final /* synthetic */ String g;
        public final /* synthetic */ int h;
        public final /* synthetic */ String i;

        /* JADX INFO: renamed from: aj.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SDKUtil.java */
        public class C0003a extends e0.b {
            public C0003a() {
            }

            public final void a() {
                String string = IDUtil.getString(a.this.a, "main_load_data_fail");
                a aVar = a.this;
                if (!aVar.c) {
                    aVar.d.IL1Iii(AdSdkStateCode.API_REQUEST_FAILED, string);
                }
                a aVar2 = a.this;
                j.this.p(aVar2.a, aVar2.e, string + ", msg = 网络错误");
            }

            public final void b() {
                a aVar = a.this;
                j.this.y(aVar.a, aVar.f, aVar.g, aVar.e, aVar.h, aVar.i, aVar.d);
            }
        }

        public a(Context context, ErrMsgParams errMsgParams, boolean z, f fVar, String str, int i, String str2, int i2, String str3) {
            this.a = context;
            this.b = errMsgParams;
            this.c = z;
            this.d = fVar;
            this.e = str;
            this.f = i;
            this.g = str2;
            this.h = i2;
            this.i = str3;
        }

        public final void execute(String str) {
            if (!TextUtils.isEmpty(str) && !"HostException".equals(str)) {
                e0.d(this.a).f(this.a, Constant.commonApi);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.b.setRepData(jSONObject.toString());
                    if (jSONObject.optInt(NotificationCompat.CATEGORY_STATUS) == j.this.a) {
                        if (!this.c) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                            this.d.IL1Iii(Integer.valueOf(jSONObjectOptJSONObject.optInt("loadNumber", 1)), jSONObjectOptJSONObject.optJSONArray("adList"), Integer.valueOf(jSONObjectOptJSONObject.optInt("biddingTime", 1)), Integer.valueOf(jSONObjectOptJSONObject.optInt("waterfall", 1)), jSONObjectOptJSONObject.optJSONArray("bottomAdList"));
                        }
                    } else {
                        String strOptString = jSONObject.optString("info");
                        if (TextUtils.isEmpty(strOptString)) {
                            strOptString = "sdk api error";
                        }
                        AdLog.e(strOptString);
                        j.this.p(this.a, this.e, strOptString);
                        if (!this.c) {
                            this.d.IL1Iii(AdSdkStateCode.API_REQUEST_ERROR, strOptString);
                        }
                    }
                    i.a().f(this.a, this.f, this.e, jSONObject);
                    return;
                } catch (Exception e) {
                    String str2 = IDUtil.getString(this.a, "main_load_fail") + ", msg = " + e.getMessage();
                    if (!this.c) {
                        this.d.IL1Iii(AdSdkStateCode.API_PARSE_FAILED, str2);
                    }
                    AdLog.ad(str2);
                    AdLog.e(e.getMessage(), e);
                    j.this.p(this.a, this.e, str2);
                    return;
                }
            }
            if ("HostException".equals(str)) {
                e0.d(this.a).e(new C0003a());
                return;
            }
            String string = IDUtil.getString(this.a, "main_load_data_fail");
            if (!this.c) {
                this.d.IL1Iii(AdSdkStateCode.API_REQUEST_FAILED, string);
            }
            j.this.p(this.a, this.e, string + ", msg = 网络错误");
        }
    }

    public static j d() {
        synchronized (j.class) {
            if (n == null) {
                n = new j();
            }
        }
        return n;
    }

    public static String f(JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> itKeys = jSONObject.keys();
        ArrayList arrayList = new ArrayList();
        while (itKeys.hasNext()) {
            arrayList.add(itKeys.next());
        }
        Collections.sort(arrayList);
        Arrays.sort(arrayList.toArray());
        for (int i = 0; i < arrayList.size(); i++) {
            String str = (String) arrayList.get(i);
            try {
                if (!(jSONObject.get(str) instanceof JSONObject)) {
                    sb.append(jSONObject.optString(str));
                }
            } catch (Exception e2) {
                LogUtil.printException(e2);
            }
        }
        return sb.toString();
    }

    public static JSONArray g(String str) {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = Constant.historyMidList.iterator();
            while (it.hasNext()) {
                String str2 = (String) ((Map) it.next()).get(str);
                if (!TextUtils.isEmpty(str2)) {
                    jSONArray.put(str2);
                }
            }
        } catch (Exception e2) {
            b.d.a(e2, I1I.IL1Iii("getHistoryMid error, msg = "), e2);
        }
        return jSONArray;
    }

    public static void o(Context context, String str, MainInitSdkCallback mainInitSdkCallback) {
        if (str.equals(DiskLruCache.VERSION_1)) {
            ILil.ILil(context, new e(mainInitSdkCallback));
            return;
        }
        if (str.equals("2")) {
            ILil.IL1Iii(context, new e(mainInitSdkCallback));
            return;
        }
        AdLog.i("当前聚合广告类型mixTool = " + str);
        new e(mainInitSdkCallback).onSuccess();
    }

    public final void B(Context context, int i, String str, String str2, f fVar) {
        l(context, i, str, str2, 1, Constant.ReqMRECPath, fVar);
    }

    public final void E(Context context, int i, String str, String str2, f fVar) {
        l(context, i, str, str2, 1, Constant.ReqInterstitialAdPath, fVar);
    }

    public final void F(Context context, int i, String str, String str2, f fVar) {
        l(context, i, str, str2, 1, Constant.ReqThirdBannerPath, fVar);
    }

    public final void G(Context context, int i, String str, String str2, f fVar) {
        l(context, i, str, str2, 1, Constant.ReqInFeedAdPath, fVar);
    }

    public final void H(Context context, int i, String str, String str2, f fVar) {
        l(context, i, str, str2, 1, Constant.ReqPauseIntersAdPath, fVar);
    }

    public final void J(Context context, int i, String str, String str2, f fVar) {
        l(context, i, str, str2, 1, Constant.ReqNaturalAdPath, fVar);
    }

    public final void c(Context context, int i, String str, String str2, f fVar) {
        l(context, i, str, str2, 1, Constant.ReqInternalAdPath, fVar);
    }

    public final void k(Context context, int i, String str, String str2, int i2, f fVar) {
        l(context, i, str, str2, i2, Constant.ReqRewardAdPath, fVar);
    }

    public final void l(Context context, int i, String str, String str2, int i2, String str3, f fVar) {
        if (this.b) {
            y(context, i, str, str2, i2, str3, fVar);
            return;
        }
        AdLog.ad("SDK 未初始化成功！！！ ");
        if (fVar != null) {
            fVar.IL1Iii(AdSdkStateCode.INIT_FAILED, "SDK 未初始化成功！！！ ");
        }
    }

    public final void m(Context context, int i, String str, String str2, f fVar) {
        l(context, i, str, str2, 1, Constant.ReqBannerAdPath, fVar);
    }

    public final void n(Context context, MainInitSdkCallback mainInitSdkCallback) {
        if (this.b) {
            AdLog.ad("okt sdk is initialized");
            if (mainInitSdkCallback != null) {
                mainInitSdkCallback.onInitSuccess();
                return;
            }
            return;
        }
        this.k = context;
        try {
            Constant.sdkVersion = l.A(context);
            Constant.commonApi = l.x(context);
            Constant.apiVersion = l.a(context);
            Constant.setAddress();
            e0.d(context).i(context);
            y.e(context, new b(context, mainInitSdkCallback));
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            if (mainInitSdkCallback != null) {
                int i = AdSdkStateCode.INIT_FAILED;
                StringBuilder sbIL1Iii = I1I.IL1Iii("init fail, msg = ");
                sbIL1Iii.append(e2.getMessage());
                mainInitSdkCallback.onInitFailed(i, sbIL1Iii.toString());
            }
        }
    }

    public final void p(Context context, String str, String str2) {
        q(context, str, "", str2, "0", "0", null);
    }

    public final void q(Context context, String str, String str2, String str3, String str4, String str5, l.b bVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            String lowerCase = UsLocalSaveHelper.getInstance().getNetType().toLowerCase(Locale.getDefault());
            ErrMsgParams errMsgParams = (ErrMsgParams) UsLocalSaveHelper.getInstance().getErrMsgParamsMap().get(str);
            if (errMsgParams == null) {
                AdLog.e("reqCollectLog fail, errMsgParams is null");
                return;
            }
            jSONObject.put("appID", l);
            jSONObject.put("deviceID", this.g);
            jSONObject.put("model", Build.BRAND + "/" + Build.MODEL);
            jSONObject.put("is_wifi", "wifi".equals(lowerCase) ? DiskLruCache.VERSION_1 : "0");
            jSONObject.put("system", "0");
            jSONObject.put("sdkVersion", Constant.sdkVersion);
            jSONObject.put("api_url", errMsgParams.getApiUrl());
            jSONObject.put("platform", str2);
            jSONObject.put("req_data", errMsgParams.getReqData());
            jSONObject.put("response_msg", errMsgParams.getRepData());
            jSONObject.put("sdk_error", Base64Utils.encode(str3.getBytes()));
            jSONObject.put("apiCostTime", UsLocalSaveHelper.getInstance().getAdApiCostTime(str));
            jSONObject.put("initCostTime", ILil.IL1Iii(str2));
            jSONObject.put("thirdCode", str4);
            jSONObject.put("myCode", str5);
            jSONObject.put("sign", StringUtil.encryptToMD5(this.g + f(jSONObject) + m));
            TaskThreadPool.connect(Constant.ReqCollectLog, jSONObject, new g0(context, bVar));
        } catch (Exception e2) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("reqCollectLog error, msg = ");
            sbIL1Iii.append(e2.getMessage());
            String string = sbIL1Iii.toString();
            AdLog.e(string, e2);
            if (bVar != null) {
                bVar.onFailed(-1, string);
            }
        }
    }

    public final void r(Context context, String str, JSONArray jSONArray, IComCallback iComCallback) {
        new aj.a(context, new c(jSONArray, str, context, iComCallback)).a();
    }

    public final boolean t(String str, Context context, boolean z, MainInitSdkCallback mainInitSdkCallback) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt(NotificationCompat.CATEGORY_STATUS);
            String strOptString = jSONObject.optString("info", "");
            if (iOptInt == this.a) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                e0.d(context).g(context, jSONObject2.optJSONArray("domain_list"));
                UsLocalSaveHelper.getInstance().setPreloadCachePeriod(jSONObject2.optInt("cache_time"));
                UsLocalSaveHelper.getInstance().setWriteLog(jSONObject2.optString("writeLog", "0"));
                UsLocalSaveHelper.getInstance().setCmp(jSONObject2.optString("cmp", "0"));
                String strOptString2 = jSONObject2.optString("mixTool", "");
                AdLog.ad("api init success");
                this.b = true;
                UsLocalSaveHelper.getInstance().setDeviceID(this.g);
                o(context, strOptString2, mainInitSdkCallback);
                return true;
            }
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = "请求初始化接口失败, status = " + iOptInt;
            }
            AdLog.ad("reqInit failed, status = " + iOptInt + ", msg = " + strOptString);
            if (mainInitSdkCallback == null || !z) {
                return false;
            }
            mainInitSdkCallback.onInitFailed(iOptInt, strOptString);
            return false;
        } catch (Exception e2) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("api init parse error, msg = ");
            sbIL1Iii.append(e2.getMessage());
            String string = sbIL1Iii.toString();
            AdLog.ad(string);
            AdLog.e(string, e2);
            if (mainInitSdkCallback == null || !z) {
                return false;
            }
            int i = AdSdkStateCode.INIT_FAILED;
            StringBuilder sbIL1Iii2 = I1I.IL1Iii("init fail, msg = ");
            sbIL1Iii2.append(e2.getMessage());
            mainInitSdkCallback.onInitFailed(i, sbIL1Iii2.toString());
            return false;
        }
    }

    public final JSONObject v() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appID", l);
            jSONObject.put("deviceID", this.g);
            jSONObject.put("system", 0);
            jSONObject.put("appName", this.h);
            jSONObject.put("appVersionName", this.i);
            jSONObject.put("currentTime", System.currentTimeMillis());
            jSONObject.put("appPackage", this.e);
            jSONObject.put("appSHA1", this.f);
            jSONObject.put("sdkVersion", Constant.sdkVersion);
            jSONObject.put("debugFlag", Constant.debugFlag ? 1 : 0);
            jSONObject.put("phoneLang", TextUtils.isEmpty(this.j) ? "en-us" : this.j);
        } catch (Exception e2) {
            LogUtil.printException(e2);
        }
        return jSONObject;
    }

    public final void x(Context context, int i, String str, String str2, int i2, f fVar) {
        l(context, i, str, str2, i2, Constant.ReqSplashAdPath, fVar);
    }

    public final void z(Context context, int i, String str, String str2, f fVar) {
        l(context, i, str, str2, 1, Constant.ReqFloatViewAdPath, fVar);
    }

    public static void h(j jVar, Context context, String str, MainInitSdkCallback mainInitSdkCallback) {
        jVar.getClass();
        AdLog.ad("reqInit");
        boolean zT = false;
        try {
            JSONObject jSONObjectD = i.a().d(context, jVar.c, jVar.d);
            if (jSONObjectD != null) {
                JSONObject jSONObjectOptJSONObject = jSONObjectD.optJSONObject("data");
                if (jSONObjectD.optInt(NotificationCompat.CATEGORY_STATUS) == jVar.a && jSONObjectOptJSONObject != null && (zT = jVar.t(jSONObjectD.toString(), context, false, mainInitSdkCallback))) {
                    AdLog.i("init ac from cache");
                }
            }
        } catch (Exception e2) {
            b.d.a(e2, I1I.IL1Iii("getApiCacheError, msg="), e2);
        }
        new aj.a(context, new h0(jVar, str, context, zT, mainInitSdkCallback)).a();
    }

    public final void s(i.d dVar, f fVar) {
        try {
            JSONObject jSONObjectV = v();
            jSONObjectV.put("adPlcID", dVar.a);
            jSONObjectV.put("adType", dVar.b);
            jSONObjectV.put("adID", dVar.c);
            jSONObjectV.put("sourceID", dVar.d);
            jSONObjectV.put("platform", dVar.e);
            jSONObjectV.put(NotificationCompat.MessagingStyle.Message.KEY_DATA_MIME_TYPE, dVar.f);
            jSONObjectV.put("userID", dVar.g);
            jSONObjectV.put("extraMsg", dVar.h);
            jSONObjectV.put("requestID", dVar.i);
            jSONObjectV.put("materialId", dVar.j);
            jSONObjectV.put("network", dVar.p);
            jSONObjectV.put("isBrush", dVar.k);
            jSONObjectV.put("fillCostTime", dVar.l);
            jSONObjectV.put("apiCostTime", dVar.m);
            jSONObjectV.put("sign", StringUtil.encryptToMD5(this.g + f(jSONObjectV) + m));
            TaskThreadPool.connect(Constant.StatAdPath, jSONObjectV, new d(fVar, dVar));
        } catch (Exception e2) {
            LogUtil.printException(e2);
        }
    }
}
