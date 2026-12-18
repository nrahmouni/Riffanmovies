package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.2i;
import com.facebook.ads.redexgen.X.4z;
import com.facebook.ads.redexgen.X.9h;
import com.facebook.ads.redexgen.X.Ec;
import com.facebook.ads.redexgen.X.Ed;
import com.facebook.ads.redexgen.X.En;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.le, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0335le implements Ed {
    public final int A00;

    public C0335le() {
        this(-1);
    }

    public C0335le(int i) {
        this.A00 = i;
    }

    public final int A8R(int i) {
        if (this.A00 == -1) {
            if (i == 7) {
                return 6;
            }
            return 3;
        }
        return this.A00;
    }

    public final long A8m(Ec ec) {
        IOException iOException = ec.A03;
        if ((iOException instanceof 2i) || (iOException instanceof FileNotFoundException) || (iOException instanceof 9h) || (iOException instanceof En) || 4z.A00(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((ec.A00 - 1) * 1000, 5000);
    }
}
