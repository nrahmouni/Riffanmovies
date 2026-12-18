package com.ironsource;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class bu {
    public static final bu a = new bu();
    private static final ih.h b = kotlin.b.b(a.a);

    public static final class a extends Lambda implements vh.a<mr> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final mr invoke() {
            return new mr(16, null, null, 6, null);
        }
    }

    private bu() {
    }

    private final mr a() {
        return (mr) b.getValue();
    }

    public static /* synthetic */ void a(bu buVar, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        buVar.a(runnable, j);
    }

    public final void a(Runnable runnable) {
        wh.p.g(runnable, b9.i);
        a(this, runnable, 0L, 2, null);
    }

    public final void a(Runnable runnable, long j) {
        wh.p.g(runnable, b9.i);
        a().schedule(runnable, j, TimeUnit.MILLISECONDS);
    }
}
