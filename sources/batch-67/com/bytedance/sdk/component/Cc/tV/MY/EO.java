package com.bytedance.sdk.component.Cc.tV.MY;

import androidx.core.view.PointerIconCompat;
import com.bytedance.sdk.component.Cc.es;
import com.bytedance.sdk.component.Cc.xF;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class EO implements vCE {
    public String IlO() {
        return "data_intercept";
    }

    public boolean IlO(com.bytedance.sdk.component.Cc.tV.EO.EO eo, xF xFVar, com.bytedance.sdk.component.Cc.tV.EO.IlO ilO) {
        com.bytedance.sdk.component.Cc.MY myCL = eo.cL();
        com.bytedance.sdk.component.Cc.tV.EO.vCE vceCl = eo.cl();
        byte[] bArrIlO = null;
        if (myCL != null && vceCl != null) {
            if (myCL.vCE()) {
                if (xFVar != null) {
                    xFVar.IlO("data_cache", eo);
                }
                es esVarMY = vceCl.MY(myCL);
                bArrIlO = esVarMY != null ? (byte[]) esVarMY.IlO(eo.DmF()) : null;
                if (xFVar != null) {
                    xFVar.MY("data_cache", eo);
                }
                eo.DmF();
                eo.IlO();
            }
            if (myCL.Bc() && bArrIlO == null) {
                if (xFVar != null) {
                    xFVar.IlO("disk_cache", eo);
                }
                byte[] bArrIlO2 = IlO(myCL, vceCl, eo.DmF());
                if (bArrIlO2 != null) {
                    IlO(eo.cL(), vceCl, eo.DmF(), bArrIlO2);
                }
                if (xFVar != null) {
                    xFVar.MY("disk_cache", eo);
                }
                eo.DmF();
                eo.IlO();
                bArrIlO = bArrIlO2;
            }
        }
        if (vceCl != null && bArrIlO == null) {
            if (xFVar != null) {
                xFVar.IlO("net_request", eo);
            }
            bArrIlO = IlO(vceCl, eo, ilO);
            eo.DmF();
            eo.IlO();
            if (xFVar != null) {
                xFVar.MY("net_request", eo);
            }
        }
        if (bArrIlO != null) {
            eo.IlO(bArrIlO);
            return true;
        }
        eo.DmF();
        eo.IlO();
        return false;
    }

    private void MY(final com.bytedance.sdk.component.Cc.MY my, final com.bytedance.sdk.component.Cc.tV.EO.vCE vce, final String str, final byte[] bArr) {
        if (my == null || !my.Bc()) {
            return;
        }
        vce.lEW().submit(new Runnable() { // from class: com.bytedance.sdk.component.Cc.tV.MY.EO.1
            @Override // java.lang.Runnable
            public void run() {
                vce.EO(my).IlO(str, bArr);
            }
        });
    }

    private byte[] IlO(com.bytedance.sdk.component.Cc.tV.EO.vCE vce, com.bytedance.sdk.component.Cc.tV.EO.EO eo, com.bytedance.sdk.component.Cc.tV.EO.IlO ilO) {
        com.bytedance.sdk.component.Cc.tV tVVarTV = vce.tV();
        eo.IlO(false);
        try {
            com.bytedance.sdk.component.Cc.vCE vceIlO = tVVarTV.IlO(new com.bytedance.sdk.component.Cc.MY.MY(eo.IlO(), false, false, eo.es()));
            if (vceIlO == null) {
                ilO.IlO(PointerIconCompat.TYPE_WAIT, "call is empty", new Exception("call is empty"));
                return null;
            }
            int iMY = vceIlO.MY();
            if (iMY == 200) {
                byte[] bArr = (byte[]) vceIlO.EO();
                if (bArr == null) {
                    ilO.IlO(iMY, vceIlO.tV(), new Exception("net data is empty"));
                    return null;
                }
                IlO(eo.cL(), vce, eo.DmF(), bArr);
                MY(eo.cL(), vce, eo.DmF(), bArr);
                return bArr;
            }
            Object objEO = vceIlO.EO();
            ilO.IlO(iMY, vceIlO.tV(), objEO instanceof Throwable ? (Throwable) objEO : null);
            return null;
        } catch (Throwable th) {
            ilO.IlO(PointerIconCompat.TYPE_WAIT, "net request failed!", th);
            return null;
        }
    }

    private byte[] IlO(com.bytedance.sdk.component.Cc.MY my, com.bytedance.sdk.component.Cc.tV.EO.vCE vce, String str) {
        vce.EO(my);
        Collection collectionEO = vce.EO();
        if (collectionEO == null) {
            return null;
        }
        Iterator it = collectionEO.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) ((com.bytedance.sdk.component.Cc.EO) it.next()).IlO(str);
            if (bArr != null) {
                return bArr;
            }
        }
        return null;
    }

    private void IlO(com.bytedance.sdk.component.Cc.MY my, com.bytedance.sdk.component.Cc.tV.EO.vCE vce, String str, byte[] bArr) {
        if (my == null || !my.vCE()) {
            return;
        }
        vce.MY(my).IlO(str, bArr);
    }
}
