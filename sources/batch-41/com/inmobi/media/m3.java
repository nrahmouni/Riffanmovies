package com.inmobi.media;

import android.net.Network;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import java.net.InetAddress;
import java.util.LinkedHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m3 implements J2 {
    public static AdConfig.CustomNetworkValidation a;
    public static volatile Network b;
    public static volatile boolean c;
    public static long d;
    public static long e;
    public static final AtomicBoolean f;

    public static void a(Network network) {
        long nonValidatedExpiry;
        long j = e;
        if (j != 0) {
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            AdConfig.CustomNetworkValidation customNetworkValidation = a;
            if (jElapsedRealtime < (customNetworkValidation != null ? customNetworkValidation.getRefreshDebounceTime() : 1000L)) {
                return;
            }
        }
        e = SystemClock.elapsedRealtime();
        if (wh.p.b(b, network)) {
            long j2 = d;
            ScheduledExecutorService scheduledExecutorService2 = Xc.a;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j2;
            if (c) {
                AdConfig.CustomNetworkValidation customNetworkValidation2 = a;
                nonValidatedExpiry = customNetworkValidation2 != null ? customNetworkValidation2.getValidatedExpiry() : 120000L;
            } else {
                AdConfig.CustomNetworkValidation customNetworkValidation3 = a;
                nonValidatedExpiry = customNetworkValidation3 != null ? customNetworkValidation3.getNonValidatedExpiry() : 30000L;
            }
            if (jElapsedRealtime2 <= nonValidatedExpiry) {
                return;
            }
        }
        if (f.compareAndSet(false, true)) {
            ((ScheduledThreadPoolExecutor) m4.c.getValue()).execute(new z6.p5(network));
        }
    }

    static {
        m3 m3Var = new m3();
        LinkedHashMap linkedHashMap = K2.a;
        Config configA = I2.a("ads", Kb.b(), m3Var);
        wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
        a = ((AdConfig) configA).getCustomNwValidation();
        c = true;
        f = new AtomicBoolean(false);
    }

    public static final void b(Network network) {
        boolean z;
        String urlDomain;
        wh.p.g(network, "$network");
        try {
            try {
                AdConfig.CustomNetworkValidation customNetworkValidation = a;
                if (customNetworkValidation == null || (urlDomain = customNetworkValidation.getUrlDomain()) == null) {
                    z = false;
                } else {
                    z = !wh.p.b(InetAddress.getByName(urlDomain).toString(), "");
                }
            } catch (Throwable th) {
                f.set(false);
                throw th;
            }
        } catch (Exception unused) {
        }
        try {
            c = z;
            b = network;
            d = SystemClock.elapsedRealtime();
        } catch (Exception e2) {
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e2);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        }
        f.set(false);
    }

    public final void a(Config config) {
        wh.p.g(config, "config");
        if (config instanceof AdConfig) {
            a = ((AdConfig) config).getCustomNwValidation();
        }
    }
}
