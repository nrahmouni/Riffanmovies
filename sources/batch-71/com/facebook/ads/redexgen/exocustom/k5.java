package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.J7;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class k5 implements J7 {
    public static String[] A01 = {"5dk9XJP2wGzKf", "t9Sqq8YLjeTrFPP9jF9lF", "ZSSLQReFK2RnB4Tl20", "6LiPtiUXCvNXZPkDmbiLO", "ML1syn76y5DaiFADQPhnbgz9k8Qidn9e", "l6QdmjZcy6MGH", "", "GeXYkzAGCbUHzEIcx9bq6WN7r3"};
    public static final k5 A02 = new k5();
    public final List<o2> A00;

    public k5() {
        this.A00 = Collections.emptyList();
    }

    public k5(o2 o2Var) {
        this.A00 = Collections.singletonList(o2Var);
    }

    public final List<o2> A7P(long j) {
        return j >= 0 ? this.A00 : Collections.emptyList();
    }

    public final long A7v(int i) {
        3M.A07(i == 0);
        if (A01[5].length() != 13) {
            throw new RuntimeException();
        }
        A01[7] = "BSEyCnkUJKVAglTMpAGc69o360";
        return 0L;
    }

    public final int A7w() {
        return 1;
    }

    public final int A8S(long j) {
        return j < 0 ? 0 : -1;
    }
}
