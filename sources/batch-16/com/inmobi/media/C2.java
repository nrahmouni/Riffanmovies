package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.commons.core.configs.RootConfig;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class C2 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Config a(String str, String str2) {
        wh.p.g(str, "configType");
        switch (str.hashCode()) {
            case -60641721:
                if (str.equals("crashReporting")) {
                    return new CrashConfig(str2);
                }
                break;
            case 96432:
                if (str.equals("ads")) {
                    return new AdConfig(str2);
                }
                break;
            case 3506402:
                if (str.equals("root")) {
                    return new RootConfig(str2);
                }
                break;
            case 780346297:
                if (str.equals("telemetry")) {
                    return new TelemetryConfig(str2);
                }
                break;
            case 2088265419:
                if (str.equals("signals")) {
                    return new SignalsConfig(str2);
                }
                break;
        }
        return new AdConfig(str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x00e5 */
    public static Config a(String str, JSONObject jSONObject, String str2, long j) {
        Config config;
        wh.p.g(str, "configType");
        wh.p.g(jSONObject, "jsonObject");
        switch (str) {
            case "crashReporting":
                CrashConfig.Companion.getClass();
                config = (Config) new U5().a(jSONObject, CrashConfig.class);
                break;
            case "ads":
                AdConfig.Companion.getClass();
                config = (Config) com.inmobi.commons.core.configs.b.a().a(jSONObject, AdConfig.class);
                break;
            case "root":
                RootConfig.Companion.getClass();
                config = (Config) new U5().a(new ub("components", RootConfig.class), new v6(new com.inmobi.commons.core.configs.d(), RootConfig.ComponentConfig.class)).a(new ub("ipAddrTPSupport", RootConfig.class), new v6(new sb(), String.class)).a(jSONObject, RootConfig.class);
                break;
            case "telemetry":
                TelemetryConfig.Companion.getClass();
                config = (Config) new U5().a(new ub("priorityEvents", TelemetryConfig.class), new v6(new jc(), String.class)).a(jSONObject, TelemetryConfig.class);
                break;
            case "signals":
                SignalsConfig.Companion.getClass();
                config = (Config) com.inmobi.commons.core.configs.f.a().a(jSONObject, SignalsConfig.class);
                break;
            default:
                AdConfig.Companion.getClass();
                config = (Config) com.inmobi.commons.core.configs.b.a().a(jSONObject, AdConfig.class);
                break;
        }
        if (config != null) {
            config.setAccountId$media_release(str2);
            config.setLastUpdateTimeStamp(j);
        }
        return config;
    }
}
