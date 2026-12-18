package com.inmobi.media;

import kotlin.LazyThreadSafetyMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class Db {
    public static final ih.h a;
    public static final ih.h b;
    public static final ih.h c;
    public static final ih.h d;
    public static final ih.h e;
    public static final ih.h f;
    public static final ih.h g;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        a = kotlin.b.a(lazyThreadSafetyMode, wb.a);
        b = kotlin.b.a(lazyThreadSafetyMode, xb.a);
        c = kotlin.b.a(lazyThreadSafetyMode, yb.a);
        d = kotlin.b.a(lazyThreadSafetyMode, zb.a);
        e = kotlin.b.a(lazyThreadSafetyMode, Ab.a);
        f = kotlin.b.a(lazyThreadSafetyMode, Cb.a);
        g = kotlin.b.a(lazyThreadSafetyMode, Bb.a);
    }

    public static k1 a() {
        return (k1) b.getValue();
    }

    public static j2 b() {
        return (j2) c.getValue();
    }

    public static v5 c() {
        return (v5) e.getValue();
    }

    public static A6 d() {
        return (A6) g.getValue();
    }

    public static oc e() {
        return (oc) f.getValue();
    }
}
