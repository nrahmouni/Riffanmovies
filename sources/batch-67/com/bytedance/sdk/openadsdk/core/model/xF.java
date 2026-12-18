package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class xF {
    private long IlO = 10000L;
    private long MY = 10000L;
    private long EO = 10L;
    private long tV = 20L;
    private String Cc = "";

    public long EO() {
        return this.EO;
    }

    public long IlO() {
        return this.IlO;
    }

    public long MY() {
        return this.MY;
    }

    public long tV() {
        return this.tV;
    }

    public String Cc() {
        return this.Cc;
    }

    public void EO(long j) {
        if (j <= 0) {
            this.EO = 10L;
        } else {
            this.EO = j;
        }
    }

    public void IlO(long j) {
        if (j <= 0) {
            this.IlO = 10L;
        } else {
            this.IlO = j;
        }
    }

    public void MY(long j) {
        if (j < 0) {
            this.MY = 20L;
        } else {
            this.MY = j;
        }
    }

    public void tV(long j) {
        if (j < 0) {
            this.tV = 20L;
        } else {
            this.tV = j;
        }
    }

    public void IlO(String str) {
        this.Cc = str;
    }
}
