package com.bytedance.sdk.component.vCE.IlO.tV.MY;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class IlO {
    private int IlO;
    private int MY;

    public static IlO Cc() {
        return new IlO(3, 100, 172800000L);
    }

    public static IlO EO() {
        return new IlO(1, 100, 172800000L);
    }

    public static IlO tV() {
        return new IlO(1, 100, -1L);
    }

    public int IlO() {
        return this.IlO;
    }

    public int MY() {
        return this.MY;
    }

    public IlO(int i, int i2, long j) {
        if (i2 >= i) {
            this.IlO = i;
            this.MY = i2;
            return;
        }
        throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
    }
}
