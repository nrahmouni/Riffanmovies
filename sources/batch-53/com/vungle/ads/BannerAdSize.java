package com.vungle.ads;

/* JADX INFO: compiled from: AdSize.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public enum BannerAdSize {
    VUNGLE_MREC("mrec", com.safedk.android.internal.d.a, 250),
    BANNER("banner", 320, 50),
    BANNER_SHORT("banner_short", com.safedk.android.internal.d.a, 50),
    BANNER_LEADERBOARD("banner_leaderboard", 728, 90);

    private final int height;
    private final String sizeName;
    private final int width;

    public final int getHeight() {
        return this.height;
    }

    public final String getSizeName() {
        return this.sizeName;
    }

    public final int getWidth() {
        return this.width;
    }

    BannerAdSize(String str, int i, int i2) {
        this.sizeName = str;
        this.width = i;
        this.height = i2;
    }
}
