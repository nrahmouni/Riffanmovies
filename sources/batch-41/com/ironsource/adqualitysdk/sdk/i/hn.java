package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.material.transition.platform.TransitionUtils;
import com.google.protobuf.ByteString;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum hn {
    f156(-1),
    f153(0),
    f155(1),
    f154(2),
    f152(3),
    f150(4),
    f151(5),
    f148(6);


    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private static int f142 = 1;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static char[] f143;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int f144;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static boolean f145;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static boolean f146;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f147;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private final int f157;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m78() {
        f146 = true;
        f145 = true;
        f147 = 113;
        f143 = new char[]{198, 191, 188, 192, 200, 186, 190, 178, 184, 182, 185, 197, 189, 199, 181, 193, 202, 179, 196, 180, 195};
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static hn m80(int i) {
        int i2 = f144 + 53;
        int i3 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        f142 = i3;
        int i4 = i2 % 2;
        switch (i) {
            case TransitionUtils.NO_DURATION /* -1 */:
                return f156;
            case 0:
                hn hnVar = f153;
                int i5 = i3 + 53;
                f144 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
                if (i5 % 2 == 0) {
                    return hnVar;
                }
                throw null;
            case 1:
                return f155;
            case 2:
                return f154;
            case 3:
                return f152;
            case 4:
                return f150;
            case 5:
                return f151;
            case 6:
                return f148;
            default:
                return null;
        }
    }

    public static hn valueOf(String str) {
        int i = f142 + 7;
        f144 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        hn hnVar = (hn) Enum.valueOf(hn.class, str);
        int i3 = f144 + 75;
        f142 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return hnVar;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static hn[] valuesCustom() {
        hn[] hnVarArr;
        int i = f142 + 97;
        f144 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 != 0) {
            hnVarArr = (hn[]) values().clone();
            int i2 = 79 / 0;
        } else {
            hnVarArr = (hn[]) values().clone();
        }
        int i3 = f144 + 83;
        f142 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return hnVarArr;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m79(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
            char[] cArr2 = f143;
            int i2 = f147;
            if (f145) {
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
            if (f146) {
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

    static {
        m78();
        int i = f142 + 89;
        f144 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
    }

    hn(int i) {
        this.f157 = i;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final int m81() {
        int i = f144 + 31;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f142 = i2;
        if (!(i % 2 != 0)) {
            throw null;
        }
        int i3 = this.f157;
        int i4 = i2 + 59;
        f144 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i4 % 2 != 0)) {
            return i3;
        }
        throw null;
    }
}
