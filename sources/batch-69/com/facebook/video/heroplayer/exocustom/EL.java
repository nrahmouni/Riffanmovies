package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.lj;
import com.facebook.ads.redexgen.X.o6;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class EL {
    public static String[] A05 = {"LpJTwMN2G", "VgMO4aUKUhad1vQS8qeWccWG6TZwybQB", "ACcLkDhyx", "Vz4L8Yk2qa8xi00BpA99exXw347yn2OW", "M93qmyVYUpuFuHp", "Ixo", "WCFkueysi57ip8GEP7BFiSRGMX4T5ofH", "LFY6A3GYQmBEHARGrOHSwwc2jPi1aXj0"};
    public final int A00;
    public final o6 A01;
    public final Object A02;
    public final C7G[] A03;
    public final lj[] A04;

    public EL(C7G[] c7gArr, lj[] ljVarArr, o6 o6Var, Object obj) {
        this.A03 = c7gArr;
        this.A04 = (lj[]) ljVarArr.clone();
        this.A01 = o6Var;
        this.A02 = obj;
        this.A00 = c7gArr.length;
    }

    public final boolean A00(int i) {
        return this.A03[i] != null;
    }

    public final boolean A01(EL el, int i) {
        if (el == null) {
            return false;
        }
        C7G[] c7gArr = this.A03;
        if (A05[5].length() == 3) {
            A05[1] = "2a41zxf8OUQisEdMYeAN8aC4JNcLEgEy";
            if (!AbstractC01014a.A1E(c7gArr[i], el.A03[i])) {
                return false;
            }
            lj ljVar = this.A04[i];
            lj ljVar2 = el.A04[i];
            String[] strArr = A05;
            if (strArr[2].length() == strArr[0].length()) {
                A05[4] = "ShAZgc6gkhlm9OR";
                return AbstractC01014a.A1E(ljVar, ljVar2);
            }
        }
        throw new RuntimeException();
    }
}
