package com.bytedance.sdk.openadsdk.component.reward.IlO;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class NV {
    public volatile boolean Bc;

    @NonNull
    public final oeT DmF;
    public final IlO EV;
    public final String NV;
    public boolean bWL;
    public AtomicBoolean cL = new AtomicBoolean(false);
    public com.bytedance.sdk.openadsdk.xF.IlO.IlO cl;
    public boolean ea;
    public boolean hp;
    public final Activity lEW;
    public boolean rp;
    public FrameLayout zPa;

    public boolean DmF() {
        return false;
    }

    public void EO() {
        if (this.hp) {
            this.Bc = true;
            EO(this.EV.uvo);
            this.cl.IlO();
            Bc();
            if (OOq.NV(this.DmF)) {
                this.EV.lMM.vCE();
            }
        }
    }

    public void IlO() {
        if (this.hp && !this.rp) {
            this.rp = true;
        }
    }

    public void IlO(int i) {
    }

    public void IlO(long j) {
    }

    public void MY(boolean z) {
        if (this.hp) {
            IlO ilO = this.EV;
            if (ilO.AK) {
                this.zPa = (FrameLayout) ilO.zLG.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.bYL);
                IlO(z);
            }
        }
    }

    public void lEW() {
    }

    private void Bc() {
        com.bytedance.sdk.openadsdk.utils.bWL bwl;
        int iIRy = this.DmF.IRy();
        boolean z = false;
        if (iIRy == -1) {
            if (OOq.DmF(this.DmF)) {
                com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO = this.cl;
                if (ilO == null || !ilO.Cc()) {
                    this.EV.qz.kBB();
                } else {
                    this.EV.es.set(true);
                    this.EV.qz.ea();
                }
            } else {
                this.EV.es.set(true);
                this.EV.qz.ea();
            }
            z = true;
        } else if (iIRy >= 0) {
            this.EV.YA.tV(false);
            if (OOq.DmF(this.DmF)) {
                com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO2 = this.cl;
                if (ilO2 == null || !ilO2.Cc()) {
                    this.EV.HSR.sendEmptyMessageDelayed(1, iIRy);
                } else {
                    this.EV.HSR.sendEmptyMessageDelayed(600, iIRy);
                }
            } else {
                this.EV.HSR.sendEmptyMessageDelayed(600, iIRy);
            }
            z = true;
        }
        if (!z || (bwl = this.EV.ts) == null) {
            return;
        }
        bwl.IlO(iIRy);
    }

    public void Cc() {
        com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO;
        if (!this.hp || this.cL.get() || (ilO = this.cl) == null) {
            return;
        }
        ilO.EO();
    }

    public void EV() {
        if (!this.cL.compareAndSet(false, true)) {
            this.EV.lMM.DmF();
            return;
        }
        com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO = this.cl;
        if (ilO != null) {
            ilO.IlO(true);
        }
        this.EV.lMM.Bc(true);
        IlO ilO2 = this.EV;
        ilO2.mmj.IlO(true, ilO2.qz);
        if (this.EV.mmj.Bc()) {
            IlO ilO3 = this.EV;
            ilO3.ts.IlO(ilO3.lEW);
            return;
        }
        IlO ilO4 = this.EV;
        ilO4.lMM.IlO(ilO4.uvo, true);
        this.EV.lMM.EO(true);
        this.EV.lMM.MY(true);
        this.EV.HSR.removeMessages(600);
    }

    public boolean NV() {
        return this.Bc;
    }

    public void tV() {
        com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO;
        if (!this.hp || this.cL.get() || (ilO = this.cl) == null) {
            return;
        }
        ilO.MY();
    }

    public void vCE() {
        if (this.hp && !this.ea) {
            this.ea = true;
            com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO = this.cl;
            if (ilO != null) {
                ilO.tV();
            }
            FrameLayout frameLayout = this.zPa;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
    }

    public NV(IlO ilO) {
        this.EV = ilO;
        this.lEW = ilO.BS;
        this.NV = ilO.Cc;
        oeT oet = ilO.MY;
        this.DmF = oet;
        this.hp = OOq.Cc(oet);
    }

    public void IlO(boolean z) {
        FrameLayout frameLayout = this.zPa;
        if (frameLayout != null) {
            IlO ilO = this.EV;
            com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO2 = new com.bytedance.sdk.openadsdk.xF.IlO.IlO(ilO.gQ, this.DmF, ilO.fdM, z, frameLayout);
            this.cl = ilO2;
            ilO2.IlO(this.EV.ssS);
            this.cl.IlO(true, MY());
        }
    }

    public com.bytedance.sdk.openadsdk.rp.vCE MY() {
        return new com.bytedance.sdk.openadsdk.rp.vCE() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.NV.1
            public void IlO() {
                NV.this.EV.ssS.IlO(false);
            }
        };
    }

    public void EO(boolean z) {
        if (this.hp && this.cl != null && this.Bc) {
            this.cl.IlO(z);
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.MY.Cc cc) {
        com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO;
        if (this.hp && (ilO = this.cl) != null) {
            ilO.IlO(cc);
        }
    }
}
