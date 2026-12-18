package com.ironsource;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class pt implements ii {
    private final f8 a;
    private ConcurrentHashMap<String, Integer> b;
    private ConcurrentHashMap<String, Long> c;

    public pt(f8 f8Var) {
        wh.p.g(f8Var, "storage");
        this.a = f8Var;
        this.b = new ConcurrentHashMap<>();
        this.c = new ConcurrentHashMap<>();
    }

    @Override // com.ironsource.ii
    public int a(String str) {
        wh.p.g(str, "identifier");
        Integer num = this.b.get(str);
        if (num != null) {
            return num.intValue();
        }
        Integer numC = this.a.c(str);
        if (numC == null) {
            this.b.put(str, 0);
            return 0;
        }
        int iIntValue = numC.intValue();
        this.b.put(str, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // com.ironsource.ii
    public void a(int i, String str) {
        wh.p.g(str, "identifier");
        this.b.put(str, Integer.valueOf(i));
        this.a.a(str, i);
    }

    @Override // com.ironsource.ii
    public void a(long j, String str) {
        wh.p.g(str, "identifier");
        this.c.put(str, Long.valueOf(j));
        this.a.a(str, j);
    }

    @Override // com.ironsource.ii
    public Long b(String str) {
        wh.p.g(str, "identifier");
        Long l = this.c.get(str);
        if (l != null) {
            return l;
        }
        Long lA = this.a.a(str);
        if (lA == null) {
            return null;
        }
        long jLongValue = lA.longValue();
        this.c.put(str, Long.valueOf(jLongValue));
        return Long.valueOf(jLongValue);
    }
}
