package com.instagram.common.viewpoint.core;

import android.os.Bundle;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.2F;
import com.facebook.ads.redexgen.X.2J;
import com.facebook.ads.redexgen.X.9r;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.om, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0011om implements 1S {
    public final long A00;
    public final long A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public static final C0011om A06 = new 2J().A0A();
    public static final 1R<9r> A05 = new 1R() { // from class: com.facebook.ads.redexgen.X.on
        public final 1S A6X(Bundle bundle) {
            return new 2J().A06(bundle.getLong(C0011om.A01(0), 0L)).A05(bundle.getLong(C0011om.A01(1), Long.MIN_VALUE)).A08(bundle.getBoolean(C0011om.A01(2), false)).A07(bundle.getBoolean(C0011om.A01(3), false)).A09(bundle.getBoolean(C0011om.A01(4), false)).A0B();
        }
    };

    public C0011om(2J r3) {
        this.A01 = 2J.A00(r3);
        this.A00 = 2J.A01(r3);
        this.A03 = 2J.A02(r3);
        this.A02 = 2J.A03(r3);
        this.A04 = 2J.A04(r3);
    }

    public /* synthetic */ C0011om(2J r1, 2F r2) {
        this(r1);
    }

    public static String A01(int i) {
        return Integer.toString(i, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0011om)) {
            return false;
        }
        C0011om c0011om = (C0011om) obj;
        return this.A01 == c0011om.A01 && this.A00 == c0011om.A00 && this.A03 == c0011om.A03 && this.A02 == c0011om.A02 && this.A04 == c0011om.A04;
    }

    public final int hashCode() {
        return (((((((((int) (this.A01 ^ (this.A01 >>> 32))) * 31) + ((int) (this.A00 ^ (this.A00 >>> 32)))) * 31) + (this.A03 ? 1 : 0)) * 31) + (this.A02 ? 1 : 0)) * 31) + (this.A04 ? 1 : 0);
    }
}
