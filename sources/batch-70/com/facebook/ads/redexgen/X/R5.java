package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Build;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class R5 {
    public static byte[] A04;
    public static String[] A05 = {"MJXAzUwyiLvMzZCrP1QJf8uMs9b", "sHuNTXgsBnW3HGqskl7KH5QkikNWpABj", "q8u9vKEVkpk3dMxroB1EFzM5kwDKfJOq", "eyGwnlQBA4bCraIcft5FxvFgN7f8TC5N", "FmmRYKiwjJl3dX1FB2pV6kIWJpsNLC6h", "flBitaWG3wpDSjkerYNuTkR3r5UhRox3", "xkUQOvOGGj42jMnQjSDdoLzQvdQiYUba", "XqZ9VL6XKZ5Y"};
    public final Intent A00;
    public final R0 A01;
    public final dL A02;
    public final US A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=10; index=10
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private C0080Lc A06() {
        77 r5 = A02();
        if (r5 == null) {
            return null;
        }
        LY ly = new LY();
        return new C0080Lc(this.A02, this.A03, new fw(this.A01), r5, null, ly, A0K(ly, r5));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=10; index=10
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private C0080Lc A07() {
        73 r5 = A03();
        if (r5 == null) {
            return null;
        }
        LX lx = new LX();
        return new C0080Lc(this.A02, this.A03, new 6P(this.A01), r5, r5.A1A(), lx, A0K(lx, r5));
    }

    public static String A0L(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 59);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0M() {
        A04 = new byte[]{99, 127, 4, 1, 58, 1, 4, 17, 4, 58, 7, 16, 11, 1, 9, 0, 43, 41, 36, 36, 45, 58, 28, 49, 56, 45, 119, 124, 117, 125, 122, 113, 112, 85, 112, 80, 117, 96, 117, 86, 97, 122, 112, 120, 113, 35, 44, 41, 49, 32, 55, 32, 33, 26, 38, 41, 44, 38, 46, 26, 33, 32, 41, 36, 60, 26, 40, 54, 124, 115, 102, 123, 100, 119, 83, 118, 86, 115, 102, 115, 80, 103, 124, 118, 126, 119, 106, 118, 123, 121, 127, 119, 127, 116, 110, 32, 55, 37, 51, 32, 54, 55, 54, 4, 59, 54, 55, 61, 19, 54, 22, 51, 38, 51, 16, 39, 60, 54, 62, 55, 22, 9, 4, 5, 15, 63, 20, 9, 13, 5, 63, 16, 15, 12, 12, 9, 14, 7, 63, 9, 14, 20, 5, 18, 22, 1, 12};
    }

    static {
        A0M();
    }

    public R5(R0 r0, Intent intent, US us, dL dLVar) {
        this.A01 = r0;
        this.A00 = intent;
        this.A03 = us;
        this.A02 = dLVar;
    }

    private hy A00() {
        int i = Build.VERSION.SDK_INT;
        String strA0L = A0L(68, 18, 41);
        if (i >= 33) {
            return (hy) this.A00.getSerializableExtra(strA0L, hy.class);
        }
        Intent intent = this.A00;
        String[] strArr = A05;
        if (strArr[6].charAt(13) != strArr[2].charAt(13)) {
            throw new RuntimeException();
        }
        A05[1] = "LmjecX6z1NXmevkMdudhCsYVgseeBlBL";
        return (hy) intent.getSerializableExtra(strA0L);
    }

    private hw A01() {
        int i = Build.VERSION.SDK_INT;
        String strA0L = A0L(26, 19, 47);
        if (i >= 33) {
            return (hw) this.A00.getSerializableExtra(strA0L, hw.class);
        }
        return (hw) this.A00.getSerializableExtra(strA0L);
    }

    private 77 A02() {
        int i = Build.VERSION.SDK_INT;
        String strA0L = A0L(2, 14, 94);
        if (i >= 33) {
            return (77) this.A00.getSerializableExtra(strA0L, 77.class);
        }
        return (77) this.A00.getSerializableExtra(strA0L);
    }

    private 73 A03() {
        int i = Build.VERSION.SDK_INT;
        String strA0L = A0L(95, 25, 105);
        if (i >= 33) {
            return (73) this.A00.getSerializableExtra(strA0L, 73.class);
        }
        return (73) this.A00.getSerializableExtra(strA0L);
    }

    private Xo A05() {
        if (U7.A2o(this.A02)) {
            String stringExtra = this.A00.getStringExtra(A0L(45, 23, 126));
            R0 r0 = this.A01;
            dL dLVar = this.A02;
            US us = this.A03;
            fw fwVar = new fw(this.A01);
            Intent intent = this.A00;
            String clickDelayMs = A0L(16, 10, 115);
            String stringExtra2 = intent.getStringExtra(clickDelayMs);
            if (stringExtra == null) {
                stringExtra = A0L(0, 2, 117);
            }
            int i = Integer.parseInt(stringExtra);
            if (A05[5].charAt(3) != 'i') {
                throw new RuntimeException();
            }
            A05[4] = "YY09SF1W0j6b6KfCSgRusx8TJPca7HgC";
            return new 6H(r0, dLVar, us, fwVar, stringExtra2, i);
        }
        return new OD(this.A01, this.A02, this.A03, new fw(this.A01));
    }

    private final C0079Lb A08() {
        return new C0079Lb(this.A02, this.A01);
    }

    private LZ A09(RelativeLayout relativeLayout) {
        LZ lz = new LZ(this.A02, new fv(this), this.A03, new fw(this.A01));
        lz.A05(relativeLayout);
        lz.A04(this.A00.getIntExtra(A0L(120, 27, 91), 200));
        XP.A0K(relativeLayout, -16777216);
        return lz;
    }

    private 5K A0A() {
        77 r5 = A02();
        if (r5 == null) {
            return null;
        }
        return new 5K(this.A02, this.A03, new fw(this.A01), r5, new LY(), 1);
    }

    private 5K A0B() {
        73 r5 = A03();
        if (r5 == null) {
            return null;
        }
        return new 5K(this.A02, this.A03, new fw(this.A01), r5, new LX(), 0);
    }

    private IG A0C() {
        bt btVarA02;
        hy hyVarA00 = A00();
        if (hyVarA00 == null || (btVarA02 = bu.A02(hyVarA00.A17())) == null) {
            return null;
        }
        return new IG(this.A02, new fw(this.A01), btVarA02, hyVarA00.A25());
    }

    private Fy A0D(EnumC0334Vb enumC0334Vb) {
        YY lx;
        Xn fwVar;
        hw hwVarA01 = A01();
        if (hwVarA01 == null) {
            return null;
        }
        if (enumC0334Vb == EnumC0334Vb.A04) {
            lx = new LY();
            fwVar = new fw(this.A01);
        } else {
            lx = new LX();
            fwVar = new 6P(this.A01);
        }
        return new Fy(this.A02, lx, this.A03, hwVarA01, new SF(this.A02), fwVar);
    }

    private 4H A0E() {
        77 r5 = A02();
        if (r5 != null) {
            return new 4H(this.A02, new LY(), this.A03, r5, new SF(this.A02), new fw(this.A01));
        }
        if (A05[1].charAt(5) != 'X') {
            throw new RuntimeException();
        }
        A05[3] = "TvLwsmu9uaa0faVP4fF8b7PGg31O8U7I";
        return null;
    }

    private 3r A0F() {
        77 r5 = A02();
        if (r5 == null) {
            return null;
        }
        return new 3r(this.A02, new LY(), this.A03, r5, new SF(this.A02), new fw(this.A01));
    }

    private 3r A0G() {
        73 r5 = A03();
        if (r5 == null) {
            return null;
        }
        return new 3r(this.A02, new LX(), this.A03, r5, new SF(this.A02), new 6P(this.A01));
    }

    private FL A0H() {
        73 r5;
        73 r4 = A03();
        if (r4 == null || (r5 = A03()) == null) {
            return null;
        }
        return new FL(this.A02, this.A03, r4, r5, new 6P(this.A01), this.A01);
    }

    private 3q A0I() {
        77 dataBundle = A02();
        if (dataBundle == null) {
            return null;
        }
        dataBundle.A1G(this.A01.A08());
        return new 3q(this.A02, this.A03, new SF(this.A02), new fw(this.A01), dataBundle);
    }

    private 3q A0J() {
        73 dataBundle = A03();
        if (dataBundle == null) {
            return null;
        }
        dataBundle.A1G(this.A01.A08());
        return new 3q(this.A02, this.A03, new SF(this.A02), new fw(this.A01), dataBundle);
    }

    private cz A0K(YY yy, hy hyVar) {
        NB nbA07 = hyVar.A20().A0H().A07();
        if (nbA07 == null || !nbA07.A0M()) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(A0L(86, 9, 33), yy.A8d());
        return new cz(this.A02, hyVar, nbA07, this.A03, null, map);
    }

    public final Xo A0N(EnumC0334Vb enumC0334Vb, RelativeLayout relativeLayout) {
        if (enumC0334Vb == null) {
            return null;
        }
        switch (R4.A00[enumC0334Vb.ordinal()]) {
            case 1:
                if (relativeLayout != null) {
                    return A09(relativeLayout);
                }
                return null;
            case 2:
                return A0J();
            case 3:
                return A0G();
            case 4:
                return A07();
            case 5:
                return A05();
            case 6:
                3r r3 = A0F();
                if (A05[4].charAt(13) != '3') {
                    A05[1] = "IIJ0HXviRARge0yizoGTY0JUA2Nzjczv";
                    return r3;
                }
                String[] strArr = A05;
                strArr[6] = "UHMFNKnwuKHYyMbevaCPtufG1H9dhH1t";
                strArr[2] = "s6UgSHR7PtydXMVItCKPjBxPhDp7nABU";
                return r3;
            case 7:
                return A0E();
            case 8:
                return A0I();
            case 9:
                return A06();
            case 10:
                return A0C();
            case 11:
                5K r4 = A0A();
                if (A05[5].charAt(3) != 'i') {
                    throw new RuntimeException();
                }
                A05[3] = "7AQwH6OZkLua7JLoKEhUfmskdEmJStMK";
                return r4;
            case 12:
                return A0B();
            case 13:
            case 14:
                return A0D(enumC0334Vb);
            case 15:
                return A08();
            case 16:
                return A0H();
            default:
                return null;
        }
    }
}
