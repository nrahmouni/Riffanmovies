package com.ironsource.adqualitysdk.sdk.i;

import com.fyber.FairBid;
import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class gd extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f901 = {'g', 186, 191, 210, 202, 184, 159, 181, 208, 200, 210, 212, 175, 178, 211, 206, 200, '8', 'r', 'p', 'r', 'z', 'w', 'r'};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f902 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f903 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m960() {
        int i = f903 + 47;
        f902 = i % 128;
        String strIntern = ((i % 2 != 0 ? '`' : 'a') != '`' ? m959(true, new int[]{0, 17, R$styleable.AppCompatTheme_switchStyle, 16}, "\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001") : m959(false, new int[]{0, 17, R$styleable.AppCompatTheme_switchStyle, 16}, "\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001")).intern();
        int i2 = f902 + 29;
        f903 = i2 % 128;
        if ((i2 % 2 == 0 ? '^' : 'Q') == 'Q') {
            return strIntern;
        }
        int i3 = 76 / 0;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m959(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (h.ﾒ) {
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            int i4 = iArr[3];
            char[] cArr = new char[i2];
            System.arraycopy(f901, i, cArr, 0, i2);
            if (bArr != null) {
                char[] cArr2 = new char[i2];
                h.ﾇ = 0;
                char c = 0;
                while (true) {
                    int i5 = h.ﾇ;
                    if (i5 >= i2) {
                        break;
                    }
                    if (bArr[i5] == 1) {
                        cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                    } else {
                        cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                    }
                    c = cArr2[i5];
                    h.ﾇ = i5 + 1;
                }
                cArr = cArr2;
            }
            if (i4 > 0) {
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr, 0, cArr3, 0, i2);
                int i6 = i2 - i4;
                System.arraycopy(cArr3, 0, cArr, i6, i4);
                System.arraycopy(cArr3, i4, cArr, 0, i6);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                h.ﾇ = 0;
                while (true) {
                    int i7 = h.ﾇ;
                    if (i7 >= i2) {
                        break;
                    }
                    cArr4[i7] = cArr[(i2 - i7) - 1];
                    h.ﾇ = i7 + 1;
                }
                cArr = cArr4;
            }
            if (i3 > 0) {
                h.ﾇ = 0;
                while (true) {
                    int i8 = h.ﾇ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr[i8] = (char) (cArr[i8] - iArr[2]);
                    h.ﾇ = i8 + 1;
                }
            }
            str2 = new String(cArr);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m961() {
        int i = f903 + 25;
        f902 = i % 128;
        return ((i % 2 != 0 ? (char) 20 : 'H') != 20 ? m959(false, new int[]{17, 7, 13, 1}, "\u0001\u0000\u0001\u0000\u0001\u0000\u0001") : m959(false, new int[]{17, 7, 13, 1}, "\u0001\u0000\u0001\u0000\u0001\u0000\u0001")).intern();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m962() {
        int i = f903 + R$styleable.AppCompatTheme_windowActionBar;
        int i2 = i % 128;
        f902 = i2;
        if ((i % 2 != 0 ? (char) 5 : (char) 17) == 5) {
            throw null;
        }
        int i3 = i2 + 3;
        f903 = i3 % 128;
        if ((i3 % 2 == 0 ? 'K' : '*') == '*') {
            return FairBid.class;
        }
        int i4 = 65 / 0;
        return FairBid.class;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final bg m963() {
        bq bqVar = new bq(ﻛ());
        int i = f903 + 31;
        f902 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        return bqVar;
    }
}
