package com.bytedance.sdk.openadsdk.component.lEW;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class IlO {
    private boolean EO;
    private float IlO;
    private long MY;
    private long tV;

    public void IlO(boolean z) {
        this.EO = z;
    }

    public float MY() {
        return this.IlO;
    }

    public long EO() {
        return this.MY;
    }

    public long IlO() {
        return this.tV;
    }

    public void MY(long j) {
        this.MY = j;
    }

    public void IlO(long j) {
        this.tV = j;
    }

    public void IlO(float f) {
        StringBuilder sb = new StringBuilder("setTotalTime() called with: time = [");
        sb.append(f);
        sb.append("]");
        this.IlO = f;
    }
}
