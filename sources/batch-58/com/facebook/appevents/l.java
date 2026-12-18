package com.facebook.appevents;

/* JADX INFO: compiled from: AppEventStore.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class l {
    public static final l a = new l();
    public static final String b = l.class.getName();

    public static final synchronized void a(AccessTokenAppIdPair accessTokenAppIdPair, y yVar) {
        if (g2.a.d(l.class)) {
            return;
        }
        try {
            wh.p.g(accessTokenAppIdPair, "accessTokenAppIdPair");
            wh.p.g(yVar, "appEvents");
            w1.g.b();
            PersistedEvents persistedEventsA = d.a();
            persistedEventsA.addEvents(accessTokenAppIdPair, yVar.d());
            d.b(persistedEventsA);
        } catch (Throwable th) {
            g2.a.b(th, l.class);
        }
    }

    public static final synchronized void b(c cVar) {
        if (g2.a.d(l.class)) {
            return;
        }
        try {
            wh.p.g(cVar, "eventsToPersist");
            w1.g.b();
            PersistedEvents persistedEventsA = d.a();
            for (AccessTokenAppIdPair accessTokenAppIdPair : cVar.f()) {
                y yVarC = cVar.c(accessTokenAppIdPair);
                if (yVarC == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                persistedEventsA.addEvents(accessTokenAppIdPair, yVarC.d());
            }
            d.b(persistedEventsA);
        } catch (Throwable th) {
            g2.a.b(th, l.class);
        }
    }
}
