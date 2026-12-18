package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.1h;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.76;
import com.facebook.ads.redexgen.X.92;
import com.facebook.ads.redexgen.X.93;
import com.facebook.ads.redexgen.X.Am;
import com.facebook.ads.redexgen.X.E5;
import com.facebook.ads.redexgen.X.E6;
import com.facebook.ads.redexgen.X.E7;
import com.facebook.ads.redexgen.X.oA;
import com.facebook.ads.redexgen.X.oH;
import com.facebook.ads.redexgen.X.oV;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0341lk extends E5<C0341lk> {
    public static String[] A0H = {"VuHjt8oOpq8N7C214wGoSA1AvoAEOrJ7", "uFvhlxS5lUy9ksGg6O4Xt3y9x", "z2gekC5V6p56SAeTbAO0jRL35", "AJl44cd0wjf7yp80NhOEfrZac9uQkeAm", "fvb2kSFN69PWkoJ4Ln26XpHSuOzso8Xv", "xYIwGH1EqCgaa9qjZOqbWgZcWwFFG4Ev", "iW7gA0b6LPVcA0KpSRoleRmfzjbkINez", "mxsnKoNumrVzSuMZZmY48wO5LDc3OokM"};
    public final int A00;
    public final int A01;
    public final int A02;

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public final int A03;

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final 93 A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public C0341lk(int i, oH oHVar, int i2, 93 r13, int i3, String str, int i4, boolean z) {
        int requiredAdaptiveSupport;
        super(i, oHVar, i2);
        this.A09 = r13;
        if (r13.A07) {
            requiredAdaptiveSupport = 24;
        } else {
            requiredAdaptiveSupport = 16;
        }
        this.A0A = r13.A06 && (i4 & requiredAdaptiveSupport) != 0;
        this.A0C = z && (((E5) this).A02.A0L == -1 || ((E5) this).A02.A0L <= ((oA) r13).A06) && ((((E5) this).A02.A0A == -1 || ((E5) this).A02.A0A <= ((oA) r13).A05) && ((((E5) this).A02.A01 == -1.0f || ((E5) this).A02.A01 <= ((float) ((oA) r13).A04)) && (((E5) this).A02.A05 == -1 || ((E5) this).A02.A05 <= ((oA) r13).A03)));
        this.A0D = z && (((E5) this).A02.A0L == -1 || ((E5) this).A02.A0L >= ((oA) r13).A0A) && ((((E5) this).A02.A0A == -1 || ((E5) this).A02.A0A >= ((oA) r13).A09) && ((((E5) this).A02.A01 == -1.0f || ((E5) this).A02.A01 >= ((float) ((oA) r13).A08)) && (((E5) this).A02.A05 == -1 || ((E5) this).A02.A05 >= ((oA) r13).A07)));
        this.A0E = 92.A0S(i3, false);
        int bestLanguageIndex = 0;
        int i5 = Integer.MAX_VALUE;
        for (int i6 = 0; i6 < ((oA) r13).A0L.size(); i6++) {
            int iA02 = 92.A02(((E5) this).A02, (String) ((oA) r13).A0L.get(i6), false);
            if (iA02 > 0) {
                i5 = i6;
                bestLanguageIndex = iA02;
                break;
            }
        }
        this.A03 = i5;
        this.A04 = bestLanguageIndex;
        this.A00 = ((E5) this).A02.A05;
        this.A02 = ((E5) this).A02.A06();
        this.A06 = 92.A01(((E5) this).A02.A0E, ((oA) r13).A0D);
        this.A0B = ((E5) this).A02.A0E == 0 || (((E5) this).A02.A0E & 1) != 0;
        this.A07 = 92.A02(((E5) this).A02, str, 92.A0K(str) == null);
        int i7 = Integer.MAX_VALUE;
        for (int i8 = 0; i8 < ((oA) r13).A0M.size(); i8++) {
            if (((E5) this).A02.A0W != null && ((E5) this).A02.A0W.equals(((oA) r13).A0M.get(i8))) {
                i7 = i8;
                break;
            }
        }
        this.A05 = i7;
        this.A0G = 76.A02(i3) == 128;
        this.A0F = 76.A04(i3) == 64;
        this.A01 = 92.A08(((E5) this).A02.A0W);
        this.A08 = A00(i3, requiredAdaptiveSupport);
    }

    private int A00(int i, int i2) {
        if ((((E5) this).A02.A0E & 16384) != 0 || !92.A0S(i, this.A09.A0B)) {
            return 0;
        }
        if (!this.A0C && !this.A09.A0C) {
            return 0;
        }
        if (92.A0S(i, false) && this.A0D && this.A0C && ((E5) this).A02.A05 != -1 && !((oA) this.A09).A0N && !((oA) this.A09).A0O && (i & i2) != 0) {
            return 2;
        }
        return 1;
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public static int A01(C0341lk c0341lk, C0341lk c0341lk2) {
        m4 m4VarA09 = m4.A01().A09(c0341lk.A0E, c0341lk2.A0E).A08(Integer.valueOf(c0341lk.A03), Integer.valueOf(c0341lk2.A03), oV.A03().A06()).A06(c0341lk.A04, c0341lk2.A04).A06(c0341lk.A06, c0341lk2.A06).A09(c0341lk.A0B, c0341lk2.A0B).A06(c0341lk.A07, c0341lk2.A07).A09(c0341lk.A0C, c0341lk2.A0C).A09(c0341lk.A0D, c0341lk2.A0D).A08(Integer.valueOf(c0341lk.A05), Integer.valueOf(c0341lk2.A05), oV.A03().A06()).A09(c0341lk.A0G, c0341lk2.A0G).A09(c0341lk.A0F, c0341lk2.A0F);
        if (c0341lk.A0G && c0341lk.A0F) {
            int i = c0341lk.A01;
            int i2 = c0341lk2.A01;
            if (A0H[4].charAt(7) == 'c') {
                throw new RuntimeException();
            }
            A0H[4] = "L7q4oO3o2NLjefqLZehpujqtxzeKbA5O";
            m4VarA09 = m4VarA09.A06(i, i2);
        }
        int iA05 = m4VarA09.A05();
        if (A0H[7].charAt(14) != 'M') {
            return iA05;
        }
        A0H[0] = "TVm4CsN40i91TfwfawYUT3UYECpWhhhJ";
        return iA05;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.oV != com.google.common.collect.Ordering<java.lang.Integer> */
    public static int A02(C0341lk c0341lk, C0341lk c0341lk2) {
        oV oVVarA06;
        if (c0341lk.A0C && c0341lk.A0E) {
            oVVarA06 = 92.A0H();
        } else {
            oVVarA06 = 92.A0H().A06();
        }
        m4 m4VarA01 = m4.A01();
        Integer numValueOf = Integer.valueOf(c0341lk.A00);
        Integer numValueOf2 = Integer.valueOf(c0341lk2.A00);
        boolean z = ((oA) c0341lk.A09).A0O;
        String[] strArr = A0H;
        if (strArr[6].charAt(5) == strArr[5].charAt(5)) {
            throw new RuntimeException();
        }
        A0H[4] = "07GlML0JAKsk4TXVd5GQtUxHkz6E2kCF";
        return m4VarA01.A08(numValueOf, numValueOf2, z ? 92.A0H().A06() : 92.A0I()).A08(Integer.valueOf(c0341lk.A02), Integer.valueOf(c0341lk2.A02), oVVarA06).A08(Integer.valueOf(c0341lk.A00), Integer.valueOf(c0341lk2.A00), oVVarA06).A05();
    }

    public static int A05(List<C0341lk> list, List<C0341lk> list2) {
        return m4.A01().A08((C0341lk) Collections.max(list, new E6()), (C0341lk) Collections.max(list2, new E6()), new E6()).A06(list.size(), list2.size()).A08((C0341lk) Collections.max(list, new E7()), (C0341lk) Collections.max(list2, new E7()), new E7()).A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.1h != com.google.common.collect.ImmutableList$Builder<com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$VideoTrackInfo> */
    public static Am<C0341lk> A06(int pixelCount, oH oHVar, 93 r16, int[] iArr, String str, int i) {
        int iA04 = 92.A04(oHVar, ((oA) r16).A0F, ((oA) r16).A0E, ((oA) r16).A0Q);
        1h r3 = Am.A01();
        int i2 = 0;
        while (true) {
            int i3 = oHVar.A01;
            String[] strArr = A0H;
            if (strArr[1].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0H;
            strArr2[6] = "2BgCu4KRvJ20zb7ljNDccj45OL5WeAVY";
            strArr2[5] = "2mW0v3SSZTDHEKi4uYotr9FneqRXRzcE";
            if (i2 < i3) {
                int iA06 = oHVar.A08(i2).A06();
                r3.A04(new C0341lk(pixelCount, oHVar, i2, r16, iArr[i2], str, i, iA04 == Integer.MAX_VALUE || (iA06 != -1 && iA06 <= iA04)));
                i2++;
            } else {
                return r3.A05();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A07, reason: from bridge method before code generation */
    public final boolean A09(C0341lk c0341lk) {
        if (this.A0A || 4a.A1E(((E5) this).A02.A0W, ((E5) c0341lk).A02.A0W)) {
            if (!this.A09.A05) {
                if (this.A0G == c0341lk.A0G) {
                    boolean z = this.A0F;
                    if (A0H[7].charAt(14) != 'M') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A0H;
                    strArr[1] = "O482IHGDjbokfcz29RQKjL9l7";
                    strArr[2] = "cI8rqKrS6U71hTMAagWNF9taj";
                    if (z == c0341lk.A0F) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int A08() {
        return this.A08;
    }
}
