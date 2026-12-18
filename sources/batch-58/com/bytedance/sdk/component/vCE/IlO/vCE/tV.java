package com.bytedance.sdk.component.vCE.IlO.vCE;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class tV {
    private String Bc;
    private final int Cc;
    private final boolean EO;
    private boolean EV;
    private final String IlO;
    private final String MY;
    private String lEW;
    private final String vCE;
    private int tV = -1;
    private int DmF = 0;
    private String NV = null;

    public boolean EO() {
        return this.EO;
    }

    public String IlO() {
        return this.IlO;
    }

    public String MY() {
        return this.MY;
    }

    public String Bc() {
        return this.Bc;
    }

    public int Cc() {
        return this.Cc;
    }

    public String DmF() {
        return this.lEW;
    }

    public void EO(String str) {
        this.NV = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(this.lEW)) {
            this.lEW = String.valueOf(this.NV);
            return;
        }
        this.lEW += "," + this.NV;
    }

    public boolean EV() {
        return this.tV == -1;
    }

    public void IlO(int i) {
        this.tV = i;
    }

    public void MY(int i) {
        this.DmF = i;
        if (i == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.Bc)) {
            this.Bc = String.valueOf(this.DmF);
            return;
        }
        this.Bc += "," + this.DmF;
    }

    public boolean NV() {
        return this.EV;
    }

    public int lEW() {
        return this.DmF;
    }

    public int tV() {
        return this.tV;
    }

    public String vCE() {
        return this.vCE;
    }

    public tV(String str, String str2, boolean z, int i, String str3) {
        this.IlO = str;
        this.MY = str2;
        this.EO = z;
        this.Cc = i;
        this.vCE = str3;
    }

    public void IlO(String str) {
        this.Bc = str;
    }

    public void IlO(boolean z) {
        this.EV = z;
    }

    public Runnable IlO(String str, Map<String, String> map) {
        return IlO.IlO().IlO(this, str, map);
    }

    public void MY(String str) {
        this.lEW = str;
    }
}
