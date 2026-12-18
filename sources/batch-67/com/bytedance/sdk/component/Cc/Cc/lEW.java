package com.bytedance.sdk.component.Cc.Cc;

import com.bytedance.sdk.component.Cc.zPa;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class lEW extends IlO {
    private String EO;
    private Throwable IlO;
    private int MY;

    public String IlO() {
        return "failed";
    }

    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        eo.IlO(new com.bytedance.sdk.component.Cc.EO.IlO(this.MY, this.EO, this.IlO));
        String strOeT = eo.oeT();
        Map mapLEW = eo.cL().lEW();
        List list = (List) mapLEW.get(strOeT);
        if (list == null) {
            MY(eo);
            return;
        }
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MY((com.bytedance.sdk.component.Cc.EO.EO) it.next());
            }
            list.clear();
            mapLEW.remove(strOeT);
        }
    }

    public lEW(int i, String str, Throwable th) {
        this.MY = i;
        this.EO = str;
        this.IlO = th;
    }

    private void MY(com.bytedance.sdk.component.Cc.EO.EO eo) {
        zPa zpaLEW = eo.lEW();
        if (zpaLEW != null) {
            zpaLEW.IlO(this.MY, this.EO, this.IlO);
        }
    }
}
