package com.facebook.ads.redexgen.exocustom;

import android.os.Bundle;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.4a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class o4 implements 1S {
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public static String[] A04 = {"W5WZRfo3traFBsuJqUeacov", "AOz8vYfc0kUMyRrWtsrS4pOQsYE8BP6P", "ocEUeDJ9UZl7Q6o8h21wMsDJowBHj84j", "pkgO1YjXdbsvKDgws3J49uWJB6yyqkG7", "vCvp8tg1JPxrxhdMnot9YI84PFBkssaD", "Dazl9IXOnyCH5QLsvPseWpscLh5D5M0t", "ZYJ1zYUUdaXBOvkE2t6KLICz8MhT9p2M", "ySOVjFSAiUWhoASiDo2jZct"};
    public static final o4 A06 = new o4(0, 0);
    public static final String A0A = 4a.A0h(0);
    public static final String A07 = 4a.A0h(1);
    public static final String A09 = 4a.A0h(2);
    public static final String A08 = 4a.A0h(3);
    public static final 1R<o4> A05 = new 1R() { // from class: com.facebook.ads.redexgen.X.o5
        public final 1S A6X(Bundle bundle) {
            return o4.A00(bundle);
        }
    };

    public o4(int i, int i2) {
        this(i, i2, 0, 1.0f);
    }

    public o4(int i, int i2, int i3, float f) {
        this.A03 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A00 = f;
    }

    public static /* synthetic */ o4 A00(Bundle bundle) {
        int i = bundle.getInt(A0A, 0);
        int i2 = bundle.getInt(A07, 0);
        int height = bundle.getInt(A09, 0);
        return new o4(i, i2, height, bundle.getFloat(A08, 1.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        boolean z = obj instanceof o4;
        String[] strArr = A04;
        if (strArr[4].charAt(6) == strArr[2].charAt(6)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[4] = "xwJKUsQcskzDCgeEWIG9ozPdTsTzWcW9";
        strArr2[2] = "cRblKPLDWf1oyG1RJoVr7n5QNKGN7idl";
        if (!z) {
            return false;
        }
        o4 o4Var = (o4) obj;
        return this.A03 == o4Var.A03 && this.A01 == o4Var.A01 && this.A02 == o4Var.A02 && this.A00 == o4Var.A00;
    }

    public final int hashCode() {
        int result = this.A03;
        int result2 = ((((7 * 31) + result) * 31) + this.A01) * 31;
        int result3 = this.A02;
        return ((result2 + result3) * 31) + Float.floatToRawIntBits(this.A00);
    }
}
