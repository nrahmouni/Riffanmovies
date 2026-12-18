package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class cl implements xF, com.bytedance.adsdk.MY.IlO.MY.IlO.IlO {
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> EO;
    private final com.bytedance.adsdk.MY.DmF IlO;
    private final String MY;
    private com.bytedance.adsdk.MY.EO.MY.bWL tV;

    public void IlO() {
        this.IlO.invalidateSelf();
    }

    public void IlO(List<EO> list, List<EO> list2) {
    }

    public com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> MY() {
        return this.EO;
    }

    private com.bytedance.adsdk.MY.EO.MY.bWL MY(com.bytedance.adsdk.MY.EO.MY.bWL bwl) {
        List listEO = bwl.EO();
        boolean zMY = bwl.MY();
        int size = listEO.size() - 1;
        int i = 0;
        while (size >= 0) {
            com.bytedance.adsdk.MY.EO.IlO ilO = (com.bytedance.adsdk.MY.EO.IlO) listEO.get(size);
            com.bytedance.adsdk.MY.EO.IlO ilO2 = (com.bytedance.adsdk.MY.EO.IlO) listEO.get(IlO(size - 1, listEO.size()));
            PointF pointFEO = (size != 0 || zMY) ? ilO2.EO() : bwl.IlO();
            i = (((size != 0 || zMY) ? ilO2.MY() : pointFEO).equals(pointFEO) && ilO.IlO().equals(pointFEO) && !(!bwl.MY() && size == 0 && size == listEO.size() - 1)) ? i + 2 : i + 1;
            size--;
        }
        com.bytedance.adsdk.MY.EO.MY.bWL bwl2 = this.tV;
        if (bwl2 == null || bwl2.EO().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new com.bytedance.adsdk.MY.EO.IlO());
            }
            this.tV = new com.bytedance.adsdk.MY.EO.MY.bWL(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.tV.IlO(zMY);
        return this.tV;
    }

    public com.bytedance.adsdk.MY.EO.MY.bWL IlO(com.bytedance.adsdk.MY.EO.MY.bWL bwl) {
        List listEO = bwl.EO();
        if (listEO.size() <= 2) {
            return bwl;
        }
        float fFloatValue = ((Float) this.EO.Bc()).floatValue();
        if (fFloatValue == 0.0f) {
            return bwl;
        }
        com.bytedance.adsdk.MY.EO.MY.bWL bwlMY = MY(bwl);
        bwlMY.IlO(bwl.IlO().x, bwl.IlO().y);
        List listEO2 = bwlMY.EO();
        boolean zMY = bwl.MY();
        int i = 0;
        int i2 = 0;
        while (i < listEO.size()) {
            com.bytedance.adsdk.MY.EO.IlO ilO = (com.bytedance.adsdk.MY.EO.IlO) listEO.get(i);
            com.bytedance.adsdk.MY.EO.IlO ilO2 = (com.bytedance.adsdk.MY.EO.IlO) listEO.get(IlO(i - 1, listEO.size()));
            com.bytedance.adsdk.MY.EO.IlO ilO3 = (com.bytedance.adsdk.MY.EO.IlO) listEO.get(IlO(i - 2, listEO.size()));
            PointF pointFEO = (i != 0 || zMY) ? ilO2.EO() : bwl.IlO();
            PointF pointFMY = (i != 0 || zMY) ? ilO2.MY() : pointFEO;
            PointF pointFIlO = ilO.IlO();
            PointF pointFEO2 = ilO3.EO();
            PointF pointFEO3 = ilO.EO();
            boolean z = !bwl.MY() && i == 0 && i == listEO.size() + (-1);
            if (pointFMY.equals(pointFEO) && pointFIlO.equals(pointFEO) && !z) {
                float f = pointFEO.x;
                float f2 = f - pointFEO2.x;
                float f3 = pointFEO.y;
                float f4 = f3 - pointFEO2.y;
                float f5 = pointFEO3.x - f;
                float f6 = pointFEO3.y - f3;
                float fHypot = (float) Math.hypot(f2, f4);
                float fHypot2 = (float) Math.hypot(f5, f6);
                float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                float f7 = pointFEO.x;
                float f8 = ((pointFEO2.x - f7) * fMin) + f7;
                float f9 = pointFEO.y;
                float f10 = ((pointFEO2.y - f9) * fMin) + f9;
                float f11 = ((pointFEO3.x - f7) * fMin2) + f7;
                float f12 = ((pointFEO3.y - f9) * fMin2) + f9;
                float f13 = f8 - ((f8 - f7) * 0.5519f);
                float f14 = f10 - ((f10 - f9) * 0.5519f);
                float f15 = f11 - ((f11 - f7) * 0.5519f);
                float f16 = f12 - ((f12 - f9) * 0.5519f);
                com.bytedance.adsdk.MY.EO.IlO ilO4 = (com.bytedance.adsdk.MY.EO.IlO) listEO2.get(IlO(i2 - 1, listEO2.size()));
                com.bytedance.adsdk.MY.EO.IlO ilO5 = (com.bytedance.adsdk.MY.EO.IlO) listEO2.get(i2);
                ilO4.MY(f8, f10);
                ilO4.EO(f8, f10);
                if (i == 0) {
                    bwlMY.IlO(f8, f10);
                }
                ilO5.IlO(f13, f14);
                i2++;
                com.bytedance.adsdk.MY.EO.IlO ilO6 = (com.bytedance.adsdk.MY.EO.IlO) listEO2.get(i2);
                ilO5.MY(f15, f16);
                ilO5.EO(f11, f12);
                ilO6.IlO(f11, f12);
            } else {
                com.bytedance.adsdk.MY.EO.IlO ilO7 = (com.bytedance.adsdk.MY.EO.IlO) listEO2.get(IlO(i2 - 1, listEO2.size()));
                com.bytedance.adsdk.MY.EO.IlO ilO8 = (com.bytedance.adsdk.MY.EO.IlO) listEO2.get(i2);
                ilO7.MY(ilO2.MY().x, ilO2.MY().y);
                ilO7.EO(ilO2.EO().x, ilO2.EO().y);
                ilO8.IlO(ilO.IlO().x, ilO.IlO().y);
            }
            i2++;
            i++;
            listEO = listEO;
        }
        return bwlMY;
    }

    public cl(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.EO.EO.IlO ilO, com.bytedance.adsdk.MY.EO.MY.hp hpVar) {
        this.IlO = dmF;
        this.MY = hpVar.IlO();
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO = hpVar.MY().IlO();
        this.EO = IlO;
        ilO.IlO(IlO);
        IlO.IlO(this);
    }

    private static int MY(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    private static int IlO(int i, int i2) {
        return i - (MY(i, i2) * i2);
    }
}
