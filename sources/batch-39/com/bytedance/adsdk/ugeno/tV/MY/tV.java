package com.bytedance.adsdk.ugeno.tV.MY;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.tV.vCE;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class tV extends IlO {
    @Override // com.bytedance.adsdk.ugeno.tV.MY.IlO
    public void IlO() {
        Map<String, String> map = this.vCE;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.vCE.get("id");
        if (TextUtils.isEmpty(str)) {
            IlO(this.EO);
            return;
        }
        com.bytedance.adsdk.ugeno.MY.EO eo = this.EO;
        com.bytedance.adsdk.ugeno.MY.EO eoMY = eo.MY(eo);
        if (eoMY == null) {
            return;
        }
        IlO(eoMY.EO(str));
    }

    public tV(com.bytedance.adsdk.ugeno.MY.EO eo, String str, vCE.IlO ilO) {
        super(eo, str, ilO);
    }

    private void IlO(com.bytedance.adsdk.ugeno.MY.EO eo) {
        if (eo == null) {
            return;
        }
        for (String str : this.vCE.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "id")) {
                eo.IlO(str, this.vCE.get(str));
            }
        }
        eo.IlO(this.vCE.containsKey("width"), this.vCE.containsKey("height"));
        eo.MY();
    }
}
