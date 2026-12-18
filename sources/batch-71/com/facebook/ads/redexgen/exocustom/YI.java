package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Rr;
import com.facebook.ads.redexgen.X.SQ;
import com.facebook.ads.redexgen.X.ST;
import com.facebook.ads.redexgen.X.T5;
import com.facebook.ads.redexgen.X.TQ;
import com.facebook.ads.redexgen.X.WH;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class YI implements ST {
    public final SQ A00;

    public YI(SQ sq) {
        this.A00 = sq;
    }

    public final Map<String, String> A5S() {
        return TQ.A01(this.A00);
    }

    public final Map<String, String> A6o() {
        return T5.A02();
    }

    public final String A8D() {
        return T5.A00();
    }

    public final String A8F() {
        return Rr.A00().A03();
    }

    public final boolean AAL() {
        return WH.A00().A03();
    }
}
