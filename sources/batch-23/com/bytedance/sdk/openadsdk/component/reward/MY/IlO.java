package com.bytedance.sdk.openadsdk.component.reward.MY;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.component.reward.IlO.bWL;
import com.bytedance.sdk.openadsdk.component.reward.IlO.cl;
import com.bytedance.sdk.openadsdk.component.reward.IlO.es;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class IlO {
    public final es Bc;
    public final cl Cc;
    public com.bytedance.sdk.openadsdk.core.rp.tV.MY DmF;
    public int EO;
    public com.bytedance.sdk.openadsdk.component.reward.IlO.IlO IlO;
    public oeT MY;
    public vSq NV;
    public final bWL lEW;
    public int tV;
    public final com.bytedance.sdk.openadsdk.component.reward.view.NV vCE;

    public void IlO(com.bytedance.sdk.openadsdk.core.rp.tV.MY my, vSq vsq) {
        this.DmF = my;
        this.NV = vsq;
    }

    public void EO() {
        if (OOq.MY(this.IlO.MY) && DeviceUtils.Bc() == 0) {
            this.IlO.uvo = true;
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        ilO.YA.MY(ilO.uvo);
    }

    public boolean MY() {
        if (!com.bytedance.sdk.openadsdk.core.model.es.MY(this.IlO.MY) || !this.IlO.es.get()) {
            return (this.IlO.NV.get() || this.IlO.EV.get() || OOq.cL(this.IlO.MY)) ? false : true;
        }
        FrameLayout frameLayoutVCE = this.IlO.DM.vCE();
        frameLayoutVCE.setVisibility(4);
        frameLayoutVCE.setVisibility(0);
        return false;
    }

    public IlO(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        this.IlO = ilO;
        this.MY = ilO.MY;
        this.EO = ilO.Jz;
        this.tV = ilO.wD;
        this.Cc = ilO.vAh;
        this.vCE = ilO.DM;
        this.Bc = ilO.lMM;
        this.lEW = ilO.YA;
    }

    public boolean IlO() {
        return this.IlO.MY.xJ() || this.IlO.MY.uI() == 15 || this.IlO.MY.uI() == 5 || this.IlO.MY.uI() == 50;
    }

    public void IlO(boolean z) {
        if (this.IlO.NV.get()) {
            return;
        }
        oeT oet = this.MY;
        if (oet != null && oet.pS()) {
            this.lEW.EO(false);
            this.lEW.IlO(true);
            this.IlO.DM.MY(8);
            this.IlO.DM.EO(8);
            return;
        }
        if (!z) {
            this.lEW.EO(false);
            this.lEW.IlO(false);
            this.lEW.tV(false);
            this.IlO.DM.Cc(8);
        } else {
            this.lEW.IlO(this.IlO.MY.uF());
            if (OOq.cL(this.IlO.MY) || IlO()) {
                this.lEW.EO(true);
            }
            if (!IlO() && (!(this instanceof lEW) || !this.IlO.MY.vCE())) {
                this.lEW.Cc();
                this.IlO.DM.Cc(0);
            } else {
                this.lEW.tV(true);
            }
        }
        if (z) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
            if (ilO.hL != com.bytedance.sdk.openadsdk.component.reward.view.MY.IlO) {
                ilO.DM.MY(8);
                this.IlO.DM.EO(8);
                return;
            } else {
                ilO.DM.MY(0);
                this.IlO.DM.EO(0);
                return;
            }
        }
        this.IlO.DM.MY(4);
        this.IlO.DM.EO(8);
    }
}
