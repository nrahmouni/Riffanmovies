package com.bytedance.sdk.component.Cc.tV.MY;

import android.text.TextUtils;
import com.bytedance.sdk.component.Cc.xF;
import com.bytedance.sdk.component.utils.zPa;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class MY implements vCE {
    public String IlO() {
        return "generate_key";
    }

    public boolean IlO(com.bytedance.sdk.component.Cc.tV.EO.EO eo, xF xFVar, com.bytedance.sdk.component.Cc.tV.EO.IlO ilO) {
        if (TextUtils.isEmpty(eo.NV())) {
            String strIlO = IlO(eo);
            eo.MY(strIlO);
            eo.IlO(strIlO);
        }
        eo.IlO();
        return true;
    }

    private String IlO(com.bytedance.sdk.component.Cc.tV.EO.EO eo) {
        return zPa.IlO(eo.IlO());
    }
}
