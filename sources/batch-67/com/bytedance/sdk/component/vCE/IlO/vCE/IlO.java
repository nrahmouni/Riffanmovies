package com.bytedance.sdk.component.vCE.IlO.vCE;

import com.bytedance.sdk.component.vCE.IlO.lEW;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class IlO {
    private static volatile MY IlO;

    public static MY IlO() {
        if (IlO == null) {
            synchronized (MY.class) {
                if (IlO == null) {
                    IlO = new EO(lEW.Bc().vCE(), new vCE(lEW.Bc().vCE()));
                }
            }
        }
        return IlO;
    }
}
