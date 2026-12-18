package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
class ap extends e {
    private final String i = "https://o-sdk.mediation.unity3d.com/mediation?adUnit=3";

    public ap(int i) {
        ((e) this).g = i;
    }

    public String a() {
        return "https://o-sdk.mediation.unity3d.com/mediation?adUnit=3";
    }

    public String a(ArrayList<wb> arrayList, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = IronSourceVideoBridge.jsonObjectInit();
        }
        ((e) this).f = jSONObject;
        JSONArray jSONArray = new JSONArray();
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<wb> it = arrayList.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectA = a(it.next());
                if (jSONObjectA != null) {
                    jSONArray.put(jSONObjectA);
                }
            }
        }
        return a(jSONArray);
    }

    public String c() {
        return dc.b;
    }
}
