package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.material.transition.platform.TransitionUtils;
import com.google.protobuf.ByteString;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum hi {
    f123(-1),
    f126(0),
    f124(1),
    f122(2),
    f125(3),
    f119(4),
    f121(5),
    f118(6),
    f120(7);


    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f114 = 0;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f116 = 0;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f117 = 1;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private final int f127;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m67() {
        f114 = 93;
    }

    public static hi valueOf(String str) {
        int i = f116 + 121;
        f117 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 != 0) {
            return (hi) Enum.valueOf(hi.class, str);
        }
        Enum.valueOf(hi.class, str);
        throw null;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static hi[] valuesCustom() throws CloneNotSupportedException {
        int i = f117 + 41;
        f116 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 != 0 ? '\f' : '1') == '\f') {
            values().clone();
            throw null;
        }
        hi[] hiVarArr = (hi[]) values().clone();
        int i2 = f117 + 71;
        f116 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        return hiVarArr;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static hi m66(int i) {
        int i2 = f117;
        int i3 = i2 + 5;
        int i4 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        f116 = i4;
        int i5 = i3 % 2;
        switch (i) {
            case TransitionUtils.NO_DURATION /* -1 */:
                return f123;
            case 0:
                hi hiVar = f126;
                int i6 = i2 + 31;
                f116 = i6 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i7 = i6 % 2;
                return hiVar;
            case 1:
                hi hiVar2 = f124;
                int i8 = i4 + 87;
                f117 = i8 % ByteString.CONCATENATE_BY_COPY_SIZE;
                if ((i8 % 2 == 0 ? ')' : '<') != ')') {
                    return hiVar2;
                }
                int i9 = 84 / 0;
                return hiVar2;
            case 2:
                hi hiVar3 = f122;
                int i10 = i4 + 9;
                f117 = i10 % ByteString.CONCATENATE_BY_COPY_SIZE;
                if ((i10 % 2 == 0 ? (char) 24 : '<') != 24) {
                    return hiVar3;
                }
                throw null;
            case 3:
                return f125;
            case 4:
                return f119;
            case 5:
                return f121;
            case 6:
                return f118;
            case 7:
                return f120;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m68(int i, int i2, int i3, String str, boolean z) {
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
                cArr2[i5] = (char) (cArr2[i5] - f114);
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

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final int m69() {
        int i = f116;
        int i2 = i + 117;
        f117 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        int i4 = this.f127;
        int i5 = i + 89;
        f117 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i5 % 2 == 0 ? 'C' : 'H') == 'H') {
            return i4;
        }
        throw null;
    }

    static {
        m67();
        int i = f116 + 15;
        f117 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
    }

    hi(int i) {
        this.f127 = i;
    }
}
