package com.ironsource;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hv {
    private final String[] a = gv.a.a();
    private final le b = new le();

    private final JSONObject a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectB = me.b(jSONObject.optJSONObject(je.u));
        if (jSONObjectB != null) {
            jSONObject.put(je.u, jSONObjectB);
        }
        return jSONObject;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = this.b.a(this.a);
        wh.p.f(jSONObjectA, "mGlobalDataReader.getDataByKeys(mTokenKeyList)");
        return a(jSONObjectA);
    }

    public final JSONObject a(Context context) throws JSONException {
        wh.p.g(context, "context");
        JSONObject jSONObjectA = this.b.a(context, this.a);
        wh.p.f(jSONObjectA, "mGlobalDataReader.getDat…s(context, mTokenKeyList)");
        return a(jSONObjectA);
    }
}
