package com.inmobi.media;

import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zd extends x5 {
    public final StackTraceElement[] g;

    public zd(StackTraceElement[] stackTraceElementArr) {
        wh.p.g(stackTraceElementArr, "stackTrace");
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        wh.p.g("Blocked", "name");
        wh.p.g("MainThreadBlocked", "message");
        wh.p.g(stackTraceElementArr, "stackTrace");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", "Blocked");
            jSONObject.put("message", "MainThreadBlocked");
            jSONObject.put("stack", Xc.a(stackTraceElementArr));
        } catch (JSONException e) {
            e.toString();
        }
        String string = jSONObject.toString();
        wh.p.f(string, "toString(...)");
        super("ANRWatchDog", "ANRWatchDogEvent", string);
        this.g = stackTraceElementArr;
    }
}
