package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class DM {
    public long IlO;
    private long MY;

    public long IlO() {
        return this.MY;
    }

    public static DM EO() {
        return new DM(false);
    }

    public static DM MY() {
        return new DM(true);
    }

    public long IlO(DM dm) {
        return Math.abs(dm.MY - this.MY);
    }

    public String toString() {
        return String.valueOf(this.IlO);
    }

    public boolean vCE() {
        return this.MY > 0;
    }

    private DM(boolean z) {
        if (z) {
            Cc();
        }
    }

    public void Cc() {
        this.IlO = System.currentTimeMillis();
        this.MY = SystemClock.elapsedRealtime();
    }

    public long tV() {
        return SystemClock.elapsedRealtime() - this.MY;
    }
}
