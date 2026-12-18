package com.instagram.common.viewpoint.core;

import android.os.Bundle;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.AD;
import com.facebook.ads.redexgen.X.Am;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class oC implements 1S {
    public final oH A00;
    public final Am<Integer> A01;
    public static final String A04 = 4a.A0h(0);
    public static final String A03 = 4a.A0h(1);
    public static final 1R<oC> A02 = new 1R() { // from class: com.facebook.ads.redexgen.X.oD
        public final 1S A6X(Bundle bundle) {
            return oC.A00(bundle);
        }
    };

    public oC(oH oHVar, List<Integer> trackIndices) {
        if (trackIndices.isEmpty() || (((Integer) Collections.min(trackIndices)).intValue() >= 0 && ((Integer) Collections.max(trackIndices)).intValue() < oHVar.A01)) {
            this.A00 = oHVar;
            this.A01 = Am.A05(trackIndices);
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public static /* synthetic */ oC A00(Bundle bundle) {
        return new oC((oH) oH.A06.A6X((Bundle) 3M.A01(bundle.getBundle(A04))), AD.A0A((int[]) 3M.A01(bundle.getIntArray(A03))));
    }

    public final int A01() {
        return this.A00.A02;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        oC oCVar = (oC) obj;
        return this.A00.equals(oCVar.A00) && this.A01.equals(oCVar.A01);
    }

    public final int hashCode() {
        return this.A00.hashCode() + (this.A01.hashCode() * 31);
    }
}
