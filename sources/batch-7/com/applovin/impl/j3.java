package com.applovin.impl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j3 {
    private static final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashMap f38c = new HashMap();
    private static final HashMap d = new HashMap();
    private final com.applovin.impl.sdk.k a;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long a(Long l, Long l2) {
        return l;
    }

    private void b(h3 h3Var, i3 i3Var, h3.a aVar) {
        HashMap map;
        if (a(h3Var, i3Var, aVar)) {
            String strB = i3Var.b();
            HashMap mapA = a(i3Var.a());
            synchronized (mapA) {
                if (mapA.containsKey(strB)) {
                    map = (HashMap) mapA.get(strB);
                } else {
                    HashMap map2 = new HashMap();
                    mapA.put(strB, map2);
                    map = map2;
                }
                map.put(h3Var, aVar.a(map.get(h3Var)));
            }
        }
    }

    public void a(h3 h3Var, i3 i3Var) {
        b(h3Var, i3Var, new aa());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long a(Long l) {
        return Long.valueOf(l != null ? 1 + l.longValue() : 1L);
    }

    public j3(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
    }

    public void a(h3 h3Var, i3 i3Var, Long l) {
        b(h3Var, i3Var, new ba(l));
    }

    public Map a(h3 h3Var, i3.a aVar) {
        HashMap mapA = a(aVar);
        HashMap map = new HashMap();
        synchronized (mapA) {
            for (String str : mapA.keySet()) {
                map.put(str, ((HashMap) mapA.get(str)).get(h3Var));
            }
        }
        return map;
    }

    private HashMap a(i3.a aVar) {
        if (aVar == i3.a.AD_UNIT_ID) {
            return b;
        }
        if (aVar == i3.a.AD_FORMAT) {
            return f38c;
        }
        return d;
    }

    private boolean a(h3 h3Var, i3 i3Var, h3.a aVar) {
        if (h3Var == null) {
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().b("MediationStatsManager", "Failed to update stat, no stat provided");
            }
            return false;
        }
        if (i3Var == null) {
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().b("MediationStatsManager", "Failed to update stat, no dimension key provided");
            }
            return false;
        }
        if (aVar != null) {
            return true;
        }
        this.a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.a.O().b("MediationStatsManager", "Failed to update stat, no stat updater provided");
        }
        return false;
    }
}
