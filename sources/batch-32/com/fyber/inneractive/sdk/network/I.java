package com.fyber.inneractive.sdk.network;

import android.os.Process;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class I implements Runnable {
    public final /* synthetic */ L a;

    public I(L l) {
        this.a = l;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005f */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        U u;
        boolean z;
        a aVarG;
        O oA;
        Throwable th;
        Exception e;
        P p;
        L l = this.a;
        l.getClass();
        Process.setThreadPriority(10);
        while (l.b) {
            O o = null;
            try {
                u = (U) l.a.take();
            } catch (InterruptedException unused) {
                if (!l.b) {
                    Thread.currentThread().interrupt();
                }
                u = null;
            }
            if (u != null && !u.a) {
                i0 i0Var = i0.RUNNING;
                u.f = i0Var;
                if (i0Var == i0.QUEUED_FOR_RETRY && (p = u.d) != null) {
                    p.a("sdkRequestEndedButWillBeRetried");
                }
                if (u.o) {
                    Boolean boolC = ((com.fyber.inneractive.sdk.config.global.features.l) IAConfigManager.O.M.a(com.fyber.inneractive.sdk.config.global.features.l.class)).c("should_manage_request_watchdog");
                    if (boolC != null ? boolC.booleanValue() : true) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                boolean z2 = z || u.t();
                IAlog.a("%s : NetworkExecutorImpl : should enabled watchdog : %s", new Object[]{IAlog.a(l), Boolean.valueOf(z2)});
                if (z2) {
                    j0 j0Var = l.f;
                    Thread threadCurrentThread = Thread.currentThread();
                    j0Var.getClass();
                    IAlog.a("%s : NetworkRequestWatchdog : register request: %s", new Object[]{IAlog.a(j0Var), u.g});
                    int iQ = u.q();
                    l0 l0VarN = u.n();
                    n0 n0Var = new n0(u, threadCurrentThread, l0VarN.a + l0VarN.b + iQ);
                    j0Var.a.putIfAbsent(u.g, n0Var);
                    com.fyber.inneractive.sdk.util.r.b.postDelayed(n0Var.d, n0Var.c);
                }
                try {
                    if (u.a || u.f() == null) {
                        aVarG = null;
                    } else {
                        aVarG = u.g();
                    }
                } catch (Exception e2) {
                    IAlog.a("failed fetching cache data", e2, new Object[0]);
                    if (!u.a) {
                        u.a(null, e2, true);
                    }
                }
                if (aVarG != null && aVarG.b != null && !u.a) {
                    u.a(aVarG.b, null, true);
                }
                try {
                    l lVarA = l.a(u, aVarG);
                    oA = l.a(u, lVarA);
                    try {
                        try {
                            L.a(u, lVarA, oA);
                            L.a(u, oA);
                            L.a(u);
                            l.c(u);
                        } catch (Throwable th2) {
                            th = th2;
                            L.a(u, oA);
                            L.a(u);
                            l.c(u);
                            throw th;
                        }
                    } catch (t0 unused2) {
                        o = oA;
                        oA = o;
                        L.a(u, oA);
                        L.a(u);
                        l.c(u);
                    } catch (Exception e3) {
                        e = e3;
                        if (!u.a) {
                            u.a(null, e, false);
                        }
                        L.a(u, oA);
                        L.a(u);
                        l.c(u);
                    }
                } catch (t0 unused3) {
                } catch (Exception e4) {
                    e = e4;
                    oA = null;
                } catch (Throwable th3) {
                    oA = null;
                    th = th3;
                }
            }
        }
    }
}
