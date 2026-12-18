package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.util.TypedValue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fo extends fs {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f827 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f828 = 15483;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f829 = 25611;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f830 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f831 = 24013;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f832 = 64362;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m915(String str, int i) {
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
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f829)) ^ ((c2 >>> 5) + f831)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f828) ^ ((c3 + i3) ^ ((c3 << 4) + f832))));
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

    @Override // com.ironsource.adqualitysdk.sdk.i.fs
    public final String toString() {
        int i = f827 + 31;
        f830 = i % 128;
        int i2 = i % 2;
        if (m920() == null) {
            return m915("\uf343篝㦏雏蚷\ud884蓗⻁", 7 - TextUtils.getOffsetBefore("", 0)).intern();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m915("\uf343篝㦏雏蚷\ud884\u009f\ue5f2", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 7).intern());
        sb.append(super.toString());
        String string = sb.toString();
        int i3 = f830 + 95;
        f827 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        return string;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fs, com.ironsource.adqualitysdk.sdk.i.fq
    /* JADX INFO: renamed from: ｋ */
    public final du mo908(dr drVar, cp cpVar) {
        int i = f827 + 85;
        f830 = i % 128;
        int i2 = i % 2;
        du duVarMo908 = super.mo908(drVar, cpVar);
        duVarMo908.m834(true);
        int i3 = f830 + 71;
        f827 = i3 % 128;
        if (i3 % 2 != 0) {
            return duVarMo908;
        }
        throw null;
    }

    public fo(ee eeVar) {
        super(eeVar);
    }
}
