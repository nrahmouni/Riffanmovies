package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.GX;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.Ga;
import com.facebook.ads.redexgen.X.Gb;
import com.facebook.ads.redexgen.X.Gc;
import com.facebook.ads.redexgen.X.Gd;
import com.facebook.ads.redexgen.X.Ge;
import com.facebook.ads.redexgen.X.Gf;
import com.facebook.ads.redexgen.X.Gh;
import com.facebook.ads.redexgen.X.Gt;
import com.facebook.ads.redexgen.X.Gw;
import com.facebook.ads.redexgen.X.H1;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class lB implements GX {
    public static String[] A0E = {"CA5tgyD1ft6jPQScHcEKxijdDn8CpaAj", "rrvFpoycxrr9C", "qEVAWkTuIpwlYdd7u09", "zGu", "r98", "bvJEUCblPMa4rVVBIUxYNVrIzXUNKtA9", "0YPJWJVAuNzanCV2KA", "Ww61LKXhC9Y0aL9N3LYwjUph3RiaOuui"};
    public static final Gb A0F = new Gb() { // from class: com.facebook.ads.redexgen.X.lC
        public final GX[] A5F() {
            return lB.A09();
        }

        public final /* synthetic */ GX[] A5G(Uri uri, Map map) {
            return Ga.A01(this, uri, map);
        }
    };
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public Metadata A05;
    public GY A06;
    public Gh A07;
    public H1 A08;
    public lD A09;
    public final 4J A0A;
    public final Gc A0B;
    public final boolean A0C;
    public final byte[] A0D;

    public lB() {
        this(0);
    }

    public lB(int i) {
        this.A0D = new byte[42];
        this.A0A = new 4J(new byte[32768], 0);
        this.A0C = (i & 1) != 0;
        this.A0B = new Gc();
        this.A03 = 0;
    }

    private int A00(lN lNVar, Gt gt) throws IOException {
        3M.A01(this.A08);
        3M.A01(this.A07);
        if (this.A09 != null && this.A09.A09()) {
            return this.A09.A06(lNVar, gt);
        }
        long j = this.A04;
        if (A0E[2].length() == 19) {
            A0E[2] = "5vsaEOzV8f26KwvJg69";
            if (j == -1) {
                this.A04 = Gd.A01(lNVar, this.A07);
                return 0;
            }
            int iA0A = this.A0A.A0A();
            String[] strArr = A0E;
            if (strArr[6].length() != strArr[1].length()) {
                String[] strArr2 = A0E;
                strArr2[6] = "dF6ALNUNBXQAeyaZgj";
                strArr2[1] = "WrJkmBjBZcK3S";
                boolean z = false;
                if (iA0A < 32768) {
                    int currentLimit = 32768 - iA0A;
                    int i = lNVar.read(this.A0A.A0l(), iA0A, currentLimit);
                    z = i == -1;
                    if (!z) {
                        this.A0A.A0e(iA0A + i);
                    } else {
                        int currentLimit2 = this.A0A.A07();
                        if (currentLimit2 == 0) {
                            A03();
                            return -1;
                        }
                    }
                }
                int iA09 = this.A0A.A09();
                int i2 = this.A00;
                int currentLimit3 = this.A02;
                if (i2 < currentLimit3) {
                    4J r2 = this.A0A;
                    int i3 = this.A02;
                    int currentLimit4 = this.A00;
                    int i4 = i3 - currentLimit4;
                    int currentLimit5 = this.A0A.A07();
                    r2.A0g(Math.min(i4, currentLimit5));
                }
                long jA01 = A01(this.A0A, z);
                int iA010 = this.A0A.A09() - iA09;
                this.A0A.A0f(iA09);
                this.A08.AI7(this.A0A, iA010);
                int currentLimit6 = this.A00;
                this.A00 = currentLimit6 + iA010;
                if (jA01 != -1) {
                    A03();
                    String[] strArr3 = A0E;
                    String str = strArr3[6];
                    String str2 = strArr3[1];
                    int length = str.length();
                    int currentLimit7 = str2.length();
                    if (length != currentLimit7) {
                        String[] strArr4 = A0E;
                        strArr4[3] = "m1G";
                        strArr4[4] = "pgV";
                        this.A00 = 0;
                        this.A04 = jA01;
                    }
                }
                if (this.A0A.A07() < 16) {
                    int iA07 = this.A0A.A07();
                    System.arraycopy(this.A0A.A0l(), this.A0A.A09(), this.A0A.A0l(), 0, iA07);
                    this.A0A.A0f(0);
                    this.A0A.A0e(iA07);
                }
                return 0;
            }
        }
        throw new RuntimeException();
    }

    private long A01(4J r6, boolean z) {
        boolean zA07;
        3M.A01(this.A07);
        int iA09 = r6.A09();
        while (iA09 <= frameOffset - 16) {
            r6.A0f(iA09);
            if (Gd.A07(r6, this.A07, this.A01, this.A0B)) {
                r6.A0f(iA09);
                return this.A0B.A00;
            }
            iA09++;
        }
        if (z) {
            while (iA09 <= iA0A - frameOffset) {
                r6.A0f(iA09);
                try {
                    zA07 = Gd.A07(r6, this.A07, this.A01, this.A0B);
                } catch (IndexOutOfBoundsException unused) {
                    zA07 = false;
                }
                int iA010 = r6.A09();
                int frameOffset = r6.A0A();
                if (iA010 > frameOffset) {
                    zA07 = false;
                }
                if (zA07) {
                    r6.A0f(iA09);
                    return this.A0B.A00;
                }
                iA09++;
            }
            int frameOffset2 = r6.A0A();
            r6.A0f(frameOffset2);
        } else {
            r6.A0f(iA09);
        }
        String[] strArr = A0E;
        String str = strArr[3];
        String str2 = strArr[4];
        int length = str.length();
        int frameOffset3 = str2.length();
        if (length != frameOffset3) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0E;
        strArr2[7] = "ocsB3wUrjHvCq2LiV7qRqPCVLxbY4c1N";
        strArr2[5] = "pwt2z55mSaXVkRisABTZleFgLF4gxvRK";
        return -1L;
    }

    private Gw A02(long j, long j2) {
        3M.A01(this.A07);
        if (this.A07.A0A != null) {
            return new lK(this.A07, j);
        }
        if (j2 != -1 && this.A07.A09 > 0) {
            this.A09 = new lD(this.A07, this.A01, j, j2);
            return this.A09.A07();
        }
        return new lI(this.A07.A06());
    }

    private void A03() {
        ((H1) 4a.A0f(this.A08)).AIA((this.A04 * 1000000) / ((long) ((Gh) 4a.A0f(this.A07)).A07), 1, this.A00, 0, null);
    }

    private void A04(lN lNVar) throws IOException {
        this.A01 = Gf.A00(lNVar);
        ((GY) 4a.A0f(this.A06)).AIN(A02(lNVar.A8f(), lNVar.A8G()));
        this.A03 = 5;
    }

    private void A05(lN lNVar) throws IOException {
        lNVar.AG9(this.A0D, 0, this.A0D.length);
        lNVar.AI1();
        this.A03 = 2;
    }

    private void A06(lN lNVar) throws IOException {
        this.A05 = Gf.A02(lNVar, !this.A0C);
        this.A03 = 1;
    }

    private void A07(lN lNVar) throws IOException {
        boolean zA0B = false;
        Ge metadataHolder = new Ge(this.A07);
        while (!zA0B) {
            zA0B = Gf.A0B(lNVar, metadataHolder);
            this.A07 = (Gh) 4a.A0f(metadataHolder.A00);
        }
        3M.A01(this.A07);
        this.A02 = Math.max(this.A07.A06, 6);
        ((H1) 4a.A0f(this.A08)).A6W(this.A07.A08(this.A0D, this.A05));
        this.A03 = 4;
    }

    private void A08(lN lNVar) throws IOException {
        Gf.A09(lNVar);
        this.A03 = 3;
    }

    public static /* synthetic */ GX[] A09() {
        return new GX[]{new lB()};
    }

    public final void AA4(GY gy) {
        this.A06 = gy;
        this.A08 = gy.AJh(0, 1);
        gy.A6G();
    }

    public final int AGb(lN lNVar, Gt gt) throws IOException {
        switch (this.A03) {
            case 0:
                A06(lNVar);
                return 0;
            case 1:
                A05(lNVar);
                return 0;
            case 2:
                A08(lNVar);
                return 0;
            case 3:
                A07(lNVar);
                return 0;
            case 4:
                A04(lNVar);
                return 0;
            case 5:
                return A00(lNVar, gt);
            default:
                throw new IllegalStateException();
        }
    }

    public final void AGr() {
    }

    public final void AIM(long j, long j2) {
        if (j == 0) {
            this.A03 = 0;
        } else {
            lD lDVar = this.A09;
            if (A0E[2].length() != 19) {
                throw new RuntimeException();
            }
            String[] strArr = A0E;
            strArr[3] = "FHi";
            strArr[4] = "3pT";
            if (lDVar != null) {
                this.A09.A08(j2);
            }
        }
        this.A04 = j2 != 0 ? -1L : 0L;
        this.A00 = 0;
        this.A0A.A0d(0);
    }

    public final boolean AJL(lN lNVar) throws IOException {
        Gf.A01(lNVar, false);
        return Gf.A0A(lNVar);
    }
}
