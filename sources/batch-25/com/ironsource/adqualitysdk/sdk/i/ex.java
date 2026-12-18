package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.os.SystemClock;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ex extends en {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f778 = {'%'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f779 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f780 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f781 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m901(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f778;
            char c = f779;
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i--;
                cArr3[i] = (char) (cArr[i] - b);
            }
            if (i > 1) {
                i.ﾒ = 0;
                while (true) {
                    int i2 = i.ﾒ;
                    if (i2 >= i) {
                        break;
                    }
                    i.ﾇ = cArr[i2];
                    i.ﻛ = cArr[i.ﾒ + 1];
                    if (i.ﾇ == i.ﻛ) {
                        cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                        cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                    } else {
                        i.ｋ = i.ﾇ / c;
                        i.ﱟ = i.ﾇ % c;
                        i.ﻐ = i.ﻛ / c;
                        i.ﮐ = i.ﻛ % c;
                        if (i.ﱟ == i.ﮐ) {
                            i.ｋ = ((i.ｋ + c) - 1) % c;
                            i.ﻐ = ((i.ﻐ + c) - 1) % c;
                            int i3 = (i.ｋ * c) + i.ﱟ;
                            int i4 = (i.ﻐ * c) + i.ﮐ;
                            int i5 = i.ﾒ;
                            cArr3[i5] = cArr2[i3];
                            cArr3[i5 + 1] = cArr2[i4];
                        } else if (i.ｋ == i.ﻐ) {
                            i.ﱟ = ((i.ﱟ + c) - 1) % c;
                            i.ﮐ = ((i.ﮐ + c) - 1) % c;
                            int i6 = (i.ｋ * c) + i.ﱟ;
                            int i7 = (i.ﻐ * c) + i.ﮐ;
                            int i8 = i.ﾒ;
                            cArr3[i8] = cArr2[i6];
                            cArr3[i8 + 1] = cArr2[i7];
                        } else {
                            int i9 = (i.ｋ * c) + i.ﮐ;
                            int i10 = (i.ﻐ * c) + i.ﱟ;
                            int i11 = i.ﾒ;
                            cArr3[i11] = cArr2[i9];
                            cArr3[i11 + 1] = cArr2[i10];
                        }
                    }
                    i.ﾒ += 2;
                }
            }
            str2 = new String(cArr3);
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo876() {
        int i = f781 + 37;
        f780 = i % 128;
        int i2 = i % 2;
        String strIntern = m901((byte) (113 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), "\u0095", -ImageFormat.getBitsPerPixel(0)).intern();
        int i3 = f781 + 99;
        f780 = i3 % 128;
        if ((i3 % 2 != 0 ? '^' : '*') == '*') {
            return strIntern;
        }
        int i4 = 21 / 0;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.en
    /* JADX INFO: renamed from: ﾇ */
    public final Number mo892(Number number, Number number2) {
        int i = f780 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        int i2 = i % 128;
        f781 = i2;
        int i3 = i % 2;
        if (!(number instanceof Double)) {
            int i4 = i2 + R$styleable.AppCompatTheme_tooltipFrameBackground;
            f780 = i4 % 128;
            if (i4 % 2 != 0) {
                boolean z = number2 instanceof Double;
                throw null;
            }
            if (!(number2 instanceof Double)) {
                if ((!(number instanceof Long) ? '_' : 'V') != 'V') {
                    int i5 = i2 + 95;
                    f780 = i5 % 128;
                    int i6 = i5 % 2;
                    if ((number2 instanceof Long ? '\"' : (char) 25) != '\"') {
                        return Integer.valueOf(number.intValue() % number2.intValue());
                    }
                }
                return Long.valueOf(number.longValue() % number2.longValue());
            }
        }
        return Double.valueOf(number.doubleValue() % number2.doubleValue());
    }

    public ex(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }
}
