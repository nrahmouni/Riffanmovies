package com.ironsource;

import kotlin.Result;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j5 implements k5 {
    private final String a;
    private final cq b;

    public j5(String str, cq cqVar) {
        wh.p.g(str, "encryptedAuctionResponse");
        wh.p.g(cqVar, "providerName");
        this.a = str;
        this.b = cqVar;
    }

    @Override // com.ironsource.k5
    public Object a() {
        Object obj;
        String strC = jb.b().c();
        wh.p.f(strC, "getInstance().mediationKey");
        xk xkVar = new xk(new fa(this.a, strC));
        try {
            Result.a aVar = Result.Companion;
            obj = Result.constructor-impl(xkVar.b());
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 == null) {
            return h5.h.a((JSONObject) obj, this.b.value());
        }
        n9.d().a(th2);
        return th2 instanceof IllegalArgumentException ? Result.constructor-impl(kotlin.c.a(new ug(tb.a.d()))) : Result.constructor-impl(kotlin.c.a(new ug(tb.a.h())));
    }
}
