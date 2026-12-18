package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class t2 implements q2 {
    public final void a(i2 i2Var) {
        wh.p.g(i2Var, "click");
        wh.p.f(u2.f(), "access$getTAG$p(...)");
        String str = i2Var.b;
        u2.b(u2.a, i2Var);
        j2 j2VarB = Db.b();
        j2VarB.getClass();
        wh.p.g(i2Var, "click");
        j2VarB.a("id = ?", new String[]{String.valueOf(i2Var.a)});
    }

    public final void a(i2 i2Var, c4 c4Var) {
        wh.p.g(i2Var, "click");
        wh.p.g(c4Var, "errorCode");
        wh.p.f(u2.f(), "access$getTAG$p(...)");
        String str = i2Var.b;
        if (i2Var.f == 0) {
            u2.a.a(i2Var, c4Var.name());
        }
        u2 u2Var = u2.a;
        u2.c(u2Var, i2Var);
        u2Var.h();
    }
}
