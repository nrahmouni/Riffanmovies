package com.bytedance.adsdk.IlO.MY.MY.IlO;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class cl implements com.bytedance.adsdk.IlO.MY.MY.IlO {
    public com.bytedance.adsdk.IlO.MY.tV.EO EO;
    public com.bytedance.adsdk.IlO.MY.MY.IlO IlO;
    public com.bytedance.adsdk.IlO.MY.MY.IlO MY;

    public void IlO(com.bytedance.adsdk.IlO.MY.MY.IlO ilO) {
        this.IlO = ilO;
    }

    public void MY(com.bytedance.adsdk.IlO.MY.MY.IlO ilO) {
        this.MY = ilO;
    }

    public com.bytedance.adsdk.IlO.MY.tV.Cc IlO() {
        return com.bytedance.adsdk.IlO.MY.tV.vCE.IlO;
    }

    public String MY() {
        return this.IlO.MY() + this.EO.IlO() + this.MY.MY();
    }

    public cl(com.bytedance.adsdk.IlO.MY.tV.EO eo) {
        this.EO = eo;
    }

    public String toString() {
        return MY();
    }
}
