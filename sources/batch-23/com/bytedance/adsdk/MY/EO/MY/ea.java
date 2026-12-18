package com.bytedance.adsdk.MY.EO.MY;

import android.graphics.Path;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ea implements EO {
    private final com.bytedance.adsdk.MY.EO.IlO.tV Cc;
    private final String EO;
    private final boolean IlO;
    private final Path.FillType MY;
    private final com.bytedance.adsdk.MY.EO.IlO.IlO tV;
    private final boolean vCE;

    public String IlO() {
        return this.EO;
    }

    public boolean Cc() {
        return this.vCE;
    }

    public com.bytedance.adsdk.MY.EO.IlO.tV EO() {
        return this.Cc;
    }

    public com.bytedance.adsdk.MY.IlO.IlO.EO IlO(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.Bc bc, com.bytedance.adsdk.MY.EO.EO.IlO ilO) {
        return new com.bytedance.adsdk.MY.IlO.IlO.Bc(dmF, ilO, this);
    }

    public com.bytedance.adsdk.MY.EO.IlO.IlO MY() {
        return this.tV;
    }

    public Path.FillType tV() {
        return this.MY;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.IlO + '}';
    }

    public ea(String str, boolean z, Path.FillType fillType, com.bytedance.adsdk.MY.EO.IlO.IlO ilO, com.bytedance.adsdk.MY.EO.IlO.tV tVVar, boolean z2) {
        this.EO = str;
        this.IlO = z;
        this.MY = fillType;
        this.tV = ilO;
        this.Cc = tVVar;
        this.vCE = z2;
    }
}
