package com.facebook.appevents;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: AppEventCollection.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c {
    public final HashMap<AccessTokenAppIdPair, y> a = new HashMap<>();

    public final synchronized void a(AccessTokenAppIdPair accessTokenAppIdPair, AppEvent appEvent) {
        wh.p.g(accessTokenAppIdPair, "accessTokenAppIdPair");
        wh.p.g(appEvent, "appEvent");
        y yVarE = e(accessTokenAppIdPair);
        if (yVarE != null) {
            yVarE.a(appEvent);
        }
    }

    public final synchronized void b(PersistedEvents persistedEvents) {
        if (persistedEvents == null) {
            return;
        }
        for (Map.Entry entry : persistedEvents.entrySet()) {
            y yVarE = e((AccessTokenAppIdPair) entry.getKey());
            if (yVarE != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    yVarE.a((AppEvent) it.next());
                }
            }
        }
    }

    public final synchronized y c(AccessTokenAppIdPair accessTokenAppIdPair) {
        wh.p.g(accessTokenAppIdPair, "accessTokenAppIdPair");
        return this.a.get(accessTokenAppIdPair);
    }

    public final synchronized int d() {
        int iC;
        iC = 0;
        Iterator<y> it = this.a.values().iterator();
        while (it.hasNext()) {
            iC += it.next().c();
        }
        return iC;
    }

    public final synchronized y e(AccessTokenAppIdPair accessTokenAppIdPair) {
        Context contextL;
        com.facebook.internal.b bVarE;
        y yVar = this.a.get(accessTokenAppIdPair);
        if (yVar == null && (bVarE = com.facebook.internal.b.f.e((contextL = o1.t.l()))) != null) {
            yVar = new y(bVarE, AppEventsLogger.b.c(contextL));
        }
        if (yVar == null) {
            return null;
        }
        this.a.put(accessTokenAppIdPair, yVar);
        return yVar;
    }

    public final synchronized Set<AccessTokenAppIdPair> f() {
        Set<AccessTokenAppIdPair> setKeySet;
        setKeySet = this.a.keySet();
        wh.p.f(setKeySet, "stateMap.keys");
        return setKeySet;
    }
}
