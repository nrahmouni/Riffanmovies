package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class S2 {
    public final Config a;
    public final int b;
    public N2 c;

    public S2(JSONObject jSONObject, Config config) {
        wh.p.g(config, "config");
        this.a = config;
        int i = -1;
        this.b = -1;
        if (jSONObject != null) {
            try {
                int i2 = jSONObject.getInt("status");
                if (i2 == 200) {
                    i = 200;
                } else if (i2 == 304) {
                    i = 304;
                } else if (i2 == 404) {
                    i = 404;
                } else if (i2 == 500) {
                    i = 500;
                }
                this.b = i;
                if (i != 200) {
                    if (i == 304) {
                        wh.p.f("W2", "access$getTAG$cp(...)");
                        config.getType();
                        return;
                    } else {
                        N2 n2 = new N2((byte) 1, "Internal error");
                        wh.p.f("W2", "access$getTAG$cp(...)");
                        config.getType();
                        this.c = n2;
                        return;
                    }
                }
                JSONObject jSONObject2 = jSONObject.getJSONObject("content");
                C2 c2 = Config.Companion;
                String type = config.getType();
                wh.p.d(jSONObject2);
                String accountId$media_release = config.getAccountId$media_release();
                long jCurrentTimeMillis = System.currentTimeMillis();
                c2.getClass();
                Config configA = C2.a(type, jSONObject2, accountId$media_release, jCurrentTimeMillis);
                if (configA == null) {
                    this.c = new N2((byte) 3, "The received config has failed backend contract.");
                } else {
                    this.a = configA;
                }
                wh.p.f("W2", "access$getTAG$cp(...)");
                this.a.getType();
                this.a.isValid();
                if (this.a.isValid()) {
                    return;
                }
                N2 n3 = new N2((byte) 2, "The received config has failed validation.");
                wh.p.f("W2", "access$getTAG$cp(...)");
                this.a.getType();
                this.c = n3;
            } catch (JSONException e) {
                String localizedMessage = e.getLocalizedMessage();
                N2 n4 = new N2((byte) 2, localizedMessage == null ? "Exception in config validation" : localizedMessage);
                this.a.getType();
                this.c = n4;
            }
        }
    }
}
