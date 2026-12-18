package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class bWL implements EV, hp, com.bytedance.adsdk.MY.IlO.MY.IlO.InterfaceC0002IlO {
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> Bc;
    private final boolean Cc;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> DmF;
    private final com.bytedance.adsdk.MY.DmF EO;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> EV;
    private final String MY;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> NV;
    private boolean ea;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> hp;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, PointF> lEW;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> rp;
    private final com.bytedance.adsdk.MY.EO.MY.NV.IlO tV;
    private final boolean vCE;
    private final Path IlO = new Path();
    private final MY bWL = new MY();

    private void MY() {
        this.ea = false;
        this.EO.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.InterfaceC0002IlO
    public void IlO() {
        MY();
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.MY.IlO.IlO.bWL$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[com.bytedance.adsdk.MY.EO.MY.NV.IlO.values().length];
            IlO = iArr;
            try {
                iArr[com.bytedance.adsdk.MY.EO.MY.NV.IlO.IlO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[com.bytedance.adsdk.MY.EO.MY.NV.IlO.MY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void Cc() {
        int iFloor = (int) Math.floor(this.Bc.Bc().floatValue());
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO = this.DmF;
        double radians = Math.toRadians((ilO == null ? 0.0d : ilO.Bc().floatValue()) - 90.0d);
        double d = iFloor;
        float fFloatValue = this.hp.Bc().floatValue() / 100.0f;
        float fFloatValue2 = this.EV.Bc().floatValue();
        double d2 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d2);
        float fSin = (float) (Math.sin(radians) * d2);
        this.IlO.moveTo(fCos, fSin);
        double d3 = (float) (6.283185307179586d / d);
        double d4 = radians + d3;
        double dCeil = Math.ceil(d);
        int i = 0;
        while (i < dCeil) {
            float fCos2 = (float) (Math.cos(d4) * d2);
            double d5 = dCeil;
            float fSin2 = (float) (d2 * Math.sin(d4));
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.IlO.cubicTo(fCos - (fCos3 * f), fSin - (fSin3 * f), fCos2 + (((float) Math.cos(dAtan3)) * f), fSin2 + (f * ((float) Math.sin(dAtan3))), fCos2, fSin2);
            } else {
                this.IlO.lineTo(fCos2, fSin2);
            }
            d4 += d3;
            i++;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d5;
            d2 = d2;
            d3 = d3;
        }
        PointF pointFBc = this.lEW.Bc();
        this.IlO.offset(pointFBc.x, pointFBc.y);
        this.IlO.close();
    }

    private void EO() {
        double d;
        float fCos;
        float fSin;
        float f;
        float f2;
        float fFloatValue = this.Bc.Bc().floatValue();
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO = this.DmF;
        double radians = Math.toRadians((ilO == null ? 0.0d : ilO.Bc().floatValue()) - 90.0d);
        double d2 = fFloatValue;
        float f3 = (float) (6.283185307179586d / d2);
        if (this.vCE) {
            f3 *= -1.0f;
        }
        float f5 = f3 / 2.0f;
        float f6 = fFloatValue - ((int) fFloatValue);
        if (f6 != 0.0f) {
            radians += (double) ((1.0f - f6) * f5);
        }
        float fFloatValue2 = this.EV.Bc().floatValue();
        float fFloatValue3 = this.NV.Bc().floatValue();
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO2 = this.rp;
        float fFloatValue4 = ilO2 != null ? ilO2.Bc().floatValue() / 100.0f : 0.0f;
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO3 = this.hp;
        float fFloatValue5 = ilO3 != null ? ilO3.Bc().floatValue() / 100.0f : 0.0f;
        if (f6 != 0.0f) {
            f = ((fFloatValue2 - fFloatValue3) * f6) + fFloatValue3;
            double d3 = f;
            fCos = (float) (d3 * Math.cos(radians));
            fSin = (float) (d3 * Math.sin(radians));
            this.IlO.moveTo(fCos, fSin);
            d = radians + ((double) ((f3 * f6) / 2.0f));
        } else {
            double d4 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d4);
            float fSin2 = (float) (d4 * Math.sin(radians));
            this.IlO.moveTo(fCos2, fSin2);
            d = radians + ((double) f5);
            fCos = fCos2;
            fSin = fSin2;
            f = 0.0f;
        }
        double dCeil = Math.ceil(d2) * 2.0d;
        int i = 0;
        boolean z = false;
        while (true) {
            double d5 = i;
            if (d5 >= dCeil) {
                PointF pointFBc = this.lEW.Bc();
                this.IlO.offset(pointFBc.x, pointFBc.y);
                this.IlO.close();
                return;
            }
            float f7 = z ? fFloatValue2 : fFloatValue3;
            float f8 = (f == 0.0f || d5 != dCeil - 2.0d) ? f5 : (f3 * f6) / 2.0f;
            double d6 = (f == 0.0f || d5 != dCeil - 1.0d) ? f7 : f;
            double d7 = dCeil;
            float fCos3 = (float) (d6 * Math.cos(d));
            float fSin3 = (float) (d6 * Math.sin(d));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.IlO.lineTo(fCos3, fSin3);
                f2 = fFloatValue4;
            } else {
                f2 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin5 = (float) Math.sin(dAtan3);
                float f9 = z ? f2 : fFloatValue5;
                float f10 = z ? fFloatValue5 : f2;
                float f11 = (z ? fFloatValue3 : fFloatValue2) * f9 * 0.47829f;
                float f12 = fCos4 * f11;
                float f13 = f11 * fSin4;
                float f14 = (z ? fFloatValue2 : fFloatValue3) * f10 * 0.47829f;
                float f15 = fCos5 * f14;
                float f16 = f14 * fSin5;
                if (f6 != 0.0f) {
                    if (i == 0) {
                        f12 *= f6;
                        f13 *= f6;
                    } else if (d5 == d7 - 1.0d) {
                        f15 *= f6;
                        f16 *= f6;
                    }
                }
                this.IlO.cubicTo(fCos - f12, fSin - f13, fCos3 + f15, fSin3 + f16, fCos3, fSin3);
            }
            d += (double) f8;
            z = !z;
            i++;
            fCos = fCos3;
            fSin = fSin3;
            fFloatValue4 = f2;
            f = f;
            f5 = f5;
            f3 = f3;
            dCeil = d7;
        }
    }

    public void IlO(List<EO> list, List<EO> list2) {
        for (int i = 0; i < list.size(); i++) {
            EO eo = list.get(i);
            if (eo instanceof oeT) {
                oeT oet = (oeT) eo;
                if (oet.MY() == com.bytedance.adsdk.MY.EO.MY.xF.IlO.IlO) {
                    this.bWL.IlO(oet);
                    oet.IlO(this);
                }
            }
        }
    }

    public Path tV() {
        if (this.ea) {
            return this.IlO;
        }
        this.IlO.reset();
        if (this.Cc) {
            this.ea = true;
            return this.IlO;
        }
        int i = AnonymousClass1.IlO[this.tV.ordinal()];
        if (i == 1) {
            EO();
        } else if (i == 2) {
            Cc();
        }
        this.IlO.close();
        this.bWL.IlO(this.IlO);
        this.ea = true;
        return this.IlO;
    }

    public bWL(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.EO.EO.IlO ilO, com.bytedance.adsdk.MY.EO.MY.NV nv) {
        this.EO = dmF;
        this.MY = nv.IlO();
        com.bytedance.adsdk.MY.EO.MY.NV.IlO ilOMY = nv.MY();
        this.tV = ilOMY;
        this.Cc = nv.NV();
        this.vCE = nv.EV();
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO = nv.EO().IlO();
        this.Bc = IlO;
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, PointF> IlO2 = nv.tV().IlO();
        this.lEW = IlO2;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO3 = nv.Cc().IlO();
        this.DmF = IlO3;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO4 = nv.Bc().IlO();
        this.EV = IlO4;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO5 = nv.DmF().IlO();
        this.hp = IlO5;
        com.bytedance.adsdk.MY.EO.MY.NV.IlO ilO2 = com.bytedance.adsdk.MY.EO.MY.NV.IlO.IlO;
        if (ilOMY == ilO2) {
            this.NV = nv.vCE().IlO();
            this.rp = nv.lEW().IlO();
        } else {
            this.NV = null;
            this.rp = null;
        }
        ilO.IlO(IlO);
        ilO.IlO(IlO2);
        ilO.IlO(IlO3);
        ilO.IlO(IlO4);
        ilO.IlO(IlO5);
        if (ilOMY == ilO2) {
            ilO.IlO(this.NV);
            ilO.IlO(this.rp);
        }
        IlO.IlO(this);
        IlO2.IlO(this);
        IlO3.IlO(this);
        IlO4.IlO(this);
        IlO5.IlO(this);
        if (ilOMY == ilO2) {
            this.NV.IlO(this);
            this.rp.IlO(this);
        }
    }
}
