package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.AdListener;
import com.facebook.ads.redexgen.X.Qz;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.Vg;
import com.facebook.ads.redexgen.X.WT;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0215fu extends Vg {
    public static String[] A02 = {"aYZ348mE1NYrFcMBoebQMkiZFG78oX5w", "qZgy2fVZKkcRQxGeLIPji8yDZzfZsU0K", "FW", "4WpWxoGmbDHaVYPSEbV5W", "JuvmjYnKk99PR9XqbJ5bpADbGT7vNhdJ", "90qKQYWe37jbHMTFJzGbdEUnuOp61wed", "dYksIGNGyyMeZtC5mrM4so", "pL5NnltKvH9DFuMzl1s9TskXUqu4u7R4"};
    public final /* synthetic */ C0211fq A00;
    public final /* synthetic */ V1 A01;

    public C0215fu(C0211fq c0211fq, V1 v1) {
        this.A00 = c0211fq;
        this.A01 = v1;
    }

    public final void A01() {
        if (this.A00.A01.A06() != null) {
            AdListener adListenerA06 = this.A00.A01.A06();
            Qz qz = this.A00.A01;
            if (A02[2].length() != 2) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[3] = "zGBwvDJj20KV94Zd2N0fZ";
            strArr[6] = "5j2wCmqr0QfuHbPw5sx74i";
            adListenerA06.onError(qz.A07(), WT.A00(this.A01));
        }
    }
}
