package com.bytedance.sdk.component.lEW.EO.IlO;

import android.text.TextUtils;
import com.bytedance.sdk.component.lEW.EO.MY;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class IlO {
    private long Cc;
    private long EO;
    private String IlO;
    private int MY = 0;
    private long tV;
    private long vCE;

    public String IlO() {
        return this.IlO;
    }

    public long Cc() {
        return this.Cc;
    }

    public long EO() {
        return this.EO;
    }

    public void IlO(MY my) {
        synchronized (this) {
            if (TextUtils.isEmpty(this.IlO)) {
                this.IlO = my.MY();
            }
            this.EO += my.vCE();
            this.tV += my.Bc();
            this.Cc = Math.max(this.Cc, my.vCE());
            this.vCE = Math.max(this.vCE, my.Bc());
            this.MY++;
        }
        my.vCE();
        my.Bc();
        toString();
    }

    public int MY() {
        return this.MY;
    }

    public long tV() {
        return this.tV;
    }

    public String toString() {
        return this.IlO + " times=" + this.MY + ",waitMaxTime=" + this.Cc + ",runMaxTime=" + this.vCE + ",runTotalTime=" + this.tV + ",waitTotalTime=" + this.EO;
    }

    public long vCE() {
        return this.vCE;
    }
}
