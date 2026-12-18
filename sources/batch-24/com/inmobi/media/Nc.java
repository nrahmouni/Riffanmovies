package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class Nc {
    public static final JSONObject a = new JSONObject();
    public static final LinkedHashSet b = new LinkedHashSet();
    public static Rc c;

    public static void a() {
        synchronized (a) {
            c = null;
            ih.s sVar = ih.s.a;
        }
    }

    public static boolean b() {
        boolean z;
        synchronized (a) {
            Rc rc = c;
            z = (rc == null || ((rb) rc).A.get()) ? false : true;
        }
        return z;
    }

    public static void c() {
        Rc rc;
        synchronized (a) {
            if (b() && (rc = c) != null) {
                ((rb) rc).A.compareAndSet(false, true);
            }
            ih.s sVar = ih.s.a;
        }
        d();
    }

    public static void d() {
        LinkedHashMap linkedHashMap = K2.a;
        SignalsConfig.UnifiedIdServiceConfig unifiedIdServiceConfig = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getUnifiedIdServiceConfig();
        synchronized (a) {
            String url = unifiedIdServiceConfig.getUrl();
            Config configA = I2.a("signals", Kb.b(), null);
            wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
            Rc rc = new Rc(url, new Kc(((SignalsConfig) configA).getIncludeIdParams()), Kb.b(), unifiedIdServiceConfig.getMaxRetries(), unifiedIdServiceConfig.getRetryInterval(), unifiedIdServiceConfig.getTimeout());
            c = rc;
            l5 l5Var = new l5(new Oc(rc, b), rc);
            HashMap map = new HashMap();
            ic icVar = ic.a;
            ic.b("UnifiedIdNetworkCallRequested", map, mc.a);
            ((ScheduledThreadPoolExecutor) m4.b.getValue()).submit(l5Var);
            ih.s sVar = ih.s.a;
        }
    }

    public static void e() {
        synchronized (a) {
            Rc rc = c;
            if (rc != null) {
                ((rb) rc).A.compareAndSet(false, true);
            }
            c = null;
            b.clear();
            ih.s sVar = ih.s.a;
        }
    }
}
