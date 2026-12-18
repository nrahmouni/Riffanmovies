package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.GL;
import com.facebook.ads.redexgen.X.GQ;
import com.facebook.ads.redexgen.X.Gh;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class lD extends GQ {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lD(final Gh gh, int i, long j, long j2) {
        super(new GL() { // from class: com.facebook.ads.redexgen.X.lF
            public final long AJf(long j3) {
                return gh.A07(j3);
            }
        }, new lE(gh, i, null), gh.A06(), 0L, gh.A09, j, j2, gh.A05(), Math.max(6, gh.A06));
        Objects.requireNonNull(gh);
    }
}
