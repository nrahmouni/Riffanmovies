package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ea implements com.bytedance.adsdk.IlO.MY.MY.IlO {
    private Number IlO;

    public Object IlO(Map<String, JSONObject> map) {
        return this.IlO;
    }

    public com.bytedance.adsdk.IlO.MY.tV.Cc IlO() {
        return com.bytedance.adsdk.IlO.MY.tV.vCE.Bc;
    }

    public String MY() {
        return this.IlO.toString();
    }

    public ea(String str) {
        if (str.indexOf(46) >= 0) {
            Float fValueOf = Float.valueOf(str);
            this.IlO = fValueOf;
            if (Float.isInfinite(fValueOf.floatValue())) {
                this.IlO = Double.valueOf(str);
                return;
            }
            return;
        }
        try {
            this.IlO = Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            this.IlO = Long.valueOf(str);
        }
    }

    public String toString() {
        return MY();
    }
}
