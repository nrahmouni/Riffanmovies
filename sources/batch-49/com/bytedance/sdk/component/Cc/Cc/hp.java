package com.bytedance.sdk.component.Cc.Cc;

import com.bytedance.sdk.component.Cc.zPa;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class hp<T> extends IlO {
    private boolean EO;
    private T IlO;
    private com.bytedance.sdk.component.Cc.vCE MY;

    private Map<String, String> MY() {
        com.bytedance.sdk.component.Cc.vCE vce = this.MY;
        if (vce != null) {
            return vce.Cc();
        }
        return null;
    }

    public String IlO() {
        return "success";
    }

    public hp(T t, com.bytedance.sdk.component.Cc.vCE vce, boolean z) {
        this.IlO = t;
        this.MY = vce;
        this.EO = z;
    }

    private void MY(com.bytedance.sdk.component.Cc.EO.EO eo) {
        zPa zpaLEW = eo.lEW();
        if (zpaLEW != null) {
            zpaLEW.IlO(new com.bytedance.sdk.component.Cc.EO.tV().IlO(eo, this.IlO, MY(), this.EO));
        }
    }

    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        String strOeT = eo.oeT();
        Map<String, List<com.bytedance.sdk.component.Cc.EO.EO>> mapLEW = eo.cL().lEW();
        List<com.bytedance.sdk.component.Cc.EO.EO> list = mapLEW.get(strOeT);
        if (list == null) {
            MY(eo);
            return;
        }
        synchronized (list) {
            Iterator<com.bytedance.sdk.component.Cc.EO.EO> it = list.iterator();
            while (it.hasNext()) {
                MY(it.next());
            }
            list.clear();
            mapLEW.remove(strOeT);
        }
    }
}
