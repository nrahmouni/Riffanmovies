package com.bytedance.sdk.openadsdk.tV.IlO;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class MY {
    public int tV;
    public AtomicInteger IlO = new AtomicInteger(0);
    public AtomicInteger MY = new AtomicInteger(0);
    public AtomicLong EO = new AtomicLong(0L);
    public AtomicInteger Cc = new AtomicInteger(0);
    public Map<Integer, Integer> vCE = new HashMap();
    public AtomicBoolean Bc = new AtomicBoolean(false);

    public JSONObject IlO() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.IlO.get());
            jSONObject.put("fail", this.MY.get());
            jSONObject.put("type", this.tV);
            jSONObject.put("duration", this.EO.get() / ((long) this.IlO.get()));
            JSONObject jSONObject2 = new JSONObject();
            if (this.vCE.size() > 0) {
                for (Map.Entry<Integer, Integer> entry : this.vCE.entrySet()) {
                    jSONObject2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            jSONObject.put("fail_error_code", jSONObject2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject MY() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.IlO.get());
            jSONObject.put("fail", this.MY.get());
            jSONObject.put("type", this.tV);
            jSONObject.put("time", this.Cc.get());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public MY(int i) {
        this.tV = i;
    }
}
