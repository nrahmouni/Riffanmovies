package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ez extends ek {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f783 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f784 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f785 = 47057;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f786 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f787;

    @Override // com.ironsource.adqualitysdk.sdk.i.ek
    /* JADX INFO: renamed from: ﻛ */
    public final boolean mo886(int i) {
        int i2 = f787 + 97;
        int i3 = i2 % 128;
        f786 = i3;
        int i4 = i2 % 2;
        if (i == 0) {
            return false;
        }
        int i5 = i3 + 17;
        f787 = i5 % 128;
        if (i5 % 2 == 0) {
            return true;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m902(int i, char c, String str, String str2, String str3) {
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
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f783) ^ ((long) f784)) ^ ((long) f785));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo876() {
        int i = f786 + 33;
        f787 = i % 128;
        int i2 = i % 2;
        String strIntern = m902(TextUtils.getOffsetBefore("", 0), (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 25534), "䈿ꕒ뺞鹣", "뉸\ue07b", "\u0000\u0000\u0000\u0000").intern();
        int i3 = f786 + 27;
        f787 = i3 % 128;
        if (i3 % 2 == 0) {
            return strIntern;
        }
        int i4 = 47 / 0;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ek
    /* JADX INFO: renamed from: ﻛ */
    public final boolean mo887(Object obj, Object obj2) {
        int i = f786 + 15;
        int i2 = i % 128;
        f787 = i2;
        if (!(i % 2 == 0)) {
            throw null;
        }
        if (obj != obj2) {
            return true;
        }
        int i3 = i2 + 65;
        f786 = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public ez(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ek
    /* JADX INFO: renamed from: ﾇ */
    public final boolean mo888(String str, String str2) {
        char c;
        char c2;
        boolean z;
        if (!str.equals(str2)) {
            c = '?';
        } else {
            c = '4';
        }
        if (c != '4') {
            int i = f787 + 29;
            f786 = i % 128;
            if (i % 2 == 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                return false;
            }
            return true;
        }
        int i2 = f786 + 9;
        f787 = i2 % 128;
        if (i2 % 2 != 0) {
            c2 = '(';
        } else {
            c2 = 18;
        }
        if (c2 != '(') {
            return false;
        }
        int i3 = 98 / 0;
        return false;
    }
}
