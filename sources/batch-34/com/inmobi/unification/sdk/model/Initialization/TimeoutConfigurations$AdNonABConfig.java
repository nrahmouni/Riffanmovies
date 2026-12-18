package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Ec;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@Keep
public final class TimeoutConfigurations$AdNonABConfig {
    private JSONObject loadRetryInterval;
    private JSONObject loadTimeout;
    private JSONObject maxLoadRetries;
    private JSONObject muttTimeout;

    public TimeoutConfigurations$AdNonABConfig() {
        this.loadTimeout = new JSONObject();
        this.muttTimeout = new JSONObject();
        this.loadRetryInterval = new JSONObject();
        this.maxLoadRetries = new JSONObject();
    }

    public final JSONObject getLoadTimeout() {
        return this.loadTimeout;
    }

    public final JSONObject getMaxRetries() {
        return this.maxLoadRetries;
    }

    public final JSONObject getMuttTimeout() {
        return this.muttTimeout;
    }

    public final JSONObject getRetryInterval() {
        return this.loadRetryInterval;
    }

    public final boolean isValid() {
        Ec.Companion.getClass();
        return ((Boolean) Ec.W().invoke(this.muttTimeout, 0)).booleanValue() && ((Boolean) Ec.W().invoke(this.loadTimeout, 0)).booleanValue() && ((Boolean) Ec.W().invoke(this.loadRetryInterval, 1)).booleanValue() && ((Boolean) Ec.W().invoke(this.maxLoadRetries, 1)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TimeoutConfigurations$AdNonABConfig(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this();
        p.g(jSONObject, "loadTimeout");
        p.g(jSONObject2, "muttTimeout");
        p.g(jSONObject3, "retryInterval");
        p.g(jSONObject4, "maxRetries");
        this.loadTimeout = jSONObject;
        this.muttTimeout = jSONObject2;
        this.loadRetryInterval = jSONObject3;
        this.maxLoadRetries = jSONObject4;
    }
}
