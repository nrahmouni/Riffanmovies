package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g3 extends z3 implements Thread.UncaughtExceptionHandler {
    public final Thread.UncaughtExceptionHandler b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, A3 a3) {
        super(a3);
        wh.p.g(a3, "listener");
        this.b = uncaughtExceptionHandler;
    }

    public final void b() {
        Thread.setDefaultUncaughtExceptionHandler(this.b);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        wh.p.g(thread, "t");
        wh.p.g(th, "e");
        ((z3) this).a.a(new h3(thread, th));
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    public final void a() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }
}
