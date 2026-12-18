package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class el extends ee {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f741 = 1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f742 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f743 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f744 = 286;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean f745 = true;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f746 = {355, 400, 397, 318, 387, 404, 383, 394, 403, 402, 391, 396, 389, 406, 398, 401};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f747;

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        try {
            return new du(drVar.m821(m890()));
        } catch (Exception e) {
            dt dtVar = cpVar.ｋ(m890());
            if (dtVar != null) {
                du duVar = new du(dtVar);
                int i = f741 + 29;
                f742 = i % 128;
                if (i % 2 == 0) {
                    return duVar;
                }
                throw null;
            }
            String str = cpVar.ﺙ();
            StringBuilder sb = new StringBuilder();
            sb.append(m889(null, null, (ViewConfiguration.getWindowTouchSlop() >> 8) + 127, "\u0084\u008c\u0083\u008b\u0090\u0090\u0085\u0082\u008f\u008e\u0085\u0084\u008d\u008c\u008b\u008a\u0087\u0089\u0088\u0087\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern());
            sb.append(this);
            sb.append(m872());
            cq.m569(str, sb.toString(), e);
            return new du(null);
        }
    }

    public final boolean equals(Object obj) {
        int i = f742;
        int i2 = i + 77;
        f741 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            int i3 = i + R$styleable.AppCompatTheme_windowActionModeOverlay;
            f741 = i3 % 128;
            int i4 = i3 % 2;
            if (!(el.class != obj.getClass())) {
                boolean zEquals = this.f747.equals(((el) obj).f747);
                int i5 = f742 + 33;
                f741 = i5 % 128;
                int i6 = i5 % 2;
                return zEquals;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = f741 + 77;
        f742 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        String str = this.f747;
        if ((str != null ? '.' : 'V') != '.') {
            return 0;
        }
        int iHashCode = str.hashCode();
        int i2 = f741 + 57;
        f742 = i2 % 128;
        int i3 = i2 % 2;
        return iHashCode;
    }

    public final String toString() {
        int i = f742 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f741 = i % 128;
        int i2 = i % 2;
        String strM890 = m890();
        int i3 = f742 + 7;
        f741 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return strM890;
        }
        int i4 = 60 / 0;
        return strM890;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m890() {
        int i = f741;
        int i2 = i + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f742 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.f747;
        int i4 = i + 85;
        f742 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public el(String str, dm dmVar) {
        super(dmVar);
        this.f747 = dw.m840(str);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m889(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (o.ｋ) {
            char[] cArr2 = f746;
            int i2 = f744;
            if (f745) {
                int length = bArr.length;
                o.ﾇ = length;
                char[] cArr3 = new char[length];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i3 = o.ﾒ;
                    int i4 = o.ﾇ - 1;
                    int i5 = o.ﾒ;
                    cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                    o.ﾒ = i5 + 1;
                }
                return new String(cArr3);
            }
            if (f743) {
                int length2 = cArr.length;
                o.ﾇ = length2;
                char[] cArr4 = new char[length2];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i6 = o.ﾒ;
                    int i7 = o.ﾇ - 1;
                    int i8 = o.ﾒ;
                    cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                    o.ﾒ = i8 + 1;
                }
                return new String(cArr4);
            }
            int length3 = iArr.length;
            o.ﾇ = length3;
            char[] cArr5 = new char[length3];
            o.ﾒ = 0;
            while (o.ﾒ < o.ﾇ) {
                int i9 = o.ﾒ;
                int i10 = o.ﾇ - 1;
                int i11 = o.ﾒ;
                cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                o.ﾒ = i11 + 1;
            }
            return new String(cArr5);
        }
    }
}
