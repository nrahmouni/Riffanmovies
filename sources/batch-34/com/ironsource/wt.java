package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class wt {
    private final JSONObject a;

    public wt(JSONObject jSONObject) {
        this.a = jSONObject == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObject;
    }

    public boolean a() {
        return this.a.optBoolean("uxt", false);
    }

    public boolean b() {
        return this.a.optBoolean(a9.a.o, false);
    }

    public boolean c() {
        return this.a.optBoolean(a9.a.p, false);
    }

    public boolean d() {
        return this.a.optBoolean(a9.a.l, false);
    }

    public boolean e() {
        return this.a.optBoolean(a9.a.n, false);
    }
}
