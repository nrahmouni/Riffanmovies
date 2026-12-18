package com.bytedance.adsdk.ugeno.Cc;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class EO {
    public int Bc;
    public int Cc;
    public int DmF;
    public float EV;
    public float NV;
    public boolean cL;
    public boolean cl;
    public int ea;
    public int hp;
    public int lEW;
    public int rp;
    public int vCE;
    public int zPa;
    public int IlO = Integer.MAX_VALUE;
    public int MY = Integer.MAX_VALUE;
    public int EO = Integer.MIN_VALUE;
    public int tV = Integer.MIN_VALUE;
    public List<Integer> bWL = new ArrayList();

    public int IlO() {
        return this.Bc;
    }

    public void IlO(View view, int i, int i2, int i3, int i4) {
        MY my = (MY) view.getLayoutParams();
        this.IlO = Math.min(this.IlO, (view.getLeft() - my.hp()) - i);
        this.MY = Math.min(this.MY, (view.getTop() - my.bWL()) - i2);
        this.EO = Math.max(this.EO, view.getRight() + my.ea() + i3);
        this.tV = Math.max(this.tV, view.getBottom() + my.zPa() + i4);
    }

    public int MY() {
        return this.lEW - this.DmF;
    }
}
