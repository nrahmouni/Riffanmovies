package com.bytedance.adsdk.ugeno.tV.EO;

import com.bytedance.adsdk.ugeno.tV.vCE;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MY extends com.bytedance.adsdk.ugeno.tV.MY.IlO {
    @Override // com.bytedance.adsdk.ugeno.tV.MY.IlO
    public void IlO() {
        if (this.EO == null) {
            return;
        }
        int iIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO(this.vCE.get("position"), 0);
        com.bytedance.adsdk.ugeno.MY.EO eo = this.EO;
        com.bytedance.adsdk.ugeno.MY.EO eoMY = eo.MY(eo);
        if (eoMY == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.MY.EO eoTV = eoMY.tV("SwiperView");
        if (eoTV instanceof com.bytedance.adsdk.ugeno.MY) {
            ((com.bytedance.adsdk.ugeno.MY) eoTV).IlO(iIlO);
        }
    }

    public MY(com.bytedance.adsdk.ugeno.MY.EO eo, String str, vCE.IlO ilO) {
        super(eo, str, ilO);
    }
}
