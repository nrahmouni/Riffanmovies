package com.inmobi.media;

import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b1 extends x5 {
    public final int g;
    public final String h;

    public b1(String str, int i, String str2) {
        wh.p.g(str2, "trace");
        StringBuilder sb = new StringBuilder("reason - ");
        sb.append(i);
        sb.append(" description - ");
        sb.append(str == null ? "ApplicationExit" : str);
        String string = sb.toString();
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        wh.p.g("AppExitEvent", com.ironsource.a9.o);
        wh.p.g(string, "message");
        wh.p.g(str2, "trace");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(com.ironsource.a9.o, "AppExitEvent");
            jSONObject.put("message", string);
            jSONObject.put("stack", str2);
        } catch (JSONException e) {
            e.toString();
        }
        String string2 = jSONObject.toString();
        wh.p.f(string2, "toString(...)");
        super("AppExitReasonReporting", "AppExitReasonEvent", string2);
        this.g = i;
        this.h = str2;
    }
}
