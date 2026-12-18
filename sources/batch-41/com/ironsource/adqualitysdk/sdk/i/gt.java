package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.protobuf.ByteString;
import tv.superawesome.sdk.publisher.AwesomeAds;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gt extends gi {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f60 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f61 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f62 = -157851946;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static short[] f63 = null;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static byte[] f64 = {15, 35, -36, -8, -2, -4, 14, -18, 54, 19, -68, 13, -3, -11, 10, -3, 10, -19, 5, 66, -61, 7, -15, 69, -55, -8, -2, -4, 14, -18, 22, -17, 13, -11, -5, 2, 69, -72, 2, -8, -2, -4, 14, -18, 22, -17, 13, -11, -5, 2, 0, 0};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f65 = 75;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f66 = 409191572;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m44(byte b, short s, int i, int i2, int i3) {
        String string;
        synchronized (k.ﮐ) {
            StringBuilder sb = new StringBuilder();
            int i4 = f65;
            int i5 = i + i4;
            boolean z = i5 == -1;
            if (z) {
                byte[] bArr = f64;
                i5 = bArr != null ? (byte) (bArr[f62 + i2] + i4) : (short) (f63[f62 + i2] + i4);
            }
            if (i5 > 0) {
                k.ｋ = ((i2 + i5) - 2) + f62 + (z ? 1 : 0);
                k.ﻐ = b;
                char c = (char) (i3 + f66);
                k.ﾇ = c;
                sb.append(c);
                k.ﻛ = k.ﾇ;
                k.ﾒ = 1;
                while (k.ﾒ < i5) {
                    byte[] bArr2 = f64;
                    if (bArr2 != null) {
                        int i6 = k.ｋ;
                        k.ｋ = i6 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                    } else {
                        short[] sArr = f63;
                        int i7 = k.ｋ;
                        k.ｋ = i7 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((short) (sArr[i7] + s)) ^ k.ﻐ));
                    }
                    sb.append(k.ﾇ);
                    k.ﻛ = k.ﾇ;
                    k.ﾒ++;
                }
            }
            string = sb.toString();
        }
        return string;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻐ */
    public final String mo27() {
        int i = f60 + 39;
        f61 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m44((byte) (ViewConfiguration.getWindowTouchSlop() >> 8), (short) KeyEvent.normalizeMetaState(0), TextUtils.indexOf("", "") - 35, (ViewConfiguration.getWindowTouchSlop() >> 8) + 157851946, (-409191456) - TextUtils.indexOf("", "", 0, 0)).intern();
        int i3 = f60 + 69;
        f61 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 != 0 ? (char) 1 : '8') != 1) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f60 + 95;
        f61 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m44((byte) (ViewConfiguration.getScrollDefaultDelay() >> 16), (short) (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 63, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 157851985, ExpandableListView.getPackedPositionChild(0L) - 409191456).intern();
        int i3 = f61 + 39;
        f60 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f61 + 19;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f60 = i2;
        if (i % 2 == 0) {
            throw null;
        }
        int i3 = i2 + 73;
        f61 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 != 0 ? '\t' : (char) 20) != '\t') {
            return AwesomeAds.class;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        cf cfVar = new cf(mo28());
        int i = f61 + 9;
        f60 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        return cfVar;
    }
}
