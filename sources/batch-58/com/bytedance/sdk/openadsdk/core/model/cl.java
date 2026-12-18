package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class cl {
    public static int IlO = 1;
    public static int MY = 2;
    private int EO = 5;
    private int tV = 30;
    private int Cc = 70;
    private int vCE = 1;
    private int Bc = IlO;
    private int lEW = 0;
    private int DmF = 0;
    private int NV = 3;

    public int Bc() {
        return this.vCE;
    }

    public int Cc() {
        return this.tV;
    }

    public int EO() {
        return this.lEW;
    }

    public int IlO() {
        return this.NV;
    }

    public int MY() {
        return this.DmF;
    }

    public int lEW() {
        return this.Bc;
    }

    public int tV() {
        return this.EO;
    }

    public int vCE() {
        return this.Cc;
    }

    public void Bc(int i) {
        this.vCE = i;
    }

    public void Cc(int i) {
        this.tV = i;
    }

    public void EO(int i) {
        this.lEW = i;
    }

    public void IlO(int i) {
        this.NV = i;
    }

    public void MY(int i) {
        this.DmF = i;
    }

    public void lEW(int i) {
        this.Bc = i;
    }

    public void tV(int i) {
        this.EO = i;
    }

    public void vCE(int i) {
        this.Cc = i;
    }

    public boolean IlO(boolean z) {
        if (z) {
            int i = this.lEW;
            return i == 1 || i == 3;
        }
        int i2 = this.lEW;
        return i2 == 3 || i2 == 2;
    }

    public JSONObject IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("ceiling_time", this.EO);
            jSONObject.put("ceiling_ratio", this.tV);
            jSONObject.put("expand_ratio", this.Cc);
            jSONObject.put("back_type", this.vCE);
            jSONObject.put("boc_return_type", this.Bc);
            jSONObject.put("pre_render_status", this.lEW);
            jSONObject.put("pre_render_use_gecko", this.DmF);
            jSONObject.put("pre_render_add_type", this.NV);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("InteractionParams", th.getMessage());
        }
        return jSONObject;
    }
}
