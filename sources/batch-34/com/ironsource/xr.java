package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class xr {
    private final qs a;
    private final dq b;
    private final fq c;
    private final s8 d;
    private final jc e;

    public xr(qs qsVar) {
        wh.p.g(qsVar, "fullResponse");
        this.a = qsVar;
        JSONObject jSONObjectOptJSONObject = qsVar.i().optJSONObject(yr.a);
        this.b = new dq(jSONObjectOptJSONObject == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject);
        JSONObject jSONObjectOptJSONObject2 = qsVar.i().optJSONObject(yr.b);
        this.c = new fq(jSONObjectOptJSONObject2 == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject2);
        JSONObject jSONObjectOptJSONObject3 = qsVar.i().optJSONObject(yr.c);
        this.d = new s8(jSONObjectOptJSONObject3 == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject3);
        JSONObject jSONObjectOptJSONObject4 = qsVar.i().optJSONObject(yr.d);
        this.e = new jc(jSONObjectOptJSONObject4 == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject4);
    }

    public final s8 a() {
        return this.d;
    }

    public final jc b() {
        return this.e;
    }

    public final qs c() {
        return this.a;
    }

    public final dq d() {
        return this.b;
    }

    public final fq e() {
        return this.c;
    }
}
