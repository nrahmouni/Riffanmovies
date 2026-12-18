package com.ironsource;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ep implements cg {
    private final f8 a;
    private ConcurrentHashMap<String, Long> b;

    public ep(f8 f8Var) {
        wh.p.g(f8Var, "storage");
        this.a = f8Var;
        this.b = new ConcurrentHashMap<>();
    }

    public Long a(String str) {
        wh.p.g(str, "identifier");
        Long l = this.b.get(str);
        if (l != null) {
            return l;
        }
        Long lB = this.a.b(str);
        if (lB == null) {
            return null;
        }
        long jLongValue = lB.longValue();
        this.b.put(str, Long.valueOf(jLongValue));
        return Long.valueOf(jLongValue);
    }

    public void a(long j, String str) {
        wh.p.g(str, "identifier");
        this.b.put(str, Long.valueOf(j));
        this.a.b(str, j);
    }
}
