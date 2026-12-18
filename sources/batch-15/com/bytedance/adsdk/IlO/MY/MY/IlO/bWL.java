package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class bWL extends cl {
    public bWL() {
        super(com.bytedance.adsdk.IlO.MY.tV.EO.NV);
    }

    public Object IlO(Map<String, JSONObject> map) {
        Object objIlO = ((cl) this).IlO.IlO(map);
        Object objIlO2 = ((cl) this).MY.IlO(map);
        if (objIlO == null && objIlO2 == null) {
            return Boolean.FALSE;
        }
        if (objIlO == null && objIlO2 != null) {
            return Boolean.TRUE;
        }
        if (objIlO == null || objIlO2 != null) {
            return ((objIlO instanceof Number) && (objIlO2 instanceof Number)) ? Boolean.valueOf(!com.bytedance.adsdk.IlO.MY.Cc.IlO.MY.IlO((Number) objIlO, (Number) objIlO2)) : Boolean.valueOf(!objIlO.equals(objIlO2));
        }
        return Boolean.TRUE;
    }
}
