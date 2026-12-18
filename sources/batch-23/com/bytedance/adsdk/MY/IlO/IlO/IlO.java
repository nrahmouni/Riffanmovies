package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class IlO implements Cc, EV, com.bytedance.adsdk.MY.IlO.MY.IlO.IlO {
    public float EO;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> EV;
    public final com.bytedance.adsdk.MY.EO.EO.IlO IlO;
    public final Paint MY;
    private final float[] NV;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> bWL;
    private com.bytedance.adsdk.MY.IlO.MY.EO cl;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<ColorFilter, ColorFilter> ea;
    private final List<com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float>> hp;
    private final com.bytedance.adsdk.MY.DmF lEW;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Integer> rp;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> zPa;
    private final PathMeasure tV = new PathMeasure();
    private final Path Cc = new Path();
    private final Path vCE = new Path();
    private final RectF Bc = new RectF();
    private final List<C0001IlO> DmF = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.adsdk.MY.IlO.IlO.IlO$IlO, reason: collision with other inner class name */
    public static final class C0001IlO {
        private final List<hp> IlO;
        private final oeT MY;

        private C0001IlO(oeT oet) {
            this.IlO = new ArrayList();
            this.MY = oet;
        }
    }

    public void IlO() {
        this.lEW.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055 */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 */
    /* JADX WARN: Code duplicated, block: B:24:0x005b */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 */
    public void IlO(List<EO> list, List<EO> list2) {
        oeT oet = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            EO eo = list.get(size);
            if (eo instanceof oeT) {
                oeT oet2 = (oeT) eo;
                if (oet2.MY() == com.bytedance.adsdk.MY.EO.MY.xF.IlO.MY) {
                    oet = oet2;
                }
            }
        }
        if (oet != null) {
            oet.IlO(this);
        }
        C0001IlO c0001IlO = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            EO eo2 = list2.get(size2);
            if (eo2 instanceof oeT) {
                oeT oet3 = (oeT) eo2;
                if (oet3.MY() == com.bytedance.adsdk.MY.EO.MY.xF.IlO.MY) {
                    if (c0001IlO != null) {
                        this.DmF.add(c0001IlO);
                    }
                    c0001IlO = new C0001IlO(oet3);
                    oet3.IlO(this);
                } else if (!(eo2 instanceof hp)) {
                    if (c0001IlO == null) {
                        c0001IlO = new C0001IlO(oet);
                    }
                    c0001IlO.IlO.add((hp) eo2);
                }
            } else if (!(eo2 instanceof hp)) {
                if (c0001IlO == null) {
                    c0001IlO = new C0001IlO(oet);
                }
                c0001IlO.IlO.add((hp) eo2);
            }
        }
        if (c0001IlO != null) {
            this.DmF.add(c0001IlO);
        }
    }

    public IlO(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.EO.EO.IlO ilO, Paint.Cap cap, Paint.Join join, float f, com.bytedance.adsdk.MY.EO.IlO.tV tVVar, com.bytedance.adsdk.MY.EO.IlO.MY my, List<com.bytedance.adsdk.MY.EO.IlO.MY> list, com.bytedance.adsdk.MY.EO.IlO.MY my2) {
        com.bytedance.adsdk.MY.IlO.IlO ilO2 = new com.bytedance.adsdk.MY.IlO.IlO(1);
        this.MY = ilO2;
        this.EO = 0.0f;
        this.lEW = dmF;
        this.IlO = ilO;
        ilO2.setStyle(Paint.Style.STROKE);
        ilO2.setStrokeCap(cap);
        ilO2.setStrokeJoin(join);
        ilO2.setStrokeMiter(f);
        this.rp = tVVar.IlO();
        this.EV = my.IlO();
        if (my2 == null) {
            this.bWL = null;
        } else {
            this.bWL = my2.IlO();
        }
        this.hp = new ArrayList(list.size());
        this.NV = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.hp.add(list.get(i).IlO());
        }
        ilO.IlO(this.rp);
        ilO.IlO(this.EV);
        for (int i2 = 0; i2 < this.hp.size(); i2++) {
            ilO.IlO(this.hp.get(i2));
        }
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO3 = this.bWL;
        if (ilO3 != null) {
            ilO.IlO(ilO3);
        }
        this.rp.IlO(this);
        this.EV.IlO(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.hp.get(i3).IlO(this);
        }
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO4 = this.bWL;
        if (ilO4 != null) {
            ilO4.IlO(this);
        }
        if (ilO.NV() != null) {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO = ilO.NV().IlO().IlO();
            this.zPa = IlO;
            IlO.IlO(this);
            ilO.IlO(this.zPa);
        }
        if (ilO.EV() != null) {
            this.cl = new com.bytedance.adsdk.MY.IlO.MY.EO(this, ilO, ilO.EV());
        }
    }

    public void IlO(Canvas canvas, Matrix matrix, int i) {
        com.bytedance.adsdk.MY.Cc.IlO("StrokeContent#draw");
        if (com.bytedance.adsdk.MY.vCE.vCE.MY(matrix)) {
            com.bytedance.adsdk.MY.Cc.MY("StrokeContent#draw");
            return;
        }
        this.MY.setAlpha(com.bytedance.adsdk.MY.vCE.Cc.IlO((int) ((((i / 255.0f) * ((com.bytedance.adsdk.MY.IlO.MY.vCE) this.rp).DmF()) / 100.0f) * 255.0f), 0, 255));
        this.MY.setStrokeWidth(((com.bytedance.adsdk.MY.IlO.MY.tV) this.EV).DmF() * com.bytedance.adsdk.MY.vCE.vCE.IlO(matrix));
        if (this.MY.getStrokeWidth() <= 0.0f) {
            com.bytedance.adsdk.MY.Cc.MY("StrokeContent#draw");
            return;
        }
        IlO(matrix);
        com.bytedance.adsdk.MY.IlO.MY.IlO<ColorFilter, ColorFilter> ilO = this.ea;
        if (ilO != null) {
            this.MY.setColorFilter((ColorFilter) ilO.Bc());
        }
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO2 = this.zPa;
        if (ilO2 != null) {
            float fFloatValue = ((Float) ilO2.Bc()).floatValue();
            if (fFloatValue == 0.0f) {
                this.MY.setMaskFilter(null);
            } else if (fFloatValue != this.EO) {
                this.MY.setMaskFilter(this.IlO.MY(fFloatValue));
            }
            this.EO = fFloatValue;
        }
        com.bytedance.adsdk.MY.IlO.MY.EO eo = this.cl;
        if (eo != null) {
            eo.IlO(this.MY);
        }
        for (int i2 = 0; i2 < this.DmF.size(); i2++) {
            C0001IlO c0001IlO = this.DmF.get(i2);
            if (c0001IlO.MY != null) {
                IlO(canvas, c0001IlO, matrix);
            } else {
                com.bytedance.adsdk.MY.Cc.IlO("StrokeContent#buildPath");
                this.Cc.reset();
                for (int size = c0001IlO.IlO.size() - 1; size >= 0; size--) {
                    this.Cc.addPath(((hp) c0001IlO.IlO.get(size)).tV(), matrix);
                }
                com.bytedance.adsdk.MY.Cc.MY("StrokeContent#buildPath");
                com.bytedance.adsdk.MY.Cc.IlO("StrokeContent#drawPath");
                canvas.drawPath(this.Cc, this.MY);
                com.bytedance.adsdk.MY.Cc.MY("StrokeContent#drawPath");
            }
        }
        com.bytedance.adsdk.MY.Cc.MY("StrokeContent#draw");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0110 */
    private void IlO(Canvas canvas, C0001IlO c0001IlO, Matrix matrix) {
        float f;
        float f2;
        float fMin;
        com.bytedance.adsdk.MY.Cc.IlO("StrokeContent#applyTrimPath");
        if (c0001IlO.MY == null) {
            com.bytedance.adsdk.MY.Cc.MY("StrokeContent#applyTrimPath");
            return;
        }
        this.Cc.reset();
        for (int size = c0001IlO.IlO.size() - 1; size >= 0; size--) {
            this.Cc.addPath(((hp) c0001IlO.IlO.get(size)).tV(), matrix);
        }
        float fFloatValue = ((Float) c0001IlO.MY.EO().Bc()).floatValue() / 100.0f;
        float fFloatValue2 = ((Float) c0001IlO.MY.tV().Bc()).floatValue() / 100.0f;
        float fFloatValue3 = ((Float) c0001IlO.MY.Cc().Bc()).floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.Cc, this.MY);
            com.bytedance.adsdk.MY.Cc.MY("StrokeContent#applyTrimPath");
            return;
        }
        this.tV.setPath(this.Cc, false);
        float length = this.tV.getLength();
        while (this.tV.nextContour()) {
            length += this.tV.getLength();
        }
        float f3 = fFloatValue3 * length;
        float f4 = (fFloatValue * length) + f3;
        float fMin2 = Math.min((fFloatValue2 * length) + f3, (f4 + length) - 1.0f);
        float f5 = 0.0f;
        for (int size2 = c0001IlO.IlO.size() - 1; size2 >= 0; size2--) {
            this.vCE.set(((hp) c0001IlO.IlO.get(size2)).tV());
            this.vCE.transform(matrix);
            this.tV.setPath(this.vCE, false);
            float length2 = this.tV.getLength();
            if (fMin2 > length) {
                float f6 = fMin2 - length;
                if (f6 >= f5 + length2 || f5 >= f6) {
                    f = f5 + length2;
                    if (f < f4 && f5 <= fMin2) {
                        if (f > fMin2 || f4 >= f5) {
                            f2 = f4 < f5 ? 0.0f : (f4 - f5) / length2;
                            fMin = fMin2 > f ? 1.0f : (fMin2 - f5) / length2;
                        } else {
                            canvas.drawPath(this.vCE, this.MY);
                        }
                    }
                } else {
                    f2 = f4 > length ? (f4 - length) / length2 : 0.0f;
                    fMin = Math.min(f6 / length2, 1.0f);
                }
                com.bytedance.adsdk.MY.vCE.vCE.IlO(this.vCE, f2, fMin, 0.0f);
                canvas.drawPath(this.vCE, this.MY);
            } else {
                f = f5 + length2;
                if (f < f4) {
                }
            }
            f5 += length2;
        }
        com.bytedance.adsdk.MY.Cc.MY("StrokeContent#applyTrimPath");
    }

    public void IlO(RectF rectF, Matrix matrix, boolean z) {
        com.bytedance.adsdk.MY.Cc.IlO("StrokeContent#getBounds");
        this.Cc.reset();
        for (int i = 0; i < this.DmF.size(); i++) {
            C0001IlO c0001IlO = this.DmF.get(i);
            for (int i2 = 0; i2 < c0001IlO.IlO.size(); i2++) {
                this.Cc.addPath(((hp) c0001IlO.IlO.get(i2)).tV(), matrix);
            }
        }
        this.Cc.computeBounds(this.Bc, false);
        float fDmF = ((com.bytedance.adsdk.MY.IlO.MY.tV) this.EV).DmF();
        RectF rectF2 = this.Bc;
        float f = fDmF / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.Bc);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.bytedance.adsdk.MY.Cc.MY("StrokeContent#getBounds");
    }

    private void IlO(Matrix matrix) {
        com.bytedance.adsdk.MY.Cc.IlO("StrokeContent#applyDashPattern");
        if (this.hp.isEmpty()) {
            com.bytedance.adsdk.MY.Cc.MY("StrokeContent#applyDashPattern");
            return;
        }
        float fIlO = com.bytedance.adsdk.MY.vCE.vCE.IlO(matrix);
        for (int i = 0; i < this.hp.size(); i++) {
            this.NV[i] = ((Float) this.hp.get(i).Bc()).floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.NV;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.NV;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.NV;
            fArr3[i] = fArr3[i] * fIlO;
        }
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO = this.bWL;
        this.MY.setPathEffect(new DashPathEffect(this.NV, ilO == null ? 0.0f : fIlO * ((Float) ilO.Bc()).floatValue()));
        com.bytedance.adsdk.MY.Cc.MY("StrokeContent#applyDashPattern");
    }
}
