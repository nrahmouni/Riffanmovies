package com.applovin.impl.mediation;

import com.applovin.impl.t2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f145a;
    private final com.applovin.impl.sdk.o b;
    private final a c;
    private com.applovin.impl.c0 d;

    public interface a {
        void b(t2 t2Var);
    }

    public void a(final t2 t2Var, long j) {
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("AdHiddenCallbackTimeoutManager", "Scheduling in " + j + "ms...");
        }
        this.d = com.applovin.impl.c0.a(j, this.f145a, new Runnable() { // from class: com.applovin.impl.mediation.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f165a.a(t2Var);
            }
        });
    }

    public c(com.applovin.impl.sdk.k kVar, a aVar) {
        this.f145a = kVar;
        this.b = kVar.O();
        this.c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(t2 t2Var) {
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("AdHiddenCallbackTimeoutManager", "Timing out...");
        }
        this.c.b(t2Var);
    }

    public void a() {
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("AdHiddenCallbackTimeoutManager", "Cancelling timeout");
        }
        com.applovin.impl.c0 c0Var = this.d;
        if (c0Var != null) {
            c0Var.a();
            this.d = null;
        }
    }
}
