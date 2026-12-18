package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class w5 implements J2 {
    public static final w5 a;
    public static final CrashConfig b;
    public static final A3 c;
    public static final g6 d;

    public static void a(JSONObject jSONObject, boolean z, long j) throws JSONException {
        wh.p.g(jSONObject, "payload");
        if (b.getCrashConfig().getReportSessionInfo() && z) {
            j3 j3Var = j3.d;
            wh.p.g(j3Var, "crashType");
            e6 e6VarA = z5.a();
            if (e6VarA != null) {
                String str = ((l3) j3Var).a;
                wh.p.g(str, "key");
                long j2 = e6VarA.a.getLong(str, 0L);
                String str2 = ((l3) j3Var).b;
                if (j2 == 0) {
                    e6VarA.a(str2, j, true);
                } else {
                    e6VarA.a(str2, j - j2, true);
                }
            }
            jSONObject.put("crashFreeSessionLength", z5.a(j3Var));
            e6 e6VarA2 = z5.a();
            int i = 0;
            if (e6VarA2 != null) {
                wh.p.g("s-cnt", "key");
                i = e6VarA2.a.getInt("s-cnt", 0);
            }
            jSONObject.put("crashFreeSessionCount", i);
        }
    }

    static {
        w5 w5Var = new w5();
        a = w5Var;
        LinkedHashMap linkedHashMap = K2.a;
        Config configA = I2.a("crashReporting", Kb.b(), w5Var);
        wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.CrashConfig");
        CrashConfig crashConfig = (CrashConfig) configA;
        b = crashConfig;
        long jCurrentTimeMillis = System.currentTimeMillis();
        d = new g6(crashConfig);
        Context contextD = Kb.d();
        if (contextD != null) {
            c = new A3(contextD, crashConfig, Kb.f());
        }
        if (crashConfig.getCrashConfig().getReportSessionInfo()) {
            j3 j3Var = j3.d;
            wh.p.g(j3Var, "type");
            e6 e6VarA = z5.a();
            if (e6VarA != null) {
                e6VarA.a(((l3) j3Var).a, jCurrentTimeMillis, true);
            }
            e6 e6VarA2 = z5.a();
            if (e6VarA2 != null) {
                e6.a(e6VarA2, "s-cnt", 0, false, 4, null);
            }
        }
        if (y9.a.getCrashConfig().getReportOOMInfo()) {
            for (l3 l3Var : jh.s.k(new l3[]{k3.d, i3.d})) {
                wh.p.g(l3Var, "type");
                e6 e6VarA3 = z5.a();
                if (e6VarA3 != null) {
                    e6VarA3.a(l3Var.a, jCurrentTimeMillis, true);
                }
            }
        }
    }

    public final void a() {
        e6 e6VarA;
        if (b.getCrashConfig().getReportSessionInfo() && (e6VarA = z5.a()) != null) {
            wh.p.g("s-cnt", "key");
            e6.a(e6VarA, "s-cnt", e6VarA.a.getInt("s-cnt", 0) + 1, false, 4, null);
        }
        A3 a3 = c;
        if (a3 != null) {
            Iterator it = a3.c.iterator();
            while (it.hasNext()) {
                ((z3) it.next()).a();
            }
        }
        d.c();
    }

    public final void a(Config config) {
        wh.p.g(config, "config");
        if (config instanceof CrashConfig) {
            g6 g6Var = d;
            CrashConfig crashConfig = (CrashConfig) config;
            g6Var.getClass();
            wh.p.g(crashConfig, "crashConfig");
            g6Var.a = crashConfig;
            y5 y5Var = g6Var.c;
            y5Var.getClass();
            wh.p.g(crashConfig, "config");
            y5Var.a.a = crashConfig.getCrashConfig().getSamplingPercent();
            y5Var.b.a = crashConfig.getCatchConfig().getSamplingPercent();
            y5Var.c.a = crashConfig.getANRConfig().getWatchdog().getSamplingPercent();
            y5Var.d.a = crashConfig.getANRConfig().getAppExitReason().getSamplingPercent();
            g4 g4Var = g6Var.b;
            if (g4Var != null) {
                d4 eventConfig = crashConfig.getEventConfig();
                wh.p.g(eventConfig, "eventConfig");
                g4Var.i = eventConfig;
            }
            A3 a3 = c;
            if (a3 != null) {
                wh.p.g(crashConfig, "crashConfig");
                a3.a = crashConfig;
            }
        }
    }
}
