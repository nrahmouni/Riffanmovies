package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ep extends eo {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f752 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f753 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f754 = 1647880768321327986L;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m894(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f754, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f754));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo876() {
        int i = f752 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f753 = i % 128;
        int i2 = i % 2;
        String strIntern = m894("ꈍꈳ읔曞脘", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1).intern();
        int i3 = f753 + 45;
        f752 = i3 % 128;
        int i4 = i3 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ek
    /* JADX INFO: renamed from: ﻛ */
    public final boolean mo886(int i) {
        int i2 = f753;
        int i3 = i2 + 53;
        f752 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if ((i > 0 ? ']' : '4') == '4') {
            return false;
        }
        int i4 = i2 + R$styleable.AppCompatTheme_switchStyle;
        f752 = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public ep(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }
}
