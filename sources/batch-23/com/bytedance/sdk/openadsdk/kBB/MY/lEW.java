package com.bytedance.sdk.openadsdk.kBB.MY;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.oeT;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class lEW extends MY {
    private int tV;

    public int vCE() {
        return 200;
    }

    public lEW(Integer num, View view, oeT oet, Cc.IlO ilO) {
        super(num, view, oet, 2000, ilO);
        this.tV = 0;
    }

    public boolean EO() {
        return vCE.IlO((View) ((MY) this).IlO.get(), ((MY) this).MY.fHv()) && this.tV == 1;
    }

    public void IlO() {
        if (this.tV != 1) {
            return;
        }
        super.IlO();
    }

    public boolean rp() {
        int i = this.tV;
        boolean z = i == 2 || i == 0;
        if (z) {
            ((MY) this).EO.set(false);
        }
        return !z || super.rp();
    }

    public void MY(int i) {
        if (DmF()) {
            return;
        }
        if (i == 6 || i == 5) {
            this.tV = 0;
            lEW();
        }
        if (i == 3 || i == 2) {
            this.tV = 2;
            lEW();
        }
        if (this.tV != 1 && i == 0) {
            this.tV = 1;
            IlO();
        }
    }

    public void tV() {
        super.tV();
    }
}
