package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class xF implements com.bytedance.adsdk.IlO.MY.MY.MY {
    private com.bytedance.adsdk.IlO.MY.MY.IlO EO;
    private com.bytedance.adsdk.IlO.MY.MY.IlO IlO;
    private com.bytedance.adsdk.IlO.MY.MY.IlO MY;

    public Object IlO(Map<String, JSONObject> map) {
        Object objIlO = this.IlO.IlO(map);
        if (objIlO == null) {
            return null;
        }
        return ((Boolean) objIlO).booleanValue() ? this.MY.IlO(map) : this.EO.IlO(map);
    }

    public void MY(com.bytedance.adsdk.IlO.MY.MY.IlO ilO) {
        this.MY = ilO;
    }

    public void EO(com.bytedance.adsdk.IlO.MY.MY.IlO ilO) {
        this.EO = ilO;
    }

    public String MY() {
        return this.IlO.MY() + "?" + this.MY.MY() + ":" + this.EO.MY();
    }

    public String toString() {
        return MY();
    }

    public com.bytedance.adsdk.IlO.MY.tV.Cc IlO() {
        return com.bytedance.adsdk.IlO.MY.tV.vCE.IlO;
    }

    public void IlO(com.bytedance.adsdk.IlO.MY.MY.IlO ilO) {
        this.IlO = ilO;
    }
}
