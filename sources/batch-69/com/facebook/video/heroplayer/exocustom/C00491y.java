package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.androidx.media3.common.ColorInfo;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C00491y {
    public int A00;
    public int A01;
    public int A02;
    public byte[] A03;

    public C00491y() {
        this.A01 = -1;
        this.A00 = -1;
        this.A02 = -1;
    }

    public C00491y(ColorInfo colorInfo) {
        this.A01 = colorInfo.A02;
        this.A00 = colorInfo.A01;
        this.A02 = colorInfo.A03;
        this.A03 = colorInfo.A04;
    }

    public /* synthetic */ C00491y(ColorInfo colorInfo, C00481x c00481x) {
        this(colorInfo);
    }

    public final C00491y A00(int i) {
        this.A00 = i;
        return this;
    }

    public final C00491y A01(int i) {
        this.A01 = i;
        return this;
    }

    public final C00491y A02(int i) {
        this.A02 = i;
        return this;
    }

    public final ColorInfo A03() {
        return new ColorInfo(this.A01, this.A00, this.A02, this.A03);
    }
}
