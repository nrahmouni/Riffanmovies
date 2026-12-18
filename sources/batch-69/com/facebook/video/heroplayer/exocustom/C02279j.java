package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.jB;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C02279j implements InterfaceC01234w {
    public C5H A02;
    public jB<String> A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public final C5C A07 = new C5C();
    public int A00 = 8000;
    public int A01 = 8000;

    public final C02279j A00(C5H c5h) {
        this.A02 = c5h;
        return this;
    }

    public final C02279j A01(String str) {
        this.A04 = str;
        return this;
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC01234w
    /* JADX INFO: renamed from: A02, reason: from bridge method before code generation */
    public final AnonymousClass18 A5A() {
        AnonymousClass18 anonymousClass18 = new AnonymousClass18(this.A04, this.A00, this.A01, this.A05, this.A07, this.A03, this.A06);
        if (this.A02 != null) {
            anonymousClass18.A3v(this.A02);
        }
        return anonymousClass18;
    }
}
