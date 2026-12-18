package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class l6 {
    public static void a(h6 h6Var, t6 t6Var, Integer num, vh.p pVar) {
        wh.p.g(h6Var, "funnelState");
        if (t6Var == null || h6Var.c <= t6Var.f) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("plType", t6Var.a.c);
        linkedHashMap.put("impressionId", t6Var.a.b);
        linkedHashMap.put("plId", Long.valueOf(t6Var.a.a));
        linkedHashMap.put("adType", t6Var.a.d);
        linkedHashMap.put("markupType", t6Var.a.e);
        linkedHashMap.put("creativeType", t6Var.a.f);
        linkedHashMap.put("metadataBlob", t6Var.a.g);
        linkedHashMap.put("isRewarded", Boolean.valueOf(t6Var.a.h));
        String str = t6Var.g;
        if (str == null) {
            str = t6Var.a.i;
        }
        linkedHashMap.put("trigger", str);
        linkedHashMap.put("urlType", t6Var.b);
        if (num != null) {
            linkedHashMap.put("errorCode", num);
        }
        long j = t6Var.d;
        if (j != 0) {
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            linkedHashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        t6Var.f = h6Var.c;
        ((ScheduledThreadPoolExecutor) m4.b.getValue()).submit(new z6.o5(linkedHashMap, h6Var));
        if (t6Var.c > ((TelemetryConfig.LandingPageConfig) t6Var.e.getValue()).getMaxFunnelsToTrackPerAd() || pVar == null) {
            return;
        }
        String str2 = h6Var.b;
        String str3 = t6Var.g;
        if (str3 == null) {
            str3 = t6Var.a.i;
        }
        pVar.invoke(str2, kotlin.collections.a.k(new Pair[]{ih.i.a("$OPENMODE", str3), ih.i.a("$URLTYPE", t6Var.b)}));
    }

    public static String a(String str) {
        if (str == null || str.length() == 0 || !fi.b0.U(str, "://", false, 2, null)) {
            return "invalid";
        }
        if (fi.y.M(str, "inmobideeplink://", true)) {
            return "inmobideeplink";
        }
        if (fi.y.M(str, "inmobinativebrowser://", true)) {
            return "inmobinativebrowser";
        }
        if (fi.y.M(str, "https://", true)) {
            return "https";
        }
        if (fi.y.M(str, "http://", true)) {
            return "http";
        }
        return fi.y.M(str, "market://", true) ? "market" : "deeplink";
    }

    public static /* synthetic */ void a(h6 h6Var, t6 t6Var, Integer num, int i) {
        if ((i & 4) != 0) {
            num = null;
        }
        a(h6Var, t6Var, num, (vh.p) null);
    }

    public static final void a(Map map, h6 h6Var) {
        wh.p.g(map, "$keyValueMap");
        wh.p.g(h6Var, "$funnelState");
        map.put("networkType", E3.q());
        String str = h6Var.a;
        ic icVar = ic.a;
        ic.b(str, map, mc.SDK);
    }
}
