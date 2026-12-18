package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class n5 {
    public static final ih.h a;
    public static String b;
    public static final String c;

    public static void a() {
        b = null;
        e6 e6Var = (e6) a.getValue();
        if (e6Var != null) {
            e6Var.a("cip");
        }
        wh.p.d(c);
    }

    static {
        ih.h hVarB = kotlin.b.b(m5.a);
        a = hVarB;
        String simpleName = n5.class.getSimpleName();
        c = simpleName;
        wh.p.d(simpleName);
        e6 e6Var = (e6) hVarB.getValue();
        String string = null;
        if (e6Var != null) {
            wh.p.g("cip", "key");
            string = e6Var.a.getString("cip", null);
        }
        b = string;
    }
}
