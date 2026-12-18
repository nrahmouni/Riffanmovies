package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.protobuf.ByteString;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class gi {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f9 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f10 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f11 = 804813432;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f12 = 93;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f13 = 1391136142;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static byte[] f14 = {-82, 33, -50, -52, 100, -66, 95, 88, -51, 96, -47, -90, 24, 5};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static short[] f15;

    /* JADX INFO: renamed from: ﻐ */
    public abstract String mo27();

    /* JADX INFO: renamed from: ﻛ */
    public abstract String mo28();

    /* JADX INFO: renamed from: ｋ */
    public abstract Class mo29();

    /* JADX INFO: renamed from: ﾇ */
    public abstract bg mo30();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m31(byte b, short s, int i, int i2, int i3) {
        String string;
        synchronized (k.ﮐ) {
            StringBuilder sb = new StringBuilder();
            int i4 = f12;
            int i5 = i + i4;
            boolean z = i5 == -1;
            if (z) {
                byte[] bArr = f14;
                i5 = bArr != null ? (byte) (bArr[f13 + i2] + i4) : (short) (f15[f13 + i2] + i4);
            }
            if (i5 > 0) {
                k.ｋ = ((i2 + i5) - 2) + f13 + (z ? 1 : 0);
                k.ﻐ = b;
                char c = (char) (i3 + f11);
                k.ﾇ = c;
                sb.append(c);
                k.ﻛ = k.ﾇ;
                k.ﾒ = 1;
                while (k.ﾒ < i5) {
                    byte[] bArr2 = f14;
                    if (bArr2 != null) {
                        int i6 = k.ｋ;
                        k.ｋ = i6 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                    } else {
                        short[] sArr = f15;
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

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final jb.e m32() {
        StringBuilder sb = new StringBuilder();
        sb.append(m31((byte) ((-74) - (ViewConfiguration.getKeyRepeatDelay() >> 16)), (short) ((-23) - (ViewConfiguration.getFadingEdgeLength() >> 16)), (ViewConfiguration.getJumpTapTimeout() >> 16) - 94, (-1391136142) - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (-804813333) - Drawable.resolveOpacity(0, 0)).intern());
        sb.append(mo28());
        jb.e eVar = new jb.e(sb.toString(), m31((byte) (TextUtils.indexOf((CharSequence) "", '0') + 13), (short) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 11), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 93, Color.red(0) - 1391136131, (-804813378) - TextUtils.indexOf((CharSequence) "", '0')).intern());
        int i = f10 + 59;
        f9 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 != 0) {
            return eVar;
        }
        throw null;
    }
}
