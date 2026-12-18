package com.ironsource;

import com.ironsource.mediationsdk.config.VersionInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class l9 implements Thread.UncaughtExceptionHandler {
    private Thread.UncaughtExceptionHandler a;

    public l9(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        m9 m9Var = new m9(th);
        if (m9Var.d()) {
            new ic(m9Var.b(), VersionInfo.MAVEN_GROUP + System.currentTimeMillis(), og.i).a();
        }
        this.a.uncaughtException(thread, th);
    }
}
