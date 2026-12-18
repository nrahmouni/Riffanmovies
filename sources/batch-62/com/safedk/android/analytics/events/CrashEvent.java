package com.safedk.android.analytics.events;

import android.os.Build;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.events.base.StatsEventWithBundle;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.k;
import java.io.IOException;
import java.io.Serializable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class CrashEvent extends StatsEventWithBundle implements Serializable {
    protected static final String a = "is_caught";
    protected static final String b = "is_emulator";
    protected static final String c = "is_debug";
    protected static final String d = "generic";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f34e = "report";
    public static final String f = "events";
    public static final String g = "sdk_versions_map";
    public static final String h = "sdk_key";
    private static final String j = "CrashEvent";
    private static final long serialVersionUID = 0;

    public CrashEvent(JSONObject report) {
        super(null, StatsCollector.EventType.l, report);
    }

    public CrashEvent(String sdk, StatsCollector.EventType eventType, JSONObject report) {
        super(sdk, eventType, report);
    }

    public JSONObject d() throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put(f34e, jSONObject2);
        JSONArray jSONArray = new JSONArray();
        jSONObject2.put(f, jSONArray);
        JSONObject jSONObjectD = super.d();
        jSONObjectD.put(StatsEvent.z, b().toString());
        jSONObjectD.put(StatsEvent.A, this.G);
        jSONObjectD.put(a, a());
        jSONObjectD.put(b, Build.FINGERPRINT.contains(d));
        jSONObjectD.put(c, SafeDK.getInstance().n());
        String string = "{}";
        JSONObject jSONObjectO = SafeDK.getInstance().O();
        if (jSONObjectO != null) {
            string = jSONObjectO.toString();
            Logger.d(j, "sdkVersionsJSON=" + jSONObjectO.toString());
        } else {
            Logger.d(j, "sdkVersionsJSON is null");
        }
        jSONObjectD.put(g, string);
        jSONArray.put(jSONObjectD);
        jSONObject2.put("metadata", k.a(SafeDK.getInstance().w().c()));
        jSONObject.put(h, SafeDK.getInstance().w().a());
        return jSONObject;
    }

    protected boolean a() {
        return false;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public StatsCollector.EventType b() {
        return StatsCollector.EventType.l;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public String c() {
        return "";
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public void a(StatsEvent statsEvent) {
    }
}
