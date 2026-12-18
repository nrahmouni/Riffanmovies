package com.ironsource;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class fs {
    private static Boolean b;
    public static final fs a = new fs();
    private static es c = es.a;

    private fs() {
    }

    public final synchronized es a() {
        return c;
    }

    public final synchronized void a(es esVar) {
        wh.p.g(esVar, "<set-?>");
        c = esVar;
    }

    public final void a(boolean z) {
        b = Boolean.valueOf(z);
    }

    public final es b() {
        Boolean bool = b;
        if (bool == null ? true : wh.p.b(bool, Boolean.FALSE)) {
            return es.a;
        }
        if (wh.p.b(bool, Boolean.TRUE)) {
            return c;
        }
        throw new NoWhenBranchMatchedException();
    }
}
