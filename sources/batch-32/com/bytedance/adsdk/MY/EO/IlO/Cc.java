package com.bytedance.adsdk.MY.EO.IlO;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class Cc implements hp<PointF, PointF> {
    private final List<com.bytedance.adsdk.MY.Bc.IlO<PointF>> IlO;

    public List<com.bytedance.adsdk.MY.Bc.IlO<PointF>> EO() {
        return this.IlO;
    }

    public com.bytedance.adsdk.MY.IlO.MY.IlO<PointF, PointF> IlO() {
        return this.IlO.get(0).Cc() ? new com.bytedance.adsdk.MY.IlO.MY.EV(this.IlO) : new com.bytedance.adsdk.MY.IlO.MY.NV(this.IlO);
    }

    public boolean MY() {
        return this.IlO.size() == 1 && this.IlO.get(0).Cc();
    }

    public Cc(List<com.bytedance.adsdk.MY.Bc.IlO<PointF>> list) {
        this.IlO = list;
    }
}
