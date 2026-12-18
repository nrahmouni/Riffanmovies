package com.ironsource;

import java.util.Map;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s {
    public static final c d = new c(null);
    public static final String e = "capping";
    public static final String f = "pacing";
    public static final String g = "delivery";
    public static final String h = "progressiveLoadingConfig";
    public static final String i = "expiredDurationInMinutes";
    public static final String j = "reward";
    public static final String k = "name";
    public static final String l = "amount";
    public static final String m = "virtualItemName";
    public static final String n = "virtualItemCount";
    public static final long o = 60;
    private final Map<String, d> a;
    private final d b;
    private final Map<String, d> c;

    public static final class a extends Lambda implements vh.l<JSONObject, d> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final d invoke(JSONObject jSONObject) {
            wh.p.g(jSONObject, "it");
            return new d(jSONObject);
        }
    }

    public static final class b extends Lambda implements vh.l<JSONObject, d> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final d invoke(JSONObject jSONObject) {
            wh.p.g(jSONObject, "it");
            return new d(jSONObject);
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(wh.i iVar) {
            this();
        }
    }

    public static final class d {
        private final g8 a;
        private final gp b;
        private final na c;
        private final Long d;
        private final kq e;
        private final kq f;
        private final aq g;

        public d(JSONObject jSONObject) throws JSONException {
            g8 g8Var;
            gp gpVar;
            wh.p.g(jSONObject, "features");
            aq aqVar = null;
            if (jSONObject.has(s.e)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(s.e);
                wh.p.f(jSONObject2, "features.getJSONObject(key)");
                g8Var = new g8(jSONObject2);
            } else {
                g8Var = null;
            }
            this.a = g8Var;
            if (jSONObject.has(s.f)) {
                JSONObject jSONObject3 = jSONObject.getJSONObject(s.f);
                wh.p.f(jSONObject3, "features.getJSONObject(key)");
                gpVar = new gp(jSONObject3);
            } else {
                gpVar = null;
            }
            this.b = gpVar;
            this.c = jSONObject.has(s.g) ? new na(jSONObject.getBoolean(s.g)) : null;
            this.d = jSONObject.has(s.i) ? Long.valueOf(jSONObject.getLong(s.i)) : null;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(s.j);
            this.e = jSONObjectOptJSONObject != null ? new kq(jSONObjectOptJSONObject, s.k, s.l) : null;
            kq kqVar = new kq(jSONObject, s.m, s.n);
            String strB = kqVar.b();
            boolean z = false;
            if (!(strB == null || strB.length() == 0) && kqVar.a() != null) {
                z = true;
            }
            this.f = z ? kqVar : null;
            if (jSONObject.has(s.h)) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(s.h);
                wh.p.f(jSONObject4, "features.getJSONObject(key)");
                aqVar = new aq(jSONObject4);
            }
            this.g = aqVar;
        }

        public final kq a() {
            return this.e;
        }

        public final g8 b() {
            return this.a;
        }

        public final na c() {
            return this.c;
        }

        public final Long d() {
            return this.d;
        }

        public final gp e() {
            return this.b;
        }

        public final kq f() {
            return this.f;
        }

        public final aq g() {
            return this.g;
        }
    }

    public s(JSONObject jSONObject) {
        wh.p.g(jSONObject, "configurations");
        this.a = new wp(jSONObject).a(b.a);
        this.b = new d(jSONObject);
        this.c = new w2(jSONObject).a(a.a);
    }

    public final Map<String, d> a() {
        return this.c;
    }

    public final d b() {
        return this.b;
    }

    public final Map<String, d> c() {
        return this.a;
    }
}
