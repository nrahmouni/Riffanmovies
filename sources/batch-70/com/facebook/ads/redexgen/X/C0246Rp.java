package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0246Rp {
    public final long A00;
    public final EnumC0245Ro A01;
    public final String A02;
    public final boolean A03;

    public C0246Rp(String str, boolean z, EnumC0245Ro enumC0245Ro) {
        this(str, z, enumC0245Ro, System.currentTimeMillis());
    }

    public C0246Rp(String str, boolean z, EnumC0245Ro enumC0245Ro, long j) {
        this.A02 = str;
        this.A03 = z;
        this.A01 = enumC0245Ro;
        this.A00 = j;
    }

    public static C0246Rp A00() {
        return new C0246Rp("", true, EnumC0245Ro.A05, -1L);
    }

    public final long A01() {
        return this.A00;
    }

    public final EnumC0245Ro A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A03;
    }
}
