package okio.internal;

import java.util.Arrays;
import wh.p;

/* JADX INFO: compiled from: -Utf8.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class _Utf8Kt {
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
    
        if (((r16[r5] & 192) == 128) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x011c, code lost:
    
        if (((r16[r5] & 192) == 128) == false) goto L97;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String commonToUtf8String(byte[] r16, int r17, int r18) {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal._Utf8Kt.commonToUtf8String(byte[], int, int):java.lang.String");
    }

    public static final byte[] commonAsUtf8ToByteArray(String str) {
        int i;
        int i3;
        p.g(str, "<this>");
        byte[] bArr = new byte[str.length() * 4];
        int length = str.length();
        if (length > 0) {
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                char cCharAt = str.charAt(i4);
                if (p.i(cCharAt, 128) >= 0) {
                    int length2 = str.length();
                    int i6 = i4;
                    while (i4 < length2) {
                        char cCharAt2 = str.charAt(i4);
                        if (p.i(cCharAt2, 128) < 0) {
                            int i7 = i6 + 1;
                            bArr[i6] = (byte) cCharAt2;
                            i4++;
                            while (true) {
                                i6 = i7;
                                if (i4 >= length2 || p.i(str.charAt(i4), 128) >= 0) {
                                    break;
                                }
                                i7 = i6 + 1;
                                bArr[i6] = (byte) str.charAt(i4);
                                i4++;
                            }
                        } else {
                            if (p.i(cCharAt2, 2048) < 0) {
                                int i8 = i6 + 1;
                                bArr[i6] = (byte) ((cCharAt2 >> 6) | 192);
                                byte b = (byte) ((cCharAt2 & '?') | 128);
                                i = i8 + 1;
                                bArr[i8] = b;
                            } else {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                                    if (p.i(cCharAt2, 56319) <= 0 && length2 > (i3 = i4 + 1)) {
                                        char cCharAt3 = str.charAt(i3);
                                        if (56320 <= cCharAt3 && cCharAt3 <= 57343) {
                                            int iCharAt = ((cCharAt2 << '\n') + str.charAt(i3)) - 56613888;
                                            int i9 = i6 + 1;
                                            bArr[i6] = (byte) ((iCharAt >> 18) | 240);
                                            int i10 = i9 + 1;
                                            bArr[i9] = (byte) (((iCharAt >> 12) & 63) | 128);
                                            int i11 = i10 + 1;
                                            bArr[i10] = (byte) (((iCharAt >> 6) & 63) | 128);
                                            byte b2 = (byte) ((iCharAt & 63) | 128);
                                            i = i11 + 1;
                                            bArr[i11] = b2;
                                            i4 += 2;
                                        }
                                        i6 = i;
                                    }
                                    i = i6 + 1;
                                    bArr[i6] = 63;
                                } else {
                                    int i12 = i6 + 1;
                                    bArr[i6] = (byte) ((cCharAt2 >> '\f') | 224);
                                    int i13 = i12 + 1;
                                    bArr[i12] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                                    byte b3 = (byte) ((cCharAt2 & '?') | 128);
                                    i = i13 + 1;
                                    bArr[i13] = b3;
                                }
                            }
                            i4++;
                            i6 = i;
                        }
                    }
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, i6);
                    p.f(bArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
                    return bArrCopyOf;
                }
                bArr[i4] = (byte) cCharAt;
                if (i5 >= length) {
                    break;
                }
                i4 = i5;
            }
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr, str.length());
        p.f(bArrCopyOf2, "java.util.Arrays.copyOf(this, newSize)");
        return bArrCopyOf2;
    }

    public static /* synthetic */ String commonToUtf8String$default(byte[] bArr, int i, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = bArr.length;
        }
        return commonToUtf8String(bArr, i, i3);
    }
}
