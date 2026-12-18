package com.bytedance.sdk.component.Cc.Cc;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class Cc extends IlO {
    private byte[] IlO;
    private com.bytedance.sdk.component.Cc.vCE MY;

    public String IlO() {
        return "decode";
    }

    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        com.bytedance.sdk.component.Cc.EO.vCE vceCL = eo.cL();
        com.bytedance.sdk.component.Cc.EO.MY.IlO IlO = vceCL.IlO(eo);
        try {
            eo.AXM();
            Bitmap bitmapIlO = IlO.IlO(this.IlO);
            if (bitmapIlO == null) {
                IlO(1002, "decode failed bitmap null", null, eo);
                return;
            }
            eo.IlO(new hp(bitmapIlO, this.MY, false));
            vceCL.IlO(eo.es()).IlO(eo.NV(), bitmapIlO);
        } catch (Throwable th) {
            IlO(1002, "decode failed:" + th.getMessage(), th, eo);
        }
    }

    public Cc(byte[] bArr, com.bytedance.sdk.component.Cc.vCE vce) {
        this.IlO = bArr;
        this.MY = vce;
    }

    private void IlO(int i, String str, Throwable th, com.bytedance.sdk.component.Cc.EO.EO eo) {
        if (this.MY == null) {
            eo.IlO(new EV());
        } else {
            eo.IlO(new lEW(i, str, th));
        }
    }
}
