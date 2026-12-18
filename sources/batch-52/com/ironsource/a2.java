package com.ironsource;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a2 extends cc {
    private final m1 a;
    private final e1 b;
    private final String c;

    public a2(m1 m1Var, e1 e1Var, String str) {
        wh.p.g(m1Var, "adTools");
        wh.p.g(e1Var, "adProperties");
        this.a = m1Var;
        this.b = e1Var;
        this.c = str;
    }

    public /* synthetic */ a2(m1 m1Var, e1 e1Var, String str, int i, wh.i iVar) {
        this(m1Var, e1Var, (i & 4) != 0 ? null : str);
    }

    @Override // com.ironsource.b2
    public Map<String, Object> a(z1 z1Var) {
        Map<String, Object> mapA = a(this.b);
        mapA.put("provider", "Mediation");
        mapA.put("sessionDepth", Integer.valueOf(this.a.f()));
        String str = this.c;
        if (str != null) {
            mapA.put("mediationLoadStrategy", str);
        }
        return mapA;
    }
}
