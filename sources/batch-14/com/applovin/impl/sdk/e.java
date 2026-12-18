package com.applovin.impl.sdk;

import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class e {
    private final k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f198b;
    private final Map d = new HashMap();
    private final Map e = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f199c = new Object();

    public void a(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f199c) {
            d(appLovinAdImpl.getAdZone()).a(appLovinAdImpl);
            if (o.a()) {
                this.f198b.a("AdPreloadManager", "Ad enqueued: " + appLovinAdImpl);
            }
        }
    }

    public void b(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f199c) {
            c(appLovinAdImpl.getAdZone()).b(appLovinAdImpl);
        }
    }

    private q c(com.applovin.impl.t tVar) {
        synchronized (this.f199c) {
            q qVarB = b(tVar);
            if (qVarB.b() > 0) {
                return qVarB;
            }
            return d(tVar);
        }
    }

    private q d(com.applovin.impl.t tVar) {
        q qVar;
        synchronized (this.f199c) {
            qVar = (q) this.d.get(tVar);
            if (qVar == null) {
                qVar = new q();
                this.d.put(tVar, qVar);
            }
        }
        return qVar;
    }

    public AppLovinAdImpl e(com.applovin.impl.t tVar) {
        com.applovin.impl.sdk.ad.c cVar;
        synchronized (this.f199c) {
            q qVarD = d(tVar);
            if (qVarD.b() > 0) {
                b(tVar).a(qVarD.a());
                cVar = new com.applovin.impl.sdk.ad.c(tVar, this.a);
            } else {
                cVar = null;
            }
        }
        if (cVar != null) {
            if (o.a()) {
                this.f198b.a("AdPreloadManager", "Retrieved ad of zone " + tVar + "...");
            }
        } else if (o.a()) {
            this.f198b.a("AdPreloadManager", "Unable to retrieve ad of zone " + tVar + "...");
        }
        return cVar;
    }

    public AppLovinAdBase f(com.applovin.impl.t tVar) {
        AppLovinAdImpl appLovinAdImplD;
        synchronized (this.f199c) {
            appLovinAdImplD = c(tVar).d();
        }
        return appLovinAdImplD;
    }

    public e(k kVar) {
        this.a = kVar;
        this.f198b = kVar.O();
        for (com.applovin.impl.t tVar : com.applovin.impl.t.a()) {
            this.d.put(tVar, new q());
            this.e.put(tVar, new q());
        }
    }

    private q b(com.applovin.impl.t tVar) {
        q qVar;
        synchronized (this.f199c) {
            qVar = (q) this.e.get(tVar);
            if (qVar == null) {
                qVar = new q();
                this.e.put(tVar, qVar);
            }
        }
        return qVar;
    }

    public AppLovinAdImpl a(com.applovin.impl.t tVar) {
        AppLovinAdImpl appLovinAdImplA;
        synchronized (this.f199c) {
            appLovinAdImplA = c(tVar).a();
        }
        return appLovinAdImplA;
    }
}
