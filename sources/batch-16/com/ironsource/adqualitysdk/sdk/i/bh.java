package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class bh extends bg {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f195 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f196 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f197 = 124;

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾒ */
    public final String mo104() {
        int i = f195 + 21;
        f196 = i % 128;
        return ((i % 2 != 0 ? 'Z' : (char) 4) != 4 ? m174(3 / View.resolveSizeAndState(0, 1, 1), 16 % (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 16345 << TextUtils.lastIndexOf("", 'N'), "\ufffb\b\uffff\ufffe\uffff\u0006￼", false) : m174(View.resolveSizeAndState(0, 0, 0) + 3, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 6, TextUtils.lastIndexOf("", '0') + 195, "\ufffb\b\uffff\ufffe\uffff\u0006￼", true)).intern();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m174(int i, int i2, int i3, String str, boolean z) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.ﻛ) {
            char[] cArr2 = new char[i2];
            b.ｋ = 0;
            while (true) {
                int i4 = b.ｋ;
                if (i4 >= i2) {
                    break;
                }
                b.ﻐ = cArr[i4];
                cArr2[b.ｋ] = (char) (b.ﻐ + i3);
                int i5 = b.ｋ;
                cArr2[i5] = (char) (cArr2[i5] - f197);
                b.ｋ = i5 + 1;
            }
            if (i > 0) {
                b.ﾇ = i;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i6 = b.ﾇ;
                System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                int i7 = b.ﾇ;
                System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                b.ｋ = 0;
                while (true) {
                    int i8 = b.ｋ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr4[i8] = cArr2[(i2 - i8) - 1];
                    b.ｋ = i8 + 1;
                }
                cArr2 = cArr4;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﱟ */
    public final boolean mo155() {
        int i = f195 + 51;
        int i2 = i % 128;
        f196 = i2;
        int i3 = i % 2;
        int i4 = i2 + 51;
        f195 = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﻛ */
    public final Map<String, bg.b> mo102() {
        HashMap map = new HashMap();
        int i = f195 + 15;
        f196 = i % 128;
        if ((i % 2 != 0 ? 'T' : '\"') == '\"') {
            return map;
        }
        int i2 = 45 / 0;
        return map;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final Class mo103(String str) {
        int i = f196 + 55;
        int i2 = i % 128;
        f195 = i2;
        int i3 = i % 2;
        int i4 = i2 + 13;
        f196 = i4 % 128;
        if (!(i4 % 2 != 0)) {
            return null;
        }
        int i5 = 78 / 0;
        return null;
    }

    public bh(String str) {
        super(str);
    }
}
