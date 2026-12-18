package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.androidx.media3.extractor.mkv.MatroskaExtractor;
import com.facebook.ads.redexgen.X.2i;
import com.facebook.ads.redexgen.X.I8;
import com.facebook.ads.redexgen.X.IA;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0327kp implements I8 {
    public final /* synthetic */ MatroskaExtractor A00;

    public C0327kp(MatroskaExtractor matroskaExtractor) {
        this.A00 = matroskaExtractor;
    }

    public /* synthetic */ C0327kp(MatroskaExtractor matroskaExtractor, IA ia) {
        this(matroskaExtractor);
    }

    public final void A4a(int i, int i2, lN lNVar) throws IOException {
        this.A00.A0U(i, i2, lNVar);
    }

    public final void A6F(int i) throws 2i {
        this.A00.A0S(i);
    }

    public final void A6S(int i, double d) throws 2i {
        this.A00.A0T(i, d);
    }

    public final int A7m(int i) {
        return this.A00.A0R(i);
    }

    public final void AA9(int i, long j) throws 2i {
        this.A00.A0V(i, j);
    }

    public final boolean AAN(int i) {
        return this.A00.A0Y(i);
    }

    public final void AJO(int i, long j, long j2) throws 2i {
        this.A00.A0W(i, j, j2);
    }

    public final void AJZ(int i, String str) throws 2i {
        this.A00.A0X(i, str);
    }
}
