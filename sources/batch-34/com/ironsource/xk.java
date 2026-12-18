package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class xk implements ps<JSONObject> {
    private final ps<String> a;

    public xk(ps<String> psVar) {
        wh.p.g(psVar, "serverResponse");
        this.a = psVar;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public JSONObject a() {
        return IronSourceVideoBridge.jsonObjectInit((String) this.a.a());
    }
}
