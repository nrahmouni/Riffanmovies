package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class zPa {
    private boolean Cc;
    private int EO;
    private String IlO;
    private int MY;
    private double tV;
    private String vCE;

    public String IlO() {
        return this.IlO;
    }

    public int MY() {
        return this.MY;
    }

    public String Bc() {
        return this.vCE;
    }

    public boolean Cc() {
        return !TextUtils.isEmpty(this.IlO) && this.MY > 0 && this.EO > 0;
    }

    public int EO() {
        return this.EO;
    }

    public void IlO(String str) {
        this.IlO = str;
    }

    public void MY(int i) {
        this.EO = i;
    }

    public double tV() {
        return this.tV;
    }

    public boolean vCE() {
        return this.Cc;
    }

    public void IlO(int i) {
        this.MY = i;
    }

    public void MY(String str) {
        this.vCE = str;
    }

    public void IlO(boolean z) {
        this.Cc = z;
    }
}
