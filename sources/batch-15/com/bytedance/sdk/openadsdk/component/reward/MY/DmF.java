package com.bytedance.sdk.openadsdk.component.reward.MY;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.oeT;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class DmF extends MY {
    private com.bytedance.sdk.openadsdk.component.reward.view.IlO ea;

    private boolean vSq() {
        return oeT.Cc(((IlO) this).MY);
    }

    public void Bc() {
        ((IlO) this).vCE.EO(8);
        ((IlO) this).vCE.MY(8);
        if (((IlO) this).MY.oc() == 2) {
            ((IlO) this).lEW.IlO(false);
            ((IlO) this).lEW.EO(false);
            ((IlO) this).lEW.tV(false);
            ((IlO) this).vCE.Cc(8);
            return;
        }
        ((IlO) this).lEW.IlO(((IlO) this).MY.uF());
        ((IlO) this).lEW.EO(vSq());
        ((IlO) this).lEW.tV(vSq());
        if (vSq()) {
            ((IlO) this).vCE.Cc(8);
        } else {
            ((IlO) this).lEW.Cc();
            ((IlO) this).vCE.Cc(0);
        }
    }

    public void IlO(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.reward.view.IlO ilO = new com.bytedance.sdk.openadsdk.component.reward.view.IlO(((IlO) this).IlO.BS, ((MY) this).EV);
        this.ea = ilO;
        ilO.setDownloadListener(((MY) this).rp);
        com.bytedance.sdk.openadsdk.component.reward.view.IlO ilO2 = this.ea;
        oeT oet = ((IlO) this).MY;
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((IlO) this).IlO;
        ilO2.IlO(oet, ilO3.hL, ilO3.fdM, ((IlO) this).EO, ((IlO) this).tV);
        frameLayout.addView(this.ea.getInteractionStyleRootView());
    }

    public FrameLayout oc() {
        com.bytedance.sdk.openadsdk.component.reward.view.IlO ilO = this.ea;
        if (ilO != null) {
            return ilO.getVideoContainer();
        }
        return null;
    }

    public MY.IlO tV() {
        return new MY.IlO() { // from class: com.bytedance.sdk.openadsdk.component.reward.MY.DmF.1
            public void IlO(boolean z) {
                if (DmF.this.ea != null) {
                    DmF.this.ea.setIsMute(z);
                }
            }
        };
    }

    public DmF(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        super(ilO);
    }

    public boolean Cc() {
        return vSq();
    }

    public boolean vCE() {
        return vSq();
    }

    public static boolean IlO(oeT oet) {
        return (oet.EJ() || oet.La() == 100.0f) ? false : true;
    }
}
