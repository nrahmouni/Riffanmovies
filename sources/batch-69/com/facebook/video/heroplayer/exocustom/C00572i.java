package com.facebook.video.heroplayer.exocustom;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C00572i extends IOException {
    public int A00;
    public boolean A01;

    @Deprecated
    public C00572i() {
    }

    @Deprecated
    public C00572i(String str) {
        super(str);
    }

    public C00572i(String str, Throwable th, boolean z, int i) {
        super(str, th);
        this.A01 = z;
        this.A00 = i;
    }

    public static C00572i A00(String str) {
        return new C00572i(str, null, false, 1);
    }

    public static C00572i A01(String str, Throwable th) {
        return new C00572i(str, th, true, 1);
    }

    public static C00572i A02(String str, Throwable th) {
        return new C00572i(str, th, true, 0);
    }
}
