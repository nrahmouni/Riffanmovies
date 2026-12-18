package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.text.AndroidCharacter;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fw extends gi {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f871 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f872 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f873 = 157260195039371603L;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m926() {
        int i = f872 + 41;
        f871 = i % 128;
        if ((i % 2 != 0 ? (char) 23 : 'W') != 23) {
            return IronSourceAdQuality.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m923(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f873);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m924() {
        int i = f872 + 89;
        f871 = i % 128;
        int i2 = i % 2;
        String strIntern = m923("愰겯礼ৄ坶拾끎︸ම嬗暘둰쏔ᅁ彷檯렇쟡ᕰ⃛湃밵쮅\u191fⓨ牬臖쿼ᴴ⢐瘂薰퍺ỒⲺ稤覬휃\ue2f4い翈趽\udb0c\ue686㑆䏱酘\udcc2\ueaaa㠄䞜", 52627 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern();
        int i3 = f871 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f872 = i3 % 128;
        int i4 = i3 % 2;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m925() {
        int i = f871 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f872 = i % 128;
        int i2 = i % 2;
        String strIntern = m923("愲ᇰ肬㍵ꈧ勑얋瑇\ue70f韍۱릨⡤\udb3c䯇", 28919 - AndroidCharacter.getMirror('0')).intern();
        int i3 = f872 + 59;
        f871 = i3 % 128;
        int i4 = i3 % 2;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final bg m927() {
        bh bhVar = new bh(ﻛ());
        int i = f871 + 53;
        f872 = i % 128;
        if (!(i % 2 == 0)) {
            return bhVar;
        }
        int i2 = 95 / 0;
        return bhVar;
    }
}
