package com.facebook.video.heroplayer.exocustom;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.facebook.ads.redexgen.X.J7;
import com.facebook.ads.redexgen.X.ia;
import com.facebook.ads.redexgen.X.k5;
import com.facebook.ads.redexgen.X.kM;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C00120m extends AbstractC01897k {
    public static byte[] A07;
    public static String[] A08 = {"1x7tMScy3OwIpxpoM6szN", "Vc9HgGpBlB6xOFpUGzWjKY6X9B2Kx", "Pa2y8LS5d14E5c2iioTa3o6alel444yu", "nvl8EzHImhNd4skDgpAF61hzJTcSqLGr", "i0VKuTBNrkqino8Xl71fJI1fPr2JZBLb", "b0kCsBlNmzlDPYQHWIClkO446cJaLVwv", "T6LNoF", "e0xJgOhUsx7"};
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final C4J A04;
    public final String A05;
    public final boolean A06;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A08;
            if (strArr[5].charAt(1) != strArr[4].charAt(1)) {
                throw new RuntimeException();
            }
            A08[7] = "yGrIv6QCmXhG";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 85);
            i4++;
        }
    }

    public static void A02() {
        A07 = new byte[]{-36, -45, -15, -16, -45, 24, 33, 23, -45, -37, -21, -30, 54, 49, -30, 37, 55, 39, 22, 39, 58, 54, -16, 46, 39, 48, 41, 54, 42, -22, -21, -30, -22, -51, -46, 19, 49, 56, 57, 60, 51, 56, 49, -22, 61, 62, 67, 54, -22, 65, 51, 62, 50, -22, 61, 62, 43, 60, 62, -22, -14, -48, -30, -17, -26, -29, 20, 50, 53, 46, 35, 33, 52, 41, 46, 39, -32, 51, 52, 57, 44, -32, 37, 46, 36, -32, -24, 25, 61, -8, 44, 9, 42, 40, 52, 41, 42, 55, -48, -23, -32, -13, -21, -32, -34, -17, -32, -33, -101, -18, -16, -35, -17, -28, -17, -25, -32, -101, -31, -22, -19, -24, -36, -17, -87, 15, -3, 10, 15, -55, 15, 1, 14, 5, 2, -31, -45, -32, -41, -44};
    }

    static {
        A02();
    }

    public C00120m(List<byte[]> list) {
        super(A00(87, 11, 112));
        this.A04 = new C4J();
        int size = list.size();
        String strA00 = A00(125, 10, 71);
        if (size == 1 && (list.get(0).length == 48 || list.get(0).length == 53)) {
            byte[] bArr = list.get(0);
            this.A03 = bArr[24];
            this.A02 = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            this.A05 = A00(61, 5, 40).equals(AbstractC01014a.A0r(bArr, 43, bArr.length - 43)) ? A00(135, 5, 25) : strA00;
            this.A01 = bArr[25] * 20;
            this.A06 = (bArr[0] & 32) != 0;
            if (this.A06) {
                int requestedVerticalPlacement = ((bArr[10] & 255) << 8) | (bArr[11] & 255);
                this.A00 = AbstractC01014a.A00(requestedVerticalPlacement / this.A01, 0.0f, 0.95f);
                return;
            } else {
                this.A00 = 0.85f;
                return;
            }
        }
        this.A03 = 0;
        this.A02 = -1;
        this.A05 = strA00;
        this.A06 = false;
        this.A00 = 0.85f;
        this.A01 = -1;
    }

    public static String A01(C4J c4j) throws kM {
        A07(c4j.A07() >= 2);
        int bomSize = c4j.A0M();
        if (bomSize == 0) {
            return A00(0, 0, 4);
        }
        int iA09 = c4j.A09();
        Charset charsetA0Z = c4j.A0Z();
        int textLength = c4j.A09();
        int bomSize2 = bomSize - (textLength - iA09);
        if (charsetA0Z == null) {
            charsetA0Z = ia.A06;
        }
        return c4j.A0X(bomSize2, charsetA0Z);
    }

    public static void A03(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int colorArgb = i5 | 33;
            spannableStringBuilder.setSpan(new ForegroundColorSpan(((i & 255) << 24) | (i >>> 8)), i3, i4, colorArgb);
        }
    }

    public static void A04(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            int i7 = i & 1;
            String[] strArr = A08;
            String str = strArr[5];
            String str2 = strArr[4];
            int iCharAt = str.charAt(1);
            int flags = str2.charAt(1);
            if (iCharAt != flags) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[0] = "CK5gR0nAI76s8EUE0bHGc";
            strArr2[6] = "a3HU5o";
            boolean z = i7 != 0;
            int flags2 = i & 2;
            boolean z2 = flags2 != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            int flags3 = i & 4;
            boolean z3 = flags3 != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (!z3 && !z && !z2) {
                spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
            }
        }
    }

    public static void A05(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        if (str != A00(125, 10, 71)) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, 16711713);
        }
    }

    private void A06(C4J c4j, SpannableStringBuilder spannableStringBuilder) throws kM {
        A07(c4j.A07() >= 12);
        int fontFace = c4j.A0M();
        int iA0M = c4j.A0M();
        c4j.A0g(2);
        int iA0I = c4j.A0I();
        c4j.A0g(1);
        int iA0C = c4j.A0C();
        int length = spannableStringBuilder.length();
        String strA00 = A00(33, 2, 79);
        String strA01 = A00(87, 11, 112);
        if (iA0M > length) {
            StringBuilder sbAppend = new StringBuilder().append(A00(66, 21, 107)).append(iA0M).append(A00(10, 23, 109));
            int start = spannableStringBuilder.length();
            AnonymousClass44.A07(strA01, sbAppend.append(start).append(strA00).toString());
            iA0M = spannableStringBuilder.length();
        }
        if (fontFace < iA0M) {
            A04(spannableStringBuilder, iA0I, this.A03, fontFace, iA0M, 0);
            A03(spannableStringBuilder, iA0C, this.A02, fontFace, iA0M, 0);
        } else {
            AnonymousClass44.A07(strA01, A00(35, 26, 117) + fontFace + A00(0, 10, 94) + iA0M + strA00);
        }
    }

    public static void A07(boolean z) throws kM {
        if (z) {
        } else {
            throw new kM(A00(98, 27, 38));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:26:0x00cb */
    /* JADX WARN: Code duplicated, block: B:30:0x00ef */
    /* JADX WARN: Code duplicated, block: B:33:0x0102 */
    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01897k
    public final J7 A0g(byte[] bArr, int i, boolean z) throws kM {
        C4J c4j;
        String str;
        String cueTextString;
        this.A04.A0j(bArr, i);
        String strA01 = A01(this.A04);
        if (strA01.isEmpty()) {
            return k5.A02;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strA01);
        A04(spannableStringBuilder, this.A03, 0, 0, spannableStringBuilder.length(), 16711680);
        A03(spannableStringBuilder, this.A02, -1, 0, spannableStringBuilder.length(), 16711680);
        A05(spannableStringBuilder, this.A05, 0, spannableStringBuilder.length());
        float fA00 = this.A00;
        while (this.A04.A07() >= 8) {
            int atomSize = this.A04.A09();
            int iA0C = this.A04.A0C();
            int iA0C2 = this.A04.A0C();
            boolean z2 = true;
            if (iA0C2 == 1937013100) {
                int iA07 = this.A04.A07();
                String[] strArr = A08;
                String str2 = strArr[0];
                String cueTextString2 = strArr[6];
                if (str2.length() == cueTextString2.length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A08;
                strArr2[0] = "Z2UJzHF8zneH9ag5NgWte";
                strArr2[6] = "yNPyx5";
                A07(iA07 >= 2);
                int position = this.A04.A0M();
                for (int i2 = 0; i2 < position; i2++) {
                    A06(this.A04, spannableStringBuilder);
                }
            } else if (iA0C2 == 1952608120) {
                boolean z3 = this.A06;
                String cueTextString3 = A08[1];
                if (cueTextString3.length() == 29) {
                    A08[1] = "paw5WSKbqYtpnsyQNjpQb8Noh3AWg";
                    if (z3) {
                        c4j = this.A04;
                        String[] strArr3 = A08;
                        str = strArr3[2];
                        cueTextString = strArr3[3];
                        if (str.length() != cueTextString.length()) {
                            String[] strArr4 = A08;
                            strArr4[0] = "wTXVya3nfhs0Hhsed0pql";
                            strArr4[6] = "bT1NwA";
                            if (c4j.A07() < 2) {
                                z2 = false;
                            }
                        } else if (c4j.A07() < 2) {
                            z2 = false;
                        }
                        A07(z2);
                        fA00 = AbstractC01014a.A00(this.A04.A0M() / this.A01, 0.0f, 0.95f);
                    }
                } else if (z3) {
                    c4j = this.A04;
                    String[] strArr5 = A08;
                    str = strArr5[2];
                    cueTextString = strArr5[3];
                    if (str.length() != cueTextString.length()) {
                        String[] strArr6 = A08;
                        strArr6[0] = "wTXVya3nfhs0Hhsed0pql";
                        strArr6[6] = "bT1NwA";
                        if (c4j.A07() < 2) {
                            z2 = false;
                        }
                    } else if (c4j.A07() < 2) {
                        z2 = false;
                    }
                    A07(z2);
                    fA00 = AbstractC01014a.A00(this.A04.A0M() / this.A01, 0.0f, 0.95f);
                }
            }
            this.A04.A0f(atomSize + iA0C);
        }
        return new k5(new C3C().A0G(spannableStringBuilder).A07(fA00, 0).A09(0).A0H());
    }
}
