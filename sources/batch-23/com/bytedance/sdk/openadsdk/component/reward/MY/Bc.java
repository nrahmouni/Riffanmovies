package com.bytedance.sdk.openadsdk.component.reward.MY;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.vAh;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class Bc {
    @NonNull
    public static MY IlO(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        oeT oet = ilO.MY;
        if ((oet instanceof vAh) && ((vAh) oet).dvD()) {
            return new vCE(ilO);
        }
        if (OOq.cL(oet)) {
            return new NV(ilO);
        }
        if (lEW.IlO(oet) && !EO.IlO(oet)) {
            return new lEW(ilO);
        }
        if (DmF.IlO(oet)) {
            return new DmF(ilO);
        }
        if (NV.IlO(oet)) {
            return new NV(ilO);
        }
        if (tV.IlO(oet)) {
            return new tV(ilO);
        }
        return EO.IlO(oet) ? new EO(ilO) : new Cc(ilO);
    }
}
