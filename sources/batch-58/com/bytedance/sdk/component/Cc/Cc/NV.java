package com.bytedance.sdk.component.Cc.Cc;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.Cc.cl;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class NV extends IlO {
    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public String IlO() {
        return "memory_cache";
    }

    private Bitmap EO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        return (Bitmap) eo.cL().IlO(eo.es()).IlO(eo.NV());
    }

    private Bitmap MY(com.bytedance.sdk.component.Cc.EO.EO eo) {
        Collection collectionIlO = eo.cL().IlO();
        Bitmap bitmap = null;
        if (collectionIlO == null) {
            return null;
        }
        Iterator it = collectionIlO.iterator();
        while (it.hasNext() && (bitmap = (Bitmap) ((cl) it.next()).IlO(eo.NV())) == null) {
        }
        return bitmap;
    }

    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        Bitmap bitmapMY;
        int iRp = eo.rp();
        if (iRp != 2 && iRp != 1) {
            bitmapMY = null;
        } else if (!eo.xF() && !eo.es().DmF()) {
            bitmapMY = EO(eo);
        } else {
            bitmapMY = MY(eo);
        }
        if (bitmapMY == null) {
            eo.IlO(new rp());
        } else {
            eo.IlO(new hp(bitmapMY, null, false));
        }
    }
}
