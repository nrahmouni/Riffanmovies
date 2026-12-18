package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.4R;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.GN;
import com.facebook.ads.redexgen.X.GP;
import com.facebook.ads.redexgen.X.KT;
import com.facebook.ads.redexgen.X.KU;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0295jh implements GP {
    public static String[] A02 = {"icMuAGNUwG3qooMsLkIelsXOgqR", "wZwGdqwzUfLFhHeDnVqZXfrekI2t19Nm", "6NjHclQwJEhKen4shQzzT38fKShvFJl3", "cwvHChui6ScrilPVLNLxDwwq1RZibmTM", "KGSyfhH5I6lVnEy0NkdKQy5Ija", "JgLMaajFBM7mBqcCk", "W9ygPHkeZ", ""};
    public final 4J A00;
    public final 4R A01;

    public C0295jh(4R r2) {
        this.A01 = r2;
        this.A00 = new 4J();
    }

    public /* synthetic */ C0295jh(4R r1, KT kt) {
        this(r1);
    }

    private GN A00(4J r10, long scrValue, long scrTimeUs) {
        int iA09 = -1;
        int iA010 = -1;
        long j = -9223372036854775807L;
        while (r10.A07() >= 4) {
            if (C0294jg.A00(r10.A0l(), r10.A09()) != 442) {
                r10.A0g(1);
            } else {
                r10.A0g(4);
                long jA06 = KU.A06(r10);
                if (jA06 != -9223372036854775807L) {
                    long jA07 = this.A01.A06(jA06);
                    if (jA07 > scrValue) {
                        if (j == -9223372036854775807L) {
                            return GN.A04(jA07, scrTimeUs);
                        }
                        return GN.A03(((long) iA09) + scrTimeUs);
                    }
                    int startOfLastPacketPosition = A02[1].charAt(26);
                    if (startOfLastPacketPosition == 113) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A02;
                    strArr[3] = "JRu5yfiOOmZm3e1j9KGmxzziCqUEhgmX";
                    strArr[2] = "rPvZuTIICj36zhJU166yjphfEhohU7nm";
                    long lastScrTimeUsInRange = 100000 + jA07;
                    if (lastScrTimeUsInRange > scrValue) {
                        return GN.A03(((long) r10.A09()) + scrTimeUs);
                    }
                    j = jA07;
                    iA09 = r10.A09();
                }
                A01(r10);
                iA010 = r10.A09();
            }
        }
        if (j != -9223372036854775807L) {
            return GN.A05(j, ((long) iA010) + scrTimeUs);
        }
        return GN.A03;
    }

    public static void A01(4J r5) {
        int systemHeaderLength = r5.A0A();
        if (r5.A07() < 10) {
            r5.A0f(systemHeaderLength);
            return;
        }
        r5.A0g(9);
        int limit = r5.A0I();
        int packStuffingLength = limit & 7;
        int limit2 = r5.A07();
        if (limit2 < packStuffingLength) {
            r5.A0f(systemHeaderLength);
            return;
        }
        r5.A0g(packStuffingLength);
        int limit3 = r5.A07();
        if (limit3 < 4) {
            r5.A0f(systemHeaderLength);
            return;
        }
        byte[] bArrA0l = r5.A0l();
        int limit4 = r5.A09();
        if (C0294jg.A00(bArrA0l, limit4) == 443) {
            r5.A0g(4);
            int packStuffingLength2 = r5.A0M();
            int limit5 = r5.A07();
            if (limit5 < packStuffingLength2) {
                r5.A0f(systemHeaderLength);
                return;
            }
            r5.A0g(packStuffingLength2);
        }
        while (limit >= 4) {
            byte[] bArrA0l2 = r5.A0l();
            int limit6 = r5.A09();
            int packStuffingLength3 = C0294jg.A00(bArrA0l2, limit6);
            if (packStuffingLength3 == 442 || packStuffingLength3 == 441 || (packStuffingLength3 >>> 8) != 1) {
                return;
            }
            r5.A0g(4);
            if (r5.A07() < 2) {
                r5.A0f(systemHeaderLength);
                return;
            }
            int nextStartCode = r5.A0M();
            int packStuffingLength4 = r5.A0A();
            int limit7 = r5.A09();
            r5.A0f(Math.min(packStuffingLength4, limit7 + nextStartCode));
        }
    }

    public final void AFA() {
        this.A00.A0i(4a.A07);
    }

    public final GN AIC(lN lNVar, long j) throws IOException {
        long jA8f = lNVar.A8f();
        int iMin = (int) Math.min(20000L, lNVar.A8G() - jA8f);
        this.A00.A0d(iMin);
        lNVar.AG9(this.A00.A0l(), 0, iMin);
        return A00(this.A00, j, jA8f);
    }
}
