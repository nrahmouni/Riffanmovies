package com.bytedance.sdk.openadsdk.core.IlO;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.cl.EO;
import com.bytedance.sdk.openadsdk.cl.tV;
import com.bytedance.sdk.openadsdk.core.xF;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class IlO implements xF.IlO {
    private final xF.IlO IlO;
    private final AdSlot MY;

    public void IlO(final int i, final String str) {
        AdSlot adSlot;
        if (this.IlO != null) {
            if (mmj.vCE() || !((adSlot = this.MY) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.AXM.IlO.IlO("getads_callback_async", 0) != 1)) {
                this.IlO.IlO(i, str);
            } else {
                mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.IlO.IlO.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IlO.this.IlO.IlO(i, str);
                    }
                });
            }
            AdSlot adSlot2 = this.MY;
            if (adSlot2 == null || adSlot2.isPreload()) {
                return;
            }
            EO.EO(new tV() { // from class: com.bytedance.sdk.openadsdk.core.IlO.IlO.2
                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                    ilO.MY("load_ad");
                    ilO.EO(IlO.this.MY.getCodeId());
                    ilO.tV(zLG.EO(IlO.this.MY.getDurationSlotType()));
                    ilO.IlO("7.2.0.6");
                    ilO.Bc(zLG.IlO(IlO.this.MY).toString());
                    return ilO;
                }
            });
        }
    }

    public IlO(xF.IlO ilO, AdSlot adSlot) {
        this.IlO = ilO;
        this.MY = adSlot;
    }

    public void IlO(final com.bytedance.sdk.openadsdk.core.model.IlO ilO, final com.bytedance.sdk.openadsdk.core.model.EO eo) {
        AdSlot adSlot;
        if (this.IlO != null) {
            if (!mmj.vCE() && ((adSlot = this.MY) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.AXM.IlO.IlO("getads_callback_async", 0) != 1)) {
                mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.IlO.IlO.3
                    @Override // java.lang.Runnable
                    public void run() {
                        IlO.this.IlO.IlO(ilO, eo);
                    }
                });
            } else {
                this.IlO.IlO(ilO, eo);
            }
            AdSlot adSlot2 = this.MY;
            if (adSlot2 == null || adSlot2.isPreload()) {
                return;
            }
            EO.MY(new tV() { // from class: com.bytedance.sdk.openadsdk.core.IlO.IlO.4
                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO2 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                    ilO2.MY("load_ad");
                    ilO2.EO(IlO.this.MY.getCodeId());
                    ilO2.tV(zLG.EO(IlO.this.MY.getDurationSlotType()));
                    ilO2.IlO("7.2.0.6");
                    ilO2.Bc(zLG.IlO(IlO.this.MY).toString());
                    return ilO2;
                }
            });
        }
    }
}
