package com.ironsource;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class s6 {
    private final b a;
    private final Map<String, b> b;

    public static final class a extends Lambda implements vh.l<JSONObject, b> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final b invoke(JSONObject jSONObject) {
            wh.p.g(jSONObject, "it");
            return new b(jSONObject);
        }
    }

    public static final class b {
        private final Boolean a;
        private final JSONObject b;
        private final int c;
        private final boolean d;
        private final float e;
        private final List<String> f;

        public b(JSONObject jSONObject) {
            wh.p.g(jSONObject, "features");
            JSONObject jSONObject2 = jSONObject.has(u6.f) ? jSONObject : null;
            Boolean boolValueOf = jSONObject2 != null ? Boolean.valueOf(jSONObject2.optBoolean(u6.f)) : null;
            this.a = boolValueOf;
            JSONObject jSONObject3 = jSONObject.has(u6.c) ? jSONObject : null;
            JSONObject jSONObjectOptJSONObject = jSONObject3 != null ? jSONObject3.optJSONObject(u6.c) : null;
            this.b = jSONObjectOptJSONObject;
            Boolean bool = Boolean.TRUE;
            int iOptInt = 0;
            boolean zOptBoolean = true;
            if (wh.p.b(boolValueOf, bool)) {
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean(u6.e)) {
                    int iOptInt2 = jSONObjectOptJSONObject.optInt(u6.d, 25000);
                    if (iOptInt2 != 0) {
                        iOptInt = iOptInt2 / y0.a.b;
                    }
                } else {
                    iOptInt = 25;
                }
            } else {
                iOptInt = jSONObject.optInt(u6.a, 25);
            }
            this.c = iOptInt;
            if (!wh.p.b(boolValueOf, bool)) {
                zOptBoolean = jSONObject.optBoolean(u6.a, true);
            } else if (jSONObjectOptJSONObject != null) {
                zOptBoolean = jSONObjectOptJSONObject.optBoolean(u6.e, true);
            }
            this.d = zOptBoolean;
            this.e = jSONObject.has(u6.g) ? jSONObject.optInt(u6.g) / 100.0f : 0.15f;
            List<String> listB = jSONObject.has(u6.h) ? pk.b(jSONObject.getJSONArray(u6.h)) : jh.s.k(new String[]{"BANNER", "LEADERBOARD"});
            wh.p.f(listB, "BANNER_CONFIGURATIONS_AD…ZE_LEADERBOARD)\n        }");
            this.f = listB;
        }

        public final List<String> a() {
            return this.f;
        }

        public final int b() {
            return this.c;
        }

        public final float c() {
            return this.e;
        }

        public final boolean d() {
            return this.d;
        }

        public final Boolean e() {
            return this.a;
        }
    }

    public s6(JSONObject jSONObject) {
        wh.p.g(jSONObject, "bannerConfigurations");
        this.a = new b(jSONObject);
        this.b = new w2(jSONObject).a(a.a);
    }

    public final Map<String, b> a() {
        return this.b;
    }

    public final b b() {
        return this.a;
    }
}
