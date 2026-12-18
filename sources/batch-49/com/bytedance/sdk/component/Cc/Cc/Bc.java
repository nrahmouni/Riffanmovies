package com.bytedance.sdk.component.Cc.Cc;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class Bc extends IlO {
    public String IlO() {
        return "check_duplicate";
    }

    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        List<com.bytedance.sdk.component.Cc.EO.EO> linkedList;
        String strOeT = eo.oeT();
        Map<String, List<com.bytedance.sdk.component.Cc.EO.EO>> mapLEW = eo.cL().lEW();
        synchronized (mapLEW) {
            linkedList = mapLEW.get(strOeT);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
            }
        }
        synchronized (linkedList) {
            linkedList.add(eo);
            mapLEW.put(strOeT, linkedList);
            if (linkedList.size() <= 1) {
                eo.IlO(new tV());
            }
        }
    }
}
