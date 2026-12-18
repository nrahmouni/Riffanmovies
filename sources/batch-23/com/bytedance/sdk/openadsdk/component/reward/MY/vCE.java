package com.bytedance.sdk.openadsdk.component.reward.MY;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.MY.bWL;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.vAh;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.bytedance.sdk.openadsdk.utils.mmj;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class vCE extends MY implements com.bytedance.sdk.openadsdk.rp.lEW {
    private final vAh ea;
    private boolean zPa;

    public static void IlO(oeT oet, boolean z, String str) {
        HashMap map = new HashMap();
        map.put("is_backup", Boolean.valueOf(z));
        com.bytedance.sdk.openadsdk.tV.EO.IlO("choose_ad_start_show", oet, str, map);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("req_id", oet.JAC());
            jSONObject.put("is_backup", z);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.ea.EO.IlO().IlO("choose_ad_start_show", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.MY
    public void Bc() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.MY
    public boolean Cc() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.MY
    public void IlO(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.IlO
    public boolean MY() {
        return this.zPa;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.MY
    public boolean vCE() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.MY
    public boolean wPn() {
        return false;
    }

    public void MY(boolean z) {
        if (this.zPa) {
            return;
        }
        HashMap map = new HashMap();
        map.put("has_focus", Boolean.valueOf(z));
        com.bytedance.sdk.openadsdk.tV.EO.IlO("choose_ad_focus_changed", this.ea, this.IlO.Cc, map);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.MY
    public void tl() {
        vSq jsObject;
        if (this.IlO.BS.isFinishing()) {
            return;
        }
        if (this.IlO.tl.lEW() || this.zPa) {
            super.tl();
            if (this.IlO.tl.lEW()) {
                OOq();
                this.IlO.mmj.MY();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.view.MY myIlO = this.IlO.tl.IlO();
        if (myIlO == null || (jsObject = myIlO.getJsObject()) == null) {
            return;
        }
        jsObject.IlO(this);
    }

    public vCE(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        super(ilO);
        this.ea = (vAh) ilO.MY;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.MY
    public void IlO(com.bytedance.sdk.openadsdk.component.reward.view.Bc bc) {
        if (tV.IlO(this.ea)) {
            tV.IlO(this.ea, bc, this.IlO);
        } else {
            super.IlO(bc);
        }
    }

    public void IlO(int i, long j) {
        this.zPa = true;
        int i2 = i - 1;
        this.ea.fdM(i2);
        com.bytedance.sdk.openadsdk.tV.EO.IlO(this.ea, this.IlO.Cc, i, j);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO(this.ea.iuH(), i2, this.IlO.tV);
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.MY.vCE.1
            @Override // java.lang.Runnable
            public void run() {
                vCE.this.tl();
                vCE vce = vCE.this;
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = vce.IlO;
                if (ilO.AK) {
                    vce.OOq();
                    vCE.this.IlO.mmj.MY();
                } else {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.Cc.IlO ilOVCE = ilO.mmj.vCE();
                    if (ilOVCE != null) {
                        ilOVCE.zPa();
                    }
                }
            }
        });
    }

    public void IlO(bWL bwl) {
        this.IlO.tl.IlO().MY(bwl);
    }
}
