package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.protobuf.ByteString;
import com.smaato.sdk.core.SmaatoSdk;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gu extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f67 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f69 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f70 = {'c', 46707, 27733, 8826, 55299, 36577, 17609, 64165, 45204, 26259, 7478, 54087, 35124, 16135, 62886, 43975, 25007, 6062, 52637, 33850, 14947, 61473, 42505, 23781, 4820, 51411, 32395, 13456, 60283, 62954, 17384, 39360, 55212, 11677, 31610};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f68 = -2780963532871125476L;

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        bx bxVar = new bx(mo28());
        int i = f69 + 63;
        f67 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        return bxVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m45(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f70[i2 + i3]) ^ (((long) i3) * f68)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻐ */
    public final String mo27() {
        int i = f67 + 115;
        f69 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m45(View.MeasureSpec.getSize(0) + 29, TextUtils.getTrimmedLength(""), (char) Color.blue(0)).intern();
        int i3 = f69 + 121;
        f67 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i3 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f69 + 33;
        f67 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m45((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 5, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 28, (char) (62874 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern();
        int i3 = f69 + 25;
        f67 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 != 0 ? 'H' : (char) 15) == 15) {
            return strIntern;
        }
        int i4 = 94 / 0;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f69 + 125;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f67 = i2;
        int i3 = i % 2;
        int i4 = i2 + 43;
        f69 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i4 % 2 == 0)) {
            return SmaatoSdk.class;
        }
        throw null;
    }
}
