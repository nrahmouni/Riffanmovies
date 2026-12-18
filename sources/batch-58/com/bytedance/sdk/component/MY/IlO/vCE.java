package com.bytedance.sdk.component.MY.IlO;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class vCE {
    private final String[] IlO;

    public int IlO() {
        return this.IlO.length / 2;
    }

    public String IlO(int i) {
        return this.IlO[i * 2];
    }

    public String MY(int i) {
        return this.IlO[(i * 2) + 1];
    }

    public vCE(String[] strArr) {
        this.IlO = strArr;
    }
}
