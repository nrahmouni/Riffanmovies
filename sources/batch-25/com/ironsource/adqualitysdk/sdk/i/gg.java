package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import io.bidmachine.BidMachine;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class gg extends gi {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int[] f907 = {1580033455, -1826060177, 1303643798, -1204573656, -59520090, 596212055, 540757174, 817319823, -206749844, 1933460606, -876767580, -1671368541, 255193907, 2047951978, 2003472233, 808431614, -1053883232, 1015266156};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f908 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f909;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m970() {
        int i = f908 + R$styleable.AppCompatTheme_toolbarStyle;
        f909 = i % 128;
        return ((i % 2 != 0 ? (char) 28 : (char) 25) != 28 ? m969(new int[]{-2033005804, -564609164, -760683524, -1479076214, -1879828469, -351045342, 283195529, 523624329, -1639578310, 1924544090, 1272289186, 842186065}, (Process.myTid() >> 22) + 24) : m969(new int[]{-2033005804, -564609164, -760683524, -1479076214, -1879828469, -351045342, 283195529, 523624329, -1639578310, 1924544090, 1272289186, 842186065}, (Process.myTid() / 58) * 80)).intern();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m969(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f907.clone();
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m971() {
        int i = f908 + 65;
        f909 = i % 128;
        return (i % 2 != 0 ? m969(new int[]{-1470622330, -1172998804, -1957802814, 659705156, 1763368839, -381090811}, (ViewConfiguration.getTapTimeout() - 66) * 7) : m969(new int[]{-1470622330, -1172998804, -1957802814, 659705156, 1763368839, -381090811}, (ViewConfiguration.getTapTimeout() >> 16) + 10)).intern();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m972() {
        int i = f908 + 73;
        int i2 = i % 128;
        f909 = i2;
        if ((i % 2 != 0 ? 'D' : 'a') != 'a') {
            throw null;
        }
        int i3 = i2 + 29;
        f908 = i3 % 128;
        int i4 = i3 % 2;
        return BidMachine.class;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final bg m973() {
        bl blVar = new bl(ﻛ());
        int i = f908 + 75;
        f909 = i % 128;
        if (!(i % 2 != 0)) {
            return blVar;
        }
        throw null;
    }
}
