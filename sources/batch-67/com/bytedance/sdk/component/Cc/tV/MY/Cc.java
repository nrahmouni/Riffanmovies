package com.bytedance.sdk.component.Cc.tV.MY;

import com.bytedance.sdk.component.Cc.xF;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class Cc implements vCE {
    public String IlO() {
        return "check_duplicate";
    }

    public boolean IlO(com.bytedance.sdk.component.Cc.tV.EO.EO eo, xF xFVar, com.bytedance.sdk.component.Cc.tV.EO.IlO ilO) {
        List copyOnWriteArrayList;
        String strXF = eo.xF();
        Map mapDmF = eo.cl().DmF();
        eo.rp();
        eo.IlO();
        synchronized (mapDmF) {
            copyOnWriteArrayList = (List) mapDmF.get(strXF);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList();
                mapDmF.put(strXF, copyOnWriteArrayList);
            }
        }
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(eo);
            if (copyOnWriteArrayList.size() <= 1) {
                return true;
            }
            eo.rp();
            eo.IlO();
            return false;
        }
    }
}
