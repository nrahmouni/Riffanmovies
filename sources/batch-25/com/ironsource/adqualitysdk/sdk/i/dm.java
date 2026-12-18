package com.ironsource.adqualitysdk.sdk.i;

import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dm {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f570 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f571;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f572 = {')'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private int f573;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f574;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static dm m782(String str, int i) {
        int i2 = f570 + 73;
        f571 = i2 % 128;
        if (i2 % 2 != 0) {
            r.ﻛ().ﾒ();
            throw null;
        }
        if (!r.ﻛ().ﾒ()) {
            return null;
        }
        dm dmVar = new dm(str, i);
        int i3 = f570 + 11;
        f571 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        return dmVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f574);
        sb.append(m783(false, new int[]{0, 1, 25, 0}, "\u0001").intern());
        sb.append(this.f573);
        String string = sb.toString();
        int i = f571 + 25;
        f570 = i % 128;
        int i2 = i % 2;
        return string;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final int m784() {
        int i = f570 + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f571 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        return this.f573;
    }

    private dm(String str, int i) {
        this.f574 = str;
        this.f573 = i;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m783(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f572, i, cArr, 0, i2);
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
}
