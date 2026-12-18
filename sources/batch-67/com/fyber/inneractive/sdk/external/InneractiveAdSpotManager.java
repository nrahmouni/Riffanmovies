package com.fyber.inneractive.sdk.external;

import com.fyber.inneractive.sdk.flow.F;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class InneractiveAdSpotManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f117a = new ConcurrentHashMap();

    public static InneractiveAdSpotManager get() {
        return e.a;
    }

    public void bindSpot(InneractiveAdSpot inneractiveAdSpot) {
        this.f117a.put(inneractiveAdSpot.getLocalUniqueId(), inneractiveAdSpot);
    }

    public InneractiveAdSpot createSpot() {
        F f = new F();
        this.f117a.put(f.a, f);
        return f;
    }

    public InneractiveAdSpot getSpot(String str) {
        return (InneractiveAdSpot) this.f117a.get(str);
    }

    public void removeSpot(InneractiveAdSpot inneractiveAdSpot) {
        ConcurrentHashMap concurrentHashMap = this.f117a;
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(inneractiveAdSpot.getLocalUniqueId());
        }
    }

    public static void destroy() {
        ConcurrentHashMap concurrentHashMap = get().f117a;
        Iterator it = concurrentHashMap.keySet().iterator();
        while (it.hasNext()) {
            InneractiveAdSpot inneractiveAdSpot = (InneractiveAdSpot) concurrentHashMap.get((String) it.next());
            if (inneractiveAdSpot != null) {
                inneractiveAdSpot.destroy();
            }
        }
        concurrentHashMap.clear();
    }
}
