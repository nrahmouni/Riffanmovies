package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.inmobi.commons.core.configs.RootConfig;
import com.vungle.warren.VungleApiClient;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class gz extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f0 = {'v', 19255, 38634, 57761, 11620, 30767};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f1 = 976425894902778690L;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f3 = 1;

    public static class c extends gz {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static long f4 = 0;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f5 = 0;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static char f6 = 54151;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int f7 = 1;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f8;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m15(int i, char c, String str, String str2, String str3) {
            String str4;
            Object charArray = str3;
            if (str3 != null) {
                charArray = str3.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            Object charArray2 = str2;
            if (str2 != null) {
                charArray2 = str2.toCharArray();
            }
            char[] cArr2 = (char[]) charArray2;
            Object charArray3 = str;
            if (str != null) {
                charArray3 = str.toCharArray();
            }
            char[] cArr3 = (char[]) charArray3;
            synchronized (j.ﾒ) {
                char[] cArr4 = (char[]) cArr3.clone();
                char[] cArr5 = (char[]) cArr.clone();
                cArr4[0] = (char) (c ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i));
                int length = cArr2.length;
                char[] cArr6 = new char[length];
                j.ﻐ = 0;
                while (true) {
                    int i2 = j.ﻐ;
                    if (i2 < length) {
                        int i3 = (i2 + 2) % 4;
                        int i4 = (i2 + 3) % 4;
                        int i5 = cArr4[i2 % 4] * 32718;
                        char c2 = cArr5[i3];
                        char c3 = (char) ((i5 + c2) % 65535);
                        j.ｋ = c3;
                        cArr5[i4] = (char) (((cArr4[i4] * 32718) + c2) / 65535);
                        cArr4[i4] = c3;
                        int i6 = j.ﻐ;
                        cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f4) ^ ((long) f5)) ^ ((long) f6));
                        j.ﻐ = i6 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            }
            return str4;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final String m16() {
            int i = f8 + 21;
            f7 = i % 128;
            int i2 = i % 2;
            String strIntern = m15(1562235182 - MotionEvent.axisFromString(RootConfig.DEFAULT_URL), (char) ((Process.getThreadPriority(0) + 20) >> 6), "⿅᷑陝捱", "읫㹞圪䚞蟃賻쾇⥪맅祜渻嗇\uaad0廗㉴㵹⬻\uf24f炟耸㫶㭤ວ渹\ue7e4秲\uedf6訚ⵛ쮹➀య⯶", "\u0000\u0000\u0000\u0000").intern();
            int i3 = f8 + 37;
            f7 = i3 % 128;
            if ((i3 % 2 == 0 ? '4' : 'K') != '4') {
                return strIntern;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final Class m17() {
            int i = f8 + 9;
            int i2 = i % 128;
            f7 = i2;
            if (i % 2 == 0) {
                throw null;
            }
            int i3 = i2 + 51;
            f8 = i3 % 128;
            if ((i3 % 2 != 0 ? '\\' : '.') != '\\') {
                return VungleApiClient.class;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final bg m18() {
            cd cdVar = new cd(m15((-16777216) - Color.rgb(0, 0, 0), (char) (TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0') + 18431), "鍢︲﹪㭇", "そ╉\ueb9c\uab1a驇퓢", "\u0000\u0000\u0000\u0000").intern());
            int i = f7 + 7;
            f8 = i % 128;
            if ((i % 2 != 0 ? 'F' : (char) 25) == 25) {
                return cdVar;
            }
            throw null;
        }
    }

    public static class e extends gz {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static int f9 = 1;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f10;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int[] f11 = {-166519512, 771190380, -1021251276, 2002935051, -384155315, 1720935986, -1420635925, 447681101, -2006366280, -868082003, 2124188974, -604079263, -1036450136, -769972014, -1674965777, 1926117700, -72276627, -1956067187};

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m19(int[] iArr, int i) {
            String str;
            synchronized (d.ﾇ) {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f11.clone();
                d.ﻛ = 0;
                while (true) {
                    int i2 = d.ﻛ;
                    if (i2 < iArr.length) {
                        int i3 = iArr[i2];
                        char c = (char) (i3 >> 16);
                        cArr[0] = c;
                        char c2 = (char) i3;
                        cArr[1] = c2;
                        char c3 = (char) (iArr[i2 + 1] >> 16);
                        cArr[2] = c3;
                        char c4 = (char) iArr[i2 + 1];
                        cArr[3] = c4;
                        d.ﾒ = (c << 16) + c2;
                        d.ｋ = (c3 << 16) + c4;
                        d.ﾒ(iArr2);
                        for (int i4 = 0; i4 < 16; i4++) {
                            int i5 = d.ﾒ ^ iArr2[i4];
                            d.ﾒ = i5;
                            d.ｋ = d.ｋ(i5) ^ d.ｋ;
                            int i6 = d.ﾒ;
                            d.ﾒ = d.ｋ;
                            d.ｋ = i6;
                        }
                        int i7 = d.ﾒ;
                        d.ﾒ = d.ｋ;
                        d.ｋ = i7;
                        d.ｋ = i7 ^ iArr2[16];
                        d.ﾒ ^= iArr2[17];
                        int i9 = d.ﻛ;
                        int i10 = d.ﾒ;
                        cArr[0] = (char) (i10 >>> 16);
                        cArr[1] = (char) i10;
                        int i11 = d.ｋ;
                        cArr[2] = (char) (i11 >>> 16);
                        cArr[3] = (char) i11;
                        d.ﾒ(iArr2);
                        int i12 = d.ﻛ;
                        cArr2[i12 << 1] = cArr[0];
                        cArr2[(i12 << 1) + 1] = cArr[1];
                        cArr2[(i12 << 1) + 2] = cArr[2];
                        cArr2[(i12 << 1) + 3] = cArr[3];
                        d.ﻛ = i12 + 2;
                    } else {
                        str = new String(cArr2, 0, i);
                    }
                }
            }
            return str;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final String m20() {
            int i = f10 + 93;
            f9 = i % 128;
            return ((i % 2 == 0 ? (char) 6 : 'T') != 6 ? m19(new int[]{-1671615976, -356356412, 63039004, -1432051197, 646148875, 908773823, -712483812, -1148860541, 1804087072, 517514856, -1865104729, -991014761, -196292485, -2048437421, 82813273, -974088893, 1861605489, 750244452, -1216066011, 2029038506, -720223063, -432728645, -1138143007, -285953095}, 47 - KeyEvent.keyCodeFromString(RootConfig.DEFAULT_URL)) : m19(new int[]{-1671615976, -356356412, 63039004, -1432051197, 646148875, 908773823, -712483812, -1148860541, 1804087072, 517514856, -1865104729, -991014761, -196292485, -2048437421, 82813273, -974088893, 1861605489, 750244452, -1216066011, 2029038506, -720223063, -432728645, -1138143007, -285953095}, 62 - KeyEvent.keyCodeFromString(RootConfig.DEFAULT_URL))).intern();
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final Class m21() {
            int i = f9;
            int i2 = i + 9;
            f10 = i2 % 128;
            if (!(i2 % 2 == 0)) {
                throw null;
            }
            int i3 = i + 37;
            f10 = i3 % 128;
            int i4 = i3 % 2;
            return com.vungle.ads.internal.network.VungleApiClient.class;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final bg m22() {
            ci ciVar = new ci(ﻛ());
            int i = f10 + 123;
            f9 = i % 128;
            if (!(i % 2 == 0)) {
                return ciVar;
            }
            int i2 = 24 / 0;
            return ciVar;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m13(int i, int i2, char c2) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f0[i2 + i3]) ^ (((long) i3) * f1)) ^ ((long) c2));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m14() {
        int i = f2 + 63;
        f3 = i % 128;
        int i2 = i % 2;
        String strIntern = m13((ViewConfiguration.getEdgeSlop() >> 16) + 6, (PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern();
        int i3 = f3 + 101;
        f2 = i3 % 128;
        if ((i3 % 2 != 0 ? 'Y' : 'C') != 'Y') {
            return strIntern;
        }
        throw null;
    }
}
