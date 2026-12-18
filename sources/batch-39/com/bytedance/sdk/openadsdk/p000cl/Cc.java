package com.bytedance.sdk.openadsdk.p000cl;

import com.bytedance.sdk.openadsdk.cl.MY.IlO;
import com.bytedance.sdk.openadsdk.cl.tV;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.bWL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
class Cc implements tV {
    private int Cc;
    private int EO;
    public long IlO = System.currentTimeMillis();
    private tV MY;
    private int tV;

    public IlO generatorModel() {
        IlO ilOGeneratorModel = this.MY.generatorModel();
        ilOGeneratorModel.IlO("7.2.0.6");
        ilOGeneratorModel.IlO(this.EO);
        ilOGeneratorModel.MY(this.tV);
        ilOGeneratorModel.EO(this.Cc);
        ilOGeneratorModel.MY(this.IlO);
        ilOGeneratorModel.vCE(DmF.MY().Bc());
        ilOGeneratorModel.tV(bWL.tV());
        return ilOGeneratorModel;
    }

    public Cc(tV tVVar, int i, int i2, int i3) {
        this.MY = tVVar;
        this.EO = i;
        this.tV = i2;
        this.Cc = i3;
    }
}
