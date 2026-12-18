package com.ironsource;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class dp implements jf, jf.a {
    private final p9 a;
    private final cg b;
    private final Map<String, cp> c;

    public dp(p9 p9Var, cg cgVar) {
        wh.p.g(p9Var, "currentTimeProvider");
        wh.p.g(cgVar, "repository");
        this.a = p9Var;
        this.b = cgVar;
        this.c = new LinkedHashMap();
    }

    private final boolean a(cp cpVar, String str) {
        Long lA = this.b.a(str);
        if (lA == null) {
            return false;
        }
        lA.longValue();
        return this.a.a() - lA.longValue() < cpVar.a();
    }

    public k8 a(String str) {
        wh.p.g(str, "identifier");
        cp cpVar = this.c.get(str);
        if (cpVar != null && a(cpVar, str)) {
            return new k8(true, m8.a);
        }
        return new k8(false, null, 2, null);
    }

    public Object a(String str, m8 m8Var, hf hfVar) {
        Object objA;
        wh.p.g(str, "identifier");
        wh.p.g(m8Var, "cappingType");
        wh.p.g(hfVar, "cappingConfig");
        Object objB = hfVar.b();
        if (!Result.isSuccess-impl(objB)) {
            Throwable th = Result.exceptionOrNull-impl(objB);
            if (th != null) {
                objA = kotlin.c.a(th);
            }
            return Result.constructor-impl(objA);
        }
        cp cpVar = (cp) objB;
        if (cpVar != null) {
            this.c.put(str, cpVar);
        }
        objA = ih.s.a;
        return Result.constructor-impl(objA);
    }

    public final Map<String, cp> a() {
        return this.c;
    }

    public void b(String str) {
        wh.p.g(str, "identifier");
        if (this.c.get(str) == null) {
            return;
        }
        this.b.a(this.a.a(), str);
    }
}
