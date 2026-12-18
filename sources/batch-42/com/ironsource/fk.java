package com.ironsource;

import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class fk {
    public static String a = "ManRewInst_";

    public static String a() {
        return String.valueOf(System.currentTimeMillis());
    }

    public static String a(vj vjVar) {
        ih.e eVar;
        if (vjVar.i()) {
            eVar = ih.e.Banner;
        } else {
            eVar = vjVar.n() ? ih.e.RewardedVideo : ih.e.Interstitial;
        }
        return eVar.toString();
    }

    public static String a(JSONObject jSONObject) {
        if (!jSONObject.optBoolean("rewarded")) {
            return jSONObject.optString(sh.a);
        }
        return a + jSONObject.optString(sh.a);
    }

    public static String b() {
        return UUID.randomUUID().toString();
    }
}
