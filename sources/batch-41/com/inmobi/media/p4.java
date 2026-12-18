package com.inmobi.media;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class p4 {
    public static final JSONObject a(o4 o4Var) throws JSONException {
        wh.p.g(o4Var, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("x", Float.valueOf(y2.a(o4Var.a)));
        jSONObject.put("y", Float.valueOf(y2.a(o4Var.b)));
        jSONObject.put("width", o4Var.c);
        jSONObject.put("height", o4Var.d);
        return jSONObject;
    }
}
