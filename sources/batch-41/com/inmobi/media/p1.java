package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class p1 extends Lambda implements vh.l {
    public static final p1 a = new p1();

    public p1() {
        super(1);
    }

    public final Object invoke(Object obj) {
        b2 b2Var = (b2) obj;
        wh.p.g(b2Var, "event");
        int i = b2Var.a;
        if (i == 1 || i == 2) {
            r1 r1Var = r1.a;
            wh.p.f("r1", "access$getTAG$p(...)");
            r1.m.set(false);
        } else if (i != 10) {
            r1 r1Var2 = r1.a;
            wh.p.f("r1", "access$getTAG$p(...)");
        } else if (wh.p.b("available", b2Var.b)) {
            r1 r1Var3 = r1.a;
            if (!r1.j.get()) {
                r1Var3.c();
            }
        } else {
            r1.d();
        }
        return ih.s.a;
    }
}
