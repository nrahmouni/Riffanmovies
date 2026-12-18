package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fl extends ff<String> {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f815 = 4527750729700833870L;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f816 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f817 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f818 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f819 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m910(int i, char c, String str, String str2, String str3) {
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
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f815) ^ ((long) f817)) ^ ((long) f816));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ff
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m910(((byte) KeyEvent.getModifierMetaStateMask()) + 2027554257, (char) (14876 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), "퀟\uda05᭸ᠺ", "\ue945", "穎덕쵌㻕").intern());
        sb.append(super.toString());
        sb.append(m910(2027554256 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (14875 - TextUtils.getOffsetBefore("", 0)), "퀟\uda05᭸ᠺ", "\ue945", "穎덕쵌㻕").intern());
        String string = sb.toString();
        int i = f819 + 27;
        f818 = i % 128;
        int i2 = i % 2;
        return string;
    }

    public fl(String str, dm dmVar) {
        super(dw.m840(str), dmVar);
    }
}
