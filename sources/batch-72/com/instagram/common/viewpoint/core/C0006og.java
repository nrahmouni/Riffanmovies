package com.instagram.common.viewpoint.core;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.2U;
import com.facebook.ads.redexgen.X.2V;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.BX;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.og, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0006og implements 1S {
    public final Uri A00;
    public final Uri A01;
    public final Bundle A02;
    public final oU A03;
    public final oU A04;
    public final Boolean A05;
    public final CharSequence A06;
    public final CharSequence A07;
    public final CharSequence A08;
    public final CharSequence A09;
    public final CharSequence A0A;
    public final CharSequence A0B;
    public final CharSequence A0C;
    public final CharSequence A0D;
    public final CharSequence A0E;
    public final CharSequence A0F;
    public final CharSequence A0G;
    public final CharSequence A0H;
    public final CharSequence A0I;
    public final Integer A0J;
    public final Integer A0K;
    public final Integer A0L;
    public final Integer A0M;
    public final Integer A0N;
    public final Integer A0O;
    public final Integer A0P;
    public final Integer A0Q;
    public final Integer A0R;
    public final Integer A0S;
    public final Integer A0T;
    public final Integer A0U;

    @Deprecated
    public final Integer A0V;
    public final byte[] A0W;
    public static String[] A0X = {"zubbJHIGN62aQpEy91CnZekmJL7fZhcj", "Tf6Wii3TFEDBDD0h8UvX5qaY8eXSzTkW", "PzB8ZoZFbpUrc7pgJ0ghLttm", "08PAkH52X5piiuzTKugWbIZJ7g2fzjWB", "K8DhncAAf645aMURmZckD", "VnMvQYKg2m3XsU3GlEglt4TQFPWPFThI", "CnA0hK2Gvuh", "oHxylVIJyzccCX3kgnuGG4BXvpn"};
    public static final C0006og A0Z = new 2V().A11();
    public static final 1R<C0006og> A0Y = new 1R() { // from class: com.facebook.ads.redexgen.X.oh
        public final 1S A6X(Bundle bundle) {
            return C0006og.A00(bundle);
        }
    };

    public C0006og(2V r2) {
        this.A0H = 2V.A06(r2);
        this.A08 = 2V.A07(r2);
        this.A07 = 2V.A0C(r2);
        this.A06 = 2V.A0F(r2);
        this.A0D = 2V.A0G(r2);
        this.A0G = 2V.A0H(r2);
        this.A0C = 2V.A0I(r2);
        this.A01 = 2V.A01(r2);
        this.A04 = 2V.A04(r2);
        this.A03 = 2V.A03(r2);
        this.A0W = 2V.A0V(r2);
        this.A0J = 2V.A0J(r2);
        this.A00 = 2V.A00(r2);
        this.A0U = 2V.A0K(r2);
        this.A0T = 2V.A0L(r2);
        this.A0L = 2V.A0M(r2);
        this.A05 = 2V.A05(r2);
        this.A0V = 2V.A0N(r2);
        this.A0O = 2V.A0N(r2);
        this.A0N = 2V.A0O(r2);
        this.A0M = 2V.A0P(r2);
        this.A0R = 2V.A0Q(r2);
        this.A0Q = 2V.A0R(r2);
        this.A0P = 2V.A0S(r2);
        this.A0I = 2V.A08(r2);
        this.A0A = 2V.A09(r2);
        this.A0B = 2V.A0A(r2);
        this.A0K = 2V.A0T(r2);
        this.A0S = 2V.A0U(r2);
        this.A0E = 2V.A0B(r2);
        this.A09 = 2V.A0D(r2);
        this.A0F = 2V.A0E(r2);
        this.A02 = 2V.A02(r2);
    }

    public /* synthetic */ C0006og(2V r1, 2U r2) {
        this(r1);
    }

    public static C0006og A00(Bundle bundle) {
        Integer numValueOf;
        Bundle fieldBundle;
        Bundle fieldBundle2;
        2V r2 = new 2V();
        2V r4 = r2.A0n(bundle.getCharSequence(A02(0))).A0e(bundle.getCharSequence(A02(1))).A0d(bundle.getCharSequence(A02(2))).A0c(bundle.getCharSequence(A02(3))).A0j(bundle.getCharSequence(A02(4))).A0m(bundle.getCharSequence(A02(5))).A0i(bundle.getCharSequence(A02(6))).A0X((Uri) bundle.getParcelable(A02(7)));
        byte[] byteArray = bundle.getByteArray(A02(10));
        if (bundle.containsKey(A02(29))) {
            numValueOf = Integer.valueOf(bundle.getInt(A02(29)));
        } else {
            numValueOf = null;
        }
        r4.A10(byteArray, numValueOf).A0W((Uri) bundle.getParcelable(A02(11))).A0o(bundle.getCharSequence(A02(22))).A0g(bundle.getCharSequence(A02(23))).A0h(bundle.getCharSequence(A02(24))).A0k(bundle.getCharSequence(A02(27))).A0f(bundle.getCharSequence(A02(28))).A0l(bundle.getCharSequence(A02(30))).A0Y(bundle.getBundle(A02(1000)));
        if (bundle.containsKey(A02(8)) && (fieldBundle2 = bundle.getBundle(A02(8))) != null) {
            r2.A0a((oU) oU.A03.A6X(fieldBundle2));
        }
        if (bundle.containsKey(A02(9)) && (fieldBundle = bundle.getBundle(A02(9))) != null) {
            r2.A0Z((oU) oU.A03.A6X(fieldBundle));
        }
        if (bundle.containsKey(A02(12))) {
            r2.A0z(Integer.valueOf(bundle.getInt(A02(12))));
        }
        if (bundle.containsKey(A02(13))) {
            r2.A0y(Integer.valueOf(bundle.getInt(A02(13))));
        }
        if (bundle.containsKey(A02(14))) {
            r2.A0q(Integer.valueOf(bundle.getInt(A02(14))));
        }
        if (bundle.containsKey(A02(15))) {
            r2.A0b(Boolean.valueOf(bundle.getBoolean(A02(15))));
        }
        if (bundle.containsKey(A02(16))) {
            r2.A0t(Integer.valueOf(bundle.getInt(A02(16))));
        }
        if (bundle.containsKey(A02(17))) {
            r2.A0s(Integer.valueOf(bundle.getInt(A02(17))));
        }
        if (bundle.containsKey(A02(18))) {
            r2.A0r(Integer.valueOf(bundle.getInt(A02(18))));
        }
        if (bundle.containsKey(A02(19))) {
            r2.A0w(Integer.valueOf(bundle.getInt(A02(19))));
        }
        if (bundle.containsKey(A02(20))) {
            r2.A0v(Integer.valueOf(bundle.getInt(A02(20))));
        }
        if (bundle.containsKey(A02(21))) {
            r2.A0u(Integer.valueOf(bundle.getInt(A02(21))));
        }
        if (bundle.containsKey(A02(25))) {
            r2.A0p(Integer.valueOf(bundle.getInt(A02(25))));
        }
        if (bundle.containsKey(A02(26))) {
            r2.A0x(Integer.valueOf(bundle.getInt(A02(26))));
        }
        return r2.A11();
    }

    public static String A02(int i) {
        return Integer.toString(i, 36);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:50:0x00fd */
    /* JADX WARN: Code duplicated, block: B:52:0x0105 */
    /* JADX WARN: Code duplicated, block: B:54:0x010f */
    /* JADX WARN: Code duplicated, block: B:79:0x0188 */
    public final boolean equals(Object obj) {
        Integer num;
        String[] strArr;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0006og c0006og = (C0006og) obj;
        if (4a.A1E(this.A0H, c0006og.A0H) && 4a.A1E(this.A08, c0006og.A08) && 4a.A1E(this.A07, c0006og.A07) && 4a.A1E(this.A06, c0006og.A06) && 4a.A1E(this.A0D, c0006og.A0D) && 4a.A1E(this.A0G, c0006og.A0G) && 4a.A1E(this.A0C, c0006og.A0C) && 4a.A1E(this.A01, c0006og.A01) && 4a.A1E(this.A04, c0006og.A04) && 4a.A1E(this.A03, c0006og.A03)) {
            byte[] bArr = this.A0W;
            if (A0X[7].length() == 26) {
                throw new RuntimeException();
            }
            A0X[7] = "M3w6qihAe";
            if (Arrays.equals(bArr, c0006og.A0W) && 4a.A1E(this.A0J, c0006og.A0J) && 4a.A1E(this.A00, c0006og.A00)) {
                boolean zA1E = 4a.A1E(this.A0U, c0006og.A0U);
                if (A0X[1].charAt(3) != 'C') {
                    A0X[1] = "sGLE1KFsO49Fm5sc1i2fDCDxvKajbosH";
                    if (zA1E) {
                        if (4a.A1E(this.A0T, c0006og.A0T) && 4a.A1E(this.A0L, c0006og.A0L) && 4a.A1E(this.A05, c0006og.A05)) {
                            num = this.A0O;
                            strArr = A0X;
                            if (strArr[5].charAt(18) != strArr[3].charAt(18)) {
                                if (4a.A1E(num, c0006og.A0O)) {
                                    if (!4a.A1E(this.A0N, c0006og.A0N) && 4a.A1E(this.A0M, c0006og.A0M) && 4a.A1E(this.A0R, c0006og.A0R) && 4a.A1E(this.A0Q, c0006og.A0Q) && 4a.A1E(this.A0P, c0006og.A0P) && 4a.A1E(this.A0I, c0006og.A0I) && 4a.A1E(this.A0A, c0006og.A0A) && 4a.A1E(this.A0B, c0006og.A0B) && 4a.A1E(this.A0K, c0006og.A0K) && 4a.A1E(this.A0S, c0006og.A0S) && 4a.A1E(this.A0E, c0006og.A0E) && 4a.A1E(this.A09, c0006og.A09) && 4a.A1E(this.A0F, c0006og.A0F)) {
                                        return true;
                                    }
                                }
                            } else {
                                A0X[1] = "FzzazV5V7n9nSTJyboWGAvjneHgdA0Tq";
                                if (4a.A1E(num, c0006og.A0O)) {
                                    if (!4a.A1E(this.A0N, c0006og.A0N)) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    String[] strArr2 = A0X;
                    strArr2[5] = "7vhYmT0vu97iLL1XFRgpkTAhMizvZPwW";
                    strArr2[3] = "Q2QItTO3MMpvxLwffhgMDG758PSZ9Zd3";
                    if (zA1E) {
                        if (4a.A1E(this.A0T, c0006og.A0T)) {
                            num = this.A0O;
                            strArr = A0X;
                            if (strArr[5].charAt(18) != strArr[3].charAt(18)) {
                                if (4a.A1E(num, c0006og.A0O)) {
                                    if (!4a.A1E(this.A0N, c0006og.A0N)) {
                                    }
                                }
                            } else {
                                A0X[1] = "FzzazV5V7n9nSTJyboWGAvjneHgdA0Tq";
                                if (4a.A1E(num, c0006og.A0O)) {
                                    if (!4a.A1E(this.A0N, c0006og.A0N)) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return BX.A00(new Object[]{this.A0H, this.A08, this.A07, this.A06, this.A0D, this.A0G, this.A0C, this.A01, this.A04, this.A03, Integer.valueOf(Arrays.hashCode(this.A0W)), this.A0J, this.A00, this.A0U, this.A0T, this.A0L, this.A05, this.A0O, this.A0N, this.A0M, this.A0R, this.A0Q, this.A0P, this.A0I, this.A0A, this.A0B, this.A0K, this.A0S, this.A0E, this.A09, this.A0F});
    }
}
