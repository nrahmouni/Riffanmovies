package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class gc extends gi {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f895 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f896 = 59973;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f897 = 328;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f898 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f899 = 3220;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f900 = 16830;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m954(String str, int i) {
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
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f896)) ^ ((c2 >>> 5) + f897)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f899) ^ ((c3 + i3) ^ ((c3 << 4) + f900))));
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

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m955() {
        int i = f895 + 71;
        f898 = i % 128;
        String strIntern = m954("⺤숔頻춨䉱侗糫톫뙐\u1c8f\ua7ef\uf602䧞汽\udc12\ue1f5\udc04嘠乖큤ዚ絛פֿꝅ﹁̙ⱖ计﹁̙ⱖ计퉇끣糫톫酑蝀\ua7ef\uf602䧞汽蝱ꀷ軷쪫瞇麬턣\udbb4ⳤ盔", (i % 2 != 0 ? '/' : 'S') != '/' ? 51 - (ViewConfiguration.getKeyRepeatTimeout() >> 16) : (ViewConfiguration.getKeyRepeatTimeout() << R$styleable.AppCompatTheme_tooltipFrameBackground) * 74).intern();
        int i2 = f895 + 61;
        f898 = i2 % 128;
        if ((i2 % 2 != 0 ? 'T' : '2') != 'T') {
            return strIntern;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m956() {
        int i = f895 + 25;
        f898 = i % 128;
        return m954("즻\u008aۘ教\uebe5ધϫ멱楟\u17eeﶅ勹傿শ", (i % 2 != 0 ? 'H' : 'D') != 'D' ? R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle % (ViewConfiguration.getMaximumDrawingCacheSize() + 20) : 14 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m957() {
        int i = f898 + 73;
        f895 = i % 128;
        if ((i % 2 == 0 ? (char) 25 : 'M') == 'M') {
            return IronSourceAdQuality.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final bg m958() {
        bf bfVar = new bf(ﻛ());
        int i = f898 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        f895 = i % 128;
        if ((i % 2 == 0 ? 'a' : 'L') != 'a') {
            return bfVar;
        }
        int i2 = 87 / 0;
        return bfVar;
    }
}
