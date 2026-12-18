package com.inmobi.media;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class u2 implements J2 {
    public static final u2 a = new u2();
    public static ThreadPoolExecutor b;
    public static m2 c;
    public static HandlerThread d;
    public static List e;
    public static final AtomicBoolean f;
    public static AdConfig.ImaiConfig g;
    public static final AtomicBoolean h;
    public static final Object i;
    public static final LinkedHashMap j;
    public static final r2 k;
    public static final ih.h l;
    public static final t2 m;

    public static final HashMap a(u2 u2Var, i2 i2Var) {
        u2Var.getClass();
        HashMap map = new HashMap();
        try {
            AdConfig.ImaiConfig imaiConfig = g;
            int maxRetries = ((imaiConfig != null ? imaiConfig.getMaxRetries() : 0) - i2Var.f) + 1;
            if (maxRetries > 0) {
                map.put("X-im-retry-count", String.valueOf(maxRetries));
            }
        } catch (Exception unused) {
            wh.p.f("u2", "TAG");
        }
        return map;
    }

    public static final /* synthetic */ String f() {
        return "u2";
    }

    public final void h() {
        HandlerThread handlerThread;
        try {
            if (p9.a(false) != null) {
                return;
            }
            synchronized (i) {
                AtomicBoolean atomicBoolean = f;
                if (atomicBoolean.compareAndSet(false, true)) {
                    wh.p.f("u2", "TAG");
                    if (d == null) {
                        HandlerThread handlerThread2 = new HandlerThread("pingHandlerThread");
                        d = handlerThread2;
                        q4.a(handlerThread2, "pingHandlerThread");
                    }
                    if (c == null && (handlerThread = d) != null) {
                        Looper looper = handlerThread.getLooper();
                        wh.p.f(looper, "getLooper(...)");
                        c = new m2(looper);
                    }
                    j2 j2VarB = Db.b();
                    if (j2VarB == null) {
                        wh.p.f("u2", "TAG");
                        atomicBoolean.set(false);
                        i();
                    } else {
                        if (R1.a(j2VarB) == 0) {
                            wh.p.f("u2", "TAG");
                            atomicBoolean.set(false);
                            i();
                        } else {
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 1;
                            m2 m2Var = c;
                            if (m2Var != null) {
                                m2Var.sendMessage(messageObtain);
                            }
                        }
                    }
                }
                ih.s sVar = ih.s.a;
            }
        } catch (Exception unused) {
            wh.p.f("u2", "TAG");
        }
    }

    static {
        String simpleName = u2.class.getSimpleName();
        e = new ArrayList();
        f = new AtomicBoolean(false);
        h = new AtomicBoolean(true);
        i = new Object();
        j = new LinkedHashMap();
        k = r2.a;
        l = kotlin.b.b(s2.a);
        wh.p.f(simpleName, "TAG");
        Kb.a(new z6.p6());
        m = new t2();
    }

    public static final void b(u2 u2Var, i2 i2Var) {
        u2Var.getClass();
        LinkedHashMap linkedHashMap = j;
        X1 x1 = (X1) linkedHashMap.get(Integer.valueOf(i2Var.a));
        if (x1 != null) {
            x1.a(i2Var);
        }
        linkedHashMap.remove(Integer.valueOf(i2Var.a));
    }

    public static final void c(u2 u2Var, i2 i2Var) {
        u2Var.getClass();
        int i2 = i2Var.f;
        if (i2 > 0) {
            i2Var.f = i2 - 1;
            i2Var.g = System.currentTimeMillis();
            j2 j2VarB = Db.b();
            j2VarB.getClass();
            wh.p.g(i2Var, "click");
            j2VarB.b(i2Var, "id = ?", new String[]{String.valueOf(i2Var.a)});
        }
    }

    public static void i() {
        try {
            AtomicBoolean atomicBoolean = f;
            atomicBoolean.set(false);
            synchronized (i) {
                if (!atomicBoolean.get()) {
                    HandlerThread handlerThread = d;
                    if (handlerThread != null) {
                        handlerThread.getLooper().quit();
                        handlerThread.interrupt();
                    }
                    d = null;
                    c = null;
                }
                ih.s sVar = ih.s.a;
            }
        } catch (Exception unused) {
            wh.p.f("u2", "TAG");
        }
    }

    public final boolean g() {
        return ((Boolean) l.getValue()).booleanValue();
    }

    public static final /* synthetic */ void a(u2 u2Var) {
        u2Var.getClass();
        i();
    }

    public static /* synthetic */ void b(u2 u2Var, String str, boolean z, X1 x1, f5 f5Var, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            x1 = null;
        }
        u2Var.b(str, z, x1, f5Var);
    }

    public static final void a() {
        u2 u2Var = a;
        try {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            wh.p.f("u2", "TAG");
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 5L, timeUnit, linkedBlockingQueue, new p5("u2"));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            b = threadPoolExecutor;
            HandlerThread handlerThread = new HandlerThread("pingHandlerThread");
            d = handlerThread;
            q4.a(handlerThread, "pingHandlerThread");
            HandlerThread handlerThread2 = d;
            wh.p.d(handlerThread2);
            Looper looper = handlerThread2.getLooper();
            wh.p.f(looper, "getLooper(...)");
            c = new m2(looper);
            LinkedHashMap linkedHashMap = K2.a;
            Config configA = I2.a("ads", Kb.b(), u2Var);
            wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
            g = ((AdConfig) configA).getImaiConfig();
            Kb.f().a(new int[]{10, 11, 2, 1}, k);
        } catch (Exception unused) {
            wh.p.f("u2", "TAG");
        }
    }

    public final void b(String str, boolean z, X1 x1, f5 f5Var) {
        wh.p.g(str, "url");
        W9 w9 = v2.a;
        v2.a(new z6.n6(str, z, f5Var, x1), V9.b);
    }

    public static final void b(String str, boolean z, f5 f5Var, X1 x1) {
        wh.p.g(str, "$url");
        try {
            if (a.g()) {
                AdConfig.ImaiConfig imaiConfig = g;
                i2 i2Var = new i2(str, null, z, false, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 197);
                if (f5Var != null) {
                    wh.p.f("u2", "TAG");
                    ((g5) f5Var).a("u2", "Received click (" + str + ") for pinging over HTTP");
                }
                a(i2Var, x1, f5Var);
            }
        } catch (Exception e2) {
            if (f5Var != null) {
                ((g5) f5Var).b("u2", Ed.a(e2, j6.a("u2", "TAG", "SDK encountered unexpected error in pinging click; ")));
            }
        }
    }

    public static final void c(String str, boolean z, f5 f5Var) {
        wh.p.g(str, "$url");
        try {
            if (a.g()) {
                AdConfig.ImaiConfig imaiConfig = g;
                i2 i2Var = new i2(str, null, z, true, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 197);
                if (f5Var != null) {
                    wh.p.f("u2", "TAG");
                    ((g5) f5Var).c("u2", "Received click (" + str + ") for pinging in WebView");
                }
                a(i2Var, (X1) null, f5Var);
            }
        } catch (Exception e2) {
            if (f5Var != null) {
                ((g5) f5Var).b("u2", Ed.a(e2, j6.a("u2", "TAG", "SDK encountered unexpected error in pinging click over WebView; ")));
            }
        }
    }

    public final void b(String str, boolean z, f5 f5Var) {
        wh.p.g(str, "url");
        W9 w9 = v2.a;
        v2.a(new z6.o6(str, z, f5Var), V9.c);
    }

    public void a(Config config) {
        wh.p.g(config, "config");
        AdConfig adConfig = config instanceof AdConfig ? (AdConfig) config : null;
        g = adConfig != null ? adConfig.getImaiConfig() : null;
    }

    public final void a(String str, boolean z, f5 f5Var) {
        wh.p.g(str, "url");
        a(str, z, (X1) null, f5Var);
    }

    public static /* synthetic */ void a(u2 u2Var, String str, boolean z, X1 x1, f5 f5Var, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            x1 = null;
        }
        u2Var.a(str, z, x1, f5Var);
    }

    public final void a(String str, boolean z, X1 x1, f5 f5Var) {
        wh.p.g(str, "url");
        W9 w9 = v2.a;
        v2.a(new z6.q6(str, z, f5Var, x1), V9.c);
    }

    public static final void a(String str, boolean z, f5 f5Var, X1 x1) {
        wh.p.g(str, "$url");
        try {
            if (a.g()) {
                AdConfig.ImaiConfig imaiConfig = g;
                i2 i2Var = new i2(str, null, z, false, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 197);
                if (f5Var != null) {
                    wh.p.f("u2", "TAG");
                    ((g5) f5Var).a("u2", "Received click (" + str + ") for pinging over HTTP");
                }
                a(i2Var, x1, f5Var);
            }
        } catch (Exception e2) {
            if (f5Var != null) {
                ((g5) f5Var).b("u2", Ed.a(e2, j6.a("u2", "TAG", "SDK encountered unexpected error in pinging click; ")));
            }
        }
    }

    public static /* synthetic */ void a(u2 u2Var, String str, Map map, boolean z, X1 x1, V9 v9, f5 f5Var, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            x1 = null;
        }
        u2Var.a(str, map, z, x1, v9, f5Var);
    }

    public final void a(String str, Map<String, String> map, boolean z, X1 x1, V9 v9, f5 f5Var) {
        wh.p.g(str, "url");
        wh.p.g(v9, "priority");
        W9 w9 = v2.a;
        v2.a(new z6.r6(str, map, z, f5Var, x1), v9);
    }

    public static final void a(String str, Map map, boolean z, f5 f5Var, X1 x1) {
        wh.p.g(str, "$url");
        try {
            if (a.g()) {
                AdConfig.ImaiConfig imaiConfig = g;
                i2 i2Var = new i2(str, map, z, false, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 193);
                if (f5Var != null) {
                    wh.p.f("u2", "TAG");
                    ((g5) f5Var).a("u2", "Received click (" + str + ") for pinging over HTTP");
                }
                a(i2Var, x1, f5Var);
            }
        } catch (Exception e2) {
            if (f5Var != null) {
                ((g5) f5Var).b("u2", Ed.a(e2, j6.a("u2", "TAG", "SDK encountered unexpected error in pinging click; ")));
            }
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e2, "event"));
        }
    }

    public static void a(i2 i2Var, X1 x1, f5 f5Var) {
        m2 m2Var = c;
        if (m2Var != null) {
            m2Var.a = f5Var;
        }
        if (f5Var != null) {
            wh.p.f("u2", "TAG");
            ((g5) f5Var).c("u2", "record Click");
        }
        AdConfig.ImaiConfig imaiConfig = g;
        if (imaiConfig != null) {
            j2 j2VarB = Db.b();
            int maxDbEvents = imaiConfig.getMaxDbEvents();
            synchronized (j2VarB) {
                wh.p.g(i2Var, "click");
                if (R1.a(j2VarB) >= maxDbEvents) {
                    wh.p.f("j2", "TAG");
                    i2 i2Var2 = (i2) j2VarB.b("ts= (SELECT MIN(ts) FROM click LIMIT 1)", null);
                    if (i2Var2 != null) {
                        wh.p.f("j2", "TAG");
                        a.a(i2Var, "DB_OVERLOAD");
                        wh.p.g(i2Var2, "click");
                        j2VarB.a("id = ?", new String[]{String.valueOf(i2Var2.a)});
                    }
                }
                j2VarB.a(i2Var);
            }
            if (x1 != null) {
                j.put(Integer.valueOf(i2Var.a), x1);
            }
        }
        if (p9.a(false) != null) {
            if (f5Var != null) {
                wh.p.f("u2", "TAG");
                ((g5) f5Var).b("u2", "No network available. Saving click for later processing ...");
            }
            f.set(false);
            i();
            return;
        }
        if (f5Var != null) {
            StringBuilder sbA = j6.a("u2", "TAG", "submit click - ");
            sbA.append(i2Var.a);
            ((g5) f5Var).a("u2", sbA.toString());
        }
        ThreadPoolExecutor threadPoolExecutor = b;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.submit(new z6.m6(i2Var, f5Var));
        }
    }

    public static final void a(i2 i2Var, f5 f5Var) {
        wh.p.g(i2Var, "$click");
        SystemClock.elapsedRealtime();
        if (i2Var.e) {
            if (f5Var != null) {
                wh.p.f("u2", "TAG");
                ((g5) f5Var).c("u2", "ping in web view");
            }
            new o2(m, f5Var).a(i2Var);
            return;
        }
        if (f5Var != null) {
            wh.p.f("u2", "TAG");
            ((g5) f5Var).c("u2", "ping in http executor");
        }
        new p2(m, f5Var).a(i2Var);
    }

    public final void a(i2 i2Var, String str) {
        wh.p.g(i2Var, "click");
        wh.p.g(str, "error");
        LinkedHashMap linkedHashMap = j;
        X1 x1 = (X1) linkedHashMap.get(Integer.valueOf(i2Var.a));
        if (x1 != null) {
            x1.a(i2Var, str);
        }
        linkedHashMap.remove(Integer.valueOf(i2Var.a));
    }
}
