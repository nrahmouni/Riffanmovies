package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Ta implements s1 {
    public final /* synthetic */ Ya a;

    public final void a(C0026k c0026k, byte b) {
        wh.p.g(c0026k, "assetBatch");
        if (c0026k.c == null || c0026k.g.size() <= 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(com.ironsource.a9.h.H, ((C0025j) c0026k.g.get(0)).b);
            jSONObject.put(IronSourceConstants.EVENTS_ERROR_REASON, (int) ((C0025j) c0026k.g.get(0)).l);
        } catch (JSONException unused) {
        }
        String string = jSONObject.toString();
        wh.p.f(string, "toString(...)");
        String str = "sendSaveContentResult(\"saveContent_" + c0026k.f + "\", 'failed', \"" + fi.y.K(string, "\"", "\\\"", false, 4, null) + "\");";
        f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str2 = Ya.P0;
            ((g5) f5Var).b(str2, k6.a(str2, "access$getTAG$cp(...)", "Failure injection ", str));
        }
        this.a.a(c0026k.c, str);
    }

    public Ta(Ya ya) {
        this.a = ya;
    }

    public final void a(C0026k c0026k) {
        wh.p.g(c0026k, "assetBatch");
        if (c0026k.c == null || c0026k.g.size() <= 0) {
            return;
        }
        String str = "sendSaveContentResult(\"saveContent_" + c0026k.f + "\", 'success', \"" + ((C0025j) c0026k.g.get(0)).j + "\");";
        f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str2 = Ya.P0;
            ((g5) f5Var).a(str2, k6.a(str2, "access$getTAG$cp(...)", "Success injection ", str));
        }
        this.a.a(c0026k.c, str);
    }
}
