package com.inmobi.media;

import android.net.Uri;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class AbstractC0027l {
    public static String a(C0025j c0025j, File file, long j, long j2) {
        wh.p.g(c0025j, "asset");
        wh.p.g(file, com.ironsource.a9.h.b);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(com.ironsource.a9.h.H, c0025j.b);
            jSONObject.put("saved_url", Uri.fromFile(file));
            jSONObject.put("size_in_bytes", file.length());
            jSONObject.put("download_started_at", j);
            jSONObject.put("download_ended_at", j2);
        } catch (JSONException e) {
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        }
        String string = jSONObject.toString();
        wh.p.f(string, "toString(...)");
        return fi.y.K(string, "\"", "\\\"", false, 4, null);
    }
}
