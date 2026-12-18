package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.J7;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class k4 implements J7 {
    public final List<o2> A00;

    public k4(List<o2> list) {
        this.A00 = Collections.unmodifiableList(list);
    }

    public final List<o2> A7P(long j) {
        return j >= 0 ? this.A00 : Collections.emptyList();
    }

    public final long A7v(int i) {
        3M.A07(i == 0);
        return 0L;
    }

    public final int A7w() {
        return 1;
    }

    public final int A8S(long j) {
        return j < 0 ? 0 : -1;
    }
}
