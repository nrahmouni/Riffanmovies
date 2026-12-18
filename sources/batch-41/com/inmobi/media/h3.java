package com.inmobi.media;

import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class h3 extends x5 {
    public final StackTraceElement[] g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(Thread thread, Throwable th) {
        super("crashReporting", "CrashEvent", Xc.a(thread, th));
        wh.p.g(thread, "thread");
        wh.p.g(th, "error");
        StackTraceElement[] stackTrace = th.getStackTrace();
        wh.p.f(stackTrace, "getStackTrace(...)");
        this.g = stackTrace;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h3(String str) {
        String string = UUID.randomUUID().toString();
        wh.p.f(string, "toString(...)");
        wh.p.g("crashReporting", "component");
        wh.p.g("CatchEvent", "eventType");
        wh.p.g(string, "eventId");
        super(string, "crashReporting", "CatchEvent", str);
    }
}
