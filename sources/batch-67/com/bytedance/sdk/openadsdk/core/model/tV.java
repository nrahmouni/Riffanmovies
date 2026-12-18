package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class tV {
    private int Bc;
    private String IlO = "";
    private String MY = "";
    private String EO = "";
    private String tV = "";
    private double Cc = -1.0d;
    private int vCE = -1;

    public String EO() {
        return this.EO;
    }

    public String IlO() {
        return this.IlO;
    }

    public String MY() {
        return this.MY;
    }

    public double tV() {
        return this.Cc;
    }

    public String Bc() {
        return this.tV;
    }

    public int Cc() {
        return this.vCE;
    }

    public void EO(String str) {
        this.EO = str;
    }

    public void IlO(String str) {
        this.IlO = str;
    }

    public void MY(String str) {
        this.MY = str;
    }

    public JSONObject lEW() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_name", MY());
            jSONObject.put("app_size", vCE());
            jSONObject.put("comment_num", Cc());
            jSONObject.put("download_url", IlO());
            jSONObject.put("package_name", EO());
            jSONObject.put("score", tV());
            jSONObject.put("app_category", Bc());
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.oeT.EO(e.toString(), new Object[0]);
        }
        return jSONObject;
    }

    public void tV(String str) {
        this.tV = str;
    }

    public int vCE() {
        return this.Bc;
    }

    public void IlO(double d) {
        if (d >= 1.0d && d <= 5.0d) {
            this.Cc = d;
        } else {
            this.Cc = -1.0d;
        }
    }

    public void MY(int i) {
        this.Bc = i;
    }

    public void IlO(int i) {
        if (i <= 0) {
            this.vCE = -1;
        } else {
            this.vCE = i;
        }
    }
}
