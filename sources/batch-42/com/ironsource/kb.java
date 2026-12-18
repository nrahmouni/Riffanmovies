package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class kb implements pm<String, com.ironsource.mediationsdk.d.a> {
    @Override // com.ironsource.pm
    public com.ironsource.mediationsdk.d.a a(String str) throws JSONException {
        wh.p.g(str, "input");
        com.ironsource.mediationsdk.d.a aVarA = com.ironsource.mediationsdk.d.b().a(IronSourceVideoBridge.jsonObjectInit(str));
        wh.p.f(aVarA, "getInstance().getAuction…sponse(JSONObject(input))");
        return aVarA;
    }
}
