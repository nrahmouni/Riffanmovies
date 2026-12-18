package com.bytedance.sdk.openadsdk.component.reward.IlO;

import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.vAh;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class Cc {
    private IlO EO;
    private final com.bytedance.sdk.openadsdk.component.reward.IlO.IlO IlO;
    private final com.bytedance.sdk.openadsdk.component.reward.view.vCE MY;

    public interface IlO {
        void IlO(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.MY.MY my, int i);

        void zPa();
    }

    public boolean EO(com.bytedance.sdk.openadsdk.component.reward.MY.MY my) {
        boolean z;
        com.bytedance.sdk.openadsdk.activity.vCE vce;
        this.IlO.lEW = lEW();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        int i = ilO.lEW;
        if (ilO.MY.EV()) {
            return false;
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.IlO;
        int i2 = ilO2.lEW;
        if (i2 == -1) {
            if (OOq.lEW(ilO2.MY) && this.IlO.lMM.cL()) {
                my.kBB();
            } else if (OOq.NV(this.IlO.MY) && this.IlO.lMM.cL()) {
                my.kBB();
            } else {
                my.ea();
                z = true;
            }
            z = false;
        } else {
            if (i2 >= 0) {
                ilO2.AXM.set(false);
                Message messageObtain = Message.obtain();
                messageObtain.what = 700;
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = this.IlO;
                messageObtain.arg1 = ilO3.lEW;
                ilO3.HSR.sendMessage(messageObtain);
                if (!OOq.DmF(this.IlO.MY)) {
                    z = true;
                }
            }
            z = false;
        }
        if (this.IlO.lMM.tl() ? false : z) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = this.IlO;
            if (ilO4.ts == null || !(!ilO4.tV() || (vce = this.IlO.ED) == null || vce.kBB())) {
                return true;
            }
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO5 = this.IlO;
            ilO5.ts.IlO(ilO5.lEW);
        }
        return true;
    }

    public void IlO() {
        this.MY.IlO();
    }

    public void MY() {
        this.MY.EO();
    }

    public void tV() {
        IlO(true);
    }

    private void DmF() {
        if (OOq.es(this.IlO.MY)) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
            if (ilO.uvo) {
                ilO.YA.MY(true);
                this.IlO.pP.Cc(true);
            }
        }
    }

    private int lEW() {
        int iBC = this.IlO.MY.BC();
        if (iBC <= 5000 && iBC >= 0) {
            if (iBC < 1000) {
                iBC += 1000;
            }
            int iIlO = com.bytedance.sdk.openadsdk.core.cl.tV().IlO(this.IlO.MY.hFV());
            if (iIlO <= 5000 && iIlO >= 0) {
                if (iIlO < 1000) {
                    iIlO += 1000;
                }
                return Math.min(iBC, iIlO);
            }
        }
        return -1;
    }

    public boolean Bc() {
        return this.MY.vCE();
    }

    public boolean Cc() {
        com.bytedance.sdk.openadsdk.component.reward.view.vCE vce = this.MY;
        if (vce != null) {
            return vce.Cc();
        }
        return false;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.MY.Cc cc) {
        this.MY.IlO(cc);
    }

    public void MY(com.bytedance.sdk.openadsdk.component.reward.MY.MY my) {
        com.bytedance.sdk.openadsdk.utils.bWL bwl;
        int iIRy = this.IlO.MY.IRy();
        boolean z = true;
        if (OOq.cL(this.IlO.MY)) {
            iIRy = (this.IlO.MY.XvI() + 1) * 1000;
        }
        if (iIRy == -1) {
            if (OOq.lEW(this.IlO.MY)) {
                if (OOq.vAh(this.IlO.MY) && this.IlO.pP.Bc()) {
                    my.ea();
                } else {
                    my.kBB();
                }
                z = false;
            } else {
                my.ea();
            }
        } else if (iIRy >= 0) {
            this.IlO.YA.tV(false);
            if (!OOq.lEW(this.IlO.MY)) {
                this.IlO.HSR.sendEmptyMessageDelayed(600, iIRy);
            } else if (OOq.vAh(this.IlO.MY) && this.IlO.pP.Bc()) {
                this.IlO.HSR.sendEmptyMessageDelayed(600, iIRy);
            } else {
                this.IlO.HSR.sendEmptyMessageDelayed(1, iIRy);
                z = false;
            }
        } else {
            z = false;
        }
        if (!z || (bwl = this.IlO.ts) == null) {
            return;
        }
        bwl.IlO(iIRy);
    }

    public IlO vCE() {
        return this.EO;
    }

    public Cc(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        this.IlO = ilO;
        this.MY = new com.bytedance.sdk.openadsdk.component.reward.view.vCE(ilO);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0129 */
    public void IlO(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.MY.MY my, int i) {
        int i2;
        if (this.IlO != null) {
            com.bytedance.sdk.openadsdk.vCE.MY.IlO().IlO("videoForceBreak", this.IlO.MY);
            com.bytedance.sdk.openadsdk.kBB.IlO.EO.MY(this.IlO.MY);
        }
        Objects.toString(my);
        if (this.IlO.BS.isFinishing() || my == null) {
            return;
        }
        this.IlO.DM.rp();
        if (z2) {
            this.IlO.ea.set(true);
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        boolean z4 = false;
        if (ilO.qvT && !ilO.zPa.get() && !com.bytedance.sdk.openadsdk.core.model.es.DmF(this.IlO.MY) && (!com.bytedance.sdk.openadsdk.core.model.es.MY(this.IlO.MY) || !this.IlO.ea.get() || !this.IlO.cl.get())) {
            if ((com.bytedance.sdk.openadsdk.core.model.es.MY(this.IlO.MY) && z3) || !MY(z2)) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.core.model.es.MY(this.IlO.MY) || com.bytedance.sdk.openadsdk.core.model.es.tV(this.IlO.MY) || com.bytedance.sdk.openadsdk.core.model.es.Cc(this.IlO.MY)) {
                this.IlO.YA.EO(false);
                my.ea();
                return;
            }
        }
        if (this.IlO.BS.isDestroyed() || this.IlO.BS.isFinishing()) {
            return;
        }
        if (this.IlO.MY.pS()) {
            com.bytedance.sdk.openadsdk.core.lEW.EO brandBannerController = null;
            com.bytedance.sdk.openadsdk.component.reward.view.lEW lew = this.IlO.tl;
            if (lew != null && lew.IlO() != null) {
                brandBannerController = lew.IlO().getBrandBannerController();
            }
            if (brandBannerController != null) {
                brandBannerController.MY();
            }
            this.IlO.BS.finish();
            return;
        }
        IlO ilO2 = this.EO;
        if (ilO2 != null) {
            ilO2.IlO(z, z2, z3, my, i);
            return;
        }
        this.IlO.vAh.cL();
        this.IlO.lMM.wPn();
        this.IlO.EV.set(false);
        if (this.IlO.tV()) {
            com.bytedance.sdk.openadsdk.activity.vCE vce = this.IlO.ED;
            if (!(vce instanceof com.bytedance.sdk.openadsdk.activity.EO) || vce.kBB()) {
                this.IlO.rp.set(false);
            }
        } else {
            this.IlO.rp.set(false);
        }
        this.IlO.vSq.IlO();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = this.IlO;
        bWL bwl = ilO3.YA;
        if (!ilO3.Bc && ilO3.MY.uF()) {
            z4 = true;
        }
        bwl.IlO(z4);
        if (this.IlO.NV.getAndSet(true)) {
            return;
        }
        if (OOq.MY(this.IlO.MY)) {
            HashMap map = new HashMap();
            if (this.IlO.lMM.DM()) {
                i2 = 1;
            } else {
                i2 = !this.IlO.lMM.es() ? -1 : 2;
            }
            map.put("webview_state", Integer.valueOf(i2));
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = this.IlO;
            com.bytedance.sdk.openadsdk.tV.EO.IlO(ilO4.MY, ilO4.Cc, z, z2, z3, ilO4.BS.isFinishing(), i, map);
        }
        if (this.IlO.MY.vCE() && OOq.Bc(this.IlO.MY) && z) {
            this.IlO.YA.tV(true);
        }
        if (OOq.Bc(this.IlO.MY)) {
            this.IlO.YA.EO(true);
        }
        DmF();
        if (OOq.Cc(this.IlO.MY)) {
            this.IlO.DM.EO(8);
            this.IlO.YA.EO(true);
            this.IlO.DM.EO();
            com.bytedance.sdk.openadsdk.component.reward.view.lEW lew2 = this.IlO.tl;
            if (lew2 != null) {
                lew2.vCE();
            }
            this.IlO.pP.cL();
            return;
        }
        IlO(z, my);
    }

    private boolean MY(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.view.MY myIlO;
        if (!com.bytedance.sdk.openadsdk.core.model.es.EO(this.IlO.MY) || (myIlO = this.IlO.tl.IlO()) == null || myIlO.tV != 0 || z) {
            return true;
        }
        this.IlO.YA.EO(false);
        return false;
    }

    public void EO() {
        this.MY.tV();
    }

    public void IlO(boolean z, com.bytedance.sdk.openadsdk.component.reward.MY.MY my) {
        ea eaVar;
        if (OOq.cL(this.IlO.MY)) {
            return;
        }
        this.IlO.cL.set(z);
        my.bWL();
        boolean z2 = false;
        if (this.IlO.MY.xJ()) {
            this.IlO.YA.tV(false);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
            ilO.YA.tV(OOq.cL(ilO.MY));
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.IlO;
        ilO2.YA.EO(OOq.Bc(ilO2.MY));
        if (this.IlO.MY.vCE() && OOq.Bc(this.IlO.MY) && z) {
            this.IlO.YA.tV(true);
        }
        this.IlO.lMM.oc();
        com.bytedance.sdk.openadsdk.core.model.es esVar = this.IlO.DM.ea;
        if (esVar != null) {
            esVar.Cc();
        }
        this.IlO.DM.EO();
        com.bytedance.sdk.openadsdk.component.reward.view.lEW lew = this.IlO.tl;
        if (lew != null) {
            lew.vCE();
        }
        lEW lew2 = this.IlO.pP;
        if (lew2 != null) {
            lew2.Bc(lEW.MY);
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = this.IlO;
        if (!TextUtils.isEmpty(oeT.IlO(ilO3.gQ, ilO3.MY))) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = this.IlO;
            vAh.IlO(ilO4.BS, OOq.hp(ilO4.MY), this.IlO.MY, com.bytedance.sdk.openadsdk.tV.MY.IlO.EO);
            return;
        }
        if (oeT.EO(this.IlO.MY) && (eaVar = this.IlO.nvX) != null) {
            eaVar.vCE();
        }
        if (!oeT.IlO(this.IlO.MY) && (oeT.EO(this.IlO.MY) || !this.IlO.lMM.BS())) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO5 = this.IlO;
            if (oeT.IlO(ilO5.MY, ilO5.lMM.cL(), this.IlO.lMM.HSR(), this.IlO.nvX.rp(), this.IlO.lMM.vSq()) || OOq.Bc(this.IlO.MY)) {
                if (!oeT.tV(this.IlO.MY) && !OOq.Bc(this.IlO.MY) && !oeT.EO(this.IlO.MY)) {
                    this.IlO.lMM.IlO(true, 0, null);
                }
                if (OOq.Bc(this.IlO.MY)) {
                    if (OOq.vAh(this.IlO.MY) && !this.IlO.lMM.DM()) {
                        if (!this.IlO.lMM.cL()) {
                            if (this.IlO.pP.tV() != null) {
                                this.IlO.pP.tV().IlO(2);
                            }
                            this.IlO.pP.Cc();
                        } else {
                            if (this.IlO.pP.tV() != null) {
                                this.IlO.pP.tV().IlO(-1);
                            }
                            this.IlO.pP.vCE();
                            this.IlO.YA.tV(false);
                            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO6 = this.IlO;
                            ilO6.pP.IlO(ilO6.wPn.Cc());
                        }
                        z2 = true;
                    } else {
                        if (this.IlO.lMM.DM() && this.IlO.pP.tV() != null) {
                            this.IlO.pP.tV().IlO(1);
                        }
                        MY(my);
                    }
                } else {
                    EO(my);
                }
                if (z2) {
                    return;
                }
                IlO(my);
                return;
            }
        }
        tV();
    }

    public void IlO(com.bytedance.sdk.openadsdk.component.reward.MY.MY my) {
        this.IlO.lMM.IlO(0.0f);
        this.IlO.DM.IlO(0.0f);
        if (!oeT.EO(this.IlO.MY)) {
            this.IlO.nvX.IlO(8);
            this.IlO.lMM.IlO(0);
            this.IlO.lMM.ssS();
        } else {
            this.IlO.lMM.IlO(8);
            this.IlO.nvX.IlO(0);
            this.IlO.nvX.Bc();
        }
        if (this.IlO.Bc) {
            BS.IlO(my.bWL, 0);
            this.IlO.DM.Cc(8);
        }
        this.IlO.DM.EO(8);
        this.IlO.DM.Bc();
        if (oeT.EO(this.IlO.MY)) {
            this.IlO.HSR.sendEmptyMessageDelayed(800, 100L);
            return;
        }
        this.IlO.HSR.sendEmptyMessageDelayed(500, 100L);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        ilO.lMM.IlO(ilO.uvo, true);
        this.IlO.lMM.EO(true);
        this.IlO.lMM.MY(true);
        vSq vsqRp = this.IlO.lMM.rp();
        if (vsqRp != null) {
            vsqRp.IlO("prerender_page_show", null);
        }
    }

    public void IlO(boolean z) {
        if (!oeT.tV(this.IlO.MY)) {
            this.IlO.lMM.IlO(false, 408, "end_card_timeout");
        }
        this.IlO.lMM.dY();
        this.IlO.lMM.IlO(8);
        this.IlO.nvX.IlO(8);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        if (ilO.Bc) {
            BS.IlO(ilO.qz.bWL, 8);
            this.IlO.DM.Cc(0);
        }
        this.IlO.DM.EO(8);
        if (this.IlO.MY.xJ()) {
            if (!this.MY.IlO(this.IlO.vAh)) {
                this.IlO.BS.finish();
            }
        } else {
            com.bytedance.sdk.openadsdk.activity.vCE vce = this.IlO.ED;
            if (vce != null) {
                this.MY.IlO(vce.pP().DmF());
            }
            this.MY.MY();
        }
        this.IlO.DM.Bc();
        if (z) {
            EO(this.IlO.qz);
        }
        this.IlO.YA.EO(false);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.IlO;
        ilO2.wPn.IlO(ilO2.MY.EJ());
    }

    public void IlO(IlO ilO) {
        this.EO = ilO;
    }
}
