package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class TY {
    public static TY A00 = new TY();

    public static TY A00() {
        return A00;
    }

    public final C0359Wb A01(SQ sq, boolean z) {
        return new C0359Wb(sq, z, new S5());
    }

    public final Map<String, String> A02(SQ sq) {
        try {
            return A01(sq, false).A06();
        } catch (Throwable th) {
            sq.A08().A4A(th);
            return TQ.A01(sq);
        }
    }
}
