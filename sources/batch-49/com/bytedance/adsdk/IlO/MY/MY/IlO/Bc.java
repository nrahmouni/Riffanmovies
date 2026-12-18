package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class Bc implements com.bytedance.adsdk.IlO.MY.MY.IlO {
    private final Object IlO;

    public Object IlO(Map<String, JSONObject> map) {
        return this.IlO;
    }

    public com.bytedance.adsdk.IlO.MY.tV.Cc IlO() {
        return com.bytedance.adsdk.IlO.MY.tV.vCE.EV;
    }

    public String MY() {
        Object obj = this.IlO;
        return obj != null ? obj.toString() : "NULL";
    }

    public String toString() {
        return "KeywordNode [keywordValue=" + this.IlO + "]";
    }

    public Bc(String str) {
        if (str.equalsIgnoreCase("true")) {
            this.IlO = Boolean.TRUE;
        } else if (str.equalsIgnoreCase("false")) {
            this.IlO = Boolean.FALSE;
        } else {
            if (str.equalsIgnoreCase("null")) {
                this.IlO = null;
                return;
            }
            throw new IllegalArgumentException();
        }
    }
}
