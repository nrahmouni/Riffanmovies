package com.bytedance.sdk.openadsdk.core.lEW;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class oeT implements com.bytedance.sdk.openadsdk.core.NV.vCE.EO {
    private String vCE;
    private long IlO = 0L;
    private long MY = 0L;
    private int EO = 0;
    private String tV = null;
    private String Cc = null;
    private final AtomicBoolean Bc = new AtomicBoolean(false);

    public void IlO(String str) {
        this.vCE = str;
        this.IlO = SystemClock.elapsedRealtime();
    }

    public void MY(String str) {
        this.Cc = str;
        this.MY = SystemClock.elapsedRealtime();
        this.Bc.set(true);
    }

    public void IlO(int i, String str, String str2) {
        this.EO = i;
        this.tV = str;
        this.Cc = str2;
        this.MY = SystemClock.elapsedRealtime();
        this.Bc.set(false);
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet, String str) {
        if (this.Bc.get()) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, false, str, "success", this.MY - this.IlO, this.Cc, this.vCE, 0, null);
        } else {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, false, str, "fail", this.MY - this.IlO, this.Cc, this.vCE, this.EO, this.tV);
        }
    }
}
