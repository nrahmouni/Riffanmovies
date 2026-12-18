package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class em extends ef {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f748 = -334442904899499428L;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f749 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f750 = 1;

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        return new du(Boolean.valueOf(m878().m873(drVar, cpVar).m836() && m877().m873(drVar, cpVar).m836()));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo876() {
        int i = f749 + 77;
        f750 = i % 128;
        String strIntern = m891("⪅赑⪣䜫牠⮒", (i % 2 == 0 ? 'U' : (char) 26) != 'U' ? ViewConfiguration.getWindowTouchSlop() >> 8 : ViewConfiguration.getWindowTouchSlop() - 95).intern();
        int i2 = f749 + 99;
        f750 = i2 % 128;
        int i3 = i2 % 2;
        return strIntern;
    }

    public em(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m891(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f748, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f748));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }
}
