package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class fh implements z2 {
    private static final String b = "fh";
    private static fh c;
    private final Map<String, zh> a = Collections.synchronizedMap(new HashMap());

    public class a implements Runnable {
        public final /* synthetic */ eh a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;

        public a(eh ehVar, Context context, String str) {
            this.a = ehVar;
            this.b = context;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            fh.this.a.put(this.c, new zg(this.a, this.b));
        }
    }

    public static synchronized fh a() {
        if (c == null) {
            c = new fh();
        }
        return c;
    }

    private xg a(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(jSONObject.getString("adSize"));
            String string = jSONObjectJsonObjectInit.get("height").toString();
            String string2 = jSONObjectJsonObjectInit.get("width").toString();
            return new xg(Integer.parseInt(string2), Integer.parseInt(string), jSONObjectJsonObjectInit.get("label").toString());
        } catch (Exception e) {
            n9.d().a(e);
            return new xg();
        }
    }

    private xg b(JSONObject jSONObject) {
        xg xgVar = new xg();
        try {
            return a(jSONObject);
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
            return xgVar;
        }
    }

    private boolean d(JSONObject jSONObject) {
        return jSONObject.optBoolean("shouldCreateContainer");
    }

    public zh a(String str) {
        if (str.isEmpty() || !this.a.containsKey(str)) {
            return null;
        }
        return this.a.get(str);
    }

    public void a(ah ahVar, JSONObject jSONObject, Context context, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(b, "loadWithUrl fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        xg xgVarB = b(jSONObject);
        if (this.a.containsKey(string)) {
            Logger.i(b, "sendMessageToAd fail - collection already contain adViewId");
            throw new Exception("collection already contain adViewId");
        }
        eh ehVar = new eh(ahVar, context, string, xgVarB);
        ehVar.e(IronSourceStorageUtils.getNetworkStorageDir(context));
        ehVar.b(jSONObject, str, str2);
        if (d(jSONObject)) {
            lg.a.d(new a(ehVar, context, string));
        } else {
            this.a.put(string, ehVar);
        }
    }

    public void a(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(b, "removeAdView fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.a.containsKey(string)) {
            Logger.i(b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        zh zhVar = this.a.get(string);
        if (zhVar != null) {
            zhVar.a(jSONObject, str, str2);
        }
    }

    public void b(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(b, "performWebViewAction fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.a.containsKey(string)) {
            Logger.i(b, "performWebViewAction fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        zh zhVar = this.a.get(string);
        String string2 = jSONObject.getString("actionName");
        if (zhVar != null) {
            zhVar.a(string2, str, str2);
        }
    }

    public String c(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null || !jSONObject.has("adViewId")) {
            return (jSONObject == null || !jSONObject.has("params")) ? "" : IronSourceVideoBridge.jsonObjectInit(jSONObject.getString("params")).getString("adViewId");
        }
        return jSONObject.getString("adViewId");
    }

    public void c(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(b, "removeAdView fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.a.containsKey(string)) {
            Logger.i(b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        zh zhVar = this.a.get(string);
        this.a.remove(string);
        if (zhVar != null) {
            zhVar.a(str, str2);
        }
    }

    public void d(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = IronSourceVideoBridge.jsonObjectInit(jSONObject.getString("params")).getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(b, "sendMessageToAd fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.a.containsKey(string)) {
            Logger.i(b, "sendMessageToAd fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        zh zhVar = this.a.get(string);
        if (zhVar != null) {
            zhVar.c(jSONObject, str, str2);
        }
    }
}
