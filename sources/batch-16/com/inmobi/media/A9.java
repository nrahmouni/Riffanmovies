package com.inmobi.media;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class A9 extends u8 {
    public final String g;
    public final String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A9(String str, String str2, String str3, HashMap map) {
        super(str3, 0, "OMID_VIEWABILITY", map);
        wh.p.g(str, "vendorKey");
        wh.p.g(str3, "url");
        wh.p.g("OMID_VIEWABILITY", "eventType");
        this.h = str;
        this.g = str2;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "url_ping");
            jSONObject.put("url", ((u8) this).d);
            jSONObject.put("eventType", ((u8) this).b);
            jSONObject.put("eventId", ((u8) this).a);
            if (y2.a(this.h)) {
                jSONObject.put("vendorKey", this.h);
            }
            if (y2.a(this.g)) {
                jSONObject.put("verificationParams", this.g);
            }
            Map map = ((u8) this).c;
            boolean z = p9.a;
            if (map == null) {
                map = new HashMap();
            }
            jSONObject.put("extras", p9.a(",", map));
            String string = jSONObject.toString();
            wh.p.f(string, "toString(...)");
            return string;
        } catch (JSONException e) {
            wh.p.f("A9", "TAG");
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            return "";
        }
    }
}
