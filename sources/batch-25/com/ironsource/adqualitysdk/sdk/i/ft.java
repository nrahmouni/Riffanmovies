package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ft extends fq {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f856 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f857 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f858 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f859 = 260;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f860 = {378, 357, 374, 292, 304, 319};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f861 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private List<ee> f862;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m921(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
            char[] cArr2 = f860;
            int i2 = f859;
            if (f858) {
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
            if (f861) {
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

    public final String toString() {
        int i = f857 + 87;
        f856 = i % 128;
        int i2 = i % 2;
        if (this.f862 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(m921(null, null, 127 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), "\u0084\u0083\u0082\u0081").intern());
            sb.append(TextUtils.join(m921(null, null, 127 - Color.blue(0), "\u0084\u0085").intern(), this.f862));
            sb.append(m921(null, null, TextUtils.indexOf("", "", 0, 0) + 127, "\u0086").intern());
            return sb.toString();
        }
        String strIntern = m921(null, null, 127 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "\u0086\u0084\u0083\u0082\u0081").intern();
        int i3 = f857 + 9;
        f856 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return strIntern;
        }
        int i4 = 2 / 0;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fq
    /* JADX INFO: renamed from: ｋ */
    public final du mo908(dr drVar, cp cpVar) {
        Iterator<ee> it;
        int i = f856 + R$styleable.AppCompatTheme_switchStyle;
        f857 = i % 128;
        if ((i % 2 != 0 ? '3' : (char) 11) != '3') {
            it = this.f862.iterator();
        } else {
            it = this.f862.iterator();
            int i2 = 83 / 0;
        }
        while (true) {
            el elVarM842 = null;
            if (!it.hasNext()) {
                return new du(null);
            }
            ee next = it.next();
            if (next instanceof el) {
                elVarM842 = (el) next;
                int i3 = f857 + 91;
                f856 = i3 % 128;
                int i4 = i3 % 2;
            } else {
                if (next instanceof dx) {
                    elVarM842 = ((dx) next).m842();
                }
            }
            if (elVarM842 != null) {
                int i5 = f857 + 43;
                f856 = i5 % 128;
                int i6 = i5 % 2;
                drVar.m819(Arrays.asList(elVarM842.m890()));
            }
            next.mo839(drVar, cpVar);
        }
    }

    public ft(List<ee> list) {
        this.f862 = list;
    }
}
