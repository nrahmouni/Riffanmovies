package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collections;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class i6 extends e6 {

    public class a implements m0.e {
        public a() {
        }

        @Override // com.applovin.impl.m0.e
        public void a(String str, JSONObject jSONObject, int i) {
            if (!i6.this.h()) {
                com.applovin.impl.sdk.o oVar = ((w4) i6.this).c;
                if (com.applovin.impl.sdk.o.a()) {
                    i6 i6Var = i6.this;
                    ((w4) i6Var).c.a(((w4) i6Var).b, "Reward validation succeeded with code " + i + " and response: " + jSONObject);
                }
                i6.this.c(jSONObject);
                return;
            }
            com.applovin.impl.sdk.o oVar2 = ((w4) i6.this).c;
            if (com.applovin.impl.sdk.o.a()) {
                i6 i6Var2 = i6.this;
                ((w4) i6Var2).c.b(((w4) i6Var2).b, "Reward validation succeeded with code " + i + " but task was cancelled already");
            }
            com.applovin.impl.sdk.o oVar3 = ((w4) i6.this).c;
            if (com.applovin.impl.sdk.o.a()) {
                i6 i6Var3 = i6.this;
                ((w4) i6Var3).c.b(((w4) i6Var3).b, "Response: " + jSONObject);
            }
        }

        @Override // com.applovin.impl.m0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            if (i6.this.h()) {
                com.applovin.impl.sdk.o oVar = ((w4) i6.this).c;
                if (com.applovin.impl.sdk.o.a()) {
                    i6 i6Var = i6.this;
                    ((w4) i6Var).c.b(((w4) i6Var).b, "Reward validation failed with error code " + i + " but task was cancelled already");
                    return;
                }
                return;
            }
            com.applovin.impl.sdk.o oVar2 = ((w4) i6.this).c;
            if (com.applovin.impl.sdk.o.a()) {
                i6 i6Var2 = i6.this;
                ((w4) i6Var2).c.b(((w4) i6Var2).b, "Reward validation failed with code " + i + " and error: " + str2);
            }
            i6.this.a(i);
        }
    }

    public abstract void a(b4 b4Var);

    public abstract boolean h();

    private b4 b(JSONObject jSONObject) {
        Map mapEmptyMap;
        String string;
        JSONObject jSONObject2 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject, "results", new JSONArray()), 0, new JSONObject());
        n0.c(jSONObject2, ((w4) this).a);
        n0.b(jSONObject, ((w4) this).a);
        n0.a(jSONObject, ((w4) this).a);
        try {
            mapEmptyMap = JsonUtils.toStringMap((JSONObject) jSONObject2.get("params"));
        } catch (Throwable unused) {
            mapEmptyMap = Collections.emptyMap();
        }
        try {
            string = jSONObject2.getString("result");
        } catch (Throwable unused2) {
            string = "network_timeout";
        }
        return b4.a(string, mapEmptyMap);
    }

    public int g() {
        return ((Integer) ((w4) this).a.a(l4.a1)).intValue();
    }

    public i6(String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(JSONObject jSONObject) {
        b4 b4VarB = b(jSONObject);
        a(b4VarB);
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Pending reward handled: " + b4VarB);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        a(e(), new a());
    }
}
