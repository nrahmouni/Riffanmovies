package com.bytedance.sdk.openadsdk.component.Cc;

import com.bytedance.sdk.openadsdk.core.model.oeT;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MY {
    private boolean Bc;
    private int Cc;
    private oeT EO;
    private int IlO;
    private int MY;
    private com.bytedance.sdk.openadsdk.core.model.IlO tV;
    private String vCE;

    public MY(int i, int i2, oeT oet, com.bytedance.sdk.openadsdk.core.model.IlO ilO) {
        this.IlO = i;
        this.MY = i2;
        this.EO = oet;
        this.tV = ilO;
    }

    public com.bytedance.sdk.openadsdk.core.model.IlO IlO() {
        return this.tV;
    }

    public String Bc() {
        return this.vCE;
    }

    public oeT Cc() {
        return this.EO;
    }

    public int EO() {
        return this.IlO;
    }

    public void IlO(boolean z) {
        this.Bc = z;
    }

    public boolean MY() {
        return this.Bc;
    }

    public int tV() {
        return this.MY;
    }

    public int vCE() {
        return this.Cc;
    }

    public MY(int i, int i2, int i3, String str) {
        this.IlO = i;
        this.MY = i2;
        this.Cc = i3;
        this.vCE = str;
    }
}
