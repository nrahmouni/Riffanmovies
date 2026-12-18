package com.ironsource.adqualitysdk.sdk.i;

import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fn extends ee {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f823 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f824 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f825;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static fn f826;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m912() {
        f825 = 2426085221878215170L;
    }

    public fn() {
        super(dm.m782("", -1));
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static synchronized fn m913() {
        int i = f823;
        int i2 = i + R$styleable.AppCompatTheme_toolbarStyle;
        f824 = i2 % 128;
        int i3 = i2 % 2;
        fn fnVar = f826;
        int i4 = i + 43;
        f824 = i4 % 128;
        if (!(i4 % 2 == 0)) {
            return fnVar;
        }
        int i5 = 10 / 0;
        return fnVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m914(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f825);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    public final String toString() {
        int i = f824 + 37;
        f823 = i % 128;
        int i2 = i % 2;
        String strIntern = m914("㉬\ud83a\ue6f4貉", ExpandableListView.getPackedPositionGroup(0L) + 59981).intern();
        int i3 = f824 + 5;
        f823 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        du duVar = new du(null);
        int i = f824 + 41;
        f823 = i % 128;
        int i2 = i % 2;
        return duVar;
    }

    static {
        m912();
        f826 = new fn();
        int i = f824 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f823 = i % 128;
        int i2 = i % 2;
    }
}
