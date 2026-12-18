package com.instagram.common.viewpoint.core;

import android.os.Bundle;
import com.facebook.ads.redexgen.X.1K;
import com.facebook.ads.redexgen.X.1N;
import com.facebook.ads.redexgen.X.1O;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.4a;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0021oy implements 1S {
    public 1N A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public static String[] A06 = {"SFReXFLlI4UOpNrTR2oqZFPGLDG", "ddXxuwKTXrUgQKU5ch6dGlXzKHCNOB4g", "Ka5UQw68nW6F3F15EfeRiHjBxEcftjYi", "TyFhGc", "kpbiwOTtMuCD4LdTginQH36Spnec", "0F8UT5ylucYBCPc3EM7PRaW9", "xfENz4MNKGXPVezlH9FH4FhAxccJ4akv", "0RZwBffOFnQLfCTDTyZnu0"};
    public static final C0021oy A07 = new 1O().A05();
    public static final String A0A = 4a.A0h(0);
    public static final String A0B = 4a.A0h(1);
    public static final String A0D = 4a.A0h(2);
    public static final String A09 = 4a.A0h(3);
    public static final String A0C = 4a.A0h(4);
    public static final 1R<C0021oy> A08 = new 1R() { // from class: com.facebook.ads.redexgen.X.oz
        public final 1S A6X(Bundle bundle) {
            return C0021oy.A00(bundle);
        }
    };

    public C0021oy(int i, int i2, int i3, int i4, int i5) {
        this.A02 = i;
        this.A03 = i2;
        this.A05 = i3;
        this.A01 = i4;
        this.A04 = i5;
    }

    public /* synthetic */ C0021oy(int i, int i2, int i3, int i4, int i5, 1K r6) {
        this(i, i2, i3, i4, i5);
    }

    public static /* synthetic */ C0021oy A00(Bundle bundle) {
        1O r3 = new 1O();
        if (bundle.containsKey(A0A)) {
            r3.A01(bundle.getInt(A0A));
        }
        if (bundle.containsKey(A0B)) {
            r3.A02(bundle.getInt(A0B));
        }
        String str = A0D;
        if (A06[0].length() == 22) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[5] = "GWwDRzmwjjhTaGez4rqlH73J";
        strArr[4] = "f0ceflDKapN9i1ydncZgjkps1oFM";
        if (bundle.containsKey(str)) {
            r3.A04(bundle.getInt(A0D));
        }
        if (bundle.containsKey(A09)) {
            r3.A00(bundle.getInt(A09));
        }
        if (bundle.containsKey(A0C)) {
            r3.A03(bundle.getInt(A0C));
        }
        return r3.A05();
    }

    public final 1N A01() {
        if (this.A00 == null) {
            this.A00 = new 1N(this, null);
        }
        return this.A00;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0021oy c0021oy = (C0021oy) obj;
        return this.A02 == c0021oy.A02 && this.A03 == c0021oy.A03 && this.A05 == c0021oy.A05 && this.A01 == c0021oy.A01 && this.A04 == c0021oy.A04;
    }

    public final int hashCode() {
        int result = this.A02;
        int result2 = ((((17 * 31) + result) * 31) + this.A03) * 31;
        int result3 = this.A05;
        int result4 = (((result2 + result3) * 31) + this.A01) * 31;
        int result5 = this.A04;
        return result4 + result5;
    }
}
