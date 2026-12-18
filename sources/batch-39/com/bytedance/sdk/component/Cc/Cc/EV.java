package com.bytedance.sdk.component.Cc.Cc;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class EV extends IlO {
    public String IlO() {
        return "net_request";
    }

    public void IlO(final com.bytedance.sdk.component.Cc.EO.EO eo) {
        final com.bytedance.sdk.component.Cc.EO.vCE vceCL = eo.cL();
        com.bytedance.sdk.component.Cc.tV tVVarTV = vceCL.tV();
        eo.IlO(false);
        try {
            com.bytedance.sdk.component.Cc.vCE vceIlO = tVVarTV.IlO(new com.bytedance.sdk.component.Cc.MY.MY(eo.IlO(), eo.hp(), eo.bWL(), eo.AXM()));
            int iMY = vceIlO.MY();
            eo.IlO(vceIlO.IlO());
            if (vceIlO.MY() != 200) {
                String.valueOf(vceIlO);
                Object objEO = vceIlO.EO();
                IlO(iMY, vceIlO.tV(), objEO instanceof Throwable ? (Throwable) objEO : null, eo);
                return;
            }
            final byte[] bArr = (byte[]) vceIlO.EO();
            eo.IlO(new MY(bArr, vceIlO));
            final String strDmF = eo.DmF();
            final com.bytedance.sdk.component.Cc.MY myEs = eo.es();
            if (myEs.Cc()) {
                vceCL.MY(eo.es()).IlO(strDmF, bArr);
            }
            vceCL.Bc().submit(new Runnable() { // from class: com.bytedance.sdk.component.Cc.Cc.EV.1
                @Override // java.lang.Runnable
                public void run() {
                    if (myEs.Bc()) {
                        vceCL.EO(eo.es()).IlO(strDmF, bArr);
                    }
                }
            });
        } catch (Throwable th) {
            IlO(1004, "net request failed!", th, eo);
        }
    }

    private void IlO(int i, String str, Throwable th, com.bytedance.sdk.component.Cc.EO.EO eo) {
        eo.IlO(new lEW(i, str, th));
    }
}
