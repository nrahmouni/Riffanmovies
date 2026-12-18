package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class an {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f191 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f192 = 169;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean f193 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f194 = true;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f195;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f196 = {266, 269, 282, 264, 274, 279, 285, 267, 277, 280};

    /* JADX WARN: Code duplicated, block: B:10:0x0022 */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static boolean m181(Map<String, String> map, String str) {
        int i;
        int i2 = f195 + 1;
        f191 = i2 % 128;
        int i3 = i2 % 2;
        if (map.containsKey(str)) {
            return false;
        }
        int size = map.size();
        if (!(m182(map))) {
            i = 0;
        } else {
            int i4 = f191 + R$styleable.AppCompatTheme_textAppearanceListItem;
            f195 = i4 % 128;
            if (i4 % 2 != 0) {
                i = 0;
            } else {
                i = 1;
            }
        }
        if ((size >= 5 + i ? '(' : ']') != '(') {
            return false;
        }
        int i5 = f191 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f195 = i5 % 128;
        return i5 % 2 == 0;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m178(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
            char[] cArr2 = f196;
            int i2 = f192;
            if (f194) {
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
            if (f193) {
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean m182(Map<String, String> map) {
        int i = f191 + R$styleable.AppCompatTheme_textColorSearchUrl;
        f195 = i % 128;
        boolean zContainsKey = map.containsKey(m178(null, null, (i % 2 != 0 ? (char) 2 : 'T') != 'T' ? 88 << (ViewConfiguration.getWindowTouchSlop() + 32) : (ViewConfiguration.getWindowTouchSlop() >> 8) + 127, "\u0088\u008a\u0089\u0088\u0084\u0087\u0085\u0086\u0085\u0084\u0083\u0082\u0081").intern());
        int i2 = f195 + 79;
        f191 = i2 % 128;
        int i3 = i2 % 2;
        return zContainsKey;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static boolean m179(String str) {
        int i = f191 + R$styleable.AppCompatTheme_windowActionBar;
        f195 = i % 128;
        int i2 = i % 2;
        boolean zEquals = m178(null, null, 128 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), "\u0088\u008a\u0089\u0088\u0084\u0087\u0085\u0086\u0085\u0084\u0083\u0082\u0081").intern().equals(str);
        int i3 = f195 + 83;
        f191 = i3 % 128;
        if (i3 % 2 != 0) {
            return zEquals;
        }
        int i4 = 90 / 0;
        return zEquals;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static boolean m180(String str, String str2) {
        int i = f195 + 49;
        f191 = i % 128;
        int i2 = i % 2;
        if (!(!kd.ﻛ(str, 64))) {
            int i3 = f195 + 21;
            f191 = i3 % 128;
            int i4 = i3 % 2;
            if (!(!kd.ﻛ(str2, 64))) {
                return true;
            }
        }
        int i5 = f195 + 95;
        f191 = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }
}
