package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ga extends gi {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f886 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f887 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean f888 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f889 = 259;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f890;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f891 = {358, 370, 368, 305, 364, 373, 369, 374, 376, 360, 356, 359, 372, 367, 375, 380, 366, 332, 342, 324, 340, 363};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m944(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
            char[] cArr2 = f891;
            int i2 = f889;
            if (f887) {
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
            if (f888) {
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

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m945() {
        int i = f890 + 55;
        f886 = i % 128;
        int i2 = i % 2;
        String strIntern = m944(null, null, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 127, "\u0090\u008f\u0085\u008e\u008b\u0089\u0095\u008c\u0094\u008a\u0081\u0086\u0089\u0082\u0093\u0087\u0082\u0086\u0092\u0084\u0091\u008c\u0088\u0084\u0091\u008c\u0088\u0090\u008f\u0085\u008e\u008b\u0089\u008d\u008c\u008b\u0084\u008a\u0081\u0086\u0089\u0082\u0088\u0087\u0082\u0086\u0085\u0084\u0083\u0082\u0081").intern();
        int i3 = f890 + 83;
        f886 = i3 % 128;
        int i4 = i3 % 2;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m946() {
        int i = f886 + 53;
        f890 = i % 128;
        int i2 = i % 2;
        String strIntern = m944(null, null, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + R$styleable.AppCompatTheme_windowNoTitle, "\u008c\u008a\u0086\u008b\u0096\u0088\u0090\u008f\u0085\u008e\u008b\u0089\u008d\u008c\u008b").intern();
        int i3 = f886 + R$styleable.AppCompatTheme_toolbarStyle;
        f890 = i3 % 128;
        if (i3 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m947() {
        int i = f890 + 3;
        int i2 = i % 128;
        f886 = i2;
        if ((i % 2 == 0 ? '\t' : 'F') != 'F') {
            int i3 = 92 / 0;
        }
        int i4 = i2 + 7;
        f890 = i4 % 128;
        int i5 = i4 % 2;
        return IronSourceAdQuality.class;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final bg m948() {
        bd bdVar = new bd(ﻛ());
        int i = f886 + 51;
        f890 = i % 128;
        if (!(i % 2 != 0)) {
            return bdVar;
        }
        throw null;
    }
}
