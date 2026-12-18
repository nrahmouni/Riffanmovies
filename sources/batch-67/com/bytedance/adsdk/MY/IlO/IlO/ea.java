package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class ea implements EV, hp, com.bytedance.adsdk.MY.IlO.MY.IlO.IlO {
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, PointF> Bc;
    private final com.bytedance.adsdk.MY.DmF Cc;
    private final String EO;
    private boolean EV;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> lEW;
    private final boolean tV;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, PointF> vCE;
    private final Path IlO = new Path();
    private final RectF MY = new RectF();
    private final MY DmF = new MY();
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> NV = null;

    private void MY() {
        this.EV = false;
        this.Cc.invalidateSelf();
    }

    public void IlO() {
        MY();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025 */
    /* JADX WARN: Code duplicated, block: B:12:0x0029 */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 */
    public void IlO(List<EO> list, List<EO> list2) {
        for (int i = 0; i < list.size(); i++) {
            EO eo = list.get(i);
            if (eo instanceof oeT) {
                oeT oet = (oeT) eo;
                if (oet.MY() == com.bytedance.adsdk.MY.EO.MY.xF.IlO.IlO) {
                    this.DmF.IlO(oet);
                    oet.IlO(this);
                } else if (eo instanceof cl) {
                    this.NV = ((cl) eo).MY();
                }
            } else if (eo instanceof cl) {
                this.NV = ((cl) eo).MY();
            }
        }
    }

    public Path tV() {
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO;
        if (this.EV) {
            return this.IlO;
        }
        this.IlO.reset();
        if (this.tV) {
            this.EV = true;
            return this.IlO;
        }
        PointF pointF = (PointF) this.Bc.Bc();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO2 = this.lEW;
        float fDmF = ilO2 == null ? 0.0f : ((com.bytedance.adsdk.MY.IlO.MY.tV) ilO2).DmF();
        if (fDmF == 0.0f && (ilO = this.NV) != null) {
            fDmF = Math.min(((Float) ilO.Bc()).floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fDmF > fMin) {
            fDmF = fMin;
        }
        PointF pointF2 = (PointF) this.vCE.Bc();
        this.IlO.moveTo(pointF2.x + f, (pointF2.y - f2) + fDmF);
        this.IlO.lineTo(pointF2.x + f, (pointF2.y + f2) - fDmF);
        if (fDmF > 0.0f) {
            RectF rectF = this.MY;
            float f3 = pointF2.x;
            float f4 = fDmF * 2.0f;
            float f5 = pointF2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.IlO.arcTo(this.MY, 0.0f, 90.0f, false);
        }
        this.IlO.lineTo((pointF2.x - f) + fDmF, pointF2.y + f2);
        if (fDmF > 0.0f) {
            RectF rectF2 = this.MY;
            float f6 = pointF2.x;
            float f7 = pointF2.y;
            float f8 = fDmF * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.IlO.arcTo(this.MY, 90.0f, 90.0f, false);
        }
        this.IlO.lineTo(pointF2.x - f, (pointF2.y - f2) + fDmF);
        if (fDmF > 0.0f) {
            RectF rectF3 = this.MY;
            float f9 = pointF2.x;
            float f10 = pointF2.y;
            float f11 = fDmF * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.IlO.arcTo(this.MY, 180.0f, 90.0f, false);
        }
        this.IlO.lineTo((pointF2.x + f) - fDmF, pointF2.y - f2);
        if (fDmF > 0.0f) {
            RectF rectF4 = this.MY;
            float f12 = pointF2.x;
            float f13 = fDmF * 2.0f;
            float f14 = pointF2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.IlO.arcTo(this.MY, 270.0f, 90.0f, false);
        }
        this.IlO.close();
        this.DmF.IlO(this.IlO);
        this.EV = true;
        return this.IlO;
    }

    public ea(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.EO.EO.IlO ilO, com.bytedance.adsdk.MY.EO.MY.EV ev) {
        this.EO = ev.IlO();
        this.tV = ev.Cc();
        this.Cc = dmF;
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, PointF> IlO = ev.tV().IlO();
        this.vCE = IlO;
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, PointF> IlO2 = ev.EO().IlO();
        this.Bc = IlO2;
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> IlO3 = ev.MY().IlO();
        this.lEW = IlO3;
        ilO.IlO(IlO);
        ilO.IlO(IlO2);
        ilO.IlO(IlO3);
        IlO.IlO(this);
        IlO2.IlO(this);
        IlO3.IlO(this);
    }
}
