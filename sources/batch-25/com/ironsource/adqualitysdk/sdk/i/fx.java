package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import com.google.android.gms.ads.MobileAds;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fx extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f874 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f875 = 24744;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f876;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f877;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f878;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static boolean m928() {
        int i = f877 + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f874 = i % 128;
        int i2 = i % 2;
        try {
            if ((Prode.ﻐ() ? 'Q' : '7') == '7') {
                Class.forName(m929(TextUtils.indexOf((CharSequence) "", '0') + 1, (char) View.getDefaultSize(0, 0), "싙䴏\u0e85岪", "눯꜊版㾿萻㏅\u1aefꌧ䉓뎴❩氊鵹졌ᄆ\uf38dᆿᩂ릵☪\uf63e\ud9f9杜\uda00㟢Ꙭ\udeed䢋ၺ륪灕獘鱇搋䉴喕ﳭ\u2efe", "\u0000\u0000\u0000\u0000").intern());
                return true;
            }
            int i3 = f874 + 69;
            f877 = i3 % 128;
            int i4 = i3 % 2;
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m929(int i, char c, String str, String str2, String str3) {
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
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f878) ^ ((long) f876)) ^ ((long) f875));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m930() {
        int gidForName;
        int absoluteGravity;
        int i = f874 + 5;
        f877 = i % 128;
        if (i % 2 != 0) {
            gidForName = (-1) - Process.getGidForName("");
            absoluteGravity = Gravity.getAbsoluteGravity(1, 0);
        } else {
            gidForName = (-1) - Process.getGidForName("");
            absoluteGravity = Gravity.getAbsoluteGravity(0, 0);
        }
        String strIntern = m929(gidForName, (char) absoluteGravity, "ﵷ巫疅ኲ", "ᶇ\u0095◹鐞全뮡葅혩浽紿潪⨄\uf039鉸碛Ṁ垚省\ue17e뜷䗆髎⧂\uf80f\uf05e蜞鋵僘魇蘋Ａ띞饛\uf349ꈏ添", "\u0000\u0000\u0000\u0000").intern();
        int i2 = f874 + 27;
        f877 = i2 % 128;
        if ((i2 % 2 != 0 ? '5' : '>') != '5') {
            return strIntern;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m931() {
        int i = f877 + 39;
        f874 = i % 128;
        int i2 = i % 2;
        String strIntern = m929(11823 - AndroidCharacter.getMirror('0'), (char) (46605 - TextUtils.lastIndexOf("", '0', 0)), "ￅꜭค\u07b6", "৹偉࿋鱞䗴", "\u0000\u0000\u0000\u0000").intern();
        int i3 = f877 + 61;
        f874 = i3 % 128;
        int i4 = i3 % 2;
        return strIntern;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m932() {
        int i = f874 + 97;
        f877 = i % 128;
        if ((i % 2 != 0 ? (char) 26 : (char) 23) == 26) {
            int i2 = 94 / 0;
        }
        return MobileAds.class;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final bg m933() {
        int i = f877 + 31;
        f874 = i % 128;
        if ((i % 2 == 0 ? 'W' : (char) 19) != 19) {
            m928();
            throw null;
        }
        if (!m928()) {
            return new ay(ﻛ());
        }
        ay.d dVar = new ay.d(ﻛ());
        int i2 = f877 + 85;
        f874 = i2 % 128;
        int i3 = i2 % 2;
        return dVar;
    }
}
