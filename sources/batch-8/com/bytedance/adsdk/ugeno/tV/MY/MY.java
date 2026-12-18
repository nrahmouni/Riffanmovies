package com.bytedance.adsdk.ugeno.tV.MY;

import com.bytedance.adsdk.ugeno.tV.vCE;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MY extends IlO {
    private List<com.bytedance.adsdk.ugeno.tV.IlO.tV> lEW;

    public void IlO() {
        com.bytedance.adsdk.ugeno.tV.IlO.EO eoIlO;
        Map map = ((IlO) this).vCE;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = (String) ((IlO) this).vCE.get("name");
        com.bytedance.adsdk.ugeno.tV.IlO.IlO ilOZLG = ((IlO) this).EO.zLG();
        if (ilOZLG == null || (eoIlO = ilOZLG.IlO(str)) == null) {
            return;
        }
        eoIlO.IlO(str);
    }

    public MY(com.bytedance.adsdk.ugeno.MY.EO eo, String str, vCE.IlO ilO) {
        super(eo, str, ilO);
        this.lEW = new CopyOnWriteArrayList();
    }
}
