package com.bytedance.adsdk.MY.EO.MY;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class lEW {
    private final com.bytedance.adsdk.MY.EO.IlO.tV EO;
    private final IlO IlO;
    private final com.bytedance.adsdk.MY.EO.IlO.lEW MY;
    private final boolean tV;

    public enum IlO {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public com.bytedance.adsdk.MY.EO.IlO.tV EO() {
        return this.EO;
    }

    public IlO IlO() {
        return this.IlO;
    }

    public com.bytedance.adsdk.MY.EO.IlO.lEW MY() {
        return this.MY;
    }

    public boolean tV() {
        return this.tV;
    }

    public lEW(IlO ilO, com.bytedance.adsdk.MY.EO.IlO.lEW lew, com.bytedance.adsdk.MY.EO.IlO.tV tVVar, boolean z) {
        this.IlO = ilO;
        this.MY = lew;
        this.EO = tVVar;
        this.tV = z;
    }
}
