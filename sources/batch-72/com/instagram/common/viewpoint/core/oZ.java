package com.instagram.common.viewpoint.core;

import android.os.Bundle;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.2B;
import com.facebook.ads.redexgen.X.2l;
import com.facebook.ads.redexgen.X.2n;
import com.facebook.ads.redexgen.X.4a;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class oZ implements 1S {
    public final 2B A00;
    public static String[] A01 = {"mula3CidaM", "QXZvrsMqvoQg77WBvlve", "clHaL9AVxqL", "4", "dTVzaj3Js", "vbPIPyw6rptXOUyrUErD6RaDDuBNyqsV", "dqUk2BmO1rRhKnsvPvl2vnYni3", "mE8b9jVFwC8HjBTnnlrMONG37KhdcP6J"};
    public static final oZ A03 = new 2n().A04();
    public static final String A04 = 4a.A0h(0);
    public static final 1R<oZ> A02 = new 1R() { // from class: com.facebook.ads.redexgen.X.oa
        public final 1S A6X(Bundle bundle) {
            return oZ.A01(bundle);
        }
    };

    public oZ(2B r1) {
        this.A00 = r1;
    }

    public /* synthetic */ oZ(2B r1, 2l r2) {
        this(r1);
    }

    public static oZ A01(Bundle bundle) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(A04);
        if (integerArrayList == null) {
            return A03;
        }
        2n r5 = new 2n();
        int i = 0;
        while (true) {
            int size = integerArrayList.size();
            if (A01[7].charAt(28) != 'c') {
                throw new RuntimeException();
            }
            A01[7] = "mp2TMNIiilctnlK0CRpdI2bFoWxScr6M";
            if (i < size) {
                r5.A00(integerArrayList.get(i).intValue());
                i++;
            } else {
                return r5.A04();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof oZ)) {
                return false;
            }
            return this.A00.equals(((oZ) obj).A00);
        }
        if (A01[5].charAt(22) == 'S') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[2] = "64Urjp6xISM";
        strArr[0] = "9byEEtKTR1";
        return true;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }
}
