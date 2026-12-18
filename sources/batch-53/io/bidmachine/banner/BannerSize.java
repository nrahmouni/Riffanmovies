package io.bidmachine.banner;

import com.safedk.android.internal.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public enum BannerSize {
    Size_320x50(320, 50),
    Size_300x250(d.a, 250),
    Size_728x90(728, 90);

    public final int height;
    public final int width;

    BannerSize(int i, int i2) {
        this.width = i;
        this.height = i2;
    }
}
