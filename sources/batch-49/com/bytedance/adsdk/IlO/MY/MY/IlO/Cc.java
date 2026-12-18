package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class Cc extends cl {
    public Cc() {
        super(com.bytedance.adsdk.IlO.MY.tV.EO.DmF);
    }

    public Object IlO(Map<String, JSONObject> map) {
        Object objIlO;
        Object objIlO2 = ((cl) this).IlO.IlO(map);
        if (objIlO2 == null || (objIlO = ((cl) this).MY.IlO(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.bytedance.adsdk.IlO.MY.Cc.IlO.tV.IlO(objIlO2, (Number) objIlO)).booleanValue());
    }
}
