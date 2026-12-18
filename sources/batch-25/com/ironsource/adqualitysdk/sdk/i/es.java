package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.util.TypedValue;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class es extends ek {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f759 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f760 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f761 = {'='};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f762 = 1;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if ((r5 == 0) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        r1 = r1 + 87;
        com.ironsource.adqualitysdk.sdk.i.es.f762 = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0029, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r5 == 0) goto L15;
     */
    @Override // com.ironsource.adqualitysdk.sdk.i.ek
    /* JADX INFO: renamed from: ﻛ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo886(int r5) {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.es.f762
            int r0 = r0 + 125
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.es.f760 = r1
            int r0 = r0 % 2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r3
        L11:
            if (r0 == r2) goto L16
            if (r5 != 0) goto L29
            goto L20
        L16:
            r0 = 50
            int r0 = r0 / r3
            if (r5 != 0) goto L1d
            r5 = r2
            goto L1e
        L1d:
            r5 = r3
        L1e:
            if (r5 == 0) goto L29
        L20:
            int r1 = r1 + 87
            int r5 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.es.f762 = r5
            int r1 = r1 % 2
            return r2
        L29:
            return r3
        L2a:
            r5 = move-exception
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.es.mo886(int):boolean");
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ek
    /* JADX INFO: renamed from: ﾇ */
    public final boolean mo888(String str, String str2) {
        int i = f762 + R$styleable.AppCompatTheme_toolbarStyle;
        f760 = i % 128;
        if (!(i % 2 == 0)) {
            str.equals(str2);
            throw null;
        }
        boolean zEquals = str.equals(str2);
        int i2 = f760 + R$styleable.AppCompatTheme_textAppearanceListItem;
        f762 = i2 % 128;
        int i3 = i2 % 2;
        return zEquals;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m896(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f761;
            char c = f759;
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i--;
                cArr3[i] = (char) (cArr[i] - b);
            }
            if (i > 1) {
                i.ﾒ = 0;
                while (true) {
                    int i2 = i.ﾒ;
                    if (i2 >= i) {
                        break;
                    }
                    i.ﾇ = cArr[i2];
                    i.ﻛ = cArr[i.ﾒ + 1];
                    if (i.ﾇ == i.ﻛ) {
                        cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                        cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                    } else {
                        i.ｋ = i.ﾇ / c;
                        i.ﱟ = i.ﾇ % c;
                        i.ﻐ = i.ﻛ / c;
                        i.ﮐ = i.ﻛ % c;
                        if (i.ﱟ == i.ﮐ) {
                            i.ｋ = ((i.ｋ + c) - 1) % c;
                            i.ﻐ = ((i.ﻐ + c) - 1) % c;
                            int i3 = (i.ｋ * c) + i.ﱟ;
                            int i4 = (i.ﻐ * c) + i.ﮐ;
                            int i5 = i.ﾒ;
                            cArr3[i5] = cArr2[i3];
                            cArr3[i5 + 1] = cArr2[i4];
                        } else if (i.ｋ == i.ﻐ) {
                            i.ﱟ = ((i.ﱟ + c) - 1) % c;
                            i.ﮐ = ((i.ﮐ + c) - 1) % c;
                            int i6 = (i.ｋ * c) + i.ﱟ;
                            int i7 = (i.ﻐ * c) + i.ﮐ;
                            int i8 = i.ﾒ;
                            cArr3[i8] = cArr2[i6];
                            cArr3[i8 + 1] = cArr2[i7];
                        } else {
                            int i9 = (i.ｋ * c) + i.ﮐ;
                            int i10 = (i.ﻐ * c) + i.ﱟ;
                            int i11 = i.ﾒ;
                            cArr3[i11] = cArr2[i9];
                            cArr3[i11 + 1] = cArr2[i10];
                        }
                    }
                    i.ﾒ += 2;
                }
            }
            str2 = new String(cArr3);
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo876() {
        byte offsetBefore;
        int i;
        int i2 = f760 + 13;
        f762 = i2 % 128;
        if (!(i2 % 2 != 0)) {
            offsetBefore = (byte) (R$styleable.AppCompatTheme_windowFixedHeightMinor >> TextUtils.getOffsetBefore("", 1));
            i = 5 % (TypedValue.complexToFraction(1, 2.0f, 0.0f) > 1.0f ? 1 : (TypedValue.complexToFraction(1, 2.0f, 0.0f) == 1.0f ? 0 : -1));
        } else {
            offsetBefore = (byte) (TextUtils.getOffsetBefore("", 0) + 67);
            i = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2;
        }
        String strIntern = m896(offsetBefore, "\u0080\u0080", i).intern();
        int i3 = f760 + 57;
        f762 = i3 % 128;
        int i4 = i3 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ek
    /* JADX INFO: renamed from: ﻛ */
    public final boolean mo887(Object obj, Object obj2) {
        int i = f762;
        int i2 = i + 39;
        f760 = i2 % 128;
        int i3 = i2 % 2;
        if (obj == obj2) {
            int i4 = i + 83;
            f760 = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = i + 1;
        f760 = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public es(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }
}
