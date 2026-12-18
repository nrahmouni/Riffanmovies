package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fm extends fq {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f820 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f821 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f822 = 6840138081520209287L;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m911(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f822);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    public final String toString() {
        int i = f821 + 13;
        f820 = i % 128;
        int i2 = i % 2;
        String strIntern = m911("䷥헎綔蕗ⴀ뒛", TextUtils.getOffsetAfter("", 0) + 38971).intern();
        int i3 = f820 + 15;
        f821 = i3 % 128;
        int i4 = i3 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fq
    /* JADX INFO: renamed from: ｋ */
    public final du mo908(dr drVar, cp cpVar) {
        du duVar = new du(null);
        duVar.m830();
        int i = f820 + 97;
        f821 = i % 128;
        int i2 = i % 2;
        return duVar;
    }
}
