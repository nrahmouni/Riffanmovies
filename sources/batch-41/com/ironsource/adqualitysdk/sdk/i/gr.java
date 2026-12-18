package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.protobuf.ByteString;
import com.my.target.common.MyTargetManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gr extends gi {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f50 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f51 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static short[] f52 = null;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f53 = 47;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f54 = 2034834784;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f55 = -1199171301;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static byte[] f56 = {-80, 67, -69, 78, -80, -87, 100, -78, 67, 72, -84, -80, 102, -111, -94, 125, 66, -65, -67, 67, -79, -120, 7, -78, 67, 72, -84, 80, -5, 8, -79, -126, 124, 67, -79, -53, 58, 49, -43, 41, 63, -56, 0, 0};

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻐ */
    public final String mo27() {
        int i = f50 + 21;
        f51 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m42((byte) ((-67) - View.combineMeasuredStates(0, 0)), (short) (ExpandableListView.getPackedPositionChild(0L) + 1), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 12, 1199171301 - TextUtils.indexOf("", "", 0), (ViewConfiguration.getWindowTouchSlop() >> 8) - 2034834685).intern();
        int i3 = f50 + 95;
        f51 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m42(byte b, short s, int i, int i2, int i3) {
        String string;
        synchronized (k.ﮐ) {
            StringBuilder sb = new StringBuilder();
            int i4 = f53;
            int i5 = i + i4;
            boolean z = i5 == -1;
            if (z) {
                byte[] bArr = f56;
                i5 = bArr != null ? (byte) (bArr[f55 + i2] + i4) : (short) (f52[f55 + i2] + i4);
            }
            if (i5 > 0) {
                k.ｋ = ((i2 + i5) - 2) + f55 + (z ? 1 : 0);
                k.ﻐ = b;
                char c = (char) (i3 + f54);
                k.ﾇ = c;
                sb.append(c);
                k.ﻛ = k.ﾇ;
                k.ﾒ = 1;
                while (k.ﾒ < i5) {
                    byte[] bArr2 = f56;
                    if (bArr2 != null) {
                        int i6 = k.ｋ;
                        k.ｋ = i6 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                    } else {
                        short[] sArr = f52;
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
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f51 + 37;
        f50 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m42((byte) (TextUtils.indexOf((CharSequence) "", '0') - 59), (short) Color.argb(0, 0, 0, 0), TextUtils.indexOf((CharSequence) "", '0', 0, 0) - 38, 1199171335 - MotionEvent.axisFromString(""), (-2034834676) - MotionEvent.axisFromString("")).intern();
        int i3 = f51 + 5;
        f50 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 != 0 ? (char) 6 : '\n') != 6) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f50 + 9;
        f51 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 != 0) {
            return MyTargetManager.class;
        }
        int i2 = 17 / 0;
        return MyTargetManager.class;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        ca caVar = new ca(mo28());
        int i = f50 + 1;
        f51 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        return caVar;
    }
}
