package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import com.leaf.library.R$styleable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ap extends as.AnonymousClass3 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f209 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f210 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f211 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f212 = 1532859845;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f213;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m203() {
        int i = f210 + 19;
        f211 = i % 128;
        int i2 = i % 2;
        String strOptString = m252().optString(m200((-380034850) - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (23681 - TextUtils.lastIndexOf("", '0')), "\udebf夠苩\udd5c", "\ue459ꝳ\ue56f", "\u0000\u0000\u0000\u0000").intern());
        int i3 = f211 + 51;
        f210 = i3 % 128;
        int i4 = i3 % 2;
        return strOptString;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m200(int i, char c, String str, String str2, String str3) {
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
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f209) ^ ((long) f212)) ^ ((long) f213));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final Object m201(String str) {
        int i = f210 + 91;
        f211 = i % 128;
        if ((i % 2 != 0 ? '?' : 'K') != 'K') {
            m202();
            throw null;
        }
        JSONObject jSONObjectM202 = m202();
        if (jSONObjectM202 == null) {
            return null;
        }
        Object objOpt = jSONObjectM202.opt(str);
        int i2 = f210 + 45;
        f211 = i2 % 128;
        int i3 = i2 % 2;
        return objOpt;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final JSONObject m202() {
        JSONObject jSONObjectM252;
        String strM200;
        int i = f211 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f210 = i % 128;
        if ((i % 2 == 0 ? '\n' : (char) 20) != 20) {
            jSONObjectM252 = m252();
            strM200 = m200((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 0, (char) (244 >>> TextUtils.getOffsetAfter("", 1)), "\ue78d韌殠ﴅ", "뗪뇵㑦ᾆꝀ岲", "\u0000\u0000\u0000\u0000");
        } else {
            jSONObjectM252 = m252();
            strM200 = m200(1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (1387 - TextUtils.getOffsetAfter("", 0)), "\ue78d韌殠ﴅ", "뗪뇵㑦ᾆꝀ岲", "\u0000\u0000\u0000\u0000");
        }
        return jSONObjectM252.optJSONObject(strM200.intern());
    }
}
