package com.ironsource.adqualitysdk.sdk.i;

import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.chartboost.sdk.Chartboost;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class gf extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f904 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int[] f905 = {-434099454, -1457314231, -771968179, 2109500617, 2083488763, 70541128, -1564886261, 1065077304, 2146015993, 1994559323, 413903266, -11670557, 1987381323, -1999253732, 504038993, 1866668567, -297737277, -1383919022};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f906;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final bg m968() {
        bk bkVar = new bk(ﻛ());
        int i = f904 + 27;
        f906 = i % 128;
        if ((i % 2 != 0 ? (char) 3 : (char) 22) == 22) {
            return bkVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m964(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f905.clone();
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
                    int i8 = d.ﻛ;
                    int i9 = d.ﾒ;
                    cArr[0] = (char) (i9 >>> 16);
                    cArr[1] = (char) i9;
                    int i10 = d.ｋ;
                    cArr[2] = (char) (i10 >>> 16);
                    cArr[3] = (char) i10;
                    d.ﾒ(iArr2);
                    int i11 = d.ﻛ;
                    cArr2[i11 << 1] = cArr[0];
                    cArr2[(i11 << 1) + 1] = cArr[1];
                    cArr2[(i11 << 1) + 2] = cArr[2];
                    cArr2[(i11 << 1) + 3] = cArr[3];
                    d.ﻛ = i11 + 2;
                } else {
                    str = new String(cArr2, 0, i);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m965() {
        int i = f906 + 93;
        f904 = i % 128;
        String strIntern = (!(i % 2 == 0) ? m964(new int[]{1554642595, 579330174, 1046953025, 1122549119, -774843644, -118747119, -438133716, 839537002, 42495053, -1163823665, 965989419, 207482137, 540021634, 1949288395, -1254625314, 876548152}, 29 - (ViewConfiguration.getFadingEdgeLength() >> 16)) : m964(new int[]{1554642595, 579330174, 1046953025, 1122549119, -774843644, -118747119, -438133716, 839537002, 42495053, -1163823665, 965989419, 207482137, 540021634, 1949288395, -1254625314, 876548152}, 85 / (ViewConfiguration.getFadingEdgeLength() * R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu))).intern();
        int i2 = f906 + 57;
        f904 = i2 % 128;
        int i3 = i2 % 2;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m966() {
        int i = f906 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        f904 = i % 128;
        String strIntern = (i % 2 != 0 ? m964(new int[]{1046953025, 1122549119, -774843644, -118747119, 469757485, 948759487}, 10 - (KeyEvent.getMaxKeyCode() >> 16)) : m964(new int[]{1046953025, 1122549119, -774843644, -118747119, 469757485, 948759487}, 2 >>> (KeyEvent.getMaxKeyCode() % 96))).intern();
        int i2 = f906 + 5;
        f904 = i2 % 128;
        int i3 = i2 % 2;
        return strIntern;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m967() {
        int i = f904 + 33;
        f906 = i % 128;
        if (!(i % 2 != 0)) {
            return Chartboost.class;
        }
        throw null;
    }
}
