package com.bytedance.adsdk.MY.EO.EO;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.adsdk.MY.EO.MY.zPa;
import java.util.Collections;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class Bc extends IlO {
    private final com.bytedance.adsdk.MY.IlO.IlO.tV Bc;
    private final MY lEW;

    public Bc(com.bytedance.adsdk.MY.DmF dmF, Cc cc, MY my, com.bytedance.adsdk.MY.Bc bc) {
        super(dmF, cc);
        this.lEW = my;
        com.bytedance.adsdk.MY.IlO.IlO.tV tVVar = new com.bytedance.adsdk.MY.IlO.IlO.tV(dmF, this, new zPa("__container", cc.bWL(), false), bc);
        this.Bc = tVVar;
        tVVar.IlO(Collections.emptyList(), Collections.emptyList());
    }

    public com.bytedance.adsdk.MY.Cc.NV EV() {
        com.bytedance.adsdk.MY.Cc.NV nvEV = super.EV();
        if (nvEV != null) {
            return nvEV;
        }
        return this.lEW.EV();
    }

    public void IlO(RectF rectF, Matrix matrix, boolean z) {
        super.IlO(rectF, matrix, z);
        this.Bc.IlO(rectF, ((IlO) this).IlO, z);
    }

    public void MY(Canvas canvas, Matrix matrix, int i) {
        super.MY(canvas, matrix, i);
        this.Bc.IlO(canvas, matrix, i);
    }

    public com.bytedance.adsdk.MY.EO.MY.IlO NV() {
        com.bytedance.adsdk.MY.EO.MY.IlO ilONV = super.NV();
        if (ilONV != null) {
            return ilONV;
        }
        return this.lEW.NV();
    }
}
