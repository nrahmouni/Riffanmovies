package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e4 {
    private final boolean a;
    private final boolean b;
    private final boolean c;
    private final int d;
    private final String e;
    private final String f;
    private final int g;
    private final int h;
    private final int i;
    private final List<Integer> j;
    private final List<Integer> k;
    private final List<Integer> l;
    private final List<Integer> m;

    public e4(JSONObject jSONObject) {
        wh.p.g(jSONObject, "applicationEvents");
        this.a = jSONObject.optBoolean(g4.a, false);
        this.b = jSONObject.optBoolean(g4.b, false);
        this.c = jSONObject.optBoolean(g4.c, false);
        this.d = jSONObject.optInt(g4.d, -1);
        String strOptString = jSONObject.optString(g4.e);
        wh.p.f(strOptString, "applicationEvents.optStr…(SERVER_EVENTS_URL_FIELD)");
        this.e = strOptString;
        String strOptString2 = jSONObject.optString(g4.f);
        wh.p.f(strOptString2, "applicationEvents.optString(SERVER_EVENTS_TYPE)");
        this.f = strOptString2;
        this.g = jSONObject.optInt(g4.g, -1);
        this.h = jSONObject.optInt(g4.h, -1);
        this.i = jSONObject.optInt(g4.i, 5000);
        this.j = a(jSONObject, g4.j);
        this.k = a(jSONObject, g4.k);
        this.l = a(jSONObject, g4.l);
        this.m = a(jSONObject, g4.m);
    }

    private final List<Integer> a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return jh.s.h();
        }
        ci.g gVarK = ci.i.k(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(jh.t.r(gVarK, 10));
        Iterator it = gVarK.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(((jh.g0) it).nextInt())));
        }
        return arrayList;
    }

    public final int a() {
        return this.g;
    }

    public final boolean b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    public final String d() {
        return this.f;
    }

    public final int e() {
        return this.i;
    }

    public final int f() {
        return this.h;
    }

    public final List<Integer> g() {
        return this.m;
    }

    public final List<Integer> h() {
        return this.k;
    }

    public final List<Integer> i() {
        return this.j;
    }

    public final boolean j() {
        return this.b;
    }

    public final boolean k() {
        return this.a;
    }

    public final String l() {
        return this.e;
    }

    public final List<Integer> m() {
        return this.l;
    }
}
