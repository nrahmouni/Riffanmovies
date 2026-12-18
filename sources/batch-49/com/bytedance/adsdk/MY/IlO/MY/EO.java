package com.bytedance.adsdk.MY.IlO.MY;

import android.graphics.Color;
import android.graphics.Paint;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EO implements IlO.IlO {
    private boolean Bc = true;
    private final IlO<Float, Float> Cc;
    private final IlO<Float, Float> EO;
    private final IlO.IlO IlO;
    private final IlO<Integer, Integer> MY;
    private final IlO<Float, Float> tV;
    private final IlO<Float, Float> vCE;

    public void IlO() {
        this.Bc = true;
        this.IlO.IlO();
    }

    public EO(IlO.IlO ilO, com.bytedance.adsdk.MY.EO.EO.IlO ilO2, com.bytedance.adsdk.MY.Cc.NV nv) {
        this.IlO = ilO;
        IlO<Integer, Integer> IlO = nv.IlO().IlO();
        this.MY = IlO;
        IlO.IlO(this);
        ilO2.IlO(IlO);
        IlO<Float, Float> IlO2 = nv.MY().IlO();
        this.EO = IlO2;
        IlO2.IlO(this);
        ilO2.IlO(IlO2);
        IlO<Float, Float> IlO3 = nv.EO().IlO();
        this.tV = IlO3;
        IlO3.IlO(this);
        ilO2.IlO(IlO3);
        IlO<Float, Float> IlO4 = nv.tV().IlO();
        this.Cc = IlO4;
        IlO4.IlO(this);
        ilO2.IlO(IlO4);
        IlO<Float, Float> IlO5 = nv.Cc().IlO();
        this.vCE = IlO5;
        IlO5.IlO(this);
        ilO2.IlO(IlO5);
    }

    public void IlO(Paint paint) {
        if (this.Bc) {
            this.Bc = false;
            double dFloatValue = ((double) ((Float) this.tV.Bc()).floatValue()) * 0.017453292519943295d;
            float fFloatValue = ((Float) this.Cc.Bc()).floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = ((Integer) this.MY.Bc()).intValue();
            paint.setShadowLayer(((Float) this.vCE.Bc()).floatValue(), fSin, fCos, Color.argb(Math.round(((Float) this.EO.Bc()).floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }
}
