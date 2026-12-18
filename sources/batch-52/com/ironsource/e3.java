package com.ironsource;

import java.util.Calendar;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e3 {
    private final ht a;
    private final mg b;
    private final String c;
    private final long d;

    public e3(ht htVar, mg mgVar, String str) {
        wh.p.g(htVar, "recordType");
        wh.p.g(mgVar, "adProvider");
        wh.p.g(str, "adInstanceId");
        this.a = htVar;
        this.b = mgVar;
        this.c = str;
        this.d = Calendar.getInstance().getTimeInMillis() / ((long) 1000);
    }

    public final String a() {
        return this.c;
    }

    public final mg b() {
        return this.b;
    }

    public final Map<String, Object> c() {
        return kotlin.collections.a.k(new Pair[]{ih.i.a(bl.c, Integer.valueOf(this.b.b())), ih.i.a("ts", String.valueOf(this.d))});
    }

    public final Map<String, Object> d() {
        return kotlin.collections.a.k(new Pair[]{ih.i.a(bl.b, this.c), ih.i.a(bl.c, Integer.valueOf(this.b.b())), ih.i.a("ts", String.valueOf(this.d)), ih.i.a(bl.e, Integer.valueOf(this.a.ordinal()))});
    }

    public final ht e() {
        return this.a;
    }

    public final long f() {
        return this.d;
    }
}
