package com.bytedance.sdk.component.Cc.Cc;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class rp extends IlO {
    public String IlO() {
        return "raw_cache";
    }

    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        byte[] bArr = (byte[]) eo.cL().MY(eo.es()).IlO(eo.DmF());
        if (bArr == null) {
            eo.IlO(new vCE());
        } else {
            eo.IlO(new MY(bArr, null));
        }
    }
}
