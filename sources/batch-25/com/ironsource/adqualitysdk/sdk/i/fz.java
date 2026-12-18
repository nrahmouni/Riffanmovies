package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.widget.ExpandableListView;
import com.applovin.sdk.AppLovinSdk;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fz extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f883 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f884;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int[] f885 = {876899140, 1146927188, -1953054979, -719796811, -388021839, -1976701550, -1063637205, 1057734438, -1403009777, -1848047982, -1721802586, -713304591, -63562722, 259654117, -1477532573, 1953018498, -200411879, -189040390};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m939(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f885.clone();
            d.ﻛ = 0;
            while (true) {
                int i2 = d.ﻛ;
                if (i2 < iArr.length) {
                    int i3 = iArr[i2];
                    char c = (char) (i3 >> 16);
                    cArr[0] = c;
                    char c2 = (char) i3;
                    cArr[1] = c2;
                    char c3 = (char) (iArr[i2 + 1] >> 16);
                    cArr[2] = c3;
                    char c4 = (char) iArr[i2 + 1];
                    cArr[3] = c4;
                    d.ﾒ = (c << 16) + c2;
                    d.ｋ = (c3 << 16) + c4;
                    d.ﾒ(iArr2);
                    for (int i4 = 0; i4 < 16; i4++) {
                        int i5 = d.ﾒ ^ iArr2[i4];
                        d.ﾒ = i5;
                        d.ｋ = d.ｋ(i5) ^ d.ｋ;
                        int i6 = d.ﾒ;
                        d.ﾒ = d.ｋ;
                        d.ｋ = i6;
                    }
                    int i7 = d.ﾒ;
                    d.ﾒ = d.ｋ;
                    d.ｋ = i7;
                    d.ｋ = i7 ^ iArr2[16];
                    d.ﾒ ^= iArr2[17];
                    int i8 = d.ﻛ;
                    int i9 = d.ﾒ;
                    cArr[0] = (char) (i9 >>> 16);
                    cArr[1] = (char) i9;
                    int i10 = d.ｋ;
                    cArr[2] = (char) (i10 >>> 16);
                    cArr[3] = (char) i10;
                    d.ﾒ(iArr2);
                    int i11 = d.ﻛ;
                    cArr2[i11 << 1] = cArr[0];
                    cArr2[(i11 << 1) + 1] = cArr[1];
                    cArr2[(i11 << 1) + 2] = cArr[2];
                    cArr2[(i11 << 1) + 3] = cArr[3];
                    d.ﻛ = i11 + 2;
                } else {
                    str = new String(cArr2, 0, i);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m940() {
        int i = f884 + 71;
        f883 = i % 128;
        return (i % 2 == 0 ? m939(new int[]{79751219, 1750554455, -1503082718, 277275941, 402294054, 132018325, 973782822, -769394259, 2043948706, -756067783, 1939264458, 1943427811, -1706348852, -1451493715}, 13 >> ExpandableListView.getPackedPositionGroup(1L)) : m939(new int[]{79751219, 1750554455, -1503082718, 277275941, 402294054, 132018325, 973782822, -769394259, 2043948706, -756067783, 1939264458, 1943427811, -1706348852, -1451493715}, ExpandableListView.getPackedPositionGroup(0L) + 28)).intern();
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m941() {
        int i = f884 + 95;
        f883 = i % 128;
        return (i % 2 != 0 ? m939(new int[]{-1503082718, 277275941, 402294054, 132018325}, Color.rgb(0, 0, 0) + 16777224) : m939(new int[]{-1503082718, 277275941, 402294054, 132018325}, 16777224 >> Color.rgb(0, 1, 0))).intern();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m942() {
        int i = f883;
        int i2 = i + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f884 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = i + 95;
        f884 = i4 % 128;
        if ((i4 % 2 != 0 ? '_' : '@') != '_') {
            return AppLovinSdk.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final bg m943() {
        bi biVar = new bi(ﻛ());
        int i = f883 + 43;
        f884 = i % 128;
        if ((i % 2 != 0 ? '\f' : (char) 19) != '\f') {
            return biVar;
        }
        int i2 = 94 / 0;
        return biVar;
    }
}
