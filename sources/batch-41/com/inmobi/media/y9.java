package com.inmobi.media;

import android.os.Debug;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class y9 {
    public static final CrashConfig a;

    static {
        LinkedHashMap linkedHashMap = K2.a;
        a = (CrashConfig) V4.a("crashReporting", "null cannot be cast to non-null type com.inmobi.commons.core.configs.CrashConfig", null);
        System.currentTimeMillis();
    }

    public static void a(JSONObject jSONObject, boolean z, boolean z2, long j) throws JSONException {
        int i;
        int i2;
        long[] jArr;
        wh.p.g(jSONObject, "payload");
        if (a.getCrashConfig().getReportOOMInfo() && z) {
            l3 l3Var = z2 ? k3.d : i3.d;
            wh.p.g(l3Var, "type");
            e6 e6VarA = z5.a();
            if (e6VarA != null) {
                String str = l3Var.c;
                wh.p.g(str, "key");
                e6VarA.a(l3Var.c, e6VarA.a.getInt(str, 0) + 1, true);
            }
            wh.p.g(l3Var, "crashType");
            e6 e6VarA2 = z5.a();
            if (e6VarA2 != null) {
                String str2 = l3Var.a;
                wh.p.g(str2, "key");
                long j2 = e6VarA2.a.getLong(str2, 0L);
                String str3 = l3Var.b;
                if (j2 == 0) {
                    e6VarA2.a(str3, j, true);
                } else {
                    e6VarA2.a(str3, j - j2, true);
                }
            }
            if (z2) {
                k3 k3Var = k3.d;
                wh.p.g(k3Var, "type");
                e6 e6VarA3 = z5.a();
                if (e6VarA3 != null) {
                    String str4 = k3Var.c;
                    wh.p.g(str4, "key");
                    i = e6VarA3.a.getInt(str4, 0);
                } else {
                    i = 0;
                }
                i3 i3Var = i3.d;
                wh.p.g(i3Var, "type");
                e6 e6VarA4 = z5.a();
                if (e6VarA4 != null) {
                    String str5 = i3Var.c;
                    wh.p.g(str5, "key");
                    i2 = e6VarA4.a.getInt(str5, 0);
                } else {
                    i2 = 0;
                }
                int i3 = i + i2;
                float f = i3 > 0 ? (i * 100.0f) / i3 : 0.0f;
                jSONObject.put("inmobiOOMCount", i);
                jSONObject.put("appOOMCount", i2);
                jSONObject.put("appOomCrashInterval", z5.a(i3Var));
                jSONObject.put("inmOOMCrashInterval", z5.a(k3Var));
                jSONObject.put("oomRatioInMobiToApp", Float.valueOf(f));
                if (E3.a.H()) {
                    long jLongValue = 0;
                    long jLongValue2 = 0;
                    for (Map.Entry<String, String> entry : Debug.getRuntimeStats().entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (wh.p.b(key, "art.gc.blocking-gc-count")) {
                            wh.p.d(value);
                            Long lS = fi.x.s(value);
                            jLongValue = lS != null ? lS.longValue() : 0L;
                        } else if (wh.p.b(key, "art.gc.gc-count")) {
                            wh.p.d(value);
                            Long lS2 = fi.x.s(value);
                            jLongValue2 = lS2 != null ? lS2.longValue() : 0L;
                        }
                    }
                    jArr = new long[]{jLongValue, jLongValue2};
                } else {
                    jArr = null;
                }
                if (jArr != null) {
                    jSONObject.put("blockingGcCount", jArr[0]);
                    jSONObject.put("gcCount", jArr[1]);
                }
            }
        }
    }
}
