package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.leaf.library.R$styleable;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class av extends as.AnonymousClass3 {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f285 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f286 = 15908;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f287 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f288 = 45182;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f289 = 21380;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f290 = 22872;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final int m312() {
        int i = f287 + 23;
        f285 = i % 128;
        if (!(i % 2 != 0)) {
            m251().m303();
            throw null;
        }
        int iM303 = m251().m303();
        int i2 = f287 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f285 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        return iM303;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m310(String str, int i) {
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
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f288)) ^ ((c2 >>> 5) + f286)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f289) ^ ((c3 + i3) ^ ((c3 << 4) + f290))));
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

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final boolean m311() {
        int i = f287 + 11;
        f285 = i % 128;
        int i2 = i % 2;
        boolean zOptBoolean = m252().optBoolean(m310("翢椚♗綌", TextUtils.getOffsetAfter("", 0) + 4).intern(), true);
        int i3 = f287 + 9;
        f285 = i3 % 128;
        int i4 = i3 % 2;
        return zOptBoolean;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final int m313() {
        int i = f287 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f285 = i % 128;
        int i2 = i % 2;
        int iM308 = m251().m308();
        int i3 = f285 + 71;
        f287 = i3 % 128;
        int i4 = i3 % 2;
        return iM308;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final List<String> m314() {
        int i = f287 + 91;
        f285 = i % 128;
        if ((i % 2 == 0 ? (char) 26 : (char) 6) == 6) {
            return m251().m306();
        }
        m251().m306();
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final List<String> m315() {
        List<String> listM307;
        int i = f285 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f287 = i % 128;
        if (i % 2 != 0) {
            listM307 = m251().m307();
            int i2 = 93 / 0;
        } else {
            listM307 = m251().m307();
        }
        int i3 = f287 + 29;
        f285 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return listM307;
        }
        int i4 = 79 / 0;
        return listM307;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m316() {
        JSONObject jSONObjectM252;
        int iIndexOf;
        int i = f287 + 59;
        f285 = i % 128;
        if (!(i % 2 != 0)) {
            jSONObjectM252 = m252();
            iIndexOf = TextUtils.indexOf((CharSequence) "", (char) 25, 0, 0) + 3;
        } else {
            jSONObjectM252 = m252();
            iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 5;
        }
        return jSONObjectM252.optBoolean(m310("翢椚ሽ峨", iIndexOf).intern(), true);
    }

    public av(au auVar) {
        m253(auVar);
    }
}
