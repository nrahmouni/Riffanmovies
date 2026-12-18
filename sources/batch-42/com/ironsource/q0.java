package com.ironsource;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class q0 implements o0, o0.a {
    private final ReadWriteLock a;
    private final Map<String, n0> b;

    public q0() {
        this(null, 1, null);
    }

    public q0(ReadWriteLock readWriteLock) {
        wh.p.g(readWriteLock, "readWriteLock");
        this.a = readWriteLock;
        this.b = new LinkedHashMap();
    }

    public /* synthetic */ q0(ReadWriteLock readWriteLock, int i, wh.i iVar) {
        this((i & 1) != 0 ? new ReentrantReadWriteLock() : readWriteLock);
    }

    @Override // com.ironsource.o0
    public n0 a(String str) {
        wh.p.g(str, com.ironsource.sdk.controller.f.b.c);
        this.a.readLock().lock();
        try {
            return this.b.get(str);
        } finally {
            this.a.readLock().unlock();
        }
    }

    @Override // com.ironsource.o0
    public List<n0> a() {
        this.a.readLock().lock();
        List<n0> listB0 = jh.b0.B0(this.b.values());
        this.a.readLock().unlock();
        return listB0;
    }

    @Override // com.ironsource.o0.a
    public void a(l1 l1Var, String str) {
        wh.p.g(l1Var, "adStatus");
        wh.p.g(str, com.ironsource.sdk.controller.f.b.c);
        this.a.writeLock().lock();
        try {
            n0 n0Var = this.b.get(str);
            if (n0Var != null) {
                n0Var.a(l1Var);
                n0Var.a(System.currentTimeMillis() / 1000.0d);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    @Override // com.ironsource.o0.a
    public void a(n0 n0Var) {
        wh.p.g(n0Var, "adInfo");
        this.a.writeLock().lock();
        try {
            if (this.b.get(n0Var.c()) == null) {
                this.b.put(n0Var.c(), n0Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    @Override // com.ironsource.o0.a
    public void a(JSONObject jSONObject, l1 l1Var, String str) {
        wh.p.g(jSONObject, "json");
        wh.p.g(l1Var, "adStatus");
        wh.p.g(str, com.ironsource.sdk.controller.f.b.c);
        this.a.writeLock().lock();
        try {
            n0 n0Var = this.b.get(str);
            if (n0Var != null) {
                String strOptString = jSONObject.optString("bundleId");
                wh.p.f(strOptString, "bundleId");
                boolean z = true;
                if (strOptString.length() > 0) {
                    n0Var.a(strOptString);
                }
                String strOptString2 = jSONObject.optString(p0.a);
                wh.p.f(strOptString2, "dynamicDemandSourceId");
                if (strOptString2.length() <= 0) {
                    z = false;
                }
                if (z) {
                    n0Var.a(mg.b.a(strOptString2));
                }
                n0Var.a(l1Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }
}
