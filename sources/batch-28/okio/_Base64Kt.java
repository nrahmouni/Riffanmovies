package okio;

import java.util.Arrays;
import wh.p;

/* JADX INFO: compiled from: -Base64.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class _Base64Kt {
    private static final byte[] BASE64;
    private static final byte[] BASE64_URL_SAFE;

    public static /* synthetic */ void getBASE64$annotations() {
    }

    public static /* synthetic */ void getBASE64_URL_SAFE$annotations() {
    }

    static {
        ByteString.Companion companion = ByteString.Companion;
        BASE64 = companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").getData$okio();
        BASE64_URL_SAFE = companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").getData$okio();
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:87:0x00b3 */
    public static final byte[] decodeBase64ToArray(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        char cCharAt;
        p.g(str, "<this>");
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i5 = (int) ((((long) length) * 6) / 8);
        byte[] bArr = new byte[i5];
        if (length > 0) {
            int i6 = 0;
            i2 = 0;
            int i7 = 0;
            int i8 = 0;
            while (true) {
                int i9 = i6 + 1;
                char cCharAt2 = str.charAt(i6);
                if ('A' <= cCharAt2 && cCharAt2 <= 'Z') {
                    i4 = cCharAt2 - 'A';
                } else {
                    if ('a' <= cCharAt2 && cCharAt2 <= 'z') {
                        i4 = cCharAt2 - 'G';
                    } else {
                        if ('0' <= cCharAt2 && cCharAt2 <= '9') {
                            i4 = cCharAt2 + 4;
                        } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                            i4 = 62;
                        } else {
                            if (cCharAt2 == '/' || cCharAt2 == '_') {
                                i4 = 63;
                            } else if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                                return null;
                            }
                            if (i9 >= length) {
                                i = i7;
                                i3 = i8;
                                break;
                            }
                            i6 = i9;
                        }
                    }
                }
                i8 = (i8 << 6) | i4;
                i7++;
                if (i7 % 4 == 0) {
                    int i10 = i2 + 1;
                    bArr[i2] = (byte) (i8 >> 16);
                    int i11 = i10 + 1;
                    bArr[i10] = (byte) (i8 >> 8);
                    i2 = i11 + 1;
                    bArr[i11] = (byte) i8;
                }
                if (i9 >= length) {
                    i = i7;
                    i3 = i8;
                    break;
                }
                i6 = i9;
            }
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
        }
        int i12 = i % 4;
        if (i12 == 1) {
            return null;
        }
        if (i12 == 2) {
            bArr[i2] = (byte) ((i3 << 12) >> 16);
            i2++;
        } else if (i12 == 3) {
            int i13 = i3 << 6;
            int i14 = i2 + 1;
            bArr[i2] = (byte) (i13 >> 16);
            i2 = i14 + 1;
            bArr[i14] = (byte) (i13 >> 8);
        }
        if (i2 == i5) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
        p.f(bArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
        return bArrCopyOf;
    }

    public static final String encodeBase64(byte[] bArr, byte[] bArr2) {
        p.g(bArr, "<this>");
        p.g(bArr2, "map");
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            byte b = bArr[i];
            int i4 = i3 + 1;
            byte b2 = bArr[i3];
            int i5 = i4 + 1;
            byte b3 = bArr[i4];
            int i6 = i2 + 1;
            bArr3[i2] = bArr2[(b & 255) >> 2];
            int i7 = i6 + 1;
            bArr3[i6] = bArr2[((b & 3) << 4) | ((b2 & 255) >> 4)];
            int i8 = i7 + 1;
            bArr3[i7] = bArr2[((b2 & 15) << 2) | ((b3 & 255) >> 6)];
            i2 = i8 + 1;
            bArr3[i8] = bArr2[b3 & 63];
            i = i5;
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b4 = bArr[i];
            int i9 = i2 + 1;
            bArr3[i2] = bArr2[(b4 & 255) >> 2];
            int i10 = i9 + 1;
            bArr3[i9] = bArr2[(b4 & 3) << 4];
            byte b5 = (byte) 61;
            bArr3[i10] = b5;
            bArr3[i10 + 1] = b5;
        } else if (length2 == 2) {
            int i11 = i + 1;
            byte b6 = bArr[i];
            byte b7 = bArr[i11];
            int i12 = i2 + 1;
            bArr3[i2] = bArr2[(b6 & 255) >> 2];
            int i13 = i12 + 1;
            bArr3[i12] = bArr2[((b6 & 3) << 4) | ((b7 & 255) >> 4)];
            bArr3[i13] = bArr2[(b7 & 15) << 2];
            bArr3[i13 + 1] = (byte) 61;
        }
        return _JvmPlatformKt.toUtf8String(bArr3);
    }

    public static /* synthetic */ String encodeBase64$default(byte[] bArr, byte[] bArr2, int i, Object obj) {
        if ((i & 1) != 0) {
            bArr2 = BASE64;
        }
        return encodeBase64(bArr, bArr2);
    }

    public static final byte[] getBASE64() {
        return BASE64;
    }

    public static final byte[] getBASE64_URL_SAFE() {
        return BASE64_URL_SAFE;
    }
}
