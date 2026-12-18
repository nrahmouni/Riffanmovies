package com.bytedance.adsdk.MY.Bc;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class EO {
    private float IlO;
    private float MY;

    public EO(float f, float f2) {
        this.IlO = f;
        this.MY = f2;
    }

    public float IlO() {
        return this.IlO;
    }

    public float MY() {
        return this.MY;
    }

    public void IlO(float f, float f2) {
        this.IlO = f;
        this.MY = f2;
    }

    public boolean MY(float f, float f2) {
        return this.IlO == f && this.MY == f2;
    }

    public String toString() {
        return IlO() + "x" + MY();
    }

    public EO() {
        this(1.0f, 1.0f);
    }
}
