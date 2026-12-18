package com.instagram.common.viewpoint.core;

import android.os.Bundle;
import com.facebook.ads.androidx.media3.common.ColorInfo;
import com.facebook.ads.androidx.media3.common.DrmInitData;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.2C;
import com.facebook.ads.redexgen.X.2D;
import com.facebook.ads.redexgen.X.3S;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.i2;
import com.facebook.ads.redexgen.X.i5;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.or, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0016or implements 1S {
    public static byte[] A0Z;
    public static String[] A0a = {"V6MXy8T8VWr2uYzGQHXNST8x6mkuL2zq", "NPPhtSRrwFXlj8s5Lf5pJApSSy7nWvZn", "Zwnng2X5IOM1TKGeykh69gCIqoxpb9rN", "EKOvtoarjvrGIuXcg3PsyJc7", "ZiMxAAQ9qCUD5Rc2p4Bdqy2u", "SqcuONG3eBJEqSGEKSqUXXYdrjOnl4qF", "9lDPTqOcDpJIt3QmxvZawHsHRg6Gfk5X", "1hwbvE9Xb2ACzfbNO0itJVr"};
    public static final 1R<C0016or> A0b;
    public static final C0016or A0c;
    public static final String A0d;
    public static final String A0e;
    public static final String A0f;
    public static final String A0g;
    public static final String A0h;
    public static final String A0i;
    public static final String A0j;
    public static final String A0k;
    public static final String A0l;
    public static final String A0m;
    public static final String A0n;
    public static final String A0o;
    public static final String A0p;
    public static final String A0q;
    public static final String A0r;
    public static final String A0s;
    public static final String A0t;
    public static final String A0u;
    public static final String A0v;
    public static final String A0w;
    public static final String A0x;
    public static final String A0y;
    public static final String A0z;
    public static final String A10;
    public static final String A11;
    public static final String A12;
    public static final String A13;
    public static final String A14;
    public static final String A15;
    public static final String A16;
    public static final String A17;
    public static final String A18;
    public static final String A19;
    public int A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final int A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final int A0L;
    public final long A0M;
    public final ColorInfo A0N;
    public final DrmInitData A0O;
    public final Metadata A0P;
    public final Object A0Q;
    public final String A0R;
    public final String A0S;
    public final String A0T;
    public final String A0U;
    public final String A0V;
    public final String A0W;
    public final List<byte[]> A0X;
    public final byte[] A0Y;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=2; index=2
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static <T> T A02(T t, T t2) {
        return t != null ? t : t2;
    }

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0Z, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 122);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A0Z = new byte[]{-38, -50, 0, -12, 47, 32, 73, 76, 71, 59, 78, 2, 81, 29, 37, -12, -24, 35, 31};
    }

    static {
        A05();
        A0c = new 2D().A14();
        A0q = 4a.A0h(0);
        A0s = 4a.A0h(1);
        A0t = 4a.A0h(2);
        A14 = 4a.A0h(3);
        A10 = 4a.A0h(4);
        A0e = 4a.A0h(5);
        A0x = 4a.A0h(6);
        A0g = 4a.A0h(7);
        A0v = 4a.A0h(8);
        A0i = 4a.A0h(9);
        A12 = 4a.A0h(10);
        A0u = 4a.A0h(11);
        A0r = 4a.A0h(12);
        A0k = 4a.A0h(13);
        A16 = 4a.A0h(14);
        A19 = 4a.A0h(15);
        A0p = 4a.A0h(16);
        A0o = 4a.A0h(17);
        A11 = 4a.A0h(18);
        A0y = 4a.A0h(19);
        A0z = 4a.A0h(20);
        A15 = 4a.A0h(21);
        A0h = 4a.A0h(22);
        A0f = 4a.A0h(23);
        A13 = 4a.A0h(24);
        A0w = 4a.A0h(25);
        A0l = 4a.A0h(26);
        A0m = 4a.A0h(27);
        A0d = 4a.A0h(28);
        A0j = 4a.A0h(29);
        A17 = 4a.A0h(30);
        A18 = 4a.A0h(31);
        A0n = 4a.A0h(32);
        A0b = new 1R() { // from class: com.facebook.ads.redexgen.X.ot
            public final 1S A6X(Bundle bundle) {
                return C0016or.A00(bundle);
            }
        };
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Language is not normalized")
    public C0016or(2D r5) {
        this.A0T = 2D.A0P(r5);
        this.A0U = 2D.A0S(r5);
        if (i5.A03(i2.A0k)) {
            this.A0V = 4a.A0k(2D.A0T(r5));
        } else {
            this.A0V = 2D.A0T(r5);
        }
        this.A0H = 2D.A0G(r5);
        this.A0E = 2D.A0H(r5);
        this.A04 = 2D.A0I(r5);
        this.A0D = 2D.A0J(r5);
        this.A05 = this.A0D != -1 ? this.A0D : this.A04;
        this.A0R = 2D.A0U(r5);
        this.A0P = 2D.A0N(r5);
        this.A0Q = 2D.A0O(r5);
        this.A0S = 2D.A0Q(r5);
        this.A0W = 2D.A0R(r5);
        this.A0B = 2D.A02(r5);
        this.A0X = 2D.A0V(r5) == null ? Collections.emptyList() : 2D.A0V(r5);
        this.A0O = 2D.A0M(r5);
        this.A0M = 2D.A0K(r5);
        this.A0L = 2D.A03(r5);
        this.A0A = 2D.A04(r5);
        this.A01 = 2D.A00(r5);
        this.A0F = 2D.A05(r5) == -1 ? 0 : 2D.A05(r5);
        this.A02 = 2D.A01(r5) == -1.0f ? 1.0f : 2D.A01(r5);
        this.A0Y = 2D.A0W(r5);
        this.A0I = 2D.A06(r5);
        this.A0N = 2D.A0L(r5);
        this.A06 = 2D.A07(r5);
        this.A0G = 2D.A08(r5);
        this.A0C = 2D.A09(r5);
        this.A08 = 2D.A0A(r5) == -1 ? 0 : 2D.A0A(r5);
        this.A09 = 2D.A0B(r5) != -1 ? 2D.A0B(r5) : 0;
        this.A03 = 2D.A0C(r5);
        this.A0J = 2D.A0D(r5);
        this.A0K = 2D.A0E(r5);
        if (2D.A0F(r5) == 0 && this.A0O != null) {
            this.A07 = 1;
        } else {
            this.A07 = 2D.A0F(r5);
        }
    }

    public /* synthetic */ C0016or(2D r1, 2C r2) {
        this(r1);
    }

    public static C0016or A00(Bundle bundle) {
        2D r3 = new 2D();
        3S.A02(bundle);
        r3.A0y((String) A02(bundle.getString(A0q), A0c.A0T)).A0z((String) A02(bundle.getString(A0s), A0c.A0U)).A10((String) A02(bundle.getString(A0t), A0c.A0V)).A0n(bundle.getInt(A14, A0c.A0H)).A0k(bundle.getInt(A10, A0c.A0E)).A0a(bundle.getInt(A0e, A0c.A04)).A0j(bundle.getInt(A0x, A0c.A0D)).A0w((String) A02(bundle.getString(A0g), A0c.A0R)).A0v((Metadata) A02((Metadata) bundle.getParcelable(A0v), A0c.A0P)).A0x((String) A02(bundle.getString(A0i), A0c.A0S)).A11((String) A02(bundle.getString(A12), A0c.A0W)).A0h(bundle.getInt(A0u, A0c.A0B));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            byte[] byteArray = bundle.getByteArray(A03(i));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i++;
        }
        r3.A12(arrayList).A0u((DrmInitData) bundle.getParcelable(A0k)).A0s(bundle.getLong(A16, A0c.A0M)).A0r(bundle.getInt(A19, A0c.A0L)).A0f(bundle.getInt(A0p, A0c.A0A)).A0X(bundle.getFloat(A0o, A0c.A01)).A0l(bundle.getInt(A11, A0c.A0F)).A0Y(bundle.getFloat(A0y, A0c.A02)).A13(bundle.getByteArray(A0z)).A0o(bundle.getInt(A15, A0c.A0I));
        Bundle bundle2 = bundle.getBundle(A0h);
        if (bundle2 != null) {
            ColorInfo colorInfo = (ColorInfo) ColorInfo.A08.A6X(bundle2);
            String[] strArr = A0a;
            if (strArr[0].charAt(2) == strArr[2].charAt(2)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0a;
            strArr2[0] = "Hj6q80mEs2TaNtyFDcR9WAdUhRzKpc2R";
            strArr2[2] = "QNxytj5q4fkMiXjNnIzm1WM2l3yCLldD";
            r3.A0t(colorInfo);
        }
        r3.A0b(bundle.getInt(A0f, A0c.A06)).A0m(bundle.getInt(A13, A0c.A0G)).A0i(bundle.getInt(A0w, A0c.A0C)).A0d(bundle.getInt(A0l, A0c.A08)).A0e(bundle.getInt(A0m, A0c.A09)).A0Z(bundle.getInt(A0d, A0c.A03)).A0p(bundle.getInt(A17, A0c.A0J)).A0q(bundle.getInt(A18, A0c.A0K)).A0c(bundle.getInt(A0j, A0c.A07));
        return r3.A14();
    }

    public static String A03(int i) {
        return A0r + A04(18, 1, 70) + Integer.toString(i, 36);
    }

    public final int A06() {
        if (this.A0L == -1) {
            return -1;
        }
        int i = this.A0A;
        if (A0a[6].charAt(1) != 'l') {
            throw new RuntimeException();
        }
        A0a[7] = "26nMyN52vPpNzMdMA433IJJ";
        if (i == -1) {
            return -1;
        }
        return this.A0A * this.A0L;
    }

    public final 2D A07() {
        return new 2D(this, null);
    }

    public final C0016or A08(int i) {
        return A07().A0c(i).A14();
    }

    @Deprecated
    public final C0016or A09(DrmInitData drmInitData) {
        return A07().A0u(drmInitData).A14();
    }

    public final boolean A0A(C0016or c0016or) {
        if (this.A0X.size() != c0016or.A0X.size()) {
            return false;
        }
        for (int i = 0; i < i; i++) {
            if (!Arrays.equals(this.A0X.get(i), c0016or.A0X.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0100 */
    /* JADX WARN: Code duplicated, block: B:74:0x0115 */
    /* JADX WARN: Code duplicated, block: B:76:0x0123 */
    /* JADX WARN: Code duplicated, block: B:78:0x012d */
    /* JADX WARN: Code duplicated, block: B:85:0x0159 */
    /* JADX WARN: Code duplicated, block: B:92:0x0179 */
    /* JADX WARN: Code duplicated, block: B:94:0x018d */
    public final boolean equals(Object obj) {
        boolean zA1E;
        ColorInfo colorInfo;
        String[] strArr;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0016or c0016or = (C0016or) obj;
        if ((this.A00 == 0 || c0016or.A00 == 0 || this.A00 == c0016or.A00) && this.A0H == c0016or.A0H && this.A0E == c0016or.A0E && this.A04 == c0016or.A04) {
            int i = this.A0D;
            int i2 = c0016or.A0D;
            String[] strArr2 = A0a;
            if (strArr2[3].length() == strArr2[4].length()) {
                A0a[6] = "jlfxIixvC9PiZTWMdSrmDOSa0xGb4nh5";
                if (i == i2 && this.A0B == c0016or.A0B && this.A0M == c0016or.A0M && this.A0L == c0016or.A0L && this.A0A == c0016or.A0A && this.A0F == c0016or.A0F && this.A0I == c0016or.A0I && this.A06 == c0016or.A06 && this.A0G == c0016or.A0G && this.A0C == c0016or.A0C && this.A08 == c0016or.A08 && this.A09 == c0016or.A09 && this.A03 == c0016or.A03 && this.A0J == c0016or.A0J && this.A0K == c0016or.A0K && this.A07 == c0016or.A07 && Float.compare(this.A01, c0016or.A01) == 0 && Float.compare(this.A02, c0016or.A02) == 0 && 4a.A1E(this.A0T, c0016or.A0T) && 4a.A1E(this.A0U, c0016or.A0U) && 4a.A1E(this.A0R, c0016or.A0R)) {
                    boolean zA1E2 = 4a.A1E(this.A0S, c0016or.A0S);
                    if (A0a[6].charAt(1) == 'l') {
                        String[] strArr3 = A0a;
                        strArr3[3] = "KdcHRf6dcCFTttKMl2Gj0X4Z";
                        strArr3[4] = "JmF49wuzlqjC0ZeQQsbCJHl9";
                        if (zA1E2) {
                            zA1E = 4a.A1E(this.A0W, c0016or.A0W);
                            if (A0a[7].length() != 23) {
                                String[] strArr4 = A0a;
                                strArr4[5] = "7ZwCaC2vMYJJrC5vSvijmVTemVnn4Sby";
                                strArr4[1] = "7UklpW8WsZGkqbUQfANf7z94bQwnEZcP";
                                if (zA1E) {
                                    if (4a.A1E(this.A0V, c0016or.A0V)) {
                                        colorInfo = this.A0N;
                                        strArr = A0a;
                                        if (strArr[5].charAt(27) == strArr[1].charAt(27)) {
                                            String[] strArr5 = A0a;
                                            strArr5[0] = "urAfMcmX6a9OGM37lXvKAx1rZiPgX6ke";
                                            strArr5[2] = "a4vLaNQZdGnZx0xGeF61X6h0zX5Eit9g";
                                            if (!4a.A1E(colorInfo, c0016or.A0N)) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                String[] strArr6 = A0a;
                                strArr6[3] = "vKf0Bvu4u38h4hfjS2f6FEBD";
                                strArr6[4] = "OdKyjmg05VE7Ony73IF4GzhY";
                                if (zA1E) {
                                    if (4a.A1E(this.A0V, c0016or.A0V)) {
                                        colorInfo = this.A0N;
                                        strArr = A0a;
                                        if (strArr[5].charAt(27) == strArr[1].charAt(27)) {
                                            String[] strArr7 = A0a;
                                            strArr7[0] = "urAfMcmX6a9OGM37lXvKAx1rZiPgX6ke";
                                            strArr7[2] = "a4vLaNQZdGnZx0xGeF61X6h0zX5Eit9g";
                                            if (!4a.A1E(colorInfo, c0016or.A0N)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (zA1E2) {
                        zA1E = 4a.A1E(this.A0W, c0016or.A0W);
                        if (A0a[7].length() != 23) {
                            String[] strArr8 = A0a;
                            strArr8[5] = "7ZwCaC2vMYJJrC5vSvijmVTemVnn4Sby";
                            strArr8[1] = "7UklpW8WsZGkqbUQfANf7z94bQwnEZcP";
                            if (zA1E) {
                                if (4a.A1E(this.A0V, c0016or.A0V) && Arrays.equals(this.A0Y, c0016or.A0Y) && 4a.A1E(this.A0P, c0016or.A0P)) {
                                    colorInfo = this.A0N;
                                    strArr = A0a;
                                    if (strArr[5].charAt(27) == strArr[1].charAt(27)) {
                                        String[] strArr9 = A0a;
                                        strArr9[0] = "urAfMcmX6a9OGM37lXvKAx1rZiPgX6ke";
                                        strArr9[2] = "a4vLaNQZdGnZx0xGeF61X6h0zX5Eit9g";
                                        if (!4a.A1E(colorInfo, c0016or.A0N) && 4a.A1E(this.A0O, c0016or.A0O) && A0A(c0016or) && 4a.A1E(this.A0Q, c0016or.A0Q)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        } else {
                            String[] strArr10 = A0a;
                            strArr10[3] = "vKf0Bvu4u38h4hfjS2f6FEBD";
                            strArr10[4] = "OdKyjmg05VE7Ony73IF4GzhY";
                            if (zA1E) {
                                if (4a.A1E(this.A0V, c0016or.A0V)) {
                                    colorInfo = this.A0N;
                                    strArr = A0a;
                                    if (strArr[5].charAt(27) == strArr[1].charAt(27)) {
                                        String[] strArr11 = A0a;
                                        strArr11[0] = "urAfMcmX6a9OGM37lXvKAx1rZiPgX6ke";
                                        strArr11[2] = "a4vLaNQZdGnZx0xGeF61X6h0zX5Eit9g";
                                        if (!4a.A1E(colorInfo, c0016or.A0N)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        if (this.A00 == 0) {
            int i = 17 * 31;
            int result = this.A0T == null ? 0 : this.A0T.hashCode();
            int result2 = (((i + result) * 31) + (this.A0U != null ? this.A0U.hashCode() : 0)) * 31;
            int result3 = this.A0V == null ? 0 : this.A0V.hashCode();
            int result4 = (((result2 + result3) * 31) + this.A0H) * 31;
            int result5 = this.A0E;
            int result6 = (((result4 + result5) * 31) + this.A04) * 31;
            int result7 = this.A0D;
            int i2 = (result6 + result7) * 31;
            if (this.A0R == null) {
                iHashCode = 0;
            } else {
                String str = this.A0R;
                String[] strArr = A0a;
                if (strArr[0].charAt(2) == strArr[2].charAt(2)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0a;
                strArr2[3] = "TXy1YAbF7Qkyl7ROldsNtIji";
                strArr2[4] = "lt4q3TmvSSK0Q54eRVJBBfw2";
                iHashCode = str.hashCode();
            }
            int result8 = (i2 + iHashCode) * 31;
            int result9 = this.A0P == null ? 0 : this.A0P.hashCode();
            int result10 = (((result8 + result9) * 31) + (this.A0Q == null ? 0 : this.A0Q.hashCode())) * 31;
            int result11 = this.A0S == null ? 0 : this.A0S.hashCode();
            int result12 = (result10 + result11) * 31;
            int iHashCode2 = this.A0W != null ? this.A0W.hashCode() : 0;
            int result13 = this.A0B;
            int result14 = (((((result12 + iHashCode2) * 31) + result13) * 31) + ((int) this.A0M)) * 31;
            int result15 = this.A0L;
            int result16 = (((result14 + result15) * 31) + this.A0A) * 31;
            int result17 = Float.floatToIntBits(this.A01);
            int result18 = (((result16 + result17) * 31) + this.A0F) * 31;
            int result19 = Float.floatToIntBits(this.A02);
            int result20 = (((result18 + result19) * 31) + this.A0I) * 31;
            int result21 = this.A06;
            int result22 = (((result20 + result21) * 31) + this.A0G) * 31;
            int result23 = this.A0C;
            int result24 = (((result22 + result23) * 31) + this.A08) * 31;
            int result25 = this.A09;
            int result26 = (((result24 + result25) * 31) + this.A03) * 31;
            int result27 = this.A0J;
            int result28 = (((result26 + result27) * 31) + this.A0K) * 31;
            int result29 = this.A07;
            this.A00 = result28 + result29;
        }
        return this.A00;
    }

    public final String toString() {
        StringBuilder sbAppend = new StringBuilder().append(A04(5, 7, 96)).append(this.A0T);
        String strA04 = A04(0, 2, 52);
        return sbAppend.append(strA04).append(this.A0U).append(strA04).append(this.A0S).append(strA04).append(this.A0W).append(strA04).append(this.A0R).append(strA04).append(this.A05).append(strA04).append(this.A0V).append(A04(2, 3, 90)).append(this.A0L).append(strA04).append(this.A0A).append(strA04).append(this.A01).append(A04(14, 4, 78)).append(this.A06).append(strA04).append(this.A0G).append(A04(12, 2, 122)).toString();
    }
}
