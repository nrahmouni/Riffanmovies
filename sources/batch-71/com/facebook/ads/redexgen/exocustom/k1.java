package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.GF;
import com.facebook.ads.redexgen.X.GX;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.Ga;
import com.facebook.ads.redexgen.X.Gb;
import com.facebook.ads.redexgen.X.Gt;
import com.facebook.ads.redexgen.X.Ke;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class k1 implements GX {
    public static String[] A03 = {"omX6mlrNbYq0LGa8KWDQoDOxuY4Jaqsm", "5vCbKZ7gcP1deFubK5J3aMrnVGjcBeMu", "ozZJ4UCdXiLAsxGuZMu8vrfsyQyOy2Qr", "457YRIf4cJgVa", "48ELt3GeP9QgscGCGAyy0GBjQnf8y1ot", "nP9Rki4V9hDzJun2MpMPW2v7tMuO22BO", "splStgYzXsMDywgFYcc1GmuRRae3j1Zq", "jQwA1XKYR4HrKvDtyQbVDHffCNmVjAZf"};
    public static final Gb A04 = new Gb() { // from class: com.facebook.ads.redexgen.X.k2
        public final GX[] A5F() {
            return k1.A00();
        }

        public final /* synthetic */ GX[] A5G(Uri uri, Map map) {
            return Ga.A01(this, uri, map);
        }
    };
    public boolean A00;
    public final k0 A02 = new k0();
    public final 4J A01 = new 4J(2786);

    public static /* synthetic */ GX[] A00() {
        return new GX[]{new k1()};
    }

    public final void AA4(GY gy) {
        this.A02.A5U(gy, new Ke(0, 1));
        gy.A6G();
        gy.AIN(new lI(-9223372036854775807L));
    }

    public final int AGb(lN lNVar, Gt gt) throws IOException {
        int i = lNVar.read(this.A01.A0l(), 0, 2786);
        if (i == -1) {
            return -1;
        }
        this.A01.A0f(0);
        this.A01.A0e(i);
        if (!this.A00) {
            this.A02.AG6(0L, 4);
            this.A00 = true;
        }
        this.A02.A52(this.A01);
        return 0;
    }

    public final void AGr() {
    }

    public final void AIM(long j, long j2) {
        this.A00 = false;
        this.A02.AIL();
    }

    public final boolean AJL(lN lNVar) throws IOException {
        4J r5 = new 4J(10);
        int i = 0;
        while (true) {
            lNVar.AG9(r5.A0l(), 0, 10);
            r5.A0f(0);
            if (r5.A0K() != 4801587) {
                lNVar.AI1();
                lNVar.A3z(i);
                int i2 = i;
                int startPosition = 0;
                while (true) {
                    lNVar.AG9(r5.A0l(), 0, 6);
                    r5.A0f(0);
                    int headerPosition = r5.A0M();
                    if (headerPosition != 2935) {
                        startPosition = 0;
                        lNVar.AI1();
                        i2++;
                        int headerPosition2 = i2 - i;
                        if (headerPosition2 >= 8192) {
                            return false;
                        }
                        lNVar.A3z(i2);
                    } else {
                        startPosition++;
                        if (startPosition >= 4) {
                            return true;
                        }
                        int headerPosition3 = GF.A05(r5.A0l());
                        if (headerPosition3 == -1) {
                            return false;
                        }
                        lNVar.A3z(headerPosition3 - 6);
                    }
                }
            } else {
                r5.A0g(3);
                int length = r5.A0H();
                i += length + 10;
                String[] strArr = A03;
                if (strArr[2].charAt(6) == strArr[0].charAt(6)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A03;
                strArr2[2] = "eBRvK0YAHsHMNfInXbOwvDfd4dSG53RM";
                strArr2[0] = "womotRNroMOUij9xAXX8qTzQtzDZBBtc";
                lNVar.A3z(length);
            }
        }
    }
}
