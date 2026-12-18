package com.bytedance.adsdk.MY.IlO.MY;

import android.graphics.Matrix;
import android.graphics.PointF;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class zPa {
    private IlO<?, PointF> Bc;
    private final float[] Cc;
    private IlO<Float, Float> DmF;
    private final Matrix EO;
    private tV EV;
    private final Matrix IlO = new Matrix();
    private final Matrix MY;
    private IlO<Integer, Integer> NV;
    private IlO<?, Float> bWL;
    private IlO<?, Float> hp;
    private IlO<com.bytedance.adsdk.MY.Bc.EO, com.bytedance.adsdk.MY.Bc.EO> lEW;
    private tV rp;
    private final Matrix tV;
    private IlO<PointF, PointF> vCE;

    private void Cc() {
        for (int i = 0; i < 9; i++) {
            this.Cc[i] = 0.0f;
        }
    }

    public void IlO(com.bytedance.adsdk.MY.EO.EO.IlO ilO) {
        ilO.IlO(this.NV);
        ilO.IlO(this.hp);
        ilO.IlO(this.bWL);
        ilO.IlO(this.vCE);
        ilO.IlO(this.Bc);
        ilO.IlO(this.lEW);
        ilO.IlO(this.DmF);
        ilO.IlO(this.EV);
        ilO.IlO(this.rp);
    }

    public IlO<?, Float> MY() {
        return this.hp;
    }

    public IlO<?, Float> EO() {
        return this.bWL;
    }

    public Matrix MY(float f) {
        IlO<?, PointF> ilO = this.Bc;
        PointF pointF = ilO == null ? null : (PointF) ilO.Bc();
        IlO<com.bytedance.adsdk.MY.Bc.EO, com.bytedance.adsdk.MY.Bc.EO> ilO2 = this.lEW;
        com.bytedance.adsdk.MY.Bc.EO eo = ilO2 == null ? null : (com.bytedance.adsdk.MY.Bc.EO) ilO2.Bc();
        this.IlO.reset();
        if (pointF != null) {
            this.IlO.preTranslate(pointF.x * f, pointF.y * f);
        }
        if (eo != null) {
            double d = f;
            this.IlO.preScale((float) Math.pow(eo.IlO(), d), (float) Math.pow(eo.MY(), d));
        }
        IlO<Float, Float> ilO3 = this.DmF;
        if (ilO3 != null) {
            float fFloatValue = ((Float) ilO3.Bc()).floatValue();
            IlO<PointF, PointF> ilO4 = this.vCE;
            PointF pointF2 = ilO4 != null ? (PointF) ilO4.Bc() : null;
            this.IlO.preRotate(fFloatValue * f, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return this.IlO;
    }

    public Matrix tV() {
        PointF pointF;
        PointF pointF2;
        this.IlO.reset();
        IlO<?, PointF> ilO = this.Bc;
        if (ilO != null && (pointF2 = (PointF) ilO.Bc()) != null) {
            float f = pointF2.x;
            if (f != 0.0f || pointF2.y != 0.0f) {
                this.IlO.preTranslate(f, pointF2.y);
            }
        }
        IlO<Float, Float> ilO2 = this.DmF;
        if (ilO2 != null) {
            float fFloatValue = ilO2 instanceof cl ? ((Float) ilO2.Bc()).floatValue() : ((tV) ilO2).DmF();
            if (fFloatValue != 0.0f) {
                this.IlO.preRotate(fFloatValue);
            }
        }
        tV tVVar = this.EV;
        if (tVVar != null) {
            tV tVVar2 = this.rp;
            float fCos = tVVar2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-tVVar2.DmF()) + 90.0f));
            tV tVVar3 = this.rp;
            float fSin = tVVar3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-tVVar3.DmF()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(tVVar.DmF()));
            Cc();
            float[] fArr = this.Cc;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f2 = -fSin;
            fArr[3] = f2;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.MY.setValues(fArr);
            Cc();
            float[] fArr2 = this.Cc;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.EO.setValues(fArr2);
            Cc();
            float[] fArr3 = this.Cc;
            fArr3[0] = fCos;
            fArr3[1] = f2;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.tV.setValues(fArr3);
            this.EO.preConcat(this.MY);
            this.tV.preConcat(this.EO);
            this.IlO.preConcat(this.tV);
        }
        IlO<com.bytedance.adsdk.MY.Bc.EO, com.bytedance.adsdk.MY.Bc.EO> ilO3 = this.lEW;
        if (ilO3 != null) {
            com.bytedance.adsdk.MY.Bc.EO eo = (com.bytedance.adsdk.MY.Bc.EO) ilO3.Bc();
            if (eo.IlO() != 1.0f || eo.MY() != 1.0f) {
                this.IlO.preScale(eo.IlO(), eo.MY());
            }
        }
        IlO<PointF, PointF> ilO4 = this.vCE;
        if (ilO4 != null && (((pointF = (PointF) ilO4.Bc()) != null && pointF.x != 0.0f) || pointF.y != 0.0f)) {
            this.IlO.preTranslate(-pointF.x, -pointF.y);
        }
        return this.IlO;
    }

    public zPa(com.bytedance.adsdk.MY.EO.IlO.rp rpVar) {
        IlO<PointF, PointF> IlO;
        IlO<?, PointF> IlO2;
        IlO<com.bytedance.adsdk.MY.Bc.EO, com.bytedance.adsdk.MY.Bc.EO> IlO3;
        IlO<Float, Float> IlO4;
        tV tVVar;
        tV tVVar2;
        if (rpVar.IlO() == null) {
            IlO = null;
        } else {
            IlO = rpVar.IlO().IlO();
        }
        this.vCE = IlO;
        if (rpVar.MY() == null) {
            IlO2 = null;
        } else {
            IlO2 = rpVar.MY().IlO();
        }
        this.Bc = IlO2;
        if (rpVar.EO() == null) {
            IlO3 = null;
        } else {
            IlO3 = rpVar.EO().IlO();
        }
        this.lEW = IlO3;
        if (rpVar.tV() == null) {
            IlO4 = null;
        } else {
            IlO4 = rpVar.tV().IlO();
        }
        this.DmF = IlO4;
        if (rpVar.lEW() == null) {
            tVVar = null;
        } else {
            tVVar = (tV) rpVar.lEW().IlO();
        }
        this.EV = tVVar;
        if (tVVar != null) {
            this.MY = new Matrix();
            this.EO = new Matrix();
            this.tV = new Matrix();
            this.Cc = new float[9];
        } else {
            this.MY = null;
            this.EO = null;
            this.tV = null;
            this.Cc = null;
        }
        if (rpVar.DmF() == null) {
            tVVar2 = null;
        } else {
            tVVar2 = (tV) rpVar.DmF().IlO();
        }
        this.rp = tVVar2;
        if (rpVar.Cc() != null) {
            this.NV = rpVar.Cc().IlO();
        }
        if (rpVar.vCE() != null) {
            this.hp = rpVar.vCE().IlO();
        } else {
            this.hp = null;
        }
        if (rpVar.Bc() != null) {
            this.bWL = rpVar.Bc().IlO();
        } else {
            this.bWL = null;
        }
    }

    public void IlO(IlO.IlO ilO) {
        IlO<Integer, Integer> ilO2 = this.NV;
        if (ilO2 != null) {
            ilO2.IlO(ilO);
        }
        IlO<?, Float> ilO3 = this.hp;
        if (ilO3 != null) {
            ilO3.IlO(ilO);
        }
        IlO<?, Float> ilO4 = this.bWL;
        if (ilO4 != null) {
            ilO4.IlO(ilO);
        }
        IlO<PointF, PointF> ilO5 = this.vCE;
        if (ilO5 != null) {
            ilO5.IlO(ilO);
        }
        IlO<?, PointF> ilO6 = this.Bc;
        if (ilO6 != null) {
            ilO6.IlO(ilO);
        }
        IlO<com.bytedance.adsdk.MY.Bc.EO, com.bytedance.adsdk.MY.Bc.EO> ilO7 = this.lEW;
        if (ilO7 != null) {
            ilO7.IlO(ilO);
        }
        IlO<Float, Float> ilO8 = this.DmF;
        if (ilO8 != null) {
            ilO8.IlO(ilO);
        }
        tV tVVar = this.EV;
        if (tVVar != null) {
            tVVar.IlO(ilO);
        }
        tV tVVar2 = this.rp;
        if (tVVar2 != null) {
            tVVar2.IlO(ilO);
        }
    }

    public void IlO(float f) {
        IlO<Integer, Integer> ilO = this.NV;
        if (ilO != null) {
            ilO.IlO(f);
        }
        IlO<?, Float> ilO2 = this.hp;
        if (ilO2 != null) {
            ilO2.IlO(f);
        }
        IlO<?, Float> ilO3 = this.bWL;
        if (ilO3 != null) {
            ilO3.IlO(f);
        }
        IlO<PointF, PointF> ilO4 = this.vCE;
        if (ilO4 != null) {
            ilO4.IlO(f);
        }
        IlO<?, PointF> ilO5 = this.Bc;
        if (ilO5 != null) {
            ilO5.IlO(f);
        }
        IlO<com.bytedance.adsdk.MY.Bc.EO, com.bytedance.adsdk.MY.Bc.EO> ilO6 = this.lEW;
        if (ilO6 != null) {
            ilO6.IlO(f);
        }
        IlO<Float, Float> ilO7 = this.DmF;
        if (ilO7 != null) {
            ilO7.IlO(f);
        }
        tV tVVar = this.EV;
        if (tVVar != null) {
            tVVar.IlO(f);
        }
        tV tVVar2 = this.rp;
        if (tVVar2 != null) {
            tVVar2.IlO(f);
        }
    }

    public IlO<?, Integer> IlO() {
        return this.NV;
    }
}
