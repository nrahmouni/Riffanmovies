package com.bytedance.sdk.component.MY.IlO.IlO.IlO;

import android.text.TextUtils;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.rp;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class tV extends EV {
    public IlO DmF;
    public vCE lEW;

    public com.bytedance.sdk.component.MY.IlO.tV IlO() {
        return this.lEW;
    }

    public com.bytedance.sdk.component.MY.IlO.MY IlO(rp rpVar) {
        rpVar.IlO(this);
        if (rpVar.MY() == null || rpVar.MY().IlO() == null || TextUtils.isEmpty(rpVar.MY().IlO().toString())) {
            return null;
        }
        if (IlO.IlO == null || !IlO.IlO.MY() || !this.DmF.Cc() || "setting".equals(rpVar.vCE())) {
            MY my = new MY(rpVar, this.lEW);
            this.lEW.EO().add(my);
            return my;
        }
        MY my2 = new MY(rpVar, this.DmF);
        this.DmF.EO().add(my2);
        return my2;
    }

    public tV(EV.IlO ilO) {
        super(ilO);
        vCE vce = new vCE();
        this.lEW = vce;
        this.DmF = new IlO(vce.MY());
    }
}
