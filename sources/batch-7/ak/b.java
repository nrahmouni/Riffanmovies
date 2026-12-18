package ak;

/* JADX INFO: compiled from: Base64.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b {
    public static final char[] a = new String("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").toCharArray();
    public static char b = '=';

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f5c = "==";
    public static final byte[] d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, 64, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    public static byte[] b(byte[] bArr) throws Exception {
        int i = 0;
        boolean z = false;
        int i2 = 0;
        for (byte b2 : bArr) {
            byte b3 = d[b2];
            if (b3 == 64) {
                if (z) {
                    break;
                }
                z = true;
            } else {
                if (z) {
                    throw new Exception("Cannot found second char!");
                }
                if (b3 != -1) {
                    bArr[i2] = b3;
                    i2++;
                }
            }
        }
        int i3 = i2 >> 2;
        int i4 = i3 * 3;
        int i5 = i2 & 3;
        if (i5 == 1) {
            throw new Exception("Cannot found first char!");
        }
        if (i5 > 0) {
            i4 = (i4 + i5) - 1;
        }
        byte[] bArr2 = new byte[i4];
        int i6 = 0;
        byte b4 = 0;
        while (i3 > 0) {
            int i7 = i + 1;
            byte b5 = bArr[i];
            int i8 = i7 + 1;
            b4 = bArr[i7];
            int i9 = i8 + 1;
            byte b7 = bArr[i8];
            int i10 = i9 + 1;
            byte b8 = bArr[i9];
            int i11 = i6 + 1;
            bArr2[i6] = (byte) ((b5 << 2) | ((b4 >>> 4) & 3));
            int i12 = i11 + 1;
            bArr2[i11] = (byte) (((b4 & 15) << 4) | ((b7 >>> 2) & 15));
            i6 = i12 + 1;
            bArr2[i12] = (byte) (((b7 & 3) << 6) | b8);
            i3--;
            i = i10;
        }
        if (i5 >= 2) {
            int i13 = i + 1;
            byte b9 = bArr[i];
            int i14 = i13 + 1;
            byte b10 = bArr[i13];
            bArr2[i6] = (byte) ((b9 << 2) | ((b10 >>> 4) & 3));
            i = i14;
            i6++;
            b4 = b10;
        }
        if (i5 >= 3) {
            bArr2[i6] = (byte) (((bArr[i] >>> 2) & 15) | ((b4 & 15) << 4));
        }
        return bArr2;
    }

    public static byte[] a(String str) throws Exception {
        if (str.length() == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[str.length()];
        for (int length = str.length() - 1; length >= 0; length--) {
            bArr[length] = (byte) str.charAt(length);
        }
        return b(bArr);
    }
}
