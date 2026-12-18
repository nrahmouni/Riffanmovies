package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class r2 extends Lambda implements vh.l {
    public static final r2 a = new r2();

    public r2() {
        super(1);
    }

    public final Object invoke(Object obj) {
        b2 b2Var = (b2) obj;
        wh.p.g(b2Var, "event");
        int i = b2Var.a;
        if (i == 1 || i == 2) {
            wh.p.f(u2.f(), "access$getTAG$p(...)");
            u2.e().set(false);
        } else if (i != 10) {
            if (i != 11) {
                wh.p.f(u2.f(), "access$getTAG$p(...)");
            } else if (!Boolean.parseBoolean(b2Var.b)) {
                u2.a.h();
            }
        } else if (wh.p.b("available", b2Var.b)) {
            u2.a.h();
        }
        return ih.s.a;
    }
}
