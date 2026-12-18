package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class fs extends fq {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f850 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f851 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f852 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f853 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f854 = -6269926821851505975L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private ee f855;

    public boolean equals(Object obj) {
        if (this == obj) {
            int i = f851 + 35;
            f850 = i % 128;
            return (i % 2 == 0 ? 'V' : '(') == '(';
        }
        if (obj != null) {
            int i2 = f850 + R$styleable.AppCompatTheme_toolbarStyle;
            f851 = i2 % 128;
            int i3 = i2 % 2;
            if ((getClass() != obj.getClass() ? '8' : (char) 1) != '8') {
                fs fsVar = (fs) obj;
                ee eeVar = this.f855;
                char c = eeVar != null ? (char) 15 : (char) 23;
                ee eeVar2 = fsVar.f855;
                if (c != 15) {
                    return eeVar2 == null;
                }
                return eeVar.equals(eeVar2);
            }
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fq
    /* JADX INFO: renamed from: ｋ */
    public du mo908(dr drVar, cp cpVar) {
        int i = f851 + 83;
        f850 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        ee eeVar = this.f855;
        if (eeVar == null) {
            return new du(null);
        }
        du duVarM873 = eeVar.m873(drVar, cpVar);
        int i2 = f851 + 25;
        f850 = i2 % 128;
        int i3 = i2 % 2;
        return duVarM873;
    }

    public int hashCode() {
        int i = f850 + 63;
        int i2 = i % 128;
        f851 = i2;
        if (!(i % 2 == 0)) {
            throw null;
        }
        ee eeVar = this.f855;
        if (eeVar == null) {
            return 0;
        }
        int i3 = i2 + 23;
        f850 = i3 % 128;
        char c = i3 % 2 == 0 ? (char) 31 : 'O';
        int iHashCode = eeVar.hashCode();
        if (c != 31) {
            return iHashCode;
        }
        int i4 = 77 / 0;
        return iHashCode;
    }

    public String toString() {
        int i = f851 + 61;
        f850 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        if (this.f855 == null) {
            return m919((ViewConfiguration.getJumpTapTimeout() >> 16) - 868038611, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 64749), "ⵅ䋈\ueecc㋼", "ꛈ", "\udac9柘뻆꣼").intern();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f855);
        sb.append(m919((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 868038612, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 64750), "ⵅ䋈\ueecc㋼", "ꛈ", "\udac9柘뻆꣼").intern());
        String string = sb.toString();
        int i2 = f851 + 91;
        f850 = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        int i3 = 48 / 0;
        return string;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final ee m920() {
        int i = f851 + 69;
        int i2 = i % 128;
        f850 = i2;
        int i3 = i % 2;
        ee eeVar = this.f855;
        int i4 = i2 + 57;
        f851 = i4 % 128;
        int i5 = i4 % 2;
        return eeVar;
    }

    public fs(ee eeVar) {
        this.f855 = eeVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m919(int i, char c, String str, String str2, String str3) {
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
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f854) ^ ((long) f853)) ^ ((long) f852));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }
}
