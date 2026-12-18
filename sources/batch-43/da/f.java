package da;

/* JADX INFO: compiled from: Base64Util.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f {
    public static char[] a = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=".toCharArray();
    public static byte[] b = new byte[256];

    public static char[] b(byte[] bArr) {
        boolean z;
        char[] cArr = new char[((bArr.length + 2) / 3) * 4];
        int i = 0;
        int i2 = 0;
        while (i < bArr.length) {
            int i3 = (bArr[i] & 255) << 8;
            int i5 = i + 1;
            boolean z2 = true;
            if (i5 < bArr.length) {
                i3 |= bArr[i5] & 255;
                z = true;
            } else {
                z = false;
            }
            int i6 = i3 << 8;
            int i7 = i + 2;
            if (i7 < bArr.length) {
                i6 |= bArr[i7] & 255;
            } else {
                z2 = false;
            }
            int i8 = i2 + 3;
            char[] cArr2 = a;
            int i10 = 64;
            cArr[i8] = cArr2[z2 ? i6 & 63 : 64];
            int i11 = i6 >> 6;
            int i12 = i2 + 2;
            if (z) {
                i10 = i11 & 63;
            }
            cArr[i12] = cArr2[i10];
            int i13 = i11 >> 6;
            cArr[i2 + 1] = cArr2[i13 & 63];
            cArr[i2 + 0] = cArr2[(i13 >> 6) & 63];
            i += 3;
            i2 += 4;
        }
        return cArr;
    }

    static {
        for (int i = 0; i < 256; i++) {
            b[i] = -1;
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            b[i2] = (byte) (i2 - 65);
        }
        for (int i3 = 97; i3 <= 122; i3++) {
            b[i3] = (byte) ((i3 + 26) - 97);
        }
        for (int i5 = 48; i5 <= 57; i5++) {
            b[i5] = (byte) ((i5 + 52) - 48);
        }
        byte[] bArr = b;
        bArr[43] = 62;
        bArr[47] = 63;
    }

    public static String a(String str) {
        return new String(b(str.getBytes()));
    }
}
