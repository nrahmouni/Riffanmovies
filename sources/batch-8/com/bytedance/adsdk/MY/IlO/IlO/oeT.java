package com.bytedance.adsdk.MY.IlO.IlO;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class oeT implements EO, com.bytedance.adsdk.MY.IlO.MY.IlO.IlO {
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> Bc;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> Cc;
    private final List<com.bytedance.adsdk.MY.IlO.MY.IlO.IlO> EO = new ArrayList();
    private final String IlO;
    private final boolean MY;
    private final com.bytedance.adsdk.MY.EO.MY.xF.IlO tV;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> vCE;

    public void IlO() {
        for (int i = 0; i < this.EO.size(); i++) {
            this.EO.get(i).IlO();
        }
    }

    public void IlO(List<EO> list, List<EO> list2) {
    }

    public com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> Cc() {
        return this.Bc;
    }

    public com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> EO() {
        return this.Cc;
    }

    public com.bytedance.adsdk.MY.EO.MY.xF.IlO MY() {
        return this.tV;
    }

    public com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> tV() {
        return this.vCE;
    }

    public boolean vCE() {
        return this.MY;
    }

    public oeT(com.bytedance.adsdk.MY.EO.EO.IlO ilO, com.bytedance.adsdk.MY.EO.MY.xF xFVar) {
        this.IlO = xFVar.IlO();
        this.MY = xFVar.vCE();
        this.tV = xFVar.MY();
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> IlO = xFVar.tV().IlO();
        this.Cc = IlO;
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> IlO2 = xFVar.EO().IlO();
        this.vCE = IlO2;
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> IlO3 = xFVar.Cc().IlO();
        this.Bc = IlO3;
        ilO.IlO(IlO);
        ilO.IlO(IlO2);
        ilO.IlO(IlO3);
        IlO.IlO(this);
        IlO2.IlO(this);
        IlO3.IlO(this);
    }

    public void IlO(com.bytedance.adsdk.MY.IlO.MY.IlO.IlO ilO) {
        this.EO.add(ilO);
    }
}
