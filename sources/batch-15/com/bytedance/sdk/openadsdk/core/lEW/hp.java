package com.bytedance.sdk.openadsdk.core.lEW;

import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class hp implements com.bytedance.adsdk.ugeno.core.zPa, com.bytedance.sdk.component.adexpress.MY.DmF {
    private long Cc;
    private final com.bytedance.sdk.openadsdk.core.model.oeT EO;
    private final com.bytedance.sdk.openadsdk.tV.tV.Cc IlO;
    private final String MY;
    private final String tV;

    public void Cc() {
        this.IlO.MY();
    }

    public void EO(int i) {
        if (i == 3) {
            this.IlO.tV("dynamic_sub_analysis2_end");
        } else {
            this.IlO.tV("dynamic_sub_analysis_end");
        }
    }

    public void tV() {
        this.IlO.IlO();
    }

    public void vCE(int i) {
        final String str;
        System.currentTimeMillis();
        if (i == 3) {
            this.IlO.Bc("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.IlO.Bc("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.IlO.IlO(true);
        mmj.MY(new com.bytedance.sdk.component.lEW.lEW("dynamic_success") { // from class: com.bytedance.sdk.openadsdk.core.lEW.hp.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.tV.EO.MY(hp.this.EO, hp.this.MY, str, null);
            }
        }, 10);
    }

    public void Bc() {
        this.IlO.IlO(true);
        this.IlO.hp();
        mmj.MY(new com.bytedance.sdk.component.lEW.lEW("native_success") { // from class: com.bytedance.sdk.openadsdk.core.lEW.hp.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.tV.EO.MY(hp.this.EO, hp.this.MY, "dynamic_backup_render", null);
            }
        }, 10);
    }

    public void Cc(int i) {
        if (i == 3) {
            this.IlO.tV("dynamic_sub_render2_end");
        } else {
            this.IlO.tV("dynamic_sub_render_end");
        }
    }

    public void DmF() {
        this.IlO.ea();
    }

    public void EV() {
        this.IlO.EV();
        this.IlO.rp();
    }

    public void IlO(boolean z) {
        this.IlO.IlO(z ? 1 : 0);
    }

    public void MY(int i) {
        if (i == 3) {
            this.IlO.tV("dynamic_sub_analysis2_start");
        } else {
            this.IlO.tV("dynamic_sub_analysis_start");
        }
    }

    public void NV() {
        this.IlO.MY();
    }

    public void lEW() {
        this.IlO.bWL();
    }

    public void tV(int i) {
        if (i == 3) {
            this.IlO.tV("dynamic_sub_render2_start");
        } else {
            this.IlO.tV("dynamic_sub_render_start");
        }
    }

    public hp(com.bytedance.sdk.openadsdk.tV.tV.Cc cc, String str, com.bytedance.sdk.openadsdk.core.model.oeT oet, String str2) {
        this.IlO = cc;
        this.MY = str;
        this.tV = str2;
        this.EO = oet;
    }

    public void EO() {
        this.IlO.Cc("ugen_sub_render_start");
    }

    public void IlO(int i, String str) {
        this.IlO.IlO(i, str);
        EV.IlO("Web", i, str, this.MY, this.tV, this.EO);
    }

    public void MY() {
        this.IlO.Cc("ugen_sub_analysis_end");
    }

    public void IlO(int i) {
        this.Cc = System.currentTimeMillis();
        if (i == 3) {
            this.IlO.EO("dynamic_render2_start");
        } else {
            this.IlO.EO("dynamic_render_start");
        }
    }

    public void vCE() {
        this.IlO.EO();
    }

    public void IlO(int i, int i2, String str, boolean z) {
        if (!z) {
            this.IlO.IlO(true);
        }
        if (i == 3) {
            this.IlO.MY(i2, "dynamic_render2_error");
        } else {
            this.IlO.MY(i2, "dynamic_render_error");
        }
        EV.IlO("NDR", i2, str, this.MY, this.tV, this.EO);
    }

    public void IlO() {
        this.IlO.Cc("ugen_render_start");
        this.IlO.Cc("ugen_sub_analysis_start");
    }

    public void IlO(com.bytedance.adsdk.ugeno.core.ea eaVar) {
        if (eaVar.IlO() == 0) {
            this.IlO.Cc("ugen_sub_render_end");
            this.IlO.vCE("ugen_render_success");
        } else {
            this.IlO.EO(eaVar.IlO(), "ugen_render_error");
            EV.IlO("UGen", eaVar.IlO(), eaVar.MY(), this.MY, this.tV, this.EO);
        }
        this.IlO.IlO(true);
    }
}
