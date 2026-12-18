package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.J7;
import com.facebook.ads.redexgen.X.Jk;
import com.facebook.ads.redexgen.X.Jl;
import com.facebook.ads.redexgen.X.Jr;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class k6 implements J7 {
    public final Jk A00;
    public final Map<String, Jr> A01;
    public final Map<String, String> A02;
    public final Map<String, Jl> A03;
    public final long[] A04;

    public k6(Jk jk, Map<String, Jr> map, Map<String, Jl> map2, Map<String, String> imageMap) {
        this.A00 = jk;
        this.A03 = map2;
        this.A02 = imageMap;
        this.A01 = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.A04 = jk.A0G();
    }

    public final List<o2> A7P(long j) {
        return this.A00.A0E(j, this.A01, this.A03, this.A02);
    }

    public final long A7v(int i) {
        return this.A04[i];
    }

    public final int A7w() {
        return this.A04.length;
    }

    public final int A8S(long j) {
        int iA0K = 4a.A0K(this.A04, j, false, false);
        int index = this.A04.length;
        if (iA0K < index) {
            return iA0K;
        }
        return -1;
    }
}
