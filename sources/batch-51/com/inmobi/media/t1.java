package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class t1 extends Lambda implements vh.l {
    public final /* synthetic */ u1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(u1 u1Var) {
        super(1);
        this.a = u1Var;
    }

    public final Object invoke(Object obj) {
        m9 m9Var = (m9) obj;
        wh.p.g(m9Var, "response");
        if (m9Var.b()) {
            f5 f5Var = this.a.a.a.d;
            if (f5Var != null) {
                String str = Y5.a;
                wh.p.f(str, "access$getTAG$p(...)");
                ((g5) f5Var).b(str, "asyncPing Failed");
            }
        } else {
            f5 f5Var2 = this.a.a.a.d;
            if (f5Var2 != null) {
                String str2 = Y5.a;
                wh.p.f(str2, "access$getTAG$p(...)");
                ((g5) f5Var2).a(str2, "asyncPing Successful");
            }
        }
        return ih.s.a;
    }
}
