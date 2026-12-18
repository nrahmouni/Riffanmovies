package com.ironsource.sdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.bc;
import com.ironsource.ek;
import com.ironsource.hk;
import com.ironsource.jh;
import com.ironsource.n9;
import com.ironsource.ph;
import com.ironsource.qh;
import com.ironsource.ro;
import com.ironsource.sdk.controller.e;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.vj;
import com.ironsource.zj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IronSourceNetwork {
    public static final String a = "IronSourceNetwork";
    private static ek b;
    private static List<ro> c = new ArrayList();
    private static hk d;

    private static synchronized void a() throws Exception {
        if (b == null) {
            throw new NullPointerException("Call initSDK first");
        }
    }

    private static void a(Context context, JSONObject jSONObject, String str, String str2, Map<String, String> map) throws Exception {
        if (jSONObject != null) {
            bc bcVarA = qh.a(jSONObject);
            if (bcVarA.a()) {
                ph.a(bcVarA, qh.a(context, str, str2, map));
            }
        }
    }

    public static synchronized void addInitListener(ro roVar) {
        hk hkVar = d;
        if (hkVar == null) {
            c.add(roVar);
        } else if (hkVar.b()) {
            roVar.onSuccess();
        } else {
            roVar.onFail(d.a());
        }
    }

    public static synchronized void destroyAd(vj vjVar) throws Exception {
        a();
        b.b(vjVar);
    }

    public static synchronized e getControllerManager() {
        return b.a();
    }

    public static String getVersion() {
        return SDKUtils.getSDKVersion();
    }

    public static synchronized void initSDK(Context context, String str, String str2, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            Logger.e(a, "applicationKey is NULL");
            return;
        }
        if (b == null) {
            SDKUtils.setInitSDKParams(map);
            try {
                a(context, SDKUtils.getNetworkConfiguration().optJSONObject("events"), str2, str, map);
            } catch (Exception e) {
                n9.d().a(e);
                Logger.e(a, "Failed to init event tracker: " + e.getMessage());
            }
            b = zj.a(context, str, str2);
        }
    }

    public static synchronized boolean isAdAvailableForInstance(vj vjVar) {
        ek ekVar = b;
        if (ekVar == null) {
            return false;
        }
        return ekVar.a(vjVar);
    }

    public static synchronized void loadAd(vj vjVar, Map<String, String> map) throws Exception {
        a();
        b.a(vjVar, map);
    }

    public static synchronized void loadAdView(Activity activity, vj vjVar, Map<String, String> map) throws Exception {
        a();
        b.b(activity, vjVar, map);
    }

    public static void onPause(Activity activity) {
        ek ekVar = b;
        if (ekVar == null) {
            return;
        }
        ekVar.onPause(activity);
    }

    public static void onResume(Activity activity) {
        ek ekVar = b;
        if (ekVar == null) {
            return;
        }
        ekVar.onResume(activity);
    }

    public static synchronized void release(Activity activity) {
        ek ekVar = b;
        if (ekVar == null) {
            return;
        }
        ekVar.a(activity);
    }

    public static synchronized void showAd(Activity activity, vj vjVar, Map<String, String> map) throws Exception {
        a();
        b.a(activity, vjVar, map);
    }

    public static synchronized void updateInitFailed(jh jhVar) {
        d = new hk(jhVar);
        Iterator<ro> it = c.iterator();
        while (it.hasNext()) {
            it.next().onFail(jhVar);
        }
        c.clear();
    }

    public static synchronized void updateInitSucceeded() {
        d = new hk();
        Iterator<ro> it = c.iterator();
        while (it.hasNext()) {
            it.next().onSuccess();
        }
        c.clear();
    }
}
