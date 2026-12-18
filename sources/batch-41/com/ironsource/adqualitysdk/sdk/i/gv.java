package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.google.protobuf.ByteString;
import com.tapjoy.Tapjoy;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gv extends gi {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f71 = 4;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f72 = {'c', 'o', 'm', '.', 't', 'a', 'p', 'j', 'y', 'T', 'd', 'e', 'f', 'g', 'h', 'i'};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f73 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f74;

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f74 + 41;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f73 = i2;
        int i3 = i % 2;
        int i4 = i2 + 25;
        f74 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i5 = i4 % 2;
        return Tapjoy.class;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m46(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f72;
            char c = f71;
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

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻐ */
    public final String mo27() {
        byte longPressTimeout;
        int longPressTimeout2;
        int i = f74 + 27;
        f73 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i % 2 == 0)) {
            longPressTimeout = (byte) (119 - (ViewConfiguration.getLongPressTimeout() >> 16));
            longPressTimeout2 = (ViewConfiguration.getLongPressTimeout() >> 16) + 17;
        } else {
            longPressTimeout = (byte) ((ViewConfiguration.getLongPressTimeout() % 16) * 28);
            longPressTimeout2 = 103 / (ViewConfiguration.getLongPressTimeout() % 19);
        }
        String strIntern = m46(longPressTimeout, "\u0001\u0002\u0003\u0000\u0005\u0006\u0007\u0004\u0000\t\u0001\u000b\u0006\u0007\u0005\u0003ð", longPressTimeout2).intern();
        int i2 = f74 + 25;
        f73 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f74 + 47;
        f73 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m46((byte) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 21), "\u0005\u0006\u0007\u0004\u0000\t", TextUtils.indexOf("", "") + 6).intern();
        int i3 = f74 + 95;
        f73 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 == 0 ? 'N' : (char) 23) != 'N') {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        ce ceVar = new ce(mo28());
        int i = f73 + 27;
        f74 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 == 0) {
            return ceVar;
        }
        throw null;
    }
}
