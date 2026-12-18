package com.ironsource;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class eu {
    public static final eu a = new eu();

    private eu() {
    }

    private final JSONArray a() {
        ConcurrentHashMap<String, List<String>> concurrentHashMapD = qu.a.d();
        if (concurrentHashMapD.containsKey(com.ironsource.mediationsdk.metadata.a.f)) {
            return new JSONArray((Collection) concurrentHashMapD.get(com.ironsource.mediationsdk.metadata.a.f));
        }
        return null;
    }

    private final void a(int i, Integer num, String str) throws JSONException {
        qu quVar = qu.a;
        JSONObject jSONObjectA = quVar.a(false);
        if (num != null) {
            jSONObjectA.put("errorCode", num.intValue());
            JSONArray jSONArrayA = a();
            if (jSONArrayA != null) {
                jSONObjectA.put(com.ironsource.mediationsdk.metadata.a.f, jSONArrayA);
            }
        }
        if (str != null) {
            jSONObjectA.put(com.ironsource.sdk.controller.f.b.f, str);
        }
        quVar.a(i, jSONObjectA);
    }

    public static /* synthetic */ void a(eu euVar, int i, Integer num, String str, int i2, Object obj) throws JSONException {
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        euVar.a(i, num, str);
    }

    public final void a(int i) throws JSONException {
        a(72, Integer.valueOf(i), null);
    }

    public final void a(String str) throws JSONException {
        wh.p.g(str, "errorReason");
        a(74, 1724, str);
    }

    public final void b() throws JSONException {
        a(this, 70, null, null, 6, null);
    }

    public final void c() throws JSONException {
        a(this, 71, null, null, 6, null);
    }

    public final void d() throws JSONException {
        a(this, 73, null, null, 6, null);
    }
}
