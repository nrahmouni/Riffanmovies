package com.bytedance.sdk.openadsdk;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class TTImage {
    private final String EO;
    private final int IlO;
    private final int MY;
    private double tV;

    public TTImage(int i, int i2, String str, double d) {
        this.IlO = i;
        this.MY = i2;
        this.EO = str;
        this.tV = d;
    }

    public double getDuration() {
        return this.tV;
    }

    public int getHeight() {
        return this.IlO;
    }

    public String getImageUrl() {
        return this.EO;
    }

    public int getWidth() {
        return this.MY;
    }

    public boolean isValid() {
        String str;
        return this.IlO > 0 && this.MY > 0 && (str = this.EO) != null && str.length() > 0;
    }

    public TTImage(int i, int i2, String str) {
        this(i, i2, str, 0.0d);
    }
}
