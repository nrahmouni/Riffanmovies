package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.util.c0;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class S implements T {
    public String a;
    public String b;
    public L c;
    public O d;
    public P e;
    public U f;
    public V g;

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        c0.a(jSONObject, "id", this.a);
        c0.a(jSONObject, InneractiveFullscreenAdActivity.EXTRA_KEY_SPOT_ID, this.b);
        c0.a(jSONObject, "display", this.c);
        c0.a(jSONObject, "monitor", this.d);
        c0.a(jSONObject, "native", this.e);
        c0.a(jSONObject, "video", this.f);
        c0.a(jSONObject, "viewability", this.g);
        return jSONObject.toString();
    }
}
