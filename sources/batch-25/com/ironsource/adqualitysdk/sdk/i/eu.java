package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class eu extends en {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f766 = 5534326972105450709L;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f767 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f768 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m898(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.ﾇ) {
            g.ﾒ = i;
            char[] cArr2 = new char[cArr.length];
            g.ｋ = 0;
            while (true) {
                int i2 = g.ｋ;
                if (i2 < cArr.length) {
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f766);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo876() {
        int i = f768 + 35;
        f767 = i % 128;
        return m898("擸", i % 2 != 0 ? 24862 << TextUtils.indexOf("", "") : TextUtils.indexOf("", "") + 6637).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.en
    /* JADX INFO: renamed from: ﾇ */
    public final Number mo892(Number number, Number number2) {
        int i = f767 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        int i2 = i % 128;
        f768 = i2;
        int i3 = i % 2;
        if ((!(number instanceof Double) ? '4' : '%') == '4') {
            int i4 = i2 + 97;
            f767 = i4 % 128;
            int i5 = i4 % 2;
            if (!(number2 instanceof Double)) {
                if (!(number instanceof Long)) {
                    int i6 = i2 + 77;
                    f767 = i6 % 128;
                    if (i6 % 2 != 0) {
                        boolean z = number2 instanceof Long;
                        throw null;
                    }
                    if (!(number2 instanceof Long)) {
                        Integer numValueOf = Integer.valueOf(number.intValue() - number2.intValue());
                        int i7 = f768 + 75;
                        f767 = i7 % 128;
                        if (i7 % 2 == 0) {
                            return numValueOf;
                        }
                        throw null;
                    }
                }
                return Long.valueOf(number.longValue() - number2.longValue());
            }
        }
        return Double.valueOf(number.doubleValue() - number2.doubleValue());
    }

    public eu(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }
}
