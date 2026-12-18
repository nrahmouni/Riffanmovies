package com.bytedance.adsdk.MY.EO.MY;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class zPa implements EO {
    private final boolean EO;
    private final String IlO;
    private final List<EO> MY;

    public String IlO() {
        return this.IlO;
    }

    public boolean EO() {
        return this.EO;
    }

    public com.bytedance.adsdk.MY.IlO.IlO.EO IlO(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.Bc bc, com.bytedance.adsdk.MY.EO.EO.IlO ilO) {
        return new com.bytedance.adsdk.MY.IlO.IlO.tV(dmF, ilO, this, bc);
    }

    public List<EO> MY() {
        return this.MY;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.IlO + "' Shapes: " + Arrays.toString(this.MY.toArray()) + '}';
    }

    public zPa(String str, List<EO> list, boolean z) {
        this.IlO = str;
        this.MY = list;
        this.EO = z;
    }
}
