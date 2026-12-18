package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.view.ViewConfiguration;
import com.amazon.device.ads.DTBAdRequest;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class gb extends gi {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f892 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f893 = 2000707303426420125L;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f894;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final bg m953() {
        bj bjVar = new bj(ﻛ());
        int i = f892 + 41;
        f894 = i % 128;
        if ((i % 2 != 0 ? '7' : 'B') != '7') {
            return bjVar;
        }
        int i2 = 62 / 0;
        return bjVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m949(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f893, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f893));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m950() {
        int i = f894 + 59;
        f892 = i % 128;
        int i2 = i % 2;
        String strIntern = m949("俰侓\ufb07ꗾͥᛵ纩쮜痢彻㐱籔⍷ꇬ\uedf2㚾泉\ueb88嬁\uef35际㱄႕ꆦ\udfc7蛈컄娪ऊ켓葨ಸ늹ᆿ緭씃ﰣ婎", 1 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern();
        int i3 = f894 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f892 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return strIntern;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m951() {
        int i = f892 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f894 = i % 128;
        if (i % 2 != 0) {
        }
        return m949("㋎㊯顃࿉᠒疳풒킿蓕㰼鸆朩幕", -ImageFormat.getBitsPerPixel(0)).intern();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m952() {
        int i = f892 + 63;
        f894 = i % 128;
        if ((i % 2 != 0 ? ']' : '\\') == '\\') {
            return DTBAdRequest.class;
        }
        throw null;
    }
}
