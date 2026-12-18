package com.ironsource;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class oa implements jf, jf.a {
    private final ConcurrentHashMap<String, la> a = new ConcurrentHashMap<>();

    @Override // com.ironsource.jf
    public k8 a(String str) {
        wh.p.g(str, "identifier");
        la laVar = this.a.get(str);
        return (laVar == null || laVar.a()) ? new k8(false, null, 2, null) : new k8(true, m8.Delivery);
    }

    @Override // com.ironsource.jf.a
    public Object a(String str, m8 m8Var, hf hfVar) {
        Object objA;
        wh.p.g(str, "identifier");
        wh.p.g(m8Var, "cappingType");
        wh.p.g(hfVar, "cappingConfig");
        Object objA2 = hfVar.a();
        if (!Result.isSuccess-impl(objA2)) {
            Throwable th = Result.exceptionOrNull-impl(objA2);
            if (th != null) {
                objA = kotlin.c.a(th);
            }
            return Result.constructor-impl(objA);
        }
        la laVar = (la) objA2;
        if (laVar != null) {
            this.a.put(str, laVar);
        }
        objA = ih.s.a;
        return Result.constructor-impl(objA);
    }

    @Override // com.ironsource.jf.a
    public void b(String str) {
        wh.p.g(str, "identifier");
    }
}
