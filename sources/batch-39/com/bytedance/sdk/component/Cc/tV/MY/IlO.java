package com.bytedance.sdk.component.Cc.tV.MY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.Cc.xF;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IlO<T> implements vCE {
    @Override // com.bytedance.sdk.component.Cc.tV.MY.vCE
    public String IlO() {
        return "bitmap_cache";
    }

    @Override // com.bytedance.sdk.component.Cc.tV.MY.vCE
    public boolean IlO(com.bytedance.sdk.component.Cc.tV.EO.EO eo, xF xFVar, com.bytedance.sdk.component.Cc.tV.EO.IlO ilO) {
        Bitmap bitmap;
        String strNV = eo.NV();
        eo.IlO();
        com.bytedance.sdk.component.Cc.MY myCL = eo.cL();
        com.bytedance.sdk.component.Cc.tV.EO.vCE vceCl = eo.cl();
        if (myCL == null || vceCl == null || !myCL.Cc() || !IlO(eo) || (bitmap = (Bitmap) vceCl.IlO(myCL).IlO(strNV)) == null) {
            return true;
        }
        eo.IlO();
        ilO.IlO(new com.bytedance.sdk.component.Cc.tV.EO.tV().IlO(eo, bitmap, null, false));
        return false;
    }

    private boolean IlO(com.bytedance.sdk.component.Cc.tV.EO.EO eo) {
        int iRp = eo.rp();
        return iRp == 1 || iRp == 2;
    }
}
