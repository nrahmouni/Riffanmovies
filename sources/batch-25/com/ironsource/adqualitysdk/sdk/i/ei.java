package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ei extends ee {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f729 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f730 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f731 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f732 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f733 = -9076982150857276290L;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ee f734;

    public final boolean equals(Object obj) {
        if (this == obj) {
            int i = f730 + R$styleable.AppCompatTheme_tooltipFrameBackground;
            f729 = i % 128;
            int i2 = i % 2;
            return true;
        }
        if (obj != null) {
            if (!(ei.class != obj.getClass())) {
                ei eiVar = (ei) obj;
                ee eeVar = this.f734;
                if (eeVar != null) {
                    int i3 = f729 + 5;
                    f730 = i3 % 128;
                    boolean z = i3 % 2 != 0;
                    boolean zEquals = eeVar.equals(eiVar.f734);
                    if (z) {
                        int i4 = 50 / 0;
                    }
                    return zEquals;
                }
                if ((eiVar.f734 == null ? '!' : 'W') != '!') {
                    int i5 = f730 + 69;
                    f729 = i5 % 128;
                    int i6 = i5 % 2;
                    return false;
                }
                int i7 = f730 + 29;
                f729 = i7 % 128;
                int i8 = i7 % 2;
                return true;
            }
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        int i = f729 + 45;
        f730 = i % 128;
        if (i % 2 == 0) {
            return this.f734.m873(drVar, cpVar);
        }
        this.f734.m873(drVar, cpVar);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m882(int i, char c, String str, String str2, String str3) {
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
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f733) ^ ((long) f731)) ^ ((long) f732));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }

    public final int hashCode() {
        int i = f729;
        int i2 = i + 51;
        f730 = i2 % 128;
        int i3 = i2 % 2;
        ee eeVar = this.f734;
        if (eeVar == null) {
            int i4 = i + 11;
            f730 = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            return 0;
        }
        int i5 = i + 5;
        f730 = i5 % 128;
        if (i5 % 2 != 0) {
            eeVar.hashCode();
            throw null;
        }
        int iHashCode = eeVar.hashCode();
        int i6 = f729 + 27;
        f730 = i6 % 128;
        if (!(i6 % 2 != 0)) {
            return iHashCode;
        }
        throw null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m882(47264702 - MotionEvent.axisFromString(""), (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 655), "뾕턳輂砂", "\uf3b0", "䑾憗ᓓ興").intern());
        sb.append(this.f734);
        sb.append(m882(298434062 - Color.red(0), (char) (16179 - TextUtils.lastIndexOf("", '0', 0)), "ຉ즾㐑䰿", "\uf09b", "䑾憗ᓓ興").intern());
        String string = sb.toString();
        int i = f730 + 35;
        f729 = i % 128;
        if (!(i % 2 == 0)) {
            return string;
        }
        int i2 = 2 / 0;
        return string;
    }

    public ei(ee eeVar, dm dmVar) {
        super(dmVar);
        this.f734 = eeVar;
    }
}
