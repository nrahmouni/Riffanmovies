package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fb extends ef {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f794 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f795 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f796 = {'|'};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f797 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m904(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f796;
            char c = f794;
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
        byte windowTouchSlop;
        int iIndexOf;
        int i = f795 + 15;
        f797 = i % 128;
        if ((i % 2 == 0 ? 'X' : 'T') != 'X') {
            windowTouchSlop = (byte) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 63);
            iIndexOf = 1 - TextUtils.indexOf((CharSequence) "", '0');
        } else {
            windowTouchSlop = (byte) ((ViewConfiguration.getWindowTouchSlop() >> 81) + 75);
            iIndexOf = 0 << TextUtils.indexOf((CharSequence) "", '=');
        }
        return m904(windowTouchSlop, "»»", iIndexOf).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        int i = f797 + R$styleable.AppCompatTheme_textAppearanceListItem;
        f795 = i % 128;
        if (!(i % 2 == 0)) {
            m878().m873(drVar, cpVar).m836();
            throw null;
        }
        du duVarM873 = m878().m873(drVar, cpVar);
        if (!duVarM873.m836()) {
            return m877().m873(drVar, cpVar);
        }
        int i2 = f795 + 59;
        f797 = i2 % 128;
        if (!(i2 % 2 == 0)) {
            return duVarM873;
        }
        throw null;
    }

    public fb(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }
}
