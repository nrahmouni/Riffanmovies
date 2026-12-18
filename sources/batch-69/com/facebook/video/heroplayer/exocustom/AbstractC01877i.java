package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.J7;
import com.facebook.ads.redexgen.X.nX;
import com.facebook.ads.redexgen.X.o2;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC01877i extends nX implements J7 {
    public long A00;
    public J7 A01;

    public abstract void A0B();

    @Override // com.facebook.video.heroplayer.exocustom.C5I
    public final void A0A() {
        super.A0A();
        this.A01 = null;
    }

    public final void A0C(long j, J7 j7, long j2) {
        ((nX) this).A01 = j;
        this.A01 = j7;
        if (j2 == Long.MAX_VALUE) {
            j2 = ((nX) this).A01;
        }
        this.A00 = j2;
    }

    public final List<o2> A7P(long j) {
        return ((J7) C3M.A01(this.A01)).A7P(j - this.A00);
    }

    public final long A7v(int i) {
        return ((J7) C3M.A01(this.A01)).A7v(i) + this.A00;
    }

    public final int A7w() {
        return ((J7) C3M.A01(this.A01)).A7w();
    }

    public final int A8S(long j) {
        return ((J7) C3M.A01(this.A01)).A8S(j - this.A00);
    }
}
