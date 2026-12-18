package com.facebook.video.heroplayer.exocustom;

import android.media.metrics.LogSessionId;
import java.util.Objects;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01917m {
    public static final C01917m A03;
    public final String A00;
    public final C01907l A01;
    public final Object A02;

    static {
        C01917m c01917m;
        if (AbstractC01014a.A02 < 31) {
            c01917m = new C01917m("");
        } else {
            c01917m = new C01917m(C01907l.A01, "");
        }
        A03 = c01917m;
    }

    public C01917m(C01907l c01907l, String str) {
        this.A01 = c01907l;
        this.A00 = str;
        this.A02 = new Object();
    }

    public C01917m(String str) {
        C3M.A08(AbstractC01014a.A02 < 31);
        this.A00 = str;
        this.A01 = null;
        this.A02 = new Object();
    }

    public final LogSessionId A00() {
        return ((C01907l) C3M.A01(this.A01)).A00;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01917m)) {
            return false;
        }
        C01917m c01917m = (C01917m) obj;
        if (Objects.equals(this.A00, c01917m.A00) && Objects.equals(this.A01, c01917m.A01) && Objects.equals(this.A02, c01917m.A02)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.A00, this.A01, this.A02);
    }
}
