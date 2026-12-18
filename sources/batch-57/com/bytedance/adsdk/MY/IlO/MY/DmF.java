package com.bytedance.adsdk.MY.IlO.MY;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class DmF extends com.bytedance.adsdk.MY.Bc.IlO<PointF> {
    private final com.bytedance.adsdk.MY.Bc.IlO<PointF> EV;
    private Path NV;

    public DmF(com.bytedance.adsdk.MY.Bc bc2, com.bytedance.adsdk.MY.Bc.IlO<PointF> ilO) {
        super(bc2, ilO.IlO, ilO.MY, ilO.EO, ilO.tV, ilO.Cc, ilO.vCE, ilO.Bc);
        this.EV = ilO;
        IlO();
    }

    public void IlO() {
        Object obj;
        Object obj2;
        Object obj3 = ((com.bytedance.adsdk.MY.Bc.IlO) this).MY;
        boolean z = (obj3 == null || (obj2 = ((com.bytedance.adsdk.MY.Bc.IlO) this).IlO) == null || !((PointF) obj2).equals(((PointF) obj3).x, ((PointF) obj3).y)) ? false : true;
        Object obj4 = ((com.bytedance.adsdk.MY.Bc.IlO) this).IlO;
        if (obj4 == null || (obj = ((com.bytedance.adsdk.MY.Bc.IlO) this).MY) == null || z) {
            return;
        }
        com.bytedance.adsdk.MY.Bc.IlO<PointF> ilO = this.EV;
        this.NV = com.bytedance.adsdk.MY.vCE.vCE.IlO((PointF) obj4, (PointF) obj, ilO.lEW, ilO.DmF);
    }

    public Path MY() {
        return this.NV;
    }
}
