package a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yk.e.I1I;
import com.yk.e.callBack.MainPreloadAdCallback;
import com.yk.e.util.AdLog;
import com.yk.e.util.CoreUtils;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdCacheRefreshUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class d {
    public static volatile d d;
    public WeakReference<Activity> b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f0a = new HashMap();
    public HashMap c = new HashMap();

    public static j.l d(Activity activity, int i, String str) {
        j.l dVar;
        if (i == 11) {
            dVar = new bj.d(activity, str, null);
        } else if (i == 14) {
            dVar = new bj.g(activity, str, null);
        } else if (i == 16) {
            dVar = new bj.c(activity, str, null);
        } else if (i == 18) {
            dVar = new bj.b(activity, str, null);
        } else if (i == 30) {
            dVar = new bj.f(activity, str, null);
        } else {
            if (i != 31) {
                return null;
            }
            dVar = new bj.a(activity, str, null);
        }
        return dVar;
    }

    public static JSONObject g(Context context, String str) {
        try {
            byte[] bytesFromAssets = CoreUtils.getBytesFromAssets(context, String.format("okt_sdk_preset_%s", str));
            if (bytesFromAssets != null) {
                String str2 = new String(bytesFromAssets, StandardCharsets.UTF_8);
                aj.i.a().getClass();
                String strC = aj.i.c(str2);
                if (TextUtils.isEmpty(strC)) {
                    return null;
                }
                return new JSONObject(strC);
            }
        } catch (Exception unused) {
            AdLog.e("AdCacheRefreshUtils, read preset failed");
        }
        return null;
    }

    public final synchronized void r(int i, String str) {
        JSONArray jSONArrayF;
        try {
            WeakReference<Activity> weakReference = this.b;
            if (weakReference != null && weakReference.get() != null) {
                if (!this.b.get().isFinishing() && !this.b.get().isDestroyed()) {
                    try {
                        jSONArrayF = f(str, aj.i.a().d(this.b.get(), i, str));
                        if (jSONArrayF == null) {
                            jSONArrayF = null;
                        }
                    } catch (Exception e) {
                        AdLog.e(e.getMessage(), e);
                    }
                    JSONArray jSONArray = jSONArrayF;
                    if (jSONArray != null && jSONArray.length() > 0) {
                        a aVarP = p(i);
                        if (aVarP == null) {
                            AdLog.i("AdCacheRefreshUtils", "loadNextAd, adCache is null");
                            return;
                        }
                        if (aVarP.g(str) >= 1) {
                            AdLog.i("AdCacheRefreshUtils", "loadNextAd, adType = " + e(i) + ", adPlcID = adPlcID has ad cache size = " + aVarP.g(str));
                            return;
                        }
                        j.l lVarD = d(this.b.get(), i, str);
                        if (lVarD == null) {
                            AdLog.i("AdCacheRefreshUtils", "loadNextAd, sliceLoader is null");
                            return;
                        }
                        AdLog.i("AdCacheRefreshUtils", "loadNextAd, adType = " + e(i) + ", adPlcID = " + str);
                        lVarD.x();
                        lVarD.i(1, jSONArray, 1, 1, new JSONArray());
                        return;
                    }
                    AdLog.i("AdCacheRefreshUtils", "loadNextAd, adJsonArray is empty");
                    return;
                }
                AdLog.i("AdCacheRefreshUtils", "loadNextAd, activityWR is finish");
                return;
            }
            AdLog.i("AdCacheRefreshUtils", "loadNextAd, activityWR is null");
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
        }
    }

    public static d b() {
        if (d == null) {
            synchronized (d.class) {
                if (d == null) {
                    d = new d();
                }
            }
        }
        return d;
    }

    @Nullable
    public static JSONArray f(String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("adList");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            AdLog.i("AdCacheRefreshUtils", "getAdApiInfo, " + str + ", adList is empty");
            return null;
        }
        JSONArray jSONArrayI = aj.l.i(jSONArrayOptJSONArray);
        if (jSONArrayI.length() > 0) {
            return jSONArrayI;
        }
        AdLog.i("AdCacheRefreshUtils", "getAdApiInfo, " + str + ", adList does not contain fusion data");
        return null;
    }

    public static a p(int i) {
        if (i == 11) {
            if (f.c == null) {
                synchronized (f.class) {
                    if (f.c == null) {
                        f.c = new f();
                    }
                }
            }
            return f.c;
        }
        if (i == 16) {
            if (k.c == null) {
                synchronized (k.class) {
                    if (k.c == null) {
                        k.c = new k();
                    }
                }
            }
            return k.c;
        }
        if (i == 18) {
            if (e.c == null) {
                synchronized (e.class) {
                    if (e.c == null) {
                        e.c = new e();
                    }
                }
            }
            return e.c;
        }
        if (i == 13) {
            if (c.b == null) {
                synchronized (c.class) {
                    if (c.b == null) {
                        c.b = new c();
                    }
                }
            }
            return c.b;
        }
        if (i == 14) {
            if (l.c == null) {
                synchronized (l.class) {
                    if (l.c == null) {
                        l.c = new l();
                    }
                }
            }
            return l.c;
        }
        if (i == 30) {
            if (g.c == null) {
                synchronized (g.class) {
                    if (g.c == null) {
                        g.c = new g();
                    }
                }
            }
            return g.c;
        }
        if (i != 31) {
            return null;
        }
        if (i.c == null) {
            synchronized (i.class) {
                if (i.c == null) {
                    i.c = new i();
                }
            }
        }
        return i.c;
    }

    public final void a(MainPreloadAdCallback mainPreloadAdCallback) {
        h(11, mainPreloadAdCallback);
        AdLog.i("AdCacheRefreshUtils", "preloadNativeAd");
    }

    public final String e(int i) {
        return (String) this.f0a.get(Integer.valueOf(i));
    }

    public final void h(int i, MainPreloadAdCallback mainPreloadAdCallback) {
        WeakReference<Activity> weakReference = this.b;
        if (weakReference == null || weakReference.get() == null) {
            AdLog.i("AdCacheRefreshUtils", "preloadAd, activityWR is null");
            AdLog.ad("preloadAd, activityWR is null");
            if (mainPreloadAdCallback != null) {
                mainPreloadAdCallback.onFailed();
                return;
            }
            return;
        }
        if (this.b.get().isFinishing() || this.b.get().isDestroyed()) {
            AdLog.i("AdCacheRefreshUtils", "preloadAd, activityWR is finish");
            AdLog.ad("preloadAd, activityWR is finish");
            if (mainPreloadAdCallback != null) {
                mainPreloadAdCallback.onFailed();
                return;
            }
            return;
        }
        Activity activity = this.b.get();
        try {
            i.c cVarC = c(activity, i);
            if (cVarC == null) {
                AdLog.i("AdCacheRefreshUtils", "preloadAd fail, ad data is empty!");
                if (mainPreloadAdCallback != null) {
                    mainPreloadAdCallback.onFailed();
                }
            } else {
                JSONArray jSONArrayE = cVarC.e();
                String strA = cVarC.a();
                if (jSONArrayE == null || jSONArrayE.length() <= 0) {
                    AdLog.i("AdCacheRefreshUtils", "preloadAd fail, ad data is empty.");
                    if (mainPreloadAdCallback != null) {
                        mainPreloadAdCallback.onFailed();
                    }
                } else {
                    k(activity, i, strA, jSONArrayE, new b(this, mainPreloadAdCallback, i, strA));
                }
            }
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("preloadBannerAd error, msg = "), e);
            if (mainPreloadAdCallback != null) {
                mainPreloadAdCallback.onFailed();
            }
        }
    }

    public final void j(Activity activity) {
        try {
            if (activity == null) {
                AdLog.i("AdCacheRefreshUtils", "initAdCache, activity is null");
                AdLog.ad("initAdCache, activity is null");
                return;
            }
            this.b = new WeakReference<>(activity);
            String strU = aj.l.u(activity);
            JSONObject jSONObjectG = g(activity, strU);
            if (jSONObjectG == null) {
                AdLog.i("AdCacheRefreshUtils", "local preset config file is doesn't exist");
            } else {
                AdLog.i("AdCacheRefreshUtils", "read preset config file from local");
                m(jSONObjectG, strU);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public final void l(MainPreloadAdCallback mainPreloadAdCallback) {
        h(18, mainPreloadAdCallback);
        AdLog.i("AdCacheRefreshUtils", "preloadBannerAd");
    }

    public final void m(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            AdLog.i("AdCacheRefreshUtils", "parseApiData");
            if (jSONObjectOptJSONObject != null) {
                if (!str.equals(jSONObjectOptJSONObject.optString("appID", ""))) {
                    AdLog.i("AdCacheRefreshUtils", "parseApiData error, msg = appID is mismatch!!!");
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("adList");
                if (jSONObjectOptJSONObject2 != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray(next);
                        ArrayList arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                                Iterator<String> itKeys2 = jSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    String next2 = itKeys2.next();
                                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray(next2);
                                    i.c cVar = new i.c();
                                    cVar.b(Integer.parseInt(next));
                                    cVar.c(next2);
                                    cVar.d(jSONArrayOptJSONArray2);
                                    arrayList.add(cVar);
                                }
                                this.c.put(next, arrayList);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public final void q() {
        this.f0a.put(13, "开屏");
        this.f0a.put(14, "激励");
        this.f0a.put(11, "信息流");
        this.f0a.put(16, "插屏");
        this.f0a.put(18, "banner");
        this.f0a.put(27, "浮屏");
        this.f0a.put(28, "暂停插屏");
        this.f0a.put(29, "文案信息流");
        this.f0a.put(30, "thirdBanner");
        this.f0a.put(31, "MREC");
    }

    public final void s(MainPreloadAdCallback mainPreloadAdCallback) {
        h(16, mainPreloadAdCallback);
        AdLog.i("AdCacheRefreshUtils", "preloadInterstitialAd");
    }

    public final void t(MainPreloadAdCallback mainPreloadAdCallback) {
        h(14, mainPreloadAdCallback);
        AdLog.i("AdCacheRefreshUtils", "preloadRewardAd");
    }

    public d() {
        q();
    }

    public static void i(d dVar, String str) {
        dVar.getClass();
        AdLog.i("AdCacheRefreshUtils", str);
    }

    public static boolean n(int i, String str) {
        a aVarP = p(i);
        if (aVarP == null) {
            AdLog.i("AdCacheRefreshUtils", "loadNextAd, adCache is null");
            return true;
        }
        if (aVarP.g(str) != 0) {
            return true;
        }
        return false;
    }

    public static boolean o(d dVar, int i, String str) {
        dVar.getClass();
        a aVarP = p(i);
        if (aVarP == null) {
            AdLog.i("AdCacheRefreshUtils", "preloadIsSuc, adCache is null");
            return false;
        }
        if (i != 14) {
            if (aVarP.g(str) < 1) {
                return false;
            }
        } else {
            int iG = aVarP.g(str);
            int iA = aj.k.d().a();
            if (iG < 1) {
                iG = iA;
            }
            if (iG < 1) {
                return false;
            }
        }
        return true;
    }

    public final i.c c(Activity activity, int i) {
        i.c cVarB = aj.i.a().b(activity, i);
        if (cVarB != null && cVarB.e() != null) {
            AdLog.i("AdCacheRefreshUtils", "getAdApiCacheInfo4Preload from sp");
            return cVarB;
        }
        AdLog.i("AdCacheRefreshUtils", "getAdApiCacheInfo4Preload from local");
        cVar = null;
        List<i.c> list = (List) this.c.get(String.valueOf(i));
        if (list != null && list.size() > 0) {
            for (i.c cVar : list) {
                if (aj.l.i(cVar.c).length() > 0) {
                    break;
                }
            }
        }
        return cVar;
    }

    public final void k(Activity activity, int i, String str, JSONArray jSONArray, b bVar) {
        if (activity.isFinishing()) {
            AdLog.i("AdCacheRefreshUtils", "refreshAdCache, activity is finishing");
            bVar.onFinish();
            return;
        }
        a aVarP = p(i);
        if (aVarP == null) {
            AdLog.i("AdCacheRefreshUtils", "refreshAdCache, adCache is null, adType = " + i);
            bVar.onFinish();
            return;
        }
        if (aVarP.g(str) >= 1) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("refreshAdCache, adType = ");
            sbIL1Iii.append(e(i));
            sbIL1Iii.append(", adPlcID = adPlcID has ad cache size = ");
            sbIL1Iii.append(aVarP.g(str));
            AdLog.i("AdCacheRefreshUtils", sbIL1Iii.toString());
            bVar.onFinish();
            return;
        }
        if (i == 14) {
            int iG = aVarP.g(str);
            int iA = aj.k.d().a();
            if (iG < 1) {
                iG = iA;
            }
            if (iG >= 1) {
                StringBuilder sbIL1Iii2 = I1I.IL1Iii("refreshAdCache, adType = ");
                sbIL1Iii2.append(e(i));
                sbIL1Iii2.append(", adPlcID = adPlcID has ad cache size = ");
                sbIL1Iii2.append(iG);
                AdLog.i("AdCacheRefreshUtils", sbIL1Iii2.toString());
                bVar.onFinish();
                return;
            }
        }
        j.l lVarD = d(activity, i, str);
        if (lVarD != null) {
            StringBuilder sbIL1Iii3 = I1I.IL1Iii("refreshAdCache, adType = ");
            sbIL1Iii3.append(e(i));
            sbIL1Iii3.append(", adPlcID = ");
            sbIL1Iii3.append(str);
            AdLog.i("AdCacheRefreshUtils", sbIL1Iii3.toString());
            lVarD.x();
            lVarD.j(bVar);
            lVarD.i(1, jSONArray, 1, 1, new JSONArray());
        }
    }
}
