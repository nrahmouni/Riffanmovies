package com.bytedance.sdk.openadsdk.ea.IlO;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.zLG;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class MY {
    private int Bc;
    private boolean Cc;
    private String EO;
    private String IlO;
    private oeT MY;
    private int tV;
    private String vCE;
    private int lEW = 0;
    private int DmF = 0;

    public String EO() {
        oeT oet;
        if (TextUtils.isEmpty(this.EO) && (oet = this.MY) != null) {
            this.EO = zLG.IlO(oet);
        }
        return this.EO;
    }

    public String IlO() {
        return this.IlO;
    }

    public oeT MY() {
        return this.MY;
    }

    public int tV() {
        return this.tV;
    }

    public int Bc() {
        return this.Bc;
    }

    public boolean Cc() {
        return this.Cc;
    }

    public int DmF() {
        return this.DmF;
    }

    public void IlO(String str) {
        this.IlO = str;
    }

    public void MY(String str) {
        this.EO = str;
    }

    public int lEW() {
        return this.lEW;
    }

    public void tV(int i) {
        this.DmF = i;
    }

    public String vCE() {
        return this.vCE;
    }

    public void IlO(oeT oet) {
        this.MY = oet;
    }

    public void MY(int i) {
        this.Bc = i;
    }

    public void IlO(int i) {
        this.tV = i;
    }

    public void EO(String str) {
        this.vCE = str;
    }

    public void IlO(boolean z) {
        this.Cc = z;
    }

    public void EO(int i) {
        this.lEW = i;
    }
}
