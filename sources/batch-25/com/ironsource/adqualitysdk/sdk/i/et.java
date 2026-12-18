package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class et extends en {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f763 = -6617615807080026943L;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f764 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f765;

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo876() {
        int i = f765 + 25;
        f764 = i % 128;
        int i2 = i % 2;
        String strIntern = m897("\ueecd\ueee2汮ᇻ\udefa", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern();
        int i3 = f764 + 27;
        f765 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return strIntern;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m897(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f763, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f763));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.en
    /* JADX INFO: renamed from: ﾇ */
    public final Number mo892(Number number, Number number2) {
        int i = f764 + 53;
        int i2 = i % 128;
        f765 = i2;
        int i3 = i % 2;
        if (!(number instanceof Double)) {
            int i4 = i2 + 59;
            f764 = i4 % 128;
            int i5 = i4 % 2;
            if ((number2 instanceof Double ? (char) 30 : 'F') != 30) {
                if (!(number instanceof Long) && !(number2 instanceof Long)) {
                    return Integer.valueOf(number.intValue() / number2.intValue());
                }
                Long lValueOf = Long.valueOf(number.longValue() / number2.longValue());
                int i6 = f764 + 99;
                f765 = i6 % 128;
                int i7 = i6 % 2;
                return lValueOf;
            }
        }
        return Double.valueOf(number.doubleValue() / number2.doubleValue());
    }

    public et(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }
}
