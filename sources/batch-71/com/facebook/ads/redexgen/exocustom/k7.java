package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.J7;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class k7 implements J7 {
    public final long[] A00;
    public final o2[] A01;

    public k7(o2[] o2VarArr, long[] jArr) {
        this.A01 = o2VarArr;
        this.A00 = jArr;
    }

    public final List<o2> A7P(long j) {
        int iA0L = 4a.A0L(this.A00, j, true, false);
        if (iA0L == -1 || this.A01[iA0L] == o2.A0J) {
            return Collections.emptyList();
        }
        return Collections.singletonList(this.A01[iA0L]);
    }

    public final long A7v(int i) {
        boolean z = true;
        3M.A07(i >= 0);
        if (i >= this.A00.length) {
            z = false;
        }
        3M.A07(z);
        return this.A00[i];
    }

    public final int A7w() {
        return this.A00.length;
    }

    public final int A8S(long j) {
        int iA0K = 4a.A0K(this.A00, j, false, false);
        int index = this.A00.length;
        if (iA0K < index) {
            return iA0K;
        }
        return -1;
    }
}
