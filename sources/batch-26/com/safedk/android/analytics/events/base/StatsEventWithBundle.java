package com.safedk.android.analytics.events.base;

import android.util.Base64;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.utils.k;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class StatsEventWithBundle extends StatsEvent implements Serializable {
    private static final String a = "CrashEvent";
    private static final String b = "report";
    protected static final String i = "metadata";
    private JSONObject c;

    public StatsEventWithBundle(String sdk, StatsCollector.EventType eventType, JSONObject report) {
        super(sdk, eventType);
        this.E = eventType;
        this.C = sdk;
        this.G = k.b(System.currentTimeMillis());
        this.c = report;
    }

    public JSONObject d() throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject();
        k.b(a, "report : " + this.c);
        jSONObject.put(b, a(this.c.toString().replace("\\/", "/")));
        return jSONObject;
    }

    private String a(String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(str.getBytes());
        gZIPOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return new String(Base64.encode(byteArray, 2));
    }
}
