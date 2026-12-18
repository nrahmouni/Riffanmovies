package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fa extends en {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f788 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f789 = {';'};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f790 = 17;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f791 = true;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f792 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f793 = true;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m903(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (o.ｋ) {
            char[] cArr2 = f789;
            int i2 = f790;
            if (f791) {
                int length = bArr.length;
                o.ﾇ = length;
                char[] cArr3 = new char[length];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i3 = o.ﾒ;
                    int i4 = o.ﾇ - 1;
                    int i5 = o.ﾒ;
                    cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                    o.ﾒ = i5 + 1;
                }
                return new String(cArr3);
            }
            if (f793) {
                int length2 = cArr.length;
                o.ﾇ = length2;
                char[] cArr4 = new char[length2];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i6 = o.ﾒ;
                    int i7 = o.ﾇ - 1;
                    int i8 = o.ﾒ;
                    cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                    o.ﾒ = i8 + 1;
                }
                return new String(cArr4);
            }
            int length3 = iArr.length;
            o.ﾇ = length3;
            char[] cArr5 = new char[length3];
            o.ﾒ = 0;
            while (o.ﾒ < o.ﾇ) {
                int i9 = o.ﾒ;
                int i10 = o.ﾇ - 1;
                int i11 = o.ﾒ;
                cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                o.ﾒ = i11 + 1;
            }
            return new String(cArr5);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo876() {
        int i = f792 + 35;
        f788 = i % 128;
        String strIntern = m903(null, null, !(i % 2 == 0) ? TextUtils.indexOf((CharSequence) "", '0') + 128 : 17744 % TextUtils.indexOf((CharSequence) "", (char) 31), "\u0081").intern();
        int i2 = f788 + R$styleable.AppCompatTheme_toolbarStyle;
        f792 = i2 % 128;
        if ((i2 % 2 != 0 ? '^' : 'J') == 'J') {
            return strIntern;
        }
        int i3 = 61 / 0;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.en
    /* JADX INFO: renamed from: ﾇ */
    public final Number mo892(Number number, Number number2) {
        if (!(number instanceof Double)) {
            int i = f792;
            int i2 = i + 77;
            f788 = i2 % 128;
            int i3 = i2 % 2;
            if (!(number2 instanceof Double)) {
                if (!(number instanceof Long)) {
                    int i4 = i + 97;
                    f788 = i4 % 128;
                    int i5 = i4 % 2;
                    if (!(number2 instanceof Long)) {
                        return Integer.valueOf(number.intValue() * number2.intValue());
                    }
                }
                return Long.valueOf(number.longValue() * number2.longValue());
            }
        }
        return Double.valueOf(number.doubleValue() * number2.doubleValue());
    }

    public fa(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }
}
