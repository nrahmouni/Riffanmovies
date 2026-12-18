package tk;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: B64Code.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class d {
    public static final char[] a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
    public static final byte[] b = new byte[256];

    static {
        for (int i = 0; i < 256; i++) {
            b[i] = -1;
        }
        for (byte b2 = 0; b2 < 64; b2 = (byte) (b2 + 1)) {
            b[(byte) a[b2]] = b2;
        }
        b[61] = 0;
    }

    public static void b(String str, ByteArrayOutputStream byteArrayOutputStream) {
        if (str == null) {
            return;
        }
        if (byteArrayOutputStream == null) {
            throw new IllegalArgumentException("No outputstream for decoded bytes");
        }
        byte[] bArr = new byte[4];
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt == '=') {
                return;
            }
            if (!Character.isWhitespace(cCharAt)) {
                byte b2 = b[cCharAt];
                if (b2 < 0) {
                    throw new IllegalArgumentException("Not B64 encoded");
                }
                int i4 = i2 + 1;
                bArr[i2] = b2;
                if (i4 == 2) {
                    byteArrayOutputStream.write((bArr[1] >>> 4) | (bArr[0] << 2));
                } else if (i4 == 3) {
                    byteArrayOutputStream.write((bArr[1] << 4) | (bArr[2] >>> 2));
                } else if (i4 == 4) {
                    byteArrayOutputStream.write((bArr[2] << 6) | bArr[3]);
                    i2 = 0;
                }
                i2 = i4;
            }
            i = i3;
        }
    }

    public static byte[] c(String str) {
        if (str == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((str.length() * 4) / 3);
        b(str, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static String d(String str, String str2) throws UnsupportedEncodingException {
        return new String(e(str2 == null ? str.getBytes("ISO-8859-1") : str.getBytes(str2)));
    }

    public static char[] e(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        char[] cArr = new char[((length + 2) / 3) * 4];
        int i = (length / 3) * 3;
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            int i5 = i4 + 1;
            byte b3 = bArr[i4];
            int i6 = i5 + 1;
            byte b4 = bArr[i5];
            int i7 = i3 + 1;
            char[] cArr2 = a;
            cArr[i3] = cArr2[(b2 >>> 2) & 63];
            int i8 = i7 + 1;
            cArr[i7] = cArr2[((b2 << 4) & 63) | ((b3 >>> 4) & 15)];
            int i9 = i8 + 1;
            cArr[i8] = cArr2[((b3 << 2) & 63) | ((b4 >>> 6) & 3)];
            i3 = i9 + 1;
            cArr[i9] = cArr2[b4 & 63];
            i2 = i6;
        }
        if (length != i2) {
            int i10 = length % 3;
            if (i10 == 1) {
                byte b5 = bArr[i2];
                int i11 = i3 + 1;
                char[] cArr3 = a;
                cArr[i3] = cArr3[(b5 >>> 2) & 63];
                int i12 = i11 + 1;
                cArr[i11] = cArr3[(b5 << 4) & 63];
                cArr[i12] = '=';
                cArr[i12 + 1] = '=';
            } else if (i10 == 2) {
                int i13 = i2 + 1;
                byte b6 = bArr[i2];
                byte b7 = bArr[i13];
                int i14 = i3 + 1;
                char[] cArr4 = a;
                cArr[i3] = cArr4[(b6 >>> 2) & 63];
                int i15 = i14 + 1;
                cArr[i14] = cArr4[((b6 << 4) & 63) | ((b7 >>> 4) & 15)];
                cArr[i15] = cArr4[(b7 << 2) & 63];
                cArr[i15 + 1] = '=';
            }
        }
        return cArr;
    }

    public static String a(String str, String str2) throws UnsupportedEncodingException {
        byte[] bArrC = c(str);
        if (str2 == null) {
            return new String(bArrC);
        }
        return new String(bArrC, str2);
    }
}
