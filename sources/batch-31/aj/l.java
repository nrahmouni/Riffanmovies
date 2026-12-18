package aj;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Handler;
import android.text.TextUtils;
import androidx.core.app.FrameMetricsAggregator;
import com.applovin.mediation.MaxAd;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.inf.IComCallback;
import com.yk.e.object.AdInfo;
import com.yk.e.object.MainParams;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.UsLocalSaveHelper;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ComUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class l {

    /* JADX INFO: compiled from: ComUtils.java */
    public interface a {
    }

    /* JADX INFO: compiled from: ComUtils.java */
    public class b implements IComCallback {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public final void onFailed(int i, String str) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("collectErrMsg failed, adPlcID = ");
            sbIL1Iii.append(this.a);
            sbIL1Iii.append(", platform = ");
            sbIL1Iii.append(this.b);
            sbIL1Iii.append(", msg = ");
            sbIL1Iii.append(str);
            AdLog.d(sbIL1Iii.toString());
        }

        public final void onSuccess() {
            StringBuilder sbIL1Iii = I1I.IL1Iii("collectErrMsg success, adPlcID = ");
            sbIL1Iii.append(this.a);
            sbIL1Iii.append(", platform = ");
            sbIL1Iii.append(this.b);
            AdLog.d(sbIL1Iii.toString());
        }
    }

    /* JADX INFO: compiled from: ComUtils.java */
    public interface c {
    }

    public static int d(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).icon;
        } catch (PackageManager.NameNotFoundException e) {
            AdLog.e(e.getMessage(), e);
            return 0;
        }
    }

    public static AdInfo f(Object obj, String str) {
        String str2;
        AdInfo adInfo = null;
        try {
            if (obj instanceof MaxAd) {
                MaxAd maxAd = (MaxAd) obj;
                str2 = "applovin";
                adInfo = new AdInfo(maxAd.getRevenue(), maxAd.getRevenuePrecision(), maxAd.getNetworkName());
            } else {
                str2 = "";
            }
            if (obj instanceof AdInfo) {
                adInfo = (AdInfo) obj;
            }
            if (adInfo != null) {
                AdLog.i("OktAdInfo platform = " + str2 + ", adPlcID = " + str + ", " + adInfo);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
        return adInfo != null ? adInfo : new AdInfo();
    }

    public static String A(Context context) {
        return b(context, "OKT_SDK_VERSION").replaceAll("[a-zA-Z]", "");
    }

    public static String B(Context context) {
        return b(context, "OKT_SDK_APP_KEY");
    }

    public static void C(Context context) {
        AdLog.i("initAdShowCountData");
        String str = Constant.fileAdShowCount;
        HashMap map = Constant.adShowCountMap;
        d.c(context, str, map);
        AdLog.d("initAdShowCountData " + map.toString());
    }

    public static String a(Context context) {
        return b(context, "OKT_SDK_API_VERSION");
    }

    public static boolean c(String str) {
        AdLog.d("isGpDetailsPage url = " + str);
        String strTrim = str.trim();
        return ((strTrim.startsWith("https://play.google.com/store/apps/details?") || strTrim.startsWith("http://play.google.com/store/apps/details?")) ? Boolean.TRUE : Boolean.FALSE).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    public static int e(String str) throws Throwable {
        Throwable th;
        Exception e;
        AdLog.d("checkUrl4Head url = " + ((String) str));
        try {
            try {
                str = (HttpURLConnection) new URL(str).openConnection();
                try {
                    str.setRequestMethod("HEAD");
                    str.setReadTimeout(1500);
                    str.setConnectTimeout(1500);
                    int responseCode = str.getResponseCode();
                    str.disconnect();
                    return responseCode;
                } catch (Exception e2) {
                    e = e2;
                    AdLog.e("checkUrl4Head err, msg = " + e.getMessage());
                    if (str != 0) {
                        str.disconnect();
                    }
                    return -1;
                }
            } catch (Throwable th2) {
                th = th2;
                if (str != 0) {
                    str.disconnect();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            str = 0;
        } catch (Throwable th3) {
            th = th3;
            str = 0;
            if (str != 0) {
                str.disconnect();
            }
            throw th;
        }
    }

    public static JSONArray h(Context context, String str) {
        JSONArray jSONArray = new JSONArray();
        try {
            return d.a(context, str.toLowerCase(Locale.getDefault()), Constant.fileAdAreaTypeCount, Constant.adAreaNumMap);
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("getAdAreaCountData error, msg = "), e);
            return jSONArray;
        }
    }

    public static JSONArray i(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                String strOptString = jSONObjectOptJSONObject.optString("platform", "");
                Iterator it = ILil.L丨1丨1丨I.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).equals(strOptString)) {
                        jSONArray2.put(jSONObjectOptJSONObject);
                    }
                }
            } catch (Exception e) {
                AdLog.e(e.getMessage(), e);
            }
        }
        return jSONArray2;
    }

    public static void j(int i, Activity activity, MainParams mainParams, Runnable runnable, String str) {
        try {
            AdLog.d("强制点击广告 state " + mainParams.forceClick);
            if (mainParams.forceClick == 0) {
                return;
            }
            new Handler().postDelayed(new g(i, activity, mainParams, runnable, str), ((long) mainParams.fcDelayTime) * 1000);
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("forceAdClick error, msg = "), e);
        }
    }

    public static void l(Activity activity, String str, String str2) {
        AdLog.i("addAdAreaCountData");
        String str3 = Constant.fileAdAreaTypeCount;
        HashMap map = Constant.adAreaNumMap;
        d.b(activity, str.toLowerCase(Locale.getDefault()), str2, str3, map);
        AdLog.d("addAdAreaCountData " + map.toString());
    }

    public static void m(Activity activity, String str, String str2, String str3) {
        n(activity, str, str2, str3, "0", "0");
    }

    public static String o(Context context) {
        return b(context, "OKT_MAX_SDK_KEY");
    }

    public static String p(String str) {
        return str.substring(str.lastIndexOf("."));
    }

    public static ArrayList q(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }

    public static JSONArray r(Context context, String str) {
        JSONArray jSONArray = new JSONArray();
        try {
            return d.a(context, str.toLowerCase(Locale.getDefault()), Constant.fileAdShowCount, Constant.adShowCountMap);
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("getAdShowCountData error, msg = "), e);
            return jSONArray;
        }
    }

    public static void s(Activity activity, String str, String str2) {
        AdLog.i("addAdShowCountData");
        String str3 = Constant.fileAdShowCount;
        HashMap map = Constant.adShowCountMap;
        d.b(activity, str.toLowerCase(Locale.getDefault()), str2, str3, map);
        AdLog.d("Constant.adShowCountMap " + map.toString());
    }

    public static String u(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), FrameMetricsAggregator.DELAY_DURATION).metaData.getInt("OKT_SDK_APP_ID"));
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("getManifestValue err, msg = "), e);
            return "";
        }
    }

    public static String v(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b2 : bArrDigest) {
                int i = b2 & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            AdLog.e(e.getMessage(), e);
            return "";
        } catch (NoSuchAlgorithmException e2) {
            AdLog.e(e2.getMessage(), e2);
            return "";
        }
    }

    public static String x(Context context) {
        return b(context, "OKT_SDK_API");
    }

    public static String y(Context context) {
        String str = "en-us";
        try {
            Configuration configuration = context.getResources().getConfiguration();
            str = configuration.locale.getLanguage() + "-" + configuration.locale.getCountry();
            return str.toLowerCase(Locale.US);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            return str;
        }
    }

    public static void z(Context context) {
        AdLog.i("initAdAreaCountData");
        String str = Constant.fileAdAreaTypeCount;
        HashMap map = Constant.adAreaNumMap;
        d.c(context, str, map);
        AdLog.d("initAdAreaCountData " + map.toString());
    }

    public static String b(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), FrameMetricsAggregator.DELAY_DURATION).metaData.getString(str);
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("getManifestValue err, msg = "), e);
            return "";
        }
    }

    public static String g(Activity activity) {
        try {
            return activity.getApplicationInfo().loadLabel(activity.getPackageManager()).toString();
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            return "";
        }
    }

    public static void k(Activity activity, String str, j.o oVar) {
        new Thread(new t(activity, str, new e(System.currentTimeMillis(), oVar))).start();
    }

    public static void n(Context context, String str, String str2, String str3, String str4, String str5) {
        if (!UsLocalSaveHelper.getInstance().isWriteLog()) {
            AdLog.d("do not report err log, adPlcID = " + str);
            return;
        }
        j.d().q(context, str, str2, str3, str4, str5, new b(str, str2));
    }

    public static boolean t(Activity activity) {
        try {
            int requestedOrientation = activity.getRequestedOrientation();
            if (requestedOrientation != 0 && requestedOrientation != 6) {
                return false;
            }
            return true;
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public static double w(String str) {
        try {
            return Double.parseDouble(str);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            return 0.0d;
        }
    }
}
