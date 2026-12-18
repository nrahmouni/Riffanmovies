package com.ironsource;

import android.content.Context;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class qh {
    public static bc a(JSONObject jSONObject) {
        return new bc.a(jSONObject.optString("endpoint")).b().b(jSONObject.optBoolean(u6.e)).a(new oh()).a(a()).a(false).a();
    }

    public static ih.e a(sa saVar, ih.e eVar) {
        if (saVar == null || saVar.g() == null || saVar.g().get("rewarded") == null) {
            return eVar;
        }
        return Boolean.parseBoolean(saVar.g().get("rewarded")) ? ih.e.RewardedVideo : ih.e.Interstitial;
    }

    public static nh a(Context context, String str, String str2, Map<String, String> map) throws Exception {
        nh.b bVar = new nh.b();
        if (map != null && map.containsKey("sessionid")) {
            bVar.c(map.get("sessionid"));
        }
        bVar.a(context);
        return bVar.d(str).a(str2).a();
    }

    private static ArrayList<Pair<String, String>> a() {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        arrayList.add(new Pair<>("Content-Type", "application/json"));
        arrayList.add(new Pair<>("charset", "utf-8"));
        return arrayList;
    }

    public static boolean a(sa saVar) {
        if (saVar == null || saVar.g().get("inAppBidding") == null) {
            return false;
        }
        return Boolean.parseBoolean(saVar.g().get("inAppBidding"));
    }
}
