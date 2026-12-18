package com.ironsource.sdk.controller;

import com.ironsource.gh;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.n8;
import com.ironsource.n9;
import com.ironsource.o8;
import com.ironsource.qm;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.ve;
import com.ironsource.xs;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class FeaturesManager {
    private static volatile FeaturesManager d = null;
    private static final String e = "debugMode";
    private Map<String, ?> a;
    private final ArrayList<String> b = new a();
    private gh c = qm.S().z();

    public class a extends ArrayList<String> {
        public a() {
            add("webviewperad-v1");
            add("noPackagesInstallationPolling");
            add("removeViewOnDestroy");
            add("bannerMultipleInstances");
            add("lastUpdateTimeRemoval");
            add("isnFileSystemAPI");
            add("controlActivityLifecycle");
            add("bannersOpenMeasurement");
            add("initRecovery");
        }
    }

    private FeaturesManager() {
        if (d != null) {
            throw new RuntimeException("Use getInstance() method to get the single instance of this class.");
        }
        this.a = new HashMap();
    }

    public static FeaturesManager getInstance() {
        if (d == null) {
            synchronized (FeaturesManager.class) {
                if (d == null) {
                    d = new FeaturesManager();
                }
            }
        }
        return d;
    }

    public ArrayList<String> a() {
        return new ArrayList<>(this.b);
    }

    public JSONObject getDataManagerConfig() {
        JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
        return networkConfiguration.has("dataManager") ? networkConfiguration.optJSONObject("dataManager") : IronSourceVideoBridge.jsonObjectInit();
    }

    public int getDebugMode() {
        Integer num = 0;
        try {
            if (this.a.containsKey(e)) {
                num = (Integer) this.a.get(e);
            }
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public n8 getFeatureFlagCatchUrlError() {
        return new n8(SDKUtils.getNetworkConfiguration().optJSONObject("curlError"));
    }

    public o8 getFeatureFlagClickCheck() {
        return new o8(SDKUtils.getNetworkConfiguration());
    }

    public ve getFeatureFlagHealthCheck() {
        JSONObject jSONObjectA = this.c.a("healthCheck");
        return jSONObjectA instanceof JSONObject ? new ve(jSONObjectA) : new ve(null);
    }

    public int getInitRecoverTrials() {
        JSONObject jSONObjectOptJSONObject = SDKUtils.getNetworkConfiguration().optJSONObject("init");
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optInt("recoverTrials", 0);
        }
        return 0;
    }

    public xs getSessionHistoryConfig() {
        JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
        return new xs(networkConfiguration.has("sessionHistory") ? networkConfiguration.optJSONObject("sessionHistory") : IronSourceVideoBridge.jsonObjectInit());
    }

    public boolean getStopUseOnResumeAndPause() {
        return Boolean.TRUE.equals(this.c.c("stopUseOnResumeAndPause"));
    }

    public void updateDebugConfigurations(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.a = map;
    }
}
