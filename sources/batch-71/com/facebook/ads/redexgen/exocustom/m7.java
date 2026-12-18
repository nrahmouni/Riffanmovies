package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.Am;
import com.facebook.ads.redexgen.X.J7;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class m7 implements J7 {
    public final long A00;
    public final Am<o2> A01;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Am != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.common.text.Cue> */
    public m7(long j, Am<o2> am) {
        this.A00 = j;
        this.A01 = am;
    }

    public final List<o2> A7P(long j) {
        return j >= this.A00 ? this.A01 : Collections.emptyList();
    }

    public final long A7v(int i) {
        3M.A07(i == 0);
        return this.A00;
    }

    public final int A7w() {
        return 1;
    }

    public final int A8S(long j) {
        return this.A00 > j ? 0 : -1;
    }
}
