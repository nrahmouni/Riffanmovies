package com.ironsource;

import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class g5 extends com.ironsource.mediationsdk.e.a {
    public g5(q4 q4Var, URL url, JSONObject jSONObject, boolean z, n5 n5Var) {
        super(q4Var, url, jSONObject, z, n5Var);
    }

    public void a(boolean z, q4 q4Var, long j) {
        try {
            if (z) {
                ((z4) q4Var).a(((com.ironsource.mediationsdk.e.a) this).b, ((com.ironsource.mediationsdk.e.a) this).f + 1, j, ((com.ironsource.mediationsdk.e.a) this).j, ((com.ironsource.mediationsdk.e.a) this).i);
            } else {
                q4Var.a(((com.ironsource.mediationsdk.e.a) this).c, ((com.ironsource.mediationsdk.e.a) this).d, ((com.ironsource.mediationsdk.e.a) this).f + 1, ((com.ironsource.mediationsdk.e.a) this).g, j);
            }
        } catch (Exception e) {
            n9.d().a(e);
            q4Var.a(c9.f, e.getMessage(), ((com.ironsource.mediationsdk.e.a) this).f + 1, ((com.ironsource.mediationsdk.e.a) this).g, j);
        }
    }
}
