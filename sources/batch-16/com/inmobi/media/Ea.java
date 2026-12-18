package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.internal.ads.zzbch$zzq;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Ea implements J2 {
    public static final B6 a;
    public static G6 b;
    public static final AtomicBoolean c;
    public static TelemetryConfig d;
    public static CrashConfig e;
    public static final ReentrantLock f;
    public static final Da g;
    public static final ReferenceQueue h;
    public static final ConcurrentHashMap i;
    public static final AtomicBoolean j;

    public static g5 a(String str, String str2, boolean z) {
        wh.p.g(str, "logType");
        wh.p.g(str2, "placementType");
        Context contextD = Kb.d();
        if (contextD == null) {
            return null;
        }
        try {
            b();
            TelemetryConfig.LoggingConfig loggingConfig = d.getLoggingConfig();
            double dB = b(str, str2, loggingConfig);
            B6 b6A = a(str, str2, loggingConfig);
            boolean z2 = !loggingConfig.getEnabled();
            long expiry = loggingConfig.getExpiry() * ((long) zzbch$zzq.zzf);
            int maxNoOfEntries = loggingConfig.getMaxNoOfEntries();
            wh.p.g(contextD, "context");
            wh.p.g(b6A, "logLevel");
            return new g5(contextD, dB, b6A, z2, z, maxNoOfEntries, expiry, false);
        } catch (Exception e2) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e2, "event"));
            return null;
        }
    }

    public static void b() {
        if (b == null && f.tryLock()) {
            try {
                if (b == null && c.get()) {
                    Context contextD = Kb.d();
                    if (contextD != null) {
                        TelemetryConfig.LoggingConfig loggingConfig = d.getLoggingConfig();
                        b = new G6(contextD, loggingConfig.getLoggingUrl(), loggingConfig.getRetryInterval() * ((long) zzbch$zzq.zzf), loggingConfig.getExpiry(), loggingConfig.getMaxRetries(), loggingConfig.getMaxNoOfEntries());
                    }
                    G6 g6 = b;
                    if (g6 != null) {
                        j5.a(g6);
                    }
                }
            } finally {
                f.unlock();
            }
        }
    }

    static {
        Ea ea = new Ea();
        a = B6.ERROR;
        c = new AtomicBoolean(false);
        f = new ReentrantLock();
        g = Da.a;
        h = new ReferenceQueue();
        i = new ConcurrentHashMap();
        j = new AtomicBoolean(false);
        LinkedHashMap linkedHashMap = K2.a;
        Config configA = I2.a("telemetry", Kb.b(), ea);
        wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig");
        d = (TelemetryConfig) configA;
        Config configA2 = I2.a("crashReporting", Kb.b(), ea);
        wh.p.e(configA2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.CrashConfig");
        e = (CrashConfig) configA2;
    }

    public static final void c() throws InterruptedException {
        WeakReference weakReference;
        f5 f5Var;
        while (c.get()) {
            Reference referenceRemove = h.remove();
            ConcurrentHashMap concurrentHashMap = i;
            if (jh.b0.L(concurrentHashMap.keySet(), referenceRemove)) {
                Pair pair = (Pair) concurrentHashMap.get(referenceRemove);
                if (pair != null && (weakReference = (WeakReference) pair.getSecond()) != null && (f5Var = (f5) weakReference.get()) != null) {
                    ((g5) f5Var).a("ReferenceTracker", " reference " + ((String) pair.getFirst()) + " reference is GCed.");
                }
                wh.w.c(concurrentHashMap).remove(referenceRemove);
            }
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                if (((WeakReference) ((Pair) entry.getValue()).getSecond()).get() == null) {
                    i.remove(entry.getKey());
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static B6 a(String str, String str2, TelemetryConfig.LoggingConfig loggingConfig) {
        switch (str.hashCode()) {
            case -1396342996:
                if (str.equals("banner")) {
                    if (wh.p.b(str2, "AB")) {
                        return C6.a(loggingConfig.getBanner().getAb().getLogLevel());
                    }
                    return C6.a(loggingConfig.getBanner().getNonAb().getLogLevel());
                }
                break;
            case -1052618729:
                if (str.equals("native")) {
                    if (wh.p.b(str2, "AB")) {
                        return C6.a(loggingConfig.getNative().getAb().getLogLevel());
                    }
                    return C6.a(loggingConfig.getNative().getNonAb().getLogLevel());
                }
                break;
            case -171121434:
                if (str.equals("intNative")) {
                    if (wh.p.b(str2, "AB")) {
                        return C6.a(loggingConfig.getInt_native().getAb().getLogLevel());
                    }
                    return C6.a(loggingConfig.getInt_native().getNonAb().getLogLevel());
                }
                break;
            case 93166550:
                if (str.equals("audio")) {
                    return C6.a(loggingConfig.getAudio().getNonAb().getLogLevel());
                }
                break;
            case 1957200954:
                if (str.equals("intHtml")) {
                    if (wh.p.b(str2, "AB")) {
                        return C6.a(loggingConfig.getInt_html().getAb().getLogLevel());
                    }
                    return C6.a(loggingConfig.getInt_html().getNonAb().getLogLevel());
                }
                break;
            case 1966366787:
                if (str.equals("getToken")) {
                    return C6.a(loggingConfig.getGetToken().getLogLevel());
                }
                break;
        }
        return a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static double b(String str, String str2, TelemetryConfig.LoggingConfig loggingConfig) {
        switch (str.hashCode()) {
            case -1396342996:
                if (!str.equals("banner")) {
                    return 0.01d;
                }
                if (wh.p.b(str2, "AB")) {
                    return loggingConfig.getBanner().getAb().getSamplePercent();
                }
                return loggingConfig.getBanner().getNonAb().getSamplePercent();
            case -1052618729:
                if (!str.equals("native")) {
                    return 0.01d;
                }
                if (wh.p.b(str2, "AB")) {
                    return loggingConfig.getNative().getAb().getSamplePercent();
                }
                return loggingConfig.getNative().getNonAb().getSamplePercent();
            case -171121434:
                if (!str.equals("intNative")) {
                    return 0.01d;
                }
                if (wh.p.b(str2, "AB")) {
                    return loggingConfig.getInt_native().getAb().getSamplePercent();
                }
                return loggingConfig.getInt_native().getNonAb().getSamplePercent();
            case 93166550:
                if (str.equals("audio")) {
                    return loggingConfig.getAudio().getNonAb().getSamplePercent();
                }
                return 0.01d;
            case 1957200954:
                if (!str.equals("intHtml")) {
                    return 0.01d;
                }
                if (wh.p.b(str2, "AB")) {
                    return loggingConfig.getInt_html().getAb().getSamplePercent();
                }
                return loggingConfig.getInt_html().getNonAb().getSamplePercent();
            case 1966366787:
                if (str.equals("getToken")) {
                    return loggingConfig.getGetToken().getSamplePercent();
                }
                return 0.01d;
            default:
                return 0.01d;
        }
    }

    public static void a(Object obj, f5 f5Var) {
        wh.p.g(obj, "obj");
        try {
            if (d.getLoggingConfig().getEnabled()) {
                if (f5Var != null) {
                    ((g5) f5Var).a("RemoteLoggerComponent", "starting to track reference of " + obj);
                }
                if (f5Var != null) {
                    i.put(new PhantomReference(obj, h), new Pair(obj.toString(), new WeakReference(f5Var)));
                    if (j.getAndSet(true)) {
                        return;
                    }
                    ScheduledExecutorService scheduledExecutorService = M6.a;
                    z6.t tVar = new z6.t();
                    wh.p.g("RemoteLoggerComponent", "tag");
                    wh.p.g(tVar, "runnable");
                    try {
                        M6.b.submit(tVar);
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception e2) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e2, "event"));
        }
    }

    public final void a(Config config) {
        wh.p.g(config, "config");
        if (config instanceof TelemetryConfig) {
            d = (TelemetryConfig) config;
            G6 g6 = b;
            if (g6 != null) {
                g6.g.set(true);
            }
            b = null;
            z6.u uVar = new z6.u();
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            wh.p.g(uVar, "runnable");
            Xc.a.execute(uVar);
            return;
        }
        if (config instanceof CrashConfig) {
            e = (CrashConfig) config;
        }
    }

    public static final void a() {
        b();
    }
}
