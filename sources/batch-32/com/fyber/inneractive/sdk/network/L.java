package com.fyber.inneractive.sdk.network;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class L implements F {
    public static final H g = new H();
    public final PriorityBlockingQueue a = new PriorityBlockingQueue(100, new K());
    public volatile boolean b = false;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final ThreadPoolExecutor d = new ThreadPoolExecutor(6, 6, 1000L, TimeUnit.SECONDS, new LinkedBlockingQueue(100), g);
    public final I e = new I(this);
    public final j0 f = new j0();

    public static void a(U u, l lVar, O o) {
        try {
            if (u.a || u.f() == null || o == null || lVar == null || lVar.a != 200) {
                return;
            }
            u.a(o, u.f(), lVar.e);
        } catch (Exception e) {
            IAlog.a("Failed cache network response data", e, new Object[0]);
        }
    }

    public final void b(U u) {
        P p;
        if (!this.a.offer(u)) {
            IAlog.a("Request queue is full! current request is dropped! %s", new Object[]{u.p()});
            return;
        }
        i0 i0Var = i0.QUEUED;
        u.f = i0Var;
        if (i0Var != i0.QUEUED_FOR_RETRY || (p = u.d) == null) {
            return;
        }
        p.a("sdkRequestEndedButWillBeRetried");
    }

    public final void c(U u) {
        j0 j0Var = this.f;
        j0Var.getClass();
        String str = u.g;
        IAlog.a("%s : NetworkRequestWatchdog : finalize request: %s", new Object[]{IAlog.a(j0Var), str});
        n0 n0Var = (n0) j0Var.a.get(str);
        if (n0Var != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(n0Var.d);
        }
        j0Var.a.remove(str);
    }

    public final boolean d(U u) {
        if (!u.s()) {
            return false;
        }
        u.f = i0.QUEUED_FOR_RETRY;
        P p = u.d;
        if (p != null) {
            p.a("sdkRequestEndedButWillBeRetried");
        }
        long jE = u.e();
        IAlog.e("retryNetworkRequest queue up in main thread - %s with delay of %d", new Object[]{u.getClass().getName(), Long.valueOf(jE)});
        this.c.postDelayed(new J(this, u), jE);
        return true;
    }

    public static void a(U u, O o) {
        try {
            if (u.a || o == null) {
                return;
            }
            u.a(o.a, null, false);
        } catch (Exception e) {
            IAlog.a("failed notifying the listener request complete", e, new Object[0]);
            if (u.a) {
                return;
            }
            u.a(null, e, false);
        }
    }

    public final O a(U u, l lVar) throws Exception {
        O oA = null;
        if (lVar != null) {
            try {
                if (!u.a) {
                    int i = lVar.a;
                    if (i == 200 || (i >= 300 && i < 304)) {
                        oA = u.a(lVar, lVar.d, i);
                    } else if (i == 304) {
                        u.a(null, new g(), false);
                    } else {
                        u.a(null, new k0(lVar.b, lVar.a), false);
                    }
                }
            } catch (t0 e) {
                IAlog.a("failed parsing network request but will retry", e, new Object[0]);
                if (d(u)) {
                    throw e;
                }
                throw new s0(e);
            } catch (Exception e2) {
                IAlog.a("failed parsing network request", e2, new Object[0]);
                throw e2;
            }
        }
        return oA;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x002f */
    /* JADX WARN: Code duplicated, block: B:24:0x0035 */
    public final l a(U u, a aVar) throws Exception {
        Exception e;
        try {
            if (u.a) {
                return null;
            }
            String str = aVar != null ? aVar.a : "";
            a();
            return u.a(str);
        } catch (b e2) {
            e = e2;
            IAlog.a("failed sending network request", e, new Object[0]);
            if (d(u)) {
                throw new t0(e);
            }
            throw new s0(e);
        } catch (t0 e3) {
            IAlog.a("failed sending network request but will retry", e3, new Object[0]);
            if (d(u)) {
                throw e3;
            }
            throw new s0(e3);
        } catch (SocketTimeoutException e4) {
            e = e4;
            IAlog.a("failed sending network request", e, new Object[0]);
            if (d(u)) {
                throw new t0(e);
            }
            throw new s0(e);
        } catch (UnknownHostException e5) {
            e = e5;
            IAlog.a("failed sending network request", e, new Object[0]);
            if (d(u)) {
                throw new t0(e);
            }
            throw new s0(e);
        } catch (Exception e6) {
            IAlog.a("failed sending network request", e6, new Object[0]);
            throw e6;
        }
    }

    public static void a(U u) {
        P p;
        try {
            l lVar = u.e;
            if (lVar != null) {
                lVar.a();
            }
            u.c.getClass();
        } catch (Exception unused) {
        }
        i0 i0Var = i0.DONE;
        u.f = i0Var;
        if (i0Var != i0.QUEUED_FOR_RETRY || (p = u.d) == null) {
            return;
        }
        p.a("sdkRequestEndedButWillBeRetried");
    }

    public static void a() throws b {
        Boolean boolC = ((com.fyber.inneractive.sdk.config.global.features.l) IAConfigManager.O.M.a(com.fyber.inneractive.sdk.config.global.features.l.class)).c("should_use_is_network_connected");
        boolean z = false;
        if (boolC != null ? boolC.booleanValue() : false) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) com.fyber.inneractive.sdk.util.o.a.getSystemService("connectivity");
                NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
                if (com.fyber.inneractive.sdk.util.o.a("android.permission.ACCESS_NETWORK_STATE") && activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
                    z = true;
                }
            } catch (Throwable unused) {
                IAlog.b("Error retrieved when trying to get the network state - Perhaps you forgot to declare android.permission.ACCESS_NETWORK_STATE in your Android manifest file.", new Object[0]);
            }
            if (!z) {
                throw new b("No network connection");
            }
        }
    }
}
