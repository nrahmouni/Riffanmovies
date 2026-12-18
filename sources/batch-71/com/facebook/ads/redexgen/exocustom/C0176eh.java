package com.facebook.ads.redexgen.exocustom;

import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0176eh {
    public C0180el A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04 = true;

    public final C0176eh A00(C0180el c0180el) {
        this.A00 = c0180el;
        return this;
    }

    public final C0176eh A01(Set<String> pinnedCertificates) {
        this.A01 = pinnedCertificates;
        return this;
    }

    public final C0176eh A02(Set<String> pinnedPublicKeys) {
        this.A02 = pinnedPublicKeys;
        return this;
    }

    public final C0176eh A03(boolean z) {
        this.A04 = z;
        return this;
    }

    public final C0176eh A04(boolean z) {
        this.A03 = z;
        return this;
    }

    public final C0177ei A05() {
        return new C0177ei(this.A00, this.A04, this.A02, this.A01, this.A03);
    }
}
