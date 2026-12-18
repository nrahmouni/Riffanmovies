package com.ironsource.adqualitysdk.sdk.i;

import android.view.KeyEvent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class bd extends bg {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f168 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f169 = -5143092119604463161L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f170;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m154(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f169, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f169));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final boolean mo155() {
        int i = f168 + 35;
        f170 = i % 128;
        int i2 = i % 2;
        return true;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final boolean mo156() {
        int i = f170 + 79;
        f168 = i % 128;
        return i % 2 != 0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﻛ */
    public final Map<String, bg.b> mo102() {
        HashMap map = new HashMap();
        int i = f168 + 107;
        f170 = i % 128;
        if ((i % 2 != 0 ? '>' : '\"') != '>') {
            return map;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final Class mo103(String str) {
        int i = f170 + 17;
        f168 = i % 128;
        if (!(i % 2 == 0)) {
            return null;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾒ */
    public final String mo104() {
        int i = f168 + 15;
        f170 = i % 128;
        int i2 = i % 2;
        String strIntern = m154("\u0ace꧵其ઋ큼ꊹ툚뼍\ued9e쥓讘", 1 - KeyEvent.normalizeMetaState(0)).intern();
        int i3 = f168 + 57;
        f170 = i3 % 128;
        int i4 = i3 % 2;
        return strIntern;
    }

    public bd(String str) {
        super(str);
    }
}
