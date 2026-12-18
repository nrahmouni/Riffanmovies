package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.util.TypedValue;
import android.view.KeyEvent;
import com.google.protobuf.ByteString;
import jp.maio.sdk.android.MaioAds;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class go extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f38 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f39 = 54;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f40 = 1;

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i;
        int iNormalizeMetaState;
        int i2;
        int i3 = f40 + 81;
        f38 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i3 % 2 != 0)) {
            i = 2 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 4;
            i2 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 159;
        } else {
            i = 5 / (TypedValue.complexToFraction(1, 1.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(1, 1.0f, 0.0f) == 0.0f ? 0 : -1));
            iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 2;
            i2 = 27548 >> (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
        }
        String strIntern = m38(i, iNormalizeMetaState, i2, "\u0000\u0006\u0004\ufff8", false).intern();
        int i4 = f40 + 21;
        f38 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i5 = i4 % 2;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m38(int i, int i2, int i3, String str, boolean z) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.ﻛ) {
            char[] cArr2 = new char[i2];
            b.ｋ = 0;
            while (true) {
                int i4 = b.ｋ;
                if (i4 >= i2) {
                    break;
                }
                b.ﻐ = cArr[i4];
                cArr2[b.ｋ] = (char) (b.ﻐ + i3);
                int i5 = b.ｋ;
                cArr2[i5] = (char) (cArr2[i5] - f39);
                b.ｋ = i5 + 1;
            }
            if (i > 0) {
                b.ﾇ = i;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i6 = b.ﾇ;
                System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                int i7 = b.ﾇ;
                System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                b.ｋ = 0;
                while (true) {
                    int i8 = b.ｋ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr4[i8] = cArr2[(i2 - i8) - 1];
                    b.ｋ = i8 + 1;
                }
                cArr2 = cArr4;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻐ */
    public final String mo27() {
        int i = f38 + 39;
        f40 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m38(13 - (Process.myTid() >> 22), 27 - KeyEvent.getDeadChar(0, 0), 148 - Color.alpha(0), "\u0006\u0014\u0011\u000b\u0006\uffd0\uffef\u0003\u000b\u0011￣\u0006\u0015\f\u0012\uffd0\u000f\u0003\u000b\u0011\uffd0\u0015\u0006\r\uffd0\u0003\u0010", false).intern();
        int i3 = f40 + 11;
        f38 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 != 0 ? '3' : '-') != '3') {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        Class<MaioAds> cls;
        int i = f40;
        int i2 = i + 89;
        f38 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i2 % 2 != 0 ? '-' : ' ') != '-') {
            cls = MaioAds.class;
        } else {
            cls = MaioAds.class;
            int i3 = 33 / 0;
        }
        int i4 = i + 19;
        f38 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i4 % 2 != 0)) {
            return cls;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        bw bwVar = new bw(mo28());
        int i = f38 + 45;
        f40 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        return bwVar;
    }
}
