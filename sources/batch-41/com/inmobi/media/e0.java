package com.inmobi.media;

import android.app.Activity;
import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class e0 implements J2 {
    public static ScheduledExecutorService a;
    public static ExecutorService b;
    public static final ih.h c;
    public static c0 d;
    public static AdConfig e;

    public static void a(long j, d dVar) {
        wh.p.g(dVar, "execute");
        ScheduledExecutorService scheduledExecutorService = a;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(5, new p5("AdQualityComponent-aqHandler"));
            wh.p.f(scheduledExecutorServiceNewScheduledThreadPool, "newScheduledThreadPool(...)");
            a = scheduledExecutorServiceNewScheduledThreadPool;
        }
        ScheduledExecutorService scheduledExecutorService2 = a;
        if (scheduledExecutorService2 == null) {
            wh.p.y("aqHandlerExecutor");
            scheduledExecutorService2 = null;
        }
        scheduledExecutorService2.schedule(new z6.y4(dVar), j, TimeUnit.MILLISECONDS);
    }

    static {
        e0 e0Var = new e0();
        c = kotlin.b.b(d0.a);
        LinkedHashMap linkedHashMap = K2.a;
        Config configA = I2.a("ads", Kb.b(), e0Var);
        wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
        e = (AdConfig) configA;
    }

    public static final void b(vh.a aVar) {
        wh.p.g(aVar, "$tmp0");
        aVar.invoke();
    }

    public static void a(c cVar) {
        wh.p.g(cVar, "execute");
        ExecutorService executorService = b;
        if (executorService == null || executorService.isShutdown()) {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new p5("AdQualityComponent-aqBeacon"));
            wh.p.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
            b = executorServiceNewSingleThreadExecutor;
        }
        ExecutorService executorService2 = b;
        if (executorService2 == null) {
            wh.p.y("aqBeaconExecutor");
            executorService2 = null;
        }
        executorService2.submit(new z6.z4(cVar));
    }

    public static final void a(vh.a aVar) {
        wh.p.g(aVar, "$tmp0");
        aVar.invoke();
    }

    public final void a(Config config) {
        wh.p.g(config, "config");
        if (config instanceof AdConfig) {
            AdConfig adConfig = (AdConfig) config;
            e = adConfig;
            c0 c0Var = d;
            if (c0Var != null) {
                wh.p.g(adConfig, "adConfig");
                c0Var.a = adConfig;
                if (!c0Var.b.get()) {
                    if (adConfig.getAdQuality().getEnabled()) {
                        c0Var.a();
                        return;
                    }
                    return;
                }
                if (!c0Var.b.get() || adConfig.getAdQuality().getEnabled()) {
                    return;
                }
                wh.p.g("AdQualityBeaconExecutor", "tag");
                wh.p.g("kill switch encountered. shut down.", "message");
                Log.i("AdQualityBeaconExecutor", "kill switch encountered. shut down.");
                c0Var.b.set(false);
                ExecutorService executorService = b;
                if (executorService != null) {
                    executorService.shutdown();
                    try {
                        executorService.shutdownNow();
                    } catch (InterruptedException unused) {
                        try {
                            executorService.shutdownNow();
                        } catch (Exception e2) {
                            wh.p.g("AdQualityComponent", "tag");
                            wh.p.g("shutdown fail", "message");
                            Log.e("AdQualityComponent", "shutdown fail", e2);
                        }
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }

    public static void a(Activity activity, Ya ya, String str, boolean z, JSONObject jSONObject, La la) {
        wh.p.g(activity, "activity");
        wh.p.g(ya, "renderView");
        wh.p.g(str, "url");
        wh.p.g(jSONObject, "extras");
        wh.p.g(la, "listener");
        n0 adQualityManager = ya.getAdQualityManager();
        adQualityManager.getClass();
        wh.p.g(activity, "activity");
        wh.p.g(str, "url");
        wh.p.g(jSONObject, "extras");
        wh.p.g(la, "listener");
        c0 c0Var = null;
        if (jSONObject.length() > 0 && str.length() > 0) {
            adQualityManager.j = str;
            adQualityManager.k = jSONObject;
            adQualityManager.a("report ad starting");
            if (z) {
                adQualityManager.a("report ad capture");
                adQualityManager.a(activity, 0L, true, la);
            } else {
                adQualityManager.a("report ad report");
                adQualityManager.a(new AdQualityResult("", null, str, jSONObject.toString()), false);
            }
        } else {
            la.a.b("window.mraidview.broadcastEvent('AdReportFailed')");
            adQualityManager.a((Exception) null, "Incorrect parameters for reporting. url - " + str + " , extras - " + jSONObject);
        }
        c0 c0Var2 = d;
        if (c0Var2 == null) {
            wh.p.y("executor");
        } else {
            c0Var = c0Var2;
        }
        c0Var.getClass();
        wh.p.g(str, "beaconUrl");
        wh.p.g(la, "listener");
        c0Var.d.put(str, new WeakReference(la));
        String creativeID = ya.getCreativeID();
        if (creativeID.length() > 0) {
            ih.h hVar = c;
            if (((CopyOnWriteArrayList) hVar.getValue()).size() < e.getAdReport().getCridls()) {
                ((CopyOnWriteArrayList) hVar.getValue()).add(creativeID);
            }
        }
    }

    public static void a(Ya ya, Ya ya2, String str, boolean z, JSONObject jSONObject, La la) {
        wh.p.g(ya, "adView");
        wh.p.g(ya2, "renderView");
        wh.p.g(str, "url");
        wh.p.g(jSONObject, "extras");
        wh.p.g(la, "listener");
        n0 adQualityManager = ya2.getAdQualityManager();
        adQualityManager.getClass();
        wh.p.g(ya, "view");
        wh.p.g(str, "url");
        wh.p.g(jSONObject, "extras");
        wh.p.g(la, "listener");
        c0 c0Var = null;
        if (jSONObject.length() > 0 && str.length() > 0) {
            adQualityManager.j = str;
            adQualityManager.k = jSONObject;
            if (z) {
                adQualityManager.a(ya, 0L, true, la);
            } else {
                adQualityManager.a(new AdQualityResult("", null, str, jSONObject.toString()), false);
            }
        } else {
            la.a.b("window.mraidview.broadcastEvent('AdReportFailed')");
            adQualityManager.a((Exception) null, "Incorrect parameters for reporting. url - " + str + " , extras - " + jSONObject);
        }
        c0 c0Var2 = d;
        if (c0Var2 == null) {
            wh.p.y("executor");
        } else {
            c0Var = c0Var2;
        }
        c0Var.getClass();
        wh.p.g(str, "beaconUrl");
        wh.p.g(la, "listener");
        c0Var.d.put(str, new WeakReference(la));
        String creativeID = ya2.getCreativeID();
        if (creativeID.length() > 0) {
            ih.h hVar = c;
            if (((CopyOnWriteArrayList) hVar.getValue()).size() < e.getAdReport().getCridls()) {
                ((CopyOnWriteArrayList) hVar.getValue()).add(creativeID);
            }
        }
    }
}
