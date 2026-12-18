package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h5 {
    public static final b h = new b(null);
    private final String a;
    private final com.ironsource.mediationsdk.demandOnly.a b;
    private final l5 c;
    private final JSONObject d;
    private final JSONObject e;
    private final b5 f;
    private final m5 g;

    public static final class a {
        private final JSONObject a;
        private final String b;
        private final String c;
        private final com.ironsource.mediationsdk.demandOnly.a d;
        private final l5 e;
        private final JSONObject f;
        private final JSONObject g;
        private final b5 h;
        private final m5 i;

        public a(JSONObject jSONObject, String str) {
            wh.p.g(jSONObject, "auctionData");
            wh.p.g(str, "instanceId");
            this.a = jSONObject;
            this.b = str;
            JSONObject jSONObjectA = a(jSONObject);
            this.c = jSONObject.optString(com.ironsource.mediationsdk.d.c);
            com.ironsource.mediationsdk.demandOnly.a aVarA = a(jSONObject, jSONObjectA);
            this.d = aVarA;
            this.e = c(jSONObjectA);
            this.f = d(jSONObjectA);
            this.g = b(jSONObjectA);
            this.h = a(aVarA, str);
            this.i = b(aVarA, str);
        }

        private final b5 a(com.ironsource.mediationsdk.demandOnly.a aVar, String str) {
            l5 l5VarA = aVar.a(str);
            if (l5VarA == null) {
                return null;
            }
            b5 b5Var = new b5();
            b5Var.a(l5VarA.b());
            b5Var.c(l5VarA.h());
            b5Var.b(l5VarA.g());
            return b5Var;
        }

        private final com.ironsource.mediationsdk.demandOnly.a a(JSONObject jSONObject, JSONObject jSONObject2) {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(com.ironsource.mediationsdk.d.d);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(com.ironsource.mediationsdk.d.h);
            if (jSONArrayOptJSONArray != null) {
                ci.g gVarK = ci.i.k(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList2 = new ArrayList();
                Iterator it = gVarK.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((jh.g0) it).nextInt();
                    l5 l5Var = new l5(jSONArrayOptJSONArray.getJSONObject(iNextInt), iNextInt, jSONObjectOptJSONObject);
                    if (!l5Var.m()) {
                        l5Var = null;
                    }
                    if (l5Var != null) {
                        arrayList2.add(l5Var);
                    }
                }
                arrayList.addAll(arrayList2);
            }
            return new com.ironsource.mediationsdk.demandOnly.a.a(arrayList);
        }

        private final JSONObject a(JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.ironsource.mediationsdk.d.g);
            return jSONObjectOptJSONObject == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject;
        }

        private final m5 b(com.ironsource.mediationsdk.demandOnly.a aVar, String str) {
            l5 l5VarA = aVar.a(str);
            if (l5VarA == null) {
                return null;
            }
            String strK = l5VarA.k();
            wh.p.f(strK, "it.serverData");
            return new m5(strK);
        }

        private final JSONObject b(JSONObject jSONObject) {
            return jSONObject.optJSONObject(com.ironsource.mediationsdk.d.j);
        }

        private final l5 c(JSONObject jSONObject) {
            return new l5(jSONObject);
        }

        private final JSONObject d(JSONObject jSONObject) {
            return jSONObject.optJSONObject(com.ironsource.mediationsdk.d.i);
        }

        public final h5 a() {
            return new h5(this.c, this.d, this.e, this.f, this.g, this.h, this.i);
        }

        public final JSONObject b() {
            return this.a;
        }

        public final String c() {
            return this.b;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(wh.i iVar) {
            this();
        }

        private final Object a(h5 h5Var, String str) {
            ug ugVar;
            String strB = h5Var.b();
            if (strB == null || strB.length() == 0) {
                Result.a aVar = Result.Companion;
                ugVar = new ug(tb.a.i());
            } else if (h5Var.i()) {
                Result.a aVar2 = Result.Companion;
                ugVar = new ug(tb.a.f());
            } else {
                l5 l5VarA = h5Var.a(str);
                if (l5VarA == null) {
                    Result.a aVar3 = Result.Companion;
                    ugVar = new ug(tb.a.j());
                } else {
                    String strK = l5VarA.k();
                    if (!(strK == null || strK.length() == 0)) {
                        return Result.constructor-impl(h5Var);
                    }
                    Result.a aVar4 = Result.Companion;
                    ugVar = new ug(tb.a.e());
                }
            }
            return Result.constructor-impl(kotlin.c.a(ugVar));
        }

        public final Object a(JSONObject jSONObject, String str) {
            wh.p.g(jSONObject, "auctionData");
            wh.p.g(str, "instanceId");
            return a(new a(jSONObject, str).a(), str);
        }
    }

    public h5(String str, com.ironsource.mediationsdk.demandOnly.a aVar, l5 l5Var, JSONObject jSONObject, JSONObject jSONObject2, b5 b5Var, m5 m5Var) {
        wh.p.g(aVar, com.ironsource.mediationsdk.d.h);
        wh.p.g(l5Var, "genericNotifications");
        this.a = str;
        this.b = aVar;
        this.c = l5Var;
        this.d = jSONObject;
        this.e = jSONObject2;
        this.f = b5Var;
        this.g = m5Var;
    }

    private final l5 a(com.ironsource.mediationsdk.demandOnly.a aVar, String str) {
        return aVar.a(str);
    }

    public final l5 a(String str) {
        wh.p.g(str, "providerName");
        return a(this.b, str);
    }

    public final String a() {
        m5 m5Var = this.g;
        if (m5Var != null) {
            return m5Var.d();
        }
        return null;
    }

    public final String b() {
        return this.a;
    }

    public final b5 c() {
        return this.f;
    }

    public final JSONObject d() {
        return this.e;
    }

    public final l5 e() {
        return this.c;
    }

    public final JSONObject f() {
        return this.d;
    }

    public final m5 g() {
        return this.g;
    }

    public final com.ironsource.mediationsdk.demandOnly.a h() {
        return this.b;
    }

    public final boolean i() {
        return this.b.isEmpty();
    }
}
