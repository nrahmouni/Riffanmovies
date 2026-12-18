package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.safedk.android.internal.partials.PangleVideoBridge;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Bc {
    public static final Bc IlO = new Bc(null);
    public static String MY = "";
    public boolean Cc;
    public String EO;
    public boolean tV;
    public boolean vCE;

    public Bc(String str) {
        this.EO = "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/3p_monitor.9db44671.js";
        this.tV = true;
        this.Cc = true;
        this.vCE = true;
        try {
            JSONObject jSONObjectOptJSONObject = PangleVideoBridge.jsonObjectInit(str).optJSONObject("performance_js");
            String strOptString = jSONObjectOptJSONObject.optString("url", "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/3p_monitor.9db44671.js");
            if (!TextUtils.isEmpty(strOptString)) {
                this.EO = strOptString;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("execute_time");
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
            this.tV = arrayList.contains("load_finish");
            this.vCE = arrayList.contains("load_fail");
            this.Cc = arrayList.contains("load");
        } catch (Exception unused) {
        }
    }
}
