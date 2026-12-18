package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.reward.IlO.EV;
import com.bytedance.sdk.openadsdk.component.reward.IlO.cl;
import com.bytedance.sdk.openadsdk.component.reward.MY.Bc;
import com.bytedance.sdk.openadsdk.component.reward.view.lEW;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.ea;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class IlO extends vCE implements vSq.IlO, com.bytedance.sdk.openadsdk.component.reward.IlO.Cc.IlO, com.bytedance.sdk.openadsdk.core.rp.tV.MY {
    private Bundle Bc;
    private final AtomicBoolean Cc;
    public com.bytedance.sdk.openadsdk.component.reward.IlO.IlO EO;
    public final vSq IlO;

    @Nullable
    public com.bytedance.sdk.openadsdk.component.reward.MY.MY MY;
    private int bWL;
    private boolean ea;
    public int tV;
    private int vCE;
    private boolean zPa;

    public abstract void Bc();

    public final void Cc() {
        Message message = new Message();
        message.what = 400;
        if (((vCE) this).lEW.EJ()) {
            IlO(10000);
        }
        this.IlO.sendMessageDelayed(message, 2000L);
    }

    public abstract void EO();

    public void EO(Activity activity) {
        super.EO(activity);
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my == null) {
            return;
        }
        my.AXM();
    }

    public void IlO(int i) {
    }

    public abstract void IlO(Bundle bundle);

    public void IlO(boolean z) {
    }

    public abstract void MY();

    public final void MY(Activity activity) {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my;
        super.MY(activity);
        if (this.EO == null || (my = this.MY) == null) {
            return;
        }
        my.cl();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.EO;
        ilO.KC = true;
        ilO.OOq.MY(this.IlO);
        if (lMM()) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.EO;
            ilO2.YA.IlO(ilO2.MY.uF());
        }
        this.EO.DM.ea();
        this.EO.lMM.oeT();
        this.EO.pP.hp();
        if (this.MY.MY()) {
            this.EO.vAh.IlO(this.MY);
            this.EO.vAh.IlO(false, this, this.bWL != 0);
        }
        this.bWL++;
        nvX();
        lEW lew = this.EO.tl;
        if (lew != null) {
            lew.Bc();
        }
        this.EO.OOq.IlO(this.IlO);
        this.MY.es();
    }

    public void bWL() {
    }

    public void rp() {
    }

    public final void tV() {
        vSq();
        this.EO.MY.Ei();
        this.EO.MY.IlO(true);
        if (oeT.Cc(this.EO.MY)) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.EO;
            oeT oet = ilO.MY;
            com.bytedance.sdk.openadsdk.tV.EO.MY(oet, ilO.Cc, oet.VC());
        }
    }

    private void YA() {
        if (((vCE) this).lEW.vCE()) {
            return;
        }
        if (OOq.cL(this.EO.MY)) {
            IlO(false, com.bytedance.sdk.openadsdk.tV.MY.MY.EO);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my != null) {
            my.IlO(this.EO.DM.vCE());
            this.MY.tl();
        }
    }

    private void dY() {
        this.MY.IlO(((vCE) this).hp);
        this.tV = (int) this.EO.vAh.YA();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.EO;
        if (ilO.BO) {
            IlO(ilO.wPn.Cc());
            IlO(this.EO.wPn.tV());
        }
        EO();
        YA();
        if (this.EO.MY.QfH() == null || this.EO.MY.QfH().IlO() == null) {
            return;
        }
        this.EO.MY.QfH().IlO().IlO(0L);
    }

    private boolean lMM() {
        if (this.EO.NV.get() && this.EO.Bc) {
            return false;
        }
        if (((vCE) this).lEW.vCE()) {
            return this.EO.NV.get();
        }
        return true;
    }

    private void nvX() {
        if (((vCE) this).lEW.vCE() && !this.ea) {
            this.ea = true;
            IlO().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.IlO.2
                @Override // java.lang.Runnable
                public void run() {
                    IlO ilO = IlO.this;
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ilO.EO;
                    com.bytedance.sdk.openadsdk.component.reward.IlO.vCE vce = ilO2.oc;
                    float[] fArrIlO = ilO2.OOq.IlO(ilO.vCE);
                    IlO ilO3 = IlO.this;
                    vce.IlO(fArrIlO, ilO3, ilO3.MY);
                }
            });
        }
    }

    private void vAh() {
        this.EO.zLG.IlO(this.MY);
        this.MY.IlO(this, this.IlO);
        this.MY.EV();
    }

    public final void DmF() {
        this.EO.vAh.mmj();
    }

    public final void EV() {
        if (!this.EO.bWL.getAndSet(true) || OOq.EO(this.EO.MY)) {
            this.EO.wPn.IlO();
        }
    }

    public final void IlO(Activity activity, Bundle bundle) {
        this.Bc = bundle;
        super.IlO(activity, bundle);
        IlO(bundle);
    }

    public final View NV() {
        return this.EO.vAh.DM();
    }

    public void cL() {
        com.bytedance.sdk.openadsdk.core.rp.IlO.MY myIlO = oeT.IlO(CacheDirFactory.getICacheDir(((vCE) this).lEW.hHv()).IlO(), ((vCE) this).lEW);
        myIlO.IlO("material_meta", ((vCE) this).lEW);
        myIlO.IlO("ad_slot", ((vCE) this).lEW.ssS());
        com.bytedance.sdk.openadsdk.core.rp.Cc.IlO.IlO(myIlO, new com.bykv.vk.openvk.IlO.IlO.IlO.Cc.MY() { // from class: com.bytedance.sdk.openadsdk.activity.IlO.3
            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, int i) {
            }

            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, int i, String str) {
            }
        });
    }

    public boolean es() {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.EO;
        return ilO != null && ilO.vAh.vSq();
    }

    public final void hp() {
        this.IlO.removeMessages(400);
    }

    public final void lEW() {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my == null) {
            return;
        }
        my.hp();
    }

    public com.bytedance.sdk.openadsdk.component.reward.IlO.IlO oeT() {
        return this.EO;
    }

    public final void vCE() {
        if (this.Cc.compareAndSet(false, true)) {
            com.bytedance.sdk.component.utils.oeT.IlO("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            Bc();
        }
    }

    public String xF() {
        return this.EO.quf;
    }

    public IlO(MY my, oeT oet, int i, int i2) {
        super(my, oet, i, i2);
        this.IlO = new vSq(Looper.getMainLooper(), this);
        this.Cc = new AtomicBoolean(false);
        this.vCE = 1;
        this.bWL = 0;
        this.ea = false;
    }

    public void AXM() {
        pP().IlO(this, MY(com.bytedance.sdk.openadsdk.tV.MY.MY.MY));
    }

    public void cl() {
        super.cl();
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my != null) {
            my.vAh();
        }
    }

    public void ea() {
        super.ea();
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my == null) {
            return;
        }
        my.oeT();
    }

    public void zPa() {
        EO eoBc;
        MY myPP = pP();
        if (myPP != null && (eoBc = myPP.Bc()) != null) {
            eoBc.Bc();
        }
    }

    public void EO(boolean z) {
        if (pP() != null) {
            pP().IlO(this, z);
        }
    }

    public final View IlO() {
        return this.EO.zLG;
    }

    public final void Cc(Activity activity) {
        super.Cc(activity);
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my == null) {
            return;
        }
        my.xF();
    }

    public void IlO(Activity activity, MY.Cc cc) {
        super.IlO(activity, cc);
        this.vCE = ((vCE) this).lEW.BES();
        IlO(((vCE) this).lEW, this.Bc);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.EO;
        if (ilO.BO && ((vCE) this).DmF > 0) {
            ilO.uvo = cc.tV;
        }
        try {
            vAh();
            dY();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.AdScene", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.ea.EO.MY();
            OOq();
        }
    }

    public final void tV(Activity activity) {
        super.tV(activity);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.EO;
        if (ilO == null) {
            return;
        }
        ilO.lMM.lMM();
        com.bytedance.sdk.openadsdk.utils.tV.IlO(activity, this.EO.MY);
    }

    private void IlO(oeT oet, Bundle bundle) {
        Activity activityTl = tl();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = new com.bytedance.sdk.openadsdk.component.reward.IlO.IlO(activityTl, this.IlO, oet, this, 1);
        this.EO = ilO;
        ilO.BO = pP().EO();
        this.EO.dm = pP().MY();
        this.EO.gm = pP().IlO();
        this.EO.aa = pP().NV();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.EO;
        ilO2.ED = this;
        ilO2.dY = pP().es();
        Intent intent = activityTl.getIntent();
        com.bytedance.sdk.openadsdk.component.reward.IlO.MY.IlO(this.EO, intent, bundle);
        if (intent != null) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.MY.IlO(intent, this.EO);
            oet.IlO(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.EO.ii) {
            MY();
        }
        com.bytedance.sdk.openadsdk.component.reward.MY.MY myIlO = Bc.IlO(this.EO);
        this.MY = myIlO;
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = this.EO;
        ilO3.qz = myIlO;
        ilO3.mmj.IlO(this);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = this.EO;
        if (ilO4.BO) {
            ilO4.vAh.IlO(new com.bytedance.sdk.openadsdk.core.rp.tV.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.IlO.1
                public void IlO(int i) {
                    MY myPP = IlO.this.pP();
                    if (myPP == null) {
                        return;
                    }
                    myPP.IlO(i);
                }
            });
            pP().NV().setShowSound(oeT.Cc(oet));
        }
        ea.IlO(this.EO);
        Objects.toString(this.MY);
    }

    public MY.Cc MY(int i) {
        MY.Cc cc = new MY.Cc(i, this.EO);
        cc.tV = this.EO.uvo;
        return cc;
    }

    public void MY(boolean z) {
        EV ev;
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.EO;
        if (ilO != null && (ev = ilO.wPn) != null) {
            ev.MY(z);
            this.EO.wPn.EO(z);
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.EO;
        if (ilO2 != null) {
            com.bytedance.sdk.openadsdk.component.reward.MY.MY my = ilO2.qz;
            if (my instanceof com.bytedance.sdk.openadsdk.component.reward.MY.vCE) {
                ((com.bytedance.sdk.openadsdk.component.reward.MY.vCE) my).MY(z);
            }
        }
    }

    private void IlO(com.bytedance.sdk.openadsdk.core.MY.MY my) {
        if (my != null) {
            HashMap map = new HashMap();
            try {
                int i = ((vCE) this).NV + 1;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
            my.IlO(map);
        }
    }

    public void IlO(Activity activity) {
        super.IlO(activity);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.EO;
        if (ilO == null) {
            return;
        }
        ilO.OOq.IlO();
    }

    public final void IlO(boolean z, int i) {
        IlO(z, false, i);
    }

    public final void IlO(boolean z, boolean z2, int i) {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.EO;
        ilO.mmj.IlO(z, z2, false, ilO.qz, i);
    }

    public final void IlO(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my == null) {
            return;
        }
        my.IlO(message);
    }

    public void IlO(String str, JSONObject jSONObject) {
        if (str == null || !"skipToNextAd".equals(str) || pP() == null) {
            return;
        }
        pP().MY(this, MY(7));
    }

    public void IlO(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.MY.MY my, int i) {
        IlO(z, z2, z3, i);
    }

    public void IlO(vCE vce, vCE vce2, MY.Cc cc) {
        super.IlO(vce, vce2, cc);
        if (vce == this && (vce2 instanceof EO)) {
            int i = cc.MY;
            if (i == 3) {
                cl clVar = this.EO.vAh;
                clVar.IlO(!clVar.nvX() ? 1 : 0, 2);
            } else if (i == 6) {
                cl clVar2 = this.EO.vAh;
                clVar2.IlO(!clVar2.nvX() ? 1 : 0, !this.EO.vAh.nvX() ? 1 : 0);
            } else if (i == 5 && !oeT.Cc(this.EO.MY) && cc.Cc) {
                this.EO.vAh.IlO("skip", true);
            }
            this.EO.YA.IlO(false);
            this.EO.YA.tV(false);
        }
        if (vce2.DmF != 0 || ((vCE) this).DmF == 0) {
            return;
        }
        if (!TextUtils.isEmpty(((vCE) this).lEW.mmj())) {
            ((vCE) this).lEW.DmF("0");
        }
        Map mapTN = ((vCE) this).lEW.tN();
        if (mapTN == null || !mapTN.containsKey("price")) {
            return;
        }
        mapTN.put("price", "0");
    }

    public void IlO(float f) {
        MY myPP = pP();
        if (myPP == null) {
            return;
        }
        myPP.IlO(f);
        if (this.zPa || f < ((vCE) this).lEW.Ipx() / 100.0f) {
            return;
        }
        this.zPa = true;
        IlO ilOLEW = myPP.lEW();
        if (ilOLEW != null) {
            ilOLEW.cL();
        }
    }
}
