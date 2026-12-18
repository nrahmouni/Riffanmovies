package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dy {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f656 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f657 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f658 = {':'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f659 = -370601061070029443L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private int f660;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private e f661;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f662;

    public enum e {
        f672,
        f671,
        f674,
        f673,
        f670,
        f665,
        f668,
        f666;


        /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
        private static int f663 = 1;

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        private static int f664;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static char[] f667;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public static void m858() {
            f667 = new char[]{')', 'P', 'S', 'X', 'O', 'H', 'G', 'B', 130, 128, 133, 141, 138, 131, 131, 131, 135, 140, 277, 276, 276, 275, 270, 271, 269, 141, 282, 276, 274, 273, 276, '#', 'F', 'K', 'M', 'K', 'Q', 'L', '4', 'n', 'o', 'k', 'p', 'y', 129, 252, 248, 253, 258, 260, 253, 'b', 191, 195, 203, 194};
        }

        public static e valueOf(String str) {
            int i = f663 + 53;
            f664 = i % 128;
            int i2 = i % 2;
            e eVar = (e) Enum.valueOf(e.class, str);
            int i3 = f664 + 97;
            f663 = i3 % 128;
            int i4 = i3 % 2;
            return eVar;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static e[] valuesCustom() {
            e[] eVarArr;
            int i = f663 + 49;
            f664 = i % 128;
            if (i % 2 == 0) {
                eVarArr = (e[]) values().clone();
            } else {
                eVarArr = (e[]) values().clone();
                int i2 = 37 / 0;
            }
            int i3 = f664 + 45;
            f663 = i3 % 128;
            if (i3 % 2 != 0) {
                return eVarArr;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m857(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
            String str2;
            Object bytes = str;
            if (str != null) {
                bytes = str.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            synchronized (h.ﾒ) {
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = iArr[2];
                int i4 = iArr[3];
                char[] cArr = new char[i2];
                System.arraycopy(f667, i, cArr, 0, i2);
                if (bArr != null) {
                    char[] cArr2 = new char[i2];
                    h.ﾇ = 0;
                    char c = 0;
                    while (true) {
                        int i5 = h.ﾇ;
                        if (i5 >= i2) {
                            break;
                        }
                        if (bArr[i5] == 1) {
                            cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                        } else {
                            cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                        }
                        c = cArr2[i5];
                        h.ﾇ = i5 + 1;
                    }
                    cArr = cArr2;
                }
                if (i4 > 0) {
                    char[] cArr3 = new char[i2];
                    System.arraycopy(cArr, 0, cArr3, 0, i2);
                    int i6 = i2 - i4;
                    System.arraycopy(cArr3, 0, cArr, i6, i4);
                    System.arraycopy(cArr3, i4, cArr, 0, i6);
                }
                if (z) {
                    char[] cArr4 = new char[i2];
                    h.ﾇ = 0;
                    while (true) {
                        int i7 = h.ﾇ;
                        if (i7 >= i2) {
                            break;
                        }
                        cArr4[i7] = cArr[(i2 - i7) - 1];
                        h.ﾇ = i7 + 1;
                    }
                    cArr = cArr4;
                }
                if (i3 > 0) {
                    h.ﾇ = 0;
                    while (true) {
                        int i8 = h.ﾇ;
                        if (i8 >= i2) {
                            break;
                        }
                        cArr[i8] = (char) (cArr[i8] - iArr[2]);
                        h.ﾇ = i8 + 1;
                    }
                }
                str2 = new String(cArr);
            }
            return str2;
        }

        static {
            m858();
            int i = f663 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
            f664 = i % 128;
            if (!(i % 2 != 0)) {
            } else {
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final boolean m852(String str) {
        int i = f657 + 5;
        f656 = i % 128;
        int i2 = i % 2;
        boolean zEquals = this.f662.equals(str);
        int i3 = f657 + 89;
        f656 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return zEquals;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final e m854() {
        int i = f656;
        int i2 = i + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f657 = i2 % 128;
        int i3 = i2 % 2;
        e eVar = this.f661;
        int i4 = i + 21;
        f657 = i4 % 128;
        if ((i4 % 2 == 0 ? (char) 14 : 'a') == 'a') {
            return eVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m843(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f658[i2 + i3]) ^ (((long) i3) * f659)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f661);
        sb.append(m843((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), View.resolveSizeAndState(0, 0, 0), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1)).intern());
        sb.append(this.f662);
        String string = sb.toString();
        int i = f657 + 87;
        f656 = i % 128;
        if ((i % 2 != 0 ? '<' : ':') != '<') {
            return string;
        }
        int i2 = 21 / 0;
        return string;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public final boolean m845() {
        int i = f656 + 63;
        f657 = i % 128;
        int i2 = i % 2;
        if ((m854() == e.f672 ? '5' : (char) 28) == '5') {
            int i3 = f656 + 43;
            f657 = i3 % 128;
            return (i3 % 2 == 0 ? '9' : (char) 1) != '9';
        }
        int i4 = f657 + 9;
        f656 = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final boolean m846() {
        int i = f656 + 75;
        f657 = i % 128;
        int i2 = i % 2;
        if ((m854() == e.f670 ? (char) 5 : (char) 2) == 5) {
            int i3 = f656 + 15;
            f657 = i3 % 128;
            return (i3 % 2 == 0 ? 'Q' : (char) 18) != 'Q';
        }
        int i4 = f657 + 47;
        f656 = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final boolean m847() {
        int i = f657 + 39;
        f656 = i % 128;
        if ((i % 2 != 0 ? 'H' : 'N') != 'N') {
            int i2 = 55 / 0;
            if ((m854() == e.f666 ? (char) 11 : (char) 20) != 20) {
                return true;
            }
        } else {
            if ((m854() == e.f666 ? 'T' : '\f') != '\f') {
                return true;
            }
        }
        int i3 = f656 + 71;
        f657 = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final boolean m849() {
        int i = f656 + 53;
        f657 = i % 128;
        int i2 = i % 2;
        if (m854() != e.f668) {
            return false;
        }
        int i3 = f657 + 33;
        f656 = i3 % 128;
        return !(i3 % 2 != 0);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final boolean m851() {
        int i = f656 + 63;
        f657 = i % 128;
        int i2 = i % 2;
        if (m854() == e.f673) {
            return true;
        }
        int i3 = f656 + 49;
        f657 = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final int m853() {
        int i = f657 + 53;
        f656 = i % 128;
        if (!(i % 2 != 0)) {
            return this.f660;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean m855() {
        int i = f656 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f657 = i % 128;
        if (i % 2 == 0) {
            m851();
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (m851()) {
            return true;
        }
        if ((!m846() ? 'c' : 'K') == 'K') {
            return true;
        }
        int i2 = f656 + 25;
        f657 = i2 % 128;
        if ((i2 % 2 == 0 ? '`' : 'Z') == 'Z') {
            return m850() || m849();
        }
        m850();
        try {
            throw null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m856() {
        int i = f656;
        int i2 = i + 55;
        f657 = i2 % 128;
        if ((i2 % 2 == 0 ? ' ' : '$') == ' ') {
            throw null;
        }
        String str = this.f662;
        int i3 = i + 19;
        f657 = i3 % 128;
        if (i3 % 2 != 0) {
            return str;
        }
        int i4 = 8 / 0;
        return str;
    }

    public dy(e eVar, String str, int i) {
        this.f661 = eVar;
        this.f662 = str;
        this.f660 = i;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public final boolean m844() {
        boolean z;
        char c;
        if (m854() == e.f671) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            int i = f657 + 17;
            f656 = i % 128;
            int i2 = i % 2;
            return false;
        }
        int i3 = f657 + 13;
        f656 = i3 % 128;
        if (i3 % 2 != 0) {
            c = 'U';
        } else {
            c = 'O';
        }
        if (c == 'O') {
            return true;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final boolean m848() {
        char c;
        char c2;
        boolean z;
        if (m854() == e.f674) {
            c = '*';
        } else {
            c = 'L';
        }
        if (c != 'L') {
            int i = f657 + 35;
            f656 = i % 128;
            if (i % 2 != 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return false;
            }
            return true;
        }
        int i2 = f657 + 35;
        f656 = i2 % 128;
        if (i2 % 2 != 0) {
            c2 = '\r';
        } else {
            c2 = ':';
        }
        if (c2 == ':') {
            return false;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final boolean m850() {
        boolean z;
        char c;
        if (m854() == e.f665) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        int i = f657 + 55;
        int i2 = i % 128;
        f656 = i2;
        int i3 = i % 2;
        int i4 = i2 + 37;
        f657 = i4 % 128;
        if (i4 % 2 == 0) {
            c = 'F';
        } else {
            c = '#';
        }
        if (c == '#') {
            return true;
        }
        throw null;
    }
}
