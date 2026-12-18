package com.inmobi.media;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class u8 {
    public static final /* synthetic */ int f = 0;
    public final int a;
    public final String b;
    public Map c;
    public final String d;
    public HashMap e;

    public u8(String str, int i, String str2, HashMap map) {
        wh.p.g(str, "url");
        wh.p.g(str2, "eventType");
        wh.p.g("url_ping", "trackerType");
        wh.p.g(str, "url");
        wh.p.g(str2, "eventType");
        this.a = i;
        this.b = str2;
        this.c = map;
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = wh.p.i(str.charAt(!z ? i2 : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        this.d = i7.a(length, 1, str, i2);
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "url_ping");
            jSONObject.put("url", this.d);
            jSONObject.put("eventType", this.b);
            jSONObject.put("eventId", this.a);
            boolean z = p9.a;
            Map map = this.c;
            if (map == null) {
                map = new HashMap();
            }
            jSONObject.put("extras", p9.a(",", map));
            String string = jSONObject.toString();
            wh.p.f(string, "toString(...)");
            return string;
        } catch (JSONException e) {
            wh.p.f("u8", "TAG");
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            return "";
        }
    }
}
