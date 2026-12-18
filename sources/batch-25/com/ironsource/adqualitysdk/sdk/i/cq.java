package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class cq {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f461 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f462 = 20953;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f463 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f464 = 17357;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f465 = 47066;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f466 = 10150;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m571(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(m570("ꏹ娮\ue0de〭", TextUtils.indexOf("", "", 0) + 4).intern());
        sb.append(str);
        n.ﾇ(sb.toString(), str2);
        int i = f463 + 7;
        f461 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m569(String str, String str2, Throwable th) {
        int i = f461 + 3;
        f463 = i % 128;
        int i2 = i % 2;
        m572(str, str2, th);
        int i3 = f463 + 57;
        f461 = i3 % 128;
        if (!(i3 % 2 == 0)) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m570(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (m.ﾒ) {
            char[] cArr2 = new char[cArr.length];
            m.ﾇ = 0;
            char[] cArr3 = new char[2];
            while (true) {
                int i2 = m.ﾇ;
                if (i2 < cArr.length) {
                    cArr3[0] = cArr[i2];
                    cArr3[1] = cArr[i2 + 1];
                    int i3 = 58224;
                    for (int i4 = 0; i4 < 16; i4++) {
                        char c = cArr3[1];
                        char c2 = cArr3[0];
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f466)) ^ ((c2 >>> 5) + f462)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f465) ^ ((c3 + i3) ^ ((c3 << 4) + f464))));
                        i3 -= 40503;
                    }
                    int i5 = m.ﾇ;
                    cArr2[i5] = cArr3[0];
                    cArr2[i5 + 1] = cArr3[1];
                    m.ﾇ = i5 + 2;
                } else {
                    str2 = new String(cArr2, 0, i);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m572(String str, String str2, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(m570("ꏹ娮龈ꢺ", TextUtils.getOffsetBefore("", 0) + 4).intern());
        sb.append(str);
        kb.ﻛ(sb.toString(), str2, Integer.toHexString(str2.hashCode()), th, null, false);
        int i = f463 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f461 = i % 128;
        if (i % 2 != 0) {
        } else {
            throw null;
        }
    }
}
