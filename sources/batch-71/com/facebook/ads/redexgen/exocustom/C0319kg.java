package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.IL;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0319kg implements IL {
    public int A00;
    public int A01;
    public final int A02;
    public final int A03;
    public final 4J A04;

    public C0319kg(C0321ki c0321ki) {
        this.A04 = c0321ki.A00;
        this.A04.A0f(12);
        this.A02 = this.A04.A0L() & 255;
        this.A03 = this.A04.A0L();
    }

    public final int A82() {
        return -1;
    }

    public final int A8n() {
        return this.A03;
    }

    public final int AGi() {
        if (this.A02 == 8) {
            return this.A04.A0I();
        }
        if (this.A02 == 16) {
            return this.A04.A0M();
        }
        int i = this.A01;
        this.A01 = i + 1;
        if (i % 2 == 0) {
            this.A00 = this.A04.A0I();
            return (this.A00 & 240) >> 4;
        }
        return this.A00 & 15;
    }
}
