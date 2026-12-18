package com.ironsource;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class oi {
    private final c2 a;

    public oi(c2 c2Var) {
        this.a = c2Var;
    }

    public void a() {
        this.a.a(z1.b, null);
    }

    public void a(int i, String str) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(i));
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.c, map);
    }

    public void a(long j) {
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(j));
        this.a.a(z1.d, map);
    }

    public void a(String str, String str2) {
        HashMap map = new HashMap();
        map.put("ext1", str + "|" + str2);
        this.a.a(z1.a, map);
    }
}
