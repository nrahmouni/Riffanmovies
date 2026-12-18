package com.inmobi.media;

import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Zc {
    public final byte a;
    public final String b;

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            byte b = this.a;
            String str = IronSourceConstants.a.d;
            if (b != 0) {
                if (b == 1) {
                    str = "static";
                } else if (b == 2) {
                    str = "html";
                } else if (b == 3) {
                    str = "iframe";
                }
            }
            jSONObject.put("type", str);
            jSONObject.put("content", this.b);
            String string = jSONObject.toString();
            wh.p.f(string, "toString(...)");
            return string;
        } catch (JSONException e) {
            List list = ad.h;
            wh.p.f("ad", "access$getTAG$cp(...)");
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            return RootConfig.DEFAULT_URL;
        }
    }

    public Zc(byte b, String str) {
        this.a = b;
        this.b = str;
    }
}
