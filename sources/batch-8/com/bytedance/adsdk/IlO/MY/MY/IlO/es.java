package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class es extends cl {
    private static final ThreadLocal<StringBuilder> tV = new ThreadLocal<StringBuilder>() { // from class: com.bytedance.adsdk.IlO.MY.MY.IlO.es.1
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public es() {
        super(com.bytedance.adsdk.IlO.MY.tV.EO.EV);
    }

    public Object IlO(Map<String, JSONObject> map) {
        Object objIlO;
        Object objIlO2 = ((cl) this).IlO.IlO(map);
        if (objIlO2 == null || (objIlO = ((cl) this).MY.IlO(map)) == null) {
            return null;
        }
        if (!(objIlO2 instanceof String) && !(objIlO instanceof String)) {
            return com.bytedance.adsdk.IlO.MY.Cc.IlO.lEW.IlO((Number) objIlO2, (Number) objIlO);
        }
        StringBuilder sb = tV.get();
        sb.append(objIlO2);
        sb.append(objIlO);
        String string = sb.toString();
        sb.setLength(0);
        return string;
    }
}
