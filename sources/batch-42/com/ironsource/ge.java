package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ge {
    public static final String b = "userId";
    public static final String c = "appKey";
    private static ge d;
    private JSONObject a = IronSourceVideoBridge.jsonObjectInit();

    private ge() {
    }

    public static synchronized ge a() {
        if (d == null) {
            d = new ge();
        }
        return d;
    }

    public synchronized String a(String str) {
        return this.a.optString(str);
    }

    public synchronized void a(String str, Object obj) {
        try {
            this.a.put(str, obj);
        } catch (Exception e) {
            n9.d().a(e);
        }
    }

    public synchronized void a(Map<String, Object> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                a(str, map.get(str));
            }
        }
    }

    public synchronized JSONObject b() {
        return this.a;
    }
}
