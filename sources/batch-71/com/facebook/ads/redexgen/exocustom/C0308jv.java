package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import com.facebook.ads.redexgen.X.2i;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4I;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.GX;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.Ga;
import com.facebook.ads.redexgen.X.Gb;
import com.facebook.ads.redexgen.X.Gt;
import com.facebook.ads.redexgen.X.Ke;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0308jv implements GX {
    public static byte[] A0C;
    public static String[] A0D = {"Jp9jYTsvX0byW8PsTh8WCsi4kS5THTDZ", "u9JmQf2RUpXkbwKGcH1ldYLO1OaAnoG0", "zVRI5h7vLNN08I5W1BFePAuDidXDjkLB", "GupX0AjjIH906l5opBlPCY0Mrv7mkKOY", "YLyM9aD6SKjNKerJ1EloHyT", "oAaNr5RuznTKLecZmpLN", "Q5WjYzMQ2NaCiwYPtyRn68zXUmvTXGHf", "bi8dQH0GL9bk2fQxVP7KQMQdOg6RbrhP"};
    public static final Gb A0E;
    public int A00;
    public long A01;
    public long A02;
    public GY A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final int A07;
    public final 4I A08;
    public final 4J A09;
    public final 4J A0A;
    public final C0307ju A0B;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0C = new byte[]{39, 11, 6, 12, 5, 24, 7, 15, 14, 74, 43, 46, 62, 57, 74, 25, 30, 24, 15, 11, 7};
    }

    static {
        A04();
        A0E = new Gb() { // from class: com.facebook.ads.redexgen.X.jw
            public final GX[] A5F() {
                return C0308jv.A07();
            }

            public final /* synthetic */ GX[] A5G(Uri uri, Map map) {
                return Ga.A01(this, uri, map);
            }
        };
    }

    public C0308jv() {
        this(0);
    }

    public C0308jv(int i) {
        this.A07 = (i & 2) != 0 ? i | 1 : i;
        this.A0B = new C0307ju(true);
        this.A09 = new 4J(2048);
        this.A00 = -1;
        this.A01 = -1L;
        this.A0A = new 4J(10);
        this.A08 = new 4I(this.A0A.A0l());
    }

    public static int A00(int i, long j) {
        return (int) (((((long) i) * 8) * 1000000) / j);
    }

    private int A01(lN lNVar) throws IOException {
        int i = 0;
        while (true) {
            lNVar.AG9(this.A0A.A0l(), 0, 10);
            this.A0A.A0f(0);
            if (this.A0A.A0K() != 4801587) {
                break;
            }
            this.A0A.A0g(3);
            int length = this.A0A.A0H();
            int firstFramePosition = length + 10;
            i += firstFramePosition;
            lNVar.A3z(length);
        }
        lNVar.AI1();
        lNVar.A3z(i);
        if (this.A01 == -1) {
            this.A01 = i;
        }
        return i;
    }

    private lS A02(long j, boolean z) {
        return new lS(j, this.A01, A00(this.A00, this.A0B.A0J()), this.A00, z);
    }

    @RequiresNonNull({"extractorOutput"})
    private void A05(long j, boolean z) {
        if (this.A05) {
            return;
        }
        boolean z2 = (this.A07 & 1) != 0 && this.A00 > 0;
        String[] strArr = A0D;
        if (strArr[2].charAt(14) != strArr[3].charAt(14)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0D;
        strArr2[0] = "wRCLGMQDqXZHrYOEljE7cvu367IJP6qz";
        strArr2[1] = "FofxBB8LpAk5nYyyotl0uMBanfu6Lq1A";
        if (z2 && this.A0B.A0J() == -9223372036854775807L && !z) {
            return;
        }
        if (!z2 || this.A0B.A0J() == -9223372036854775807L) {
            this.A03.AIN(new lI(-9223372036854775807L));
        } else {
            this.A03.AIN(A02(j, (this.A07 & 2) != 0));
        }
        this.A05 = true;
    }

    private void A06(lN lNVar) throws IOException {
        int iA04;
        if (this.A04) {
            return;
        }
        this.A00 = -1;
        lNVar.AI1();
        if (lNVar.A8f() == 0) {
            A01(lNVar);
        }
        int currentFrameSize = 0;
        long j = 0;
        do {
            try {
                if (!lNVar.AGA(this.A0A.A0l(), 0, 2, true)) {
                    break;
                }
                this.A0A.A0f(0);
                if (C0307ju.A0F(this.A0A.A0M())) {
                    if (!lNVar.AGA(this.A0A.A0l(), 0, 4, true)) {
                        break;
                    }
                    this.A08.A08(14);
                    iA04 = this.A08.A04(13);
                    int numValidFrames = A0D[7].charAt(7);
                    if (numValidFrames != 114) {
                        A0D[4] = "EiGF";
                        if (iA04 > 6) {
                            j += (long) iA04;
                            currentFrameSize++;
                            if (currentFrameSize == 1000) {
                                break;
                            }
                        } else {
                            this.A04 = true;
                            throw 2i.A01(A03(0, 21, 88), null);
                        }
                    } else {
                        throw new RuntimeException();
                    }
                } else {
                    currentFrameSize = 0;
                    break;
                }
            } catch (EOFException unused) {
            }
        } while (lNVar.A40(iA04 - 6, true));
        lNVar.AI1();
        if (currentFrameSize > 0) {
            this.A00 = (int) (j / ((long) currentFrameSize));
        } else {
            this.A00 = -1;
        }
        this.A04 = true;
    }

    public static /* synthetic */ GX[] A07() {
        return new GX[]{new C0308jv()};
    }

    public final void AA4(GY gy) {
        this.A03 = gy;
        this.A0B.A5U(gy, new Ke(0, 1));
        gy.A6G();
    }

    public final int AGb(lN lNVar, Gt gt) throws IOException {
        3M.A02(this.A03);
        long jA8G = lNVar.A8G();
        if (((this.A07 & 2) == 0 && ((this.A07 & 1) == 0 || jA8G == -1)) ? false : true) {
            A06(lNVar);
        }
        int bytesRead = lNVar.read(this.A09.A0l(), 0, 2048);
        boolean z = bytesRead == -1;
        A05(jA8G, z);
        if (z) {
            return -1;
        }
        this.A09.A0f(0);
        this.A09.A0e(bytesRead);
        if (!this.A06) {
            this.A0B.AG6(this.A02, 4);
            this.A06 = true;
        }
        this.A0B.A52(this.A09);
        return 0;
    }

    public final void AGr() {
    }

    public final void AIM(long j, long j2) {
        this.A06 = false;
        this.A0B.AIL();
        this.A02 = j2;
    }

    public final boolean AJL(lN lNVar) throws IOException {
        int headerPosition;
        int iA01 = A01(lNVar);
        int i = iA01;
        int frameSize = 0;
        int syncBytes = 0;
        do {
            lNVar.AG9(this.A0A.A0l(), 0, 2);
            this.A0A.A0f(0);
            int startPosition = this.A0A.A0M();
            if (!C0307ju.A0F(startPosition)) {
                syncBytes = 0;
                frameSize = 0;
                i++;
                lNVar.AI1();
                lNVar.A3z(i);
            } else {
                syncBytes++;
                String[] strArr = A0D;
                String str = strArr[2];
                String str2 = strArr[3];
                int headerPosition2 = str.charAt(14);
                int startPosition2 = str2.charAt(14);
                if (headerPosition2 != startPosition2) {
                    throw new RuntimeException();
                }
                A0D[7] = "vlF0iwwjiK26GT4HTqGcAOiXXpcsHbpg";
                if (syncBytes >= 4 && frameSize > 188) {
                    return true;
                }
                lNVar.AG9(this.A0A.A0l(), 0, 4);
                this.A08.A08(14);
                4I r8 = this.A08;
                int headerPosition3 = A0D[5].length();
                if (headerPosition3 == 4) {
                    throw new RuntimeException();
                }
                A0D[4] = "LrBCAcAc8FKB1NeW";
                int headerPosition4 = r8.A04(13);
                if (headerPosition4 <= 6) {
                    syncBytes = 0;
                    frameSize = 0;
                    i++;
                    lNVar.AI1();
                    lNVar.A3z(i);
                } else {
                    int startPosition3 = headerPosition4 - 6;
                    lNVar.A3z(startPosition3);
                    frameSize += headerPosition4;
                }
            }
            headerPosition = i - iA01;
        } while (headerPosition < 8192);
        return false;
    }
}
