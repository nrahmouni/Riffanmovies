package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fj extends fq {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f807 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f808 = 1808670216826910144L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f809;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m907(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f808, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f808));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    public final String toString() {
        int i = f809 + R$styleable.AppCompatTheme_switchStyle;
        f807 = i % 128;
        int i2 = i % 2;
        String strIntern = m907("䩽뢅ቝᎩ䨞䴪靈\uf29d鴔琫킨ꮌ\ue446", ViewConfiguration.getKeyRepeatDelay() >> 16).intern();
        int i3 = f809 + 67;
        f807 = i3 % 128;
        if (i3 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fq
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final du mo908(dr drVar, cp cpVar) {
        du duVar = new du(null);
        duVar.m831();
        int i = f809 + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f807 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        return duVar;
    }
}
