package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.J7;
import com.facebook.ads.redexgen.X.JT;
import com.facebook.ads.redexgen.X.k9;
import com.facebook.ads.redexgen.X.kM;
import com.facebook.ads.redexgen.X.o2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0q, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C00150q extends AbstractC01897k {
    public static byte[] A04;
    public static String[] A05 = {"76NlL2uX7lwdFYW1QMx5a8yy6e1HTIfb", "PPHM0li7JhLOVOPCGl5v88MgokGKQYEj", "LiwvhCZeMt7eMvNF2Pj8LYB8xSxq2ldh", "dFyDCM0ueCIxVfSox0aflDZ7gvAI841l", "LzKPlW0IyQE1s7YXIJw5EfFPQg4N9HTr", "CSOqnRNK1RYkqInl5L0si0E", "7S3a0phqj2SDINZS1RTIUWP", "6mBJEewaGVYJqmHVNKA"};
    public Inflater A00;
    public final C4J A01;
    public final C4J A02;
    public final JT A03;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A05[2].charAt(24) != 'x') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[6] = "onjCODWUldEJohp5LCZVLSR";
            strArr[5] = "Jw3HdCuNfu1JKaBA98S5ZsK";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 74);
            i4++;
        }
    }

    public static void A02() {
        A04 = new byte[]{-79, -56, -44, -91, -58, -60, -48, -59, -58, -45};
    }

    static {
        A02();
    }

    public C00150q() {
        super(A01(0, 10, 23));
        this.A01 = new C4J();
        this.A02 = new C4J();
        this.A03 = new JT();
    }

    public static o2 A00(C4J c4j, JT jt) {
        int limit = c4j.A0A();
        int nextSectionPosition = c4j.A0I();
        int sectionLength = c4j.A0M();
        int sectionType = c4j.A09() + sectionLength;
        if (sectionType > limit) {
            c4j.A0f(limit);
            return null;
        }
        o2 o2VarA06 = null;
        switch (nextSectionPosition) {
            case 20:
                JT.A03(jt, c4j, sectionLength);
                break;
            case 21:
                JT.A04(jt, c4j, sectionLength);
                break;
            case 22:
                JT.A05(jt, c4j, sectionLength);
                break;
            case 128:
                o2VarA06 = jt.A06();
                jt.A07();
                break;
        }
        c4j.A0f(sectionType);
        return o2VarA06;
    }

    private void A03(C4J c4j) {
        if (c4j.A07() > 0 && c4j.A0B() == 120) {
            if (this.A00 == null) {
                this.A00 = new Inflater();
            }
            C4J c4j2 = this.A02;
            Inflater inflater = this.A00;
            if (A05[3].charAt(5) != 'M') {
                throw new RuntimeException();
            }
            A05[2] = "qzpsP6hj6GdiA1o5yIc6icGGxX8HbfHZ";
            if (AbstractC01014a.A1D(c4j, c4j2, inflater)) {
                c4j.A0j(this.A02.A0l(), this.A02.A0A());
            }
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01897k
    public final J7 A0g(byte[] bArr, int i, boolean z) throws kM {
        this.A01.A0j(bArr, i);
        A03(this.A01);
        this.A03.A07();
        ArrayList arrayList = new ArrayList();
        while (true) {
            int iA07 = this.A01.A07();
            if (A05[7].length() != 19) {
                throw new RuntimeException();
            }
            A05[7] = "qQU5NmoFNSXVl5etyHU";
            if (iA07 >= 3) {
                o2 o2VarA00 = A00(this.A01, this.A03);
                if (o2VarA00 != null) {
                    arrayList.add(o2VarA00);
                }
            } else {
                return new k9(Collections.unmodifiableList(arrayList));
            }
        }
    }
}
