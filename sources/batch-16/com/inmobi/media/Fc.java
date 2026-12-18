package com.inmobi.media;

import android.util.Base64;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.RootConfig;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class Fc {
    public static String a(Map map, String str) {
        HashMap map2;
        g5 g5VarA = Ea.a("getToken", "AB", false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (map != null) {
            Lb.a((String) map.get("tp"));
            Lb.b((String) map.get("tp-v"));
        }
        a();
        if (!Kb.q()) {
            if (g5VarA != null) {
                wh.p.f("com.inmobi.media.Fc", "LOG_TAG");
                g5VarA.b("com.inmobi.media.Fc", "InMobi SDK is not initialised. Cannot fetch a token.");
            }
            a(90, jCurrentTimeMillis, g5VarA);
            return null;
        }
        LinkedHashMap linkedHashMap = K2.a;
        RootConfig rootConfig = (RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", null);
        if (rootConfig.isMonetizationDisabled()) {
            a(2012, jCurrentTimeMillis, g5VarA);
            if (g5VarA != null) {
                wh.p.f("com.inmobi.media.Fc", "LOG_TAG");
                g5VarA.b("com.inmobi.media.Fc", "Monetization disabled. cannot provide token");
            }
            return null;
        }
        AdConfig adConfig = (AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null);
        Gc gc = new Gc(new Kc(adConfig.getIncludeIdParams()), g5VarA, rootConfig, adConfig);
        gc.C = map;
        gc.B = str;
        HashMap mapJ = kotlin.collections.a.j(new Pair[]{ih.i.a("h-user-agent", Kb.k())});
        if (mapJ != null && (map2 = ((l9) gc).k) != null) {
            map2.putAll(mapJ);
        }
        gc.f();
        if (!((l9) gc).d) {
            if (g5VarA != null) {
                wh.p.f("com.inmobi.media.Fc", "LOG_TAG");
                g5VarA.b("com.inmobi.media.Fc", "get Signals failed - GDPR Compliance");
            }
            a(2141, jCurrentTimeMillis, g5VarA);
            return null;
        }
        a(jCurrentTimeMillis, g5VarA);
        if (g5VarA != null) {
            wh.p.f("com.inmobi.media.Fc", "LOG_TAG");
            g5VarA.a("com.inmobi.media.Fc", "get signals success");
        }
        String strC = gc.c();
        Charset charset = fi.c.b;
        byte[] bytes = strC.getBytes(charset);
        wh.p.f(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrEncode = Base64.encode(bytes, 8);
        wh.p.f(bArrEncode, "encode(...)");
        return new String(bArrEncode, charset);
    }

    public static final void b() {
        HashMap mapJ = kotlin.collections.a.j(new Pair[]{ih.i.a("networkType", E3.q()), ih.i.a("plType", "AB")});
        ic icVar = ic.a;
        ic.b("AdGetSignalsCalled", mapJ, mc.a);
    }

    public static void a(int i, long j, g5 g5Var) {
        if (g5Var != null) {
            wh.p.f("com.inmobi.media.Fc", "LOG_TAG");
            g5Var.c("com.inmobi.media.Fc", "submitAdGetSignalsFailed - errorCode - " + i + ", startTime - " + j);
        }
        Kb.a(new z6.y(j, i));
        if (g5Var != null) {
            g5Var.a();
        }
    }

    public static final void a(long j, int i) {
        HashMap mapJ = kotlin.collections.a.j(new Pair[]{ih.i.a("latency", Long.valueOf(System.currentTimeMillis() - j)), ih.i.a("networkType", E3.q()), ih.i.a("errorCode", Integer.valueOf(i)), ih.i.a("plType", "AB")});
        ic icVar = ic.a;
        ic.b("AdGetSignalsFailed", mapJ, mc.a);
    }

    public static void a(long j, g5 g5Var) {
        if (g5Var != null) {
            wh.p.f("com.inmobi.media.Fc", "LOG_TAG");
            g5Var.c("com.inmobi.media.Fc", "submitAdGetSignalsSucceeded - startTime - " + j);
        }
        Kb.a(new z6.x(j));
        if (g5Var != null) {
            g5Var.a();
        }
    }

    public static final void a(long j) {
        HashMap mapJ = kotlin.collections.a.j(new Pair[]{ih.i.a("latency", Long.valueOf(System.currentTimeMillis() - j)), ih.i.a("networkType", E3.q()), ih.i.a("plType", "AB")});
        ic icVar = ic.a;
        ic.b("AdGetSignalsSucceeded", mapJ, mc.a);
    }

    public static void a() {
        Kb.a(new z6.z());
    }
}
