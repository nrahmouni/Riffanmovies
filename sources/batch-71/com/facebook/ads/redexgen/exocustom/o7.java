package com.facebook.ads.redexgen.exocustom;

import android.os.Bundle;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.oH;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class o7 implements 1S {
    public final int A00;
    public final oH A01;
    public final boolean A02;
    public final int[] A03;
    public final boolean[] A04;
    public static final String A07 = 4a.A0h(0);
    public static final String A09 = 4a.A0h(1);
    public static final String A08 = 4a.A0h(3);
    public static final String A06 = 4a.A0h(4);
    public static final 1R<o7> A05 = new 1R() { // from class: com.facebook.ads.redexgen.X.o8
        public final 1S A6X(Bundle bundle) {
            return o7.A00(bundle);
        }
    };

    public o7(oH oHVar, boolean z, int[] iArr, boolean[] zArr) {
        this.A00 = oHVar.A01;
        boolean z2 = false;
        3M.A07(this.A00 == iArr.length && this.A00 == zArr.length);
        this.A01 = oHVar;
        if (z && this.A00 > 1) {
            z2 = true;
        }
        this.A02 = z2;
        this.A03 = (int[]) iArr.clone();
        this.A04 = (boolean[]) zArr.clone();
    }

    public static /* synthetic */ o7 A00(Bundle bundle) {
        oH oHVar = (oH) oH.A06.A6X((Bundle) 3M.A01(bundle.getBundle(A07)));
        int[] iArr = (int[]) j1.A00(bundle.getIntArray(A09), new int[oHVar.A01]);
        boolean[] selected = (boolean[]) j1.A00(bundle.getBooleanArray(A08), new boolean[oHVar.A01]);
        return new o7(oHVar, bundle.getBoolean(A06, false), iArr, selected);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        o7 o7Var = (o7) obj;
        if (this.A02 == o7Var.A02 && this.A01.equals(o7Var.A01) && Arrays.equals(this.A03, o7Var.A03) && Arrays.equals(this.A04, o7Var.A04)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.A01.hashCode() * 31) + (this.A02 ? 1 : 0)) * 31) + Arrays.hashCode(this.A03)) * 31) + Arrays.hashCode(this.A04);
    }
}
