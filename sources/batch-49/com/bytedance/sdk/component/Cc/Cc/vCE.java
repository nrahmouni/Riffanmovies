package com.bytedance.sdk.component.Cc.Cc;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class vCE extends IlO {
    public String IlO() {
        return "disk_cache";
    }

    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        String strDmF = eo.DmF();
        byte[] bArrIlO = (eo.xF() || eo.es().DmF()) ? IlO(eo, strDmF) : MY(eo, strDmF);
        if (bArrIlO == null) {
            eo.IlO(new EV());
        } else {
            eo.IlO(new MY(bArrIlO, null));
            eo.cL().MY(eo.es()).IlO(strDmF, bArrIlO);
        }
    }

    private byte[] MY(com.bytedance.sdk.component.Cc.EO.EO eo, String str) {
        com.bytedance.sdk.component.Cc.EO EO = eo.cL().EO(eo.es());
        if (EO == null) {
            return null;
        }
        return (byte[]) EO.IlO(str);
    }

    private byte[] IlO(com.bytedance.sdk.component.Cc.EO.EO eo, String str) {
        eo.cL().EO(eo.es());
        Collection<com.bytedance.sdk.component.Cc.EO> collectionEO = eo.cL().EO();
        if (collectionEO == null) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.Cc.EO> it = collectionEO.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next().IlO(str);
            if (bArr != null) {
                return bArr;
            }
        }
        return null;
    }
}
