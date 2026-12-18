package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.google.protobuf.ByteString;
import com.inmobi.sdk.InMobiSdk;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gj extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f16 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f17 = 53208;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f18 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f19 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f20;

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f16 + 29;
        f19 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m33(TextUtils.getOffsetAfter("", 0), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 23584), "꽀舥Ἅ剜", "뽃녫㟃ꖯ젖\ue2d3", "\u0000\u0000\u0000\u0000").intern();
        int i3 = f16 + 95;
        f19 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i3 % 2 != 0) {
            return strIntern;
        }
        int i4 = 24 / 0;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m33(int i, char c, String str, String str2, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (j.ﾒ) {
            char[] cArr4 = (char[]) cArr3.clone();
            char[] cArr5 = (char[]) cArr.clone();
            cArr4[0] = (char) (c ^ cArr4[0]);
            cArr5[2] = (char) (cArr5[2] + ((char) i));
            int length = cArr2.length;
            char[] cArr6 = new char[length];
            j.ﻐ = 0;
            while (true) {
                int i2 = j.ﻐ;
                if (i2 < length) {
                    int i3 = (i2 + 2) % 4;
                    int i4 = (i2 + 3) % 4;
                    int i5 = cArr4[i2 % 4] * 32718;
                    char c2 = cArr5[i3];
                    char c3 = (char) ((i5 + c2) % 65535);
                    j.ｋ = c3;
                    cArr5[i4] = (char) (((cArr4[i4] * 32718) + c2) / 65535);
                    cArr4[i4] = c3;
                    int i6 = j.ﻐ;
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f20) ^ ((long) f18)) ^ ((long) f17));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻐ */
    public final String mo27() {
        int i = f19 + 5;
        f16 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m33(KeyEvent.normalizeMetaState(0), (char) (MotionEvent.axisFromString("") + 1), "뎉\ue88bۇ\ue837", "ݤ㍗䖓팥퉐扢ꓘ㉇빾۰\uf359轢\udb33㍚⏣欰籿⮐\ue6b5\ufde7璼ꑜﭭꛢ", "\u0000\u0000\u0000\u0000").intern();
        int i3 = f16 + 77;
        f19 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f16;
        int i2 = i + 63;
        f19 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        int i4 = i + 11;
        f19 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i5 = i4 % 2;
        return InMobiSdk.class;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        br brVar = new br(mo28());
        int i = f16 + 73;
        f19 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        return brVar;
    }
}
