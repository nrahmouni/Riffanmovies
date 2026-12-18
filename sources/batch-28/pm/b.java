package pm;

import io.bidmachine.utils.BMError;

/* JADX INFO: compiled from: HexBin.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b {
    public static byte[] a = new byte[255];
    public static byte[] b = new byte[16];

    public static byte[] c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        if (length % 2 != 0) {
            return null;
        }
        int i = length / 2;
        byte[] bArr2 = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 2;
            if (e(bArr[i3])) {
                int i4 = i3 + 1;
                if (e(bArr[i4])) {
                    byte[] bArr3 = a;
                    bArr2[i2] = (byte) ((bArr3[bArr[i3]] << 4) | bArr3[bArr[i4]]);
                    continue;
                }
            }
            return null;
        }
        return bArr2;
    }

    static {
        for (int i = 0; i < 255; i++) {
            a[i] = -1;
        }
        for (int i2 = 57; i2 >= 48; i2--) {
            a[i2] = (byte) (i2 - 48);
        }
        for (int i3 = 70; i3 >= 65; i3--) {
            a[i3] = (byte) ((i3 - 65) + 10);
        }
        for (int i4 = BMError.TIMEOUT; i4 >= 97; i4--) {
            a[i4] = (byte) ((i4 - 97) + 10);
        }
        for (int i5 = 0; i5 < 10; i5++) {
            b[i5] = (byte) (i5 + 48);
        }
        for (int i6 = 10; i6 <= 15; i6++) {
            b[i6] = (byte) ((i6 + 65) - 10);
        }
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return new String(d(bArr));
    }

    public static String b(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        String str2 = new String(d(bArr));
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (char c : str2.toCharArray()) {
            sb.append(c);
            if (i == 2) {
                sb.append(str);
                i = 1;
            } else {
                i++;
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    public static byte[] d(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length * 2];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            byte[] bArr3 = b;
            bArr2[i2] = bArr3[(bArr[i] >> 4) & 15];
            bArr2[i2 + 1] = bArr3[bArr[i] & 15];
        }
        return bArr2;
    }

    public static boolean e(byte b2) {
        return a[b2] != -1;
    }

    public static byte[] g(String str, String str2) {
        return c(str.replaceAll(str2, "").getBytes());
    }

    public static byte[] f(String str) {
        return c(str.getBytes());
    }
}
