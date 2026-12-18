package com.bytedance.sdk.component.Cc.Cc;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EO extends IlO {
    public String IlO() {
        return "generate_key";
    }

    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        if (TextUtils.isEmpty(eo.NV())) {
            com.bytedance.sdk.component.Cc.rp rpVarVCE = eo.cL().vCE();
            eo.MY(rpVarVCE.IlO(eo));
            eo.IlO(rpVarVCE.MY(eo));
        }
        eo.IlO(new Bc());
    }
}
