package com.bytedance.sdk.openadsdk.component.reward.MY;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.common.hp;
import com.bytedance.sdk.openadsdk.component.reward.IlO.cl;
import com.bytedance.sdk.openadsdk.component.reward.IlO.rp;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.bWL;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class MY extends com.bytedance.sdk.openadsdk.component.reward.MY.IlO {
    public String EV;
    public LinearLayout bWL;
    private com.bytedance.sdk.openadsdk.rp.vCE ea;
    public com.bytedance.sdk.openadsdk.core.widget.MY hp;
    public com.bytedance.sdk.openadsdk.core.MY.Cc rp;

    public interface IlO {
        void IlO(boolean z);
    }

    public abstract void Bc();

    public abstract boolean Cc();

    public abstract void IlO(FrameLayout frameLayout);

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.IlO
    public void IlO(com.bytedance.sdk.openadsdk.core.rp.tV.MY my, vSq vsq) {
        super.IlO(my, vsq);
        if (this.IlO.MY.vCE()) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
            if (ilO.qvT) {
                ilO.lMM.IlO(false);
            }
        }
        if (OOq.cL(this.IlO.MY)) {
            this.IlO.pP.rp();
        }
    }

    public void es() {
    }

    public void hp() {
    }

    public IlO tV() {
        return null;
    }

    public abstract boolean vCE();

    public boolean wPn() {
        return true;
    }

    public void AXM() {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        if (ilO == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.view.NV nv = ilO.DM;
        if (nv != null) {
            nv.zPa();
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.IlO;
        boolean z = ilO2.uvo;
        ilO2.dY.IlO();
        DeviceUtils.Bc();
        this.IlO.lMM.xF();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = this.IlO;
        if (ilO3.uvo) {
            ilO3.BS.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.MY.MY.2
                @Override // java.lang.Runnable
                public void run() {
                    if (MY.this.IlO.dY.IlO() > 0) {
                        MY.this.IlO.dY.IlO(false);
                    }
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x00fe */
    public View DmF() {
        com.bytedance.sdk.openadsdk.core.Cc.EO eo = new com.bytedance.sdk.openadsdk.core.Cc.EO(this.IlO.BS);
        eo.setId(zPa.Ei);
        com.bytedance.sdk.openadsdk.core.Cc.tV tVVarMY = com.bytedance.sdk.openadsdk.core.widget.vCE.MY(this.IlO.BS);
        tVVarMY.setId(520093708);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        layoutParams.topMargin = BS.MY(this.IlO.BS, 20.0f);
        layoutParams.rightMargin = BS.MY(this.IlO.BS, 16.0f);
        tVVarMY.setLayoutParams(layoutParams);
        tVVarMY.setContentDescription(pP.IlO(this.IlO.BS, "tt_ad_close_text"));
        tVVarMY.setVisibility(8);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(ilO.BS, ilO.MY);
        pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093757);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, BS.MY(this.IlO.BS, 14.0f));
        layoutParams2.gravity = 8388691;
        pAGLogoViewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.Cc.tV tVVar = new com.bytedance.sdk.openadsdk.core.Cc.tV(this.IlO.BS);
        tVVar.setId(zPa.fHv);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(BS.MY(this.IlO.BS, 32.0f), BS.MY(this.IlO.BS, 14.0f));
        layoutParams3.gravity = 8388693;
        tVVar.setLayoutParams(layoutParams3);
        tVVar.setPadding(BS.MY(this.IlO.BS, 9.0f), 0, BS.MY(this.IlO.BS, 9.0f), 0);
        tVVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        com.bytedance.sdk.openadsdk.core.widget.NV nv = new com.bytedance.sdk.openadsdk.core.widget.NV(this.IlO.BS);
        nv.setId(zPa.jk);
        nv.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        nv.setClickable(true);
        nv.setFocusable(true);
        eo.addView(pAGLogoViewCreatePAGLogoViewByMaterial);
        eo.addView(tVVar);
        eo.addView(nv);
        if (this.IlO.MY.WIv()) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.IlO;
            if (!ilO2.BO || ilO2.IlO != 1) {
                View eo2 = new com.bytedance.sdk.openadsdk.component.reward.top.EO(this.IlO.BS);
                eo2.setId(zPa.Kn);
                eo2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                eo.addView(eo2);
            }
        } else {
            View eo3 = new com.bytedance.sdk.openadsdk.component.reward.top.EO(this.IlO.BS);
            eo3.setId(zPa.Kn);
            eo3.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            eo.addView(eo3);
        }
        eo.addView(tVVarMY);
        return eo;
    }

    public void EV() {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        ilO.OOq.IlO(ilO.tV);
        this.IlO.DM.MY();
        this.IlO.mmj.IlO();
        if (!this.IlO.MY.xJ()) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.IlO;
            if (ilO2.Bc && TextUtils.isEmpty(oeT.IlO(ilO2.gQ, this.MY))) {
                rp();
            }
            this.IlO.lMM.IlO();
            this.IlO.nvX.IlO();
        }
        this.IlO.pP.ea();
        this.IlO.YA.IlO();
        if (OOq.Bc(this.IlO.MY)) {
            com.bytedance.sdk.component.DmF.vCE vceNV = this.IlO.lMM.NV();
            if (vceNV != null) {
                vceNV.setBackgroundColor(-16777216);
            }
            this.IlO.lMM.EV().setBackgroundColor(-16777216);
            this.IlO.YA.EO(true);
            if (OOq.cL(this.IlO.MY)) {
                this.IlO.DM.tV();
                BS.IlO(vceNV, 4);
                BS.IlO(this.IlO.lMM.EV(), 0);
            }
        }
        if (OOq.vCE(this.IlO.MY)) {
            this.IlO.DM.tV();
            BS.IlO(this.IlO.lMM.NV(), 4);
        }
        if (es.tV(this.IlO.MY) || es.MY(this.IlO.MY) || es.Cc(this.IlO.MY)) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = this.IlO;
        com.bytedance.sdk.openadsdk.component.reward.view.NV nv = ilO3.DM;
        int iMY = BS.MY(ilO3.gQ, ilO3.Jz);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = this.IlO;
        nv.IlO(iMY, BS.MY(ilO4.gQ, ilO4.wD));
        this.IlO.kBB.IlO();
        if (OOq.cL(this.IlO.MY)) {
            this.IlO.lMM.IlO(true);
            this.IlO.lMM.Cc();
            IlO(false, false, false, com.bytedance.sdk.openadsdk.tV.MY.C0017MY.EO);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO5 = this.IlO;
            if (ilO5.Hg) {
                ilO5.DM.IlO(0);
            }
        }
    }

    public View NV() {
        com.bytedance.sdk.openadsdk.core.Cc.Bc bc;
        if (this.MY.zLG() != 5) {
            bc = new com.bytedance.sdk.openadsdk.core.Cc.Bc(this.IlO.BS);
            bc.setId(zPa.OyN);
        } else {
            bc = null;
        }
        Objects.toString(bc);
        return bc;
    }

    public final void OOq() {
        if (this.IlO.BS.isFinishing()) {
            return;
        }
        this.IlO.lMM.ea();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        String str = ilO.tV ? "reward_endcard" : "fullscreen_endcard";
        ilO.lMM.IlO(this.ea, str, ilO.ssS);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.IlO;
        ilO2.pP.IlO(this.ea, ilO2.uvo);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = this.IlO;
        ilO3.lMM.IlO(str, ilO3.ssS);
        this.IlO.lMM.Cc();
    }

    public void bWL() {
        com.bytedance.sdk.openadsdk.core.widget.MY my = this.hp;
        if (my == null || !my.isShowing()) {
            return;
        }
        this.hp.dismiss();
    }

    public void cL() {
        int i;
        if (this.IlO.NV.get()) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
            if (!ilO.Bc && ilO.AXM.getAndSet(false) && ((i = this.IlO.lEW) >= 0 || i == -1)) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 700;
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.IlO;
                messageObtain.arg1 = ilO2.lEW;
                ilO2.HSR.sendMessage(messageObtain);
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = this.IlO;
        if (ilO3.DmF <= 0 || !ilO3.oeT.getAndSet(false)) {
            return;
        }
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = 900;
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = this.IlO;
        messageObtain2.arg1 = ilO4.DmF;
        ilO4.HSR.sendMessage(messageObtain2);
    }

    public void cl() {
        if (!OOq.NV(this.MY) || this.IlO.lMM.zLG()) {
            cL();
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        if (ilO == null) {
            return;
        }
        bWL bwl = ilO.ts;
        if (bwl != null) {
            bwl.IlO();
        }
        this.IlO.IlO();
    }

    public void ea() {
        com.bytedance.sdk.openadsdk.activity.vCE vce;
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        if (ilO.Bc) {
            return;
        }
        ilO.YA.Cc();
        if (!this.IlO.tV() || (vce = this.IlO.ED) == null || vce.kBB()) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.IlO;
            if (ilO2.BO && (ilO2.ED instanceof com.bytedance.sdk.openadsdk.activity.IlO)) {
                return;
            }
            ilO2.DM.Cc(0);
        }
    }

    public void kBB() {
        this.IlO.YA.EO();
        this.IlO.YA.Cc(true);
    }

    public RFEndCardBackUpLayout lEW() {
        return new RFEndCardBackUpLayout(this.IlO.gQ);
    }

    public void oeT() {
        com.bytedance.sdk.openadsdk.component.reward.view.lEW lew = this.IlO.tl;
        if (lew != null) {
            lew.vCE();
        }
        com.bytedance.sdk.openadsdk.component.reward.view.NV nv = this.IlO.DM;
        if (nv != null) {
            nv.bWL();
        }
        this.IlO.vAh.dY();
        if (!Cc()) {
            this.IlO.NV.get();
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.es esVar = this.IlO.lMM;
        if (esVar != null) {
            esVar.zPa();
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.lEW lew2 = this.IlO.pP;
        if (lew2 != null) {
            lew2.Bc(com.bytedance.sdk.openadsdk.component.reward.IlO.lEW.IlO);
        }
        com.bytedance.sdk.openadsdk.component.reward.view.NV nv2 = this.IlO.DM;
        if (nv2 != null) {
            nv2.rp();
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.Cc cc = this.IlO.mmj;
        if (cc != null) {
            cc.EO();
        }
        rp rpVar = this.IlO.OOq;
        if (rpVar != null) {
            rpVar.MY();
        }
        bWL bwl = this.IlO.ts;
        if (bwl != null) {
            bwl.EO();
        }
    }

    public void pP() {
        this.rp = this.IlO.wPn.EO();
    }

    public void rp() {
        LinearLayout linearLayout = (LinearLayout) this.IlO.zLG.findViewById(zPa.hp);
        this.bWL = linearLayout;
        BS.IlO(linearLayout, 8);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        ilO.pFe = new hp(ilO.BS, ilO.MY, "landingpage_endcard");
        this.IlO.pFe.EO().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.MY.MY.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/MY/MY$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                safedk_MY$1_onClick_f72d917035b8c019fd9249ea087d7c28(view);
            }

            public void safedk_MY$1_onClick_f72d917035b8c019fd9249ea087d7c28(View p0) {
                View p1 = MY.this.IlO.DM.NV();
                p1.performClick();
            }
        });
        this.bWL.addView(this.IlO.pFe.Cc(), new LinearLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.IlO;
        ilO2.lMM.IlO(ilO2.pFe);
    }

    public void xF() {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        if (ilO == null) {
            return;
        }
        ilO.KC = false;
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.IlO;
        boolean z = ilO2.KC;
        boolean z2 = ilO2.uvo;
        if (!ilO2.EV.get()) {
            this.IlO.vAh.bWL();
        }
        zPa();
        this.IlO.lMM.AXM();
        this.IlO.pP.zPa();
        this.IlO.oeT.set(true);
        if (this.IlO.NV.get()) {
            this.IlO.AXM.set(true);
        }
        bWL bwl = this.IlO.ts;
        if (bwl != null) {
            bwl.MY();
        }
        this.IlO.MY();
    }

    public void zPa() {
        this.NV.removeMessages(300);
    }

    public MY(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        super(ilO);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e */
    public void tl() {
        oeT oet;
        if (!vCE() && ((this instanceof lEW) || (this instanceof DmF))) {
            this.IlO.wPn.MY();
            return;
        }
        if (!this.DmF.IlO(this.Cc.hp(), false)) {
            this.NV.removeMessages(300);
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
            if (ilO.BO) {
                com.bytedance.sdk.openadsdk.activity.vCE vce = ilO.ED;
                if (vce instanceof com.bytedance.sdk.openadsdk.activity.IlO) {
                    ((com.bytedance.sdk.openadsdk.activity.IlO) vce).AXM();
                } else {
                    IlO(com.bytedance.sdk.openadsdk.tV.MY.C0017MY.IlO);
                    cl clVar = this.Cc;
                    clVar.IlO(!clVar.nvX() ? 1 : 0, 4);
                }
            } else {
                IlO(com.bytedance.sdk.openadsdk.tV.MY.C0017MY.IlO);
                cl clVar2 = this.Cc;
                clVar2.IlO(!clVar2.nvX() ? 1 : 0, 4);
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.IlO;
        if (ilO2 != null && (oet = ilO2.MY) != null && ilO2.ts != null && oet.pS()) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = this.IlO;
            ilO3.ts.IlO(ilO3.vAh.pP());
        }
    }

    public void vAh() {
        int iIlO;
        com.bytedance.sdk.openadsdk.component.reward.IlO.lEW lew;
        com.bytedance.sdk.openadsdk.component.reward.IlO.bWL bwl;
        if (com.bytedance.sdk.openadsdk.core.cl.tV().xF(String.valueOf(this.IlO.vCE)) == 1) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
            if (ilO.tV) {
                if (OOq.EO(ilO.MY)) {
                    iIlO = com.bytedance.sdk.openadsdk.core.cl.tV().IlO(String.valueOf(this.IlO.vCE), true);
                } else {
                    iIlO = this.IlO.MY.MY();
                }
            } else if (OOq.EO(ilO.MY)) {
                iIlO = com.bytedance.sdk.openadsdk.core.cl.tV().IlO(String.valueOf(this.IlO.vCE), false);
            } else {
                iIlO = this.IlO.MY.IlO();
            }
            com.bytedance.sdk.openadsdk.component.reward.view.NV nv = this.IlO.DM;
            if (nv != null && nv.DmF()) {
                com.bytedance.sdk.openadsdk.component.reward.view.NV nv2 = this.IlO.DM;
                if (nv2 != null) {
                    nv2.NV().performClick();
                    return;
                }
                return;
            }
            if ((!this.IlO.NV.get() || OOq.EO(this.IlO.MY)) && iIlO != -1) {
                cl clVar = this.IlO.vAh;
                if (((clVar != null && clVar.rp() >= ((long) iIlO) * 1000) || ((lew = this.IlO.pP) != null && lew.tV(iIlO))) && (bwl = this.IlO.YA) != null) {
                    bwl.tV();
                }
            }
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.component.reward.view.Bc bc) {
        IlO(bc, this.IlO);
    }

    public void IlO(boolean z, boolean z2, boolean z3, int i) {
        this.IlO.mmj.IlO(z, z2, z3, this, i);
    }

    public void IlO(int i) {
        this.Cc.cL();
        IlO(false, true, false, i);
        if (this.IlO.tV) {
            this.DmF.IlO(10000);
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.rp.vCE vce) {
        this.ea = vce;
        EO();
        if (!this.IlO.MY.xJ() && wPn()) {
            OOq();
        }
        if (wPn()) {
            this.IlO.mmj.MY();
        }
        if (es.tV(this.IlO.MY) || es.Cc(this.IlO.MY)) {
            this.NV.sendEmptyMessageDelayed(500, 100L);
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        ilO.DM.IlO(ilO.hL == 100.0f);
        pP();
        Bc();
    }

    /* JADX WARN: Code duplicated, block: B:93:0x020e */
    public void IlO(Message message) {
        int i = message.what;
        if (i == 1) {
            kBB();
            return;
        }
        if (i == 300) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
            if (ilO.BO) {
                com.bytedance.sdk.openadsdk.activity.vCE vce = ilO.ED;
                if (vce instanceof com.bytedance.sdk.openadsdk.activity.IlO) {
                    ((com.bytedance.sdk.openadsdk.activity.IlO) vce).AXM();
                } else {
                    IlO(com.bytedance.sdk.openadsdk.tV.MY.C0017MY.MY);
                    cl clVar = this.IlO.vAh;
                    clVar.IlO(!clVar.nvX() ? 1 : 0, 1 ^ (this.IlO.vAh.nvX() ? 1 : 0));
                }
            } else {
                IlO(com.bytedance.sdk.openadsdk.tV.MY.C0017MY.MY);
                cl clVar2 = this.IlO.vAh;
                clVar2.IlO(!clVar2.nvX() ? 1 : 0, 1 ^ (this.IlO.vAh.nvX() ? 1 : 0));
            }
            if (this.IlO.MY.QfH() != null && this.IlO.MY.QfH().IlO() != null) {
                this.IlO.MY.QfH().IlO().IlO(com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.GENERAL_LINEAR_AD_ERROR);
            }
            es esVar = this.IlO.DM.ea;
            if (esVar != null) {
                esVar.NV();
                return;
            }
            return;
        }
        if (i == 400) {
            this.IlO.vAh.cL();
            IlO(false, true, false, 3);
            return;
        }
        if (i == 500) {
            if (!OOq.Bc(this.IlO.MY)) {
                this.IlO.YA.EO(false);
            }
            com.bytedance.sdk.component.DmF.vCE vceNV = this.IlO.lMM.NV();
            if (vceNV != null && vceNV.getWebView() != null) {
                vceNV.hp();
                vceNV.getWebView().resumeTimers();
            }
            if (this.IlO.lMM.NV() != null) {
                this.IlO.lMM.IlO(1.0f);
                this.IlO.DM.IlO(1.0f);
            }
            if (!this.IlO.MY.EJ() && this.IlO.vAh.vCE() && this.IlO.cL.get()) {
                this.IlO.vAh.cL();
                return;
            }
            return;
        }
        if (i == 600) {
            ea();
            return;
        }
        if (i == 700) {
            int i2 = message.arg1;
            if (this.IlO.AXM.get()) {
                return;
            }
            if (i2 > 0) {
                this.IlO.YA.MY();
                this.IlO.YA.IlO((i2 / 1000) + "s");
                this.IlO.YA.Cc(false);
                Message messageObtain = Message.obtain();
                messageObtain.what = 700;
                messageObtain.arg1 = i2 - 1000;
                this.IlO.lEW -= 1000;
                this.NV.sendMessageDelayed(messageObtain, 1000L);
                return;
            }
            this.NV.removeMessages(700);
            if (OOq.DmF(this.MY)) {
                if (!this.IlO.pP.Bc() && this.IlO.lMM.cL()) {
                    kBB();
                    return;
                } else {
                    ea();
                    return;
                }
            }
            ea();
            return;
        }
        if (i != 800) {
            if (i == 900 && !this.IlO.oeT.get()) {
                int i3 = message.arg1;
                double dYA = this.IlO.vAh.YA();
                IlO(i3, (long) (1000.0d * dYA));
                if (i3 > 0) {
                    this.IlO.YA.MY();
                    this.IlO.YA.IlO((i3 / 1000) + "s");
                    this.IlO.YA.Cc(false);
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.what = 900;
                    int i4 = i3 - 1000;
                    messageObtain2.arg1 = i4;
                    this.IlO.DmF = i4;
                    this.NV.sendMessageDelayed(messageObtain2, 1000L);
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.IlO;
                    if (ilO2.BO) {
                        com.bytedance.sdk.openadsdk.activity.vCE vce2 = ilO2.ED;
                        if (!(vce2 instanceof com.bytedance.sdk.openadsdk.activity.IlO) || dYA <= 0.0d) {
                            return;
                        }
                        ((com.bytedance.sdk.openadsdk.activity.IlO) vce2).IlO((float) (1.0d - (((double) (i3 / 1000.0f)) / dYA)));
                        return;
                    }
                    return;
                }
                this.NV.removeMessages(900);
                ea();
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = this.IlO;
                com.bytedance.sdk.openadsdk.activity.vCE vce3 = ilO3.ED;
                if (ilO3.BO && (vce3 instanceof com.bytedance.sdk.openadsdk.activity.IlO)) {
                    vce3.pP().IlO(vce3, new com.bytedance.sdk.openadsdk.activity.MY.Cc(5, this.IlO));
                    return;
                }
                return;
            }
            return;
        }
        if (!OOq.Bc(this.IlO.MY)) {
            this.IlO.YA.EO(false);
        }
        this.IlO.DM.IlO(1.0f);
        if (!this.IlO.MY.EJ() && this.IlO.vAh.vCE() && this.IlO.cL.get()) {
            this.IlO.vAh.cL();
        }
    }

    private void IlO(long j, long j2) {
        long j3 = j2 - j;
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
        Activity activity = ilO.BS;
        if (activity instanceof TTRewardVideoActivity) {
            ((TTRewardVideoActivity) activity).MY(j3, j2);
            return;
        }
        com.bytedance.sdk.openadsdk.core.rp.tV.MY my = ilO.ssS;
        if (my instanceof com.bytedance.sdk.openadsdk.activity.Cc) {
            ((com.bytedance.sdk.openadsdk.activity.Cc) my).IlO(j3, j2);
        }
    }

    public static void IlO(FrameLayout frameLayout, final com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        final com.bytedance.sdk.openadsdk.core.Cc.tV tVVar;
        Context context = frameLayout.getContext();
        if (ilO.qvT) {
            com.bytedance.sdk.openadsdk.core.Cc.EO eo = new com.bytedance.sdk.openadsdk.core.Cc.EO(context);
            eo.setId(zPa.NV);
            frameLayout.addView(eo, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout frameLayoutIlO = IlO(context);
            String strIlO = "";
            if (oeT.Cc(ilO.MY)) {
                com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM = ilO.MY.fdM();
                if (myFdM != null) {
                    strIlO = myFdM.NV();
                }
            } else {
                List listHg = ilO.MY.Hg();
                if (listHg != null && !listHg.isEmpty()) {
                    strIlO = ((com.bytedance.sdk.openadsdk.core.model.zPa) listHg.get(0)).IlO();
                }
            }
            if (TextUtils.isEmpty(strIlO)) {
                tVVar = null;
            } else {
                tVVar = new com.bytedance.sdk.openadsdk.core.Cc.tV(context);
                int i = zPa.VC;
                tVVar.setId(i);
                tVVar.setTag(i, strIlO);
                tVVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
                frameLayoutIlO.addView(tVVar);
            }
            eo.addView(frameLayoutIlO);
            View eo2 = new com.bytedance.sdk.openadsdk.component.reward.view.EO(context);
            eo2.setId(zPa.rp);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            frameLayout.addView(eo2, layoutParams);
            eo2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.MY.MY.3
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    int height = view.getHeight();
                    if (height <= 0) {
                        return;
                    }
                    View viewFindViewById = ilO.zLG.findViewById(520093757);
                    if (viewFindViewById != null) {
                        ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams2).bottomMargin = height;
                        }
                    }
                    View viewFindViewById2 = ilO.zLG.findViewById(zPa.fHv);
                    if (viewFindViewById2 != null) {
                        ViewGroup.LayoutParams layoutParams3 = viewFindViewById2.getLayoutParams();
                        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams3).bottomMargin = height;
                        }
                    }
                    View viewFindViewById3 = ilO.zLG.findViewById(zPa.hjY);
                    if (viewFindViewById3 != null) {
                        ViewGroup.LayoutParams layoutParams4 = viewFindViewById3.getLayoutParams();
                        if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams4).bottomMargin = height;
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.Cc.tV tVVar2 = tVVar;
                    if (tVVar2 != null) {
                        ViewGroup.LayoutParams layoutParams5 = tVVar2.getLayoutParams();
                        if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = height;
                            tVVar.setLayoutParams(layoutParams5);
                        }
                    }
                }
            });
            com.bytedance.sdk.openadsdk.core.Cc.Cc cc = new com.bytedance.sdk.openadsdk.core.Cc.Cc(context);
            cc.setId(zPa.hp);
            cc.setOrientation(1);
            cc.setVisibility(8);
            frameLayout.addView(cc, new FrameLayout.LayoutParams(-1, -1));
        }
        if (ilO.AK) {
            com.bytedance.sdk.component.DmF.vCE vce = new com.bytedance.sdk.component.DmF.vCE(context, true);
            vce.setId(zPa.bWL);
            vce.setLayerType(2, null);
            vce.setVisibility(4);
            frameLayout.addView(vce, new FrameLayout.LayoutParams(-1, -1));
            View frameLayout2 = new FrameLayout(context);
            frameLayout2.setId(zPa.ea);
            frameLayout2.setVisibility(4);
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            if (OOq.MY(ilO.MY)) {
                View eo3 = new com.bytedance.sdk.openadsdk.core.Cc.EO(context);
                eo3.setId(zPa.bYL);
                eo3.setVisibility(4);
                frameLayout.addView(eo3, new FrameLayout.LayoutParams(-1, -1));
            }
        }
        com.bytedance.sdk.component.DmF.vCE vce2 = new com.bytedance.sdk.component.DmF.vCE(context, true);
        vce2.setId(zPa.zPa);
        vce2.setVisibility(8);
        frameLayout.addView(vce2, new FrameLayout.LayoutParams(-1, -1));
    }

    public static FrameLayout IlO(Context context) {
        com.bytedance.sdk.openadsdk.core.Cc.EO eo = new com.bytedance.sdk.openadsdk.core.Cc.EO(context);
        eo.setId(zPa.EV);
        eo.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        eo.setLayoutParams(layoutParams);
        return eo;
    }
}
