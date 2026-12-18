package com.ironsource;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a5 {
    private final je.a a;
    private final ArrayList<String> b = new ArrayList<>(new y4().a());
    private final le c = new le();

    public a5(je.a aVar) {
        this.a = aVar;
    }

    private final JSONObject a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectB = me.b(jSONObject.optJSONObject("md"));
        if (jSONObjectB != null) {
            jSONObject.put("md", jSONObjectB);
        }
        return jSONObject;
    }

    public final JSONObject a() {
        je.a aVar = this.a;
        JSONObject jSONObjectA = aVar != null ? this.c.a(this.b, aVar) : null;
        if (jSONObjectA == null) {
            jSONObjectA = this.c.a(this.b);
            wh.p.f(jSONObjectA, "mGlobalDataReader.getDataByKeys(mAuctionKeyList)");
        }
        return a(jSONObjectA);
    }
}
