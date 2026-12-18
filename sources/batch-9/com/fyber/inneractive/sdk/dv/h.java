package com.fyber.inneractive.sdk.dv;

import com.fyber.inneractive.sdk.config.S;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h extends com.fyber.inneractive.sdk.response.b {
    public final void a(String str, S s) {
        try {
            ((i) ((com.fyber.inneractive.sdk.response.b) this).a).N = new JSONObject(str).getString("adm");
        } catch (JSONException e) {
            com.fyber.inneractive.sdk.dv.handler.e.a(s != null ? s.b : null, com.fyber.inneractive.sdk.dv.enums.a.Parse, null, null, e.getLocalizedMessage());
        }
    }

    public final com.fyber.inneractive.sdk.response.e a() {
        return new i();
    }
}
