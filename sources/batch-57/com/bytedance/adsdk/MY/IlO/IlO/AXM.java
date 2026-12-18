package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class AXM extends IlO {
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> Bc;
    private final String Cc;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<ColorFilter, ColorFilter> lEW;
    private final com.bytedance.adsdk.MY.EO.EO.IlO tV;
    private final boolean vCE;

    @Override // com.bytedance.adsdk.MY.IlO.IlO.Cc
    public void IlO(Canvas canvas, Matrix matrix, int i) {
        if (this.vCE) {
            return;
        }
        ((IlO) this).MY.setColor(((com.bytedance.adsdk.MY.IlO.MY.MY) this.Bc).DmF());
        com.bytedance.adsdk.MY.IlO.MY.IlO<ColorFilter, ColorFilter> ilO = this.lEW;
        if (ilO != null) {
            ((IlO) this).MY.setColorFilter((ColorFilter) ilO.Bc());
        }
        super.IlO(canvas, matrix, i);
    }

    public AXM(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.EO.EO.IlO ilO, com.bytedance.adsdk.MY.EO.MY.es esVar) {
        super(dmF, ilO, esVar.Bc().IlO(), esVar.lEW().IlO(), esVar.DmF(), esVar.EO(), esVar.tV(), esVar.Cc(), esVar.vCE());
        this.tV = ilO;
        this.Cc = esVar.IlO();
        this.vCE = esVar.NV();
        com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> IlO = esVar.MY().IlO();
        this.Bc = IlO;
        IlO.IlO(this);
        ilO.IlO(IlO);
    }
}
