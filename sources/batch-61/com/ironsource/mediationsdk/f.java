package com.ironsource.mediationsdk;

import android.content.Context;
import com.ironsource.g5;
import com.ironsource.n5;
import com.ironsource.q4;
import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f implements g {
    private final n5 a;
    private final String b;

    public f(n5 n5Var, String str) {
        wh.p.g(n5Var, "settings");
        wh.p.g(str, "sessionId");
        this.a = n5Var;
        this.b = str;
    }

    private final JSONObject a(Context context, i iVar) throws JSONException {
        JSONObject jSONObjectA = d.b().a(iVar);
        wh.p.f(jSONObjectA, "getInstance().enrichToke…low(auctionRequestParams)");
        return jSONObjectA;
    }

    @Override // com.ironsource.mediationsdk.g
    public e.a a(Context context, i iVar, q4 q4Var) throws JSONException {
        wh.p.g(context, "context");
        wh.p.g(iVar, "auctionRequestParams");
        wh.p.g(q4Var, "auctionListener");
        JSONObject jSONObjectA = a(context, iVar);
        String strA = this.a.a(iVar.s());
        return iVar.s() ? new g5(q4Var, new URL(strA), jSONObjectA, iVar.t(), this.a) : new e.a(q4Var, new URL(strA), jSONObjectA, iVar.t(), this.a);
    }

    @Override // com.ironsource.mediationsdk.g
    public boolean a() {
        return this.a.g() > 0;
    }

    @Override // com.ironsource.mediationsdk.g
    public boolean b() {
        return this.a.n();
    }
}
