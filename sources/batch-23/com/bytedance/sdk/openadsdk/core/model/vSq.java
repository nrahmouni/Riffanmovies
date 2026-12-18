package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.utils.DM;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class vSq {
    private long Bc;
    private long Cc;
    private long DmF;
    private int EV;
    public boolean IlO;
    public long MY;
    private long NV;
    private long lEW;
    private long vCE;
    private DM EO = DM.EO();
    private DM tV = DM.EO();

    public void IlO(DM dm, DM dm2, int i, DM dm3) {
        this.Cc = dm.IlO(this.EO);
        this.vCE = dm2.IlO(dm);
        this.Bc = i;
        this.lEW = dm3.IlO(dm2);
    }

    public void MY(DM dm) {
        this.tV = dm;
        this.DmF = dm.IlO(this.EO);
    }

    public long Bc() {
        return this.NV;
    }

    public long Cc() {
        return this.lEW;
    }

    public long EO() {
        return this.vCE;
    }

    public int lEW() {
        return this.EV;
    }

    public long tV() {
        return this.Bc;
    }

    public long vCE() {
        return this.DmF;
    }

    public long MY() {
        return this.Cc;
    }

    public void IlO(DM dm) {
        this.EO = dm;
    }

    public DM IlO() {
        return this.EO;
    }

    public void IlO(long j) {
        this.NV = j;
    }

    public void IlO(int i) {
        this.EV = i;
    }
}
