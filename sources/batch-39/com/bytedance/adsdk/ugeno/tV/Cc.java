package com.bytedance.adsdk.ugeno.tV;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class Cc implements EO {
    public List<MY> IlO() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MY("update") { // from class: com.bytedance.adsdk.ugeno.tV.Cc.1
            public com.bytedance.adsdk.ugeno.tV.MY.IlO IlO(com.bytedance.adsdk.ugeno.MY.EO eo, String str, vCE.IlO ilO) {
                return new com.bytedance.adsdk.ugeno.tV.MY.tV(eo, str, ilO);
            }
        });
        arrayList.add(new MY("emit") { // from class: com.bytedance.adsdk.ugeno.tV.Cc.2
            public com.bytedance.adsdk.ugeno.tV.MY.IlO IlO(com.bytedance.adsdk.ugeno.MY.EO eo, String str, vCE.IlO ilO) {
                return new com.bytedance.adsdk.ugeno.tV.MY.MY(eo, str, ilO);
            }
        });
        return arrayList;
    }
}
