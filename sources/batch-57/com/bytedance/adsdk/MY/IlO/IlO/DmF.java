package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class DmF extends IlO {
    private final LongSparseArray<RadialGradient> Bc;
    private final boolean Cc;
    private final com.bytedance.adsdk.MY.EO.MY.Bc DmF;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<com.bytedance.adsdk.MY.EO.MY.tV, com.bytedance.adsdk.MY.EO.MY.tV> EV;
    private final int NV;
    private com.bytedance.adsdk.MY.IlO.MY.cl bWL;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<PointF, PointF> hp;
    private final RectF lEW;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<PointF, PointF> rp;
    private final String tV;
    private final LongSparseArray<LinearGradient> vCE;

    @Override // com.bytedance.adsdk.MY.IlO.IlO.Cc
    public void IlO(Canvas canvas, Matrix matrix, int i) {
        if (this.Cc) {
            return;
        }
        IlO(this.lEW, matrix, false);
        Shader shaderMY = this.DmF == com.bytedance.adsdk.MY.EO.MY.Bc.IlO ? MY() : EO();
        shaderMY.setLocalMatrix(matrix);
        ((IlO) this).MY.setShader(shaderMY);
        super.IlO(canvas, matrix, i);
    }

    private int tV() {
        int iRound = Math.round(this.rp.lEW() * this.NV);
        int iRound2 = Math.round(this.hp.lEW() * this.NV);
        int iRound3 = Math.round(this.EV.lEW() * this.NV);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    public DmF(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.EO.EO.IlO ilO, com.bytedance.adsdk.MY.EO.MY.vCE vce) {
        super(dmF, ilO, vce.lEW().IlO(), vce.DmF().IlO(), vce.rp(), vce.tV(), vce.Bc(), vce.NV(), vce.EV());
        this.vCE = new LongSparseArray<>();
        this.Bc = new LongSparseArray<>();
        this.lEW = new RectF();
        this.tV = vce.IlO();
        this.DmF = vce.MY();
        this.Cc = vce.hp();
        this.NV = (int) (dmF.tl().Cc() / 32.0f);
        com.bytedance.adsdk.MY.IlO.MY.IlO<com.bytedance.adsdk.MY.EO.MY.tV, com.bytedance.adsdk.MY.EO.MY.tV> IlO = vce.EO().IlO();
        this.EV = IlO;
        IlO.IlO(this);
        ilO.IlO(IlO);
        com.bytedance.adsdk.MY.IlO.MY.IlO<PointF, PointF> IlO2 = vce.Cc().IlO();
        this.rp = IlO2;
        IlO2.IlO(this);
        ilO.IlO(IlO2);
        com.bytedance.adsdk.MY.IlO.MY.IlO<PointF, PointF> IlO3 = vce.vCE().IlO();
        this.hp = IlO3;
        IlO3.IlO(this);
        ilO.IlO(IlO3);
    }

    private RadialGradient EO() {
        long jTV = tV();
        RadialGradient radialGradient = this.Bc.get(jTV);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.rp.Bc();
        PointF pointF2 = (PointF) this.hp.Bc();
        com.bytedance.adsdk.MY.EO.MY.tV tVVar = (com.bytedance.adsdk.MY.EO.MY.tV) this.EV.Bc();
        int[] iArrIlO = IlO(tVVar.MY());
        float[] fArrIlO = tVVar.IlO();
        float f = pointF.x;
        float f2 = pointF.y;
        RadialGradient radialGradient2 = new RadialGradient(f, f2, (float) Math.hypot(pointF2.x - f, pointF2.y - f2), iArrIlO, fArrIlO, Shader.TileMode.CLAMP);
        this.Bc.put(jTV, radialGradient2);
        return radialGradient2;
    }

    private LinearGradient MY() {
        long jTV = tV();
        LinearGradient linearGradient = this.vCE.get(jTV);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.rp.Bc();
        PointF pointF2 = (PointF) this.hp.Bc();
        com.bytedance.adsdk.MY.EO.MY.tV tVVar = (com.bytedance.adsdk.MY.EO.MY.tV) this.EV.Bc();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, IlO(tVVar.MY()), tVVar.IlO(), Shader.TileMode.CLAMP);
        this.vCE.put(jTV, linearGradient2);
        return linearGradient2;
    }

    private int[] IlO(int[] iArr) {
        if (this.bWL == null) {
            return iArr;
        }
        throw null;
    }
}
