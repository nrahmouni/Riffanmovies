package com.safedk.android.analytics.events;

import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.events.base.StatsEvent;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class CaughtCrashEvent extends CrashEvent implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f31j = "CaughtCrashEvent";
    private static final long serialVersionUID = 0;

    public CaughtCrashEvent(JSONObject report) {
        super(null, StatsCollector.EventType.l, report);
    }

    protected boolean a() {
        return true;
    }

    public StatsCollector.EventType b() {
        return StatsCollector.EventType.l;
    }

    public String c() {
        return "";
    }

    public void a(StatsEvent statsEvent) {
    }
}
