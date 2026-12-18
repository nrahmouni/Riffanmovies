package com.yk.e.util;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class Base64Utils {
    private static final int EIGHTBIT = 8;
    private static final int FOURBYTE = 4;
    private static final char PAD = '=';
    private static final int SIGN = -128;
    private static final int SIXTEENBIT = 16;
    private static final int TWENTYFOURBITGROUP = 24;
    private static final boolean fDebug = false;
    private static final int BASELENGTH = 128;
    private static final byte[] base64Alphabet = new byte[BASELENGTH];
    private static final int LOOKUPLENGTH = 64;
    private static final char[] lookUpBase64Alphabet = new char[LOOKUPLENGTH];

    public static byte[] decode(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int iRemoveWhiteSpace = removeWhiteSpace(charArray);
        if (iRemoveWhiteSpace % 4 != 0) {
            return null;
        }
        int i2 = iRemoveWhiteSpace / 4;
        if (i2 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i2 * 3];
        int i4 = 0;
        int i5 = 0;
        int i7 = 0;
        while (i4 < i2 - 1) {
            int i8 = i5 + 1;
            char c = charArray[i5];
            if (isData(c)) {
                int i9 = i8 + 1;
                char c2 = charArray[i8];
                if (isData(c2)) {
                    int i10 = i9 + 1;
                    char c3 = charArray[i9];
                    if (isData(c3)) {
                        int i11 = i10 + 1;
                        char c4 = charArray[i10];
                        if (isData(c4)) {
                            byte[] bArr2 = base64Alphabet;
                            byte b = bArr2[c];
                            byte b2 = bArr2[c2];
                            byte b3 = bArr2[c3];
                            byte b4 = bArr2[c4];
                            int i12 = i7 + 1;
                            bArr[i7] = (byte) ((b << 2) | (b2 >> 4));
                            int i13 = i12 + 1;
                            bArr[i12] = (byte) (((b2 & 15) << 4) | ((b3 >> 2) & 15));
                            i7 = i13 + 1;
                            bArr[i13] = (byte) ((b3 << 6) | b4);
                            i4++;
                            i5 = i11;
                        }
                    }
                }
            }
            return null;
        }
        int i14 = i5 + 1;
        char c5 = charArray[i5];
        if (!isData(c5)) {
            return null;
        }
        int i15 = i14 + 1;
        char c6 = charArray[i14];
        if (!isData(c6)) {
            return null;
        }
        byte[] bArr3 = base64Alphabet;
        byte b5 = bArr3[c5];
        byte b6 = bArr3[c6];
        int i16 = i15 + 1;
        char c7 = charArray[i15];
        char c8 = charArray[i16];
        if (isData(c7) && isData(c8)) {
            byte b7 = bArr3[c7];
            byte b8 = bArr3[c8];
            int i17 = i7 + 1;
            bArr[i7] = (byte) ((b5 << 2) | (b6 >> 4));
            bArr[i17] = (byte) (((b6 & 15) << 4) | ((b7 >> 2) & 15));
            bArr[i17 + 1] = (byte) (b8 | (b7 << 6));
            return bArr;
        }
        if (isPad(c7) && isPad(c8)) {
            if ((b6 & 15) != 0) {
                return null;
            }
            int i18 = i4 * 3;
            byte[] bArr4 = new byte[i18 + 1];
            System.arraycopy(bArr, 0, bArr4, 0, i18);
            bArr4[i7] = (byte) ((b5 << 2) | (b6 >> 4));
            return bArr4;
        }
        if (isPad(c7) || !isPad(c8)) {
            return null;
        }
        byte b9 = bArr3[c7];
        if ((b9 & 3) != 0) {
            return null;
        }
        int i19 = i4 * 3;
        byte[] bArr5 = new byte[i19 + 2];
        System.arraycopy(bArr, 0, bArr5, 0, i19);
        bArr5[i7] = (byte) ((b5 << 2) | (b6 >> 4));
        bArr5[i7 + 1] = (byte) (((b9 >> 2) & 15) | ((b6 & 15) << 4));
        return bArr5;
    }

    private static boolean isPad(char c) {
        return c == '=';
    }

    private static boolean isWhiteSpace(char c) {
        return c == ' ' || c == '\r' || c == '\n' || c == '\t';
    }

    private static int removeWhiteSpace(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i2 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (!isWhiteSpace(cArr[i4])) {
                cArr[i2] = cArr[i4];
                i2++;
            }
        }
        return i2;
    }

    static {
        int i2;
        int i4;
        int i5 = 0;
        for (int i7 = 0; i7 < BASELENGTH; i7++) {
            base64Alphabet[i7] = -1;
        }
        for (int i8 = 90; i8 >= 65; i8--) {
            base64Alphabet[i8] = (byte) (i8 - 65);
        }
        int i9 = 122;
        while (true) {
            i2 = 26;
            if (i9 < 97) {
                break;
            }
            base64Alphabet[i9] = (byte) ((i9 - 97) + 26);
            i9--;
        }
        int i10 = 57;
        while (true) {
            i4 = 52;
            if (i10 < 48) {
                break;
            }
            base64Alphabet[i10] = (byte) ((i10 - 48) + 52);
            i10--;
        }
        byte[] bArr = base64Alphabet;
        bArr[43] = 62;
        bArr[47] = 63;
        for (int i11 = 0; i11 <= 25; i11++) {
            lookUpBase64Alphabet[i11] = (char) (i11 + 65);
        }
        int i12 = 0;
        while (i2 <= 51) {
            lookUpBase64Alphabet[i2] = (char) (i12 + 97);
            i2++;
            i12++;
        }
        while (i4 <= 61) {
            lookUpBase64Alphabet[i4] = (char) (i5 + 48);
            i4++;
            i5++;
        }
        char[] cArr = lookUpBase64Alphabet;
        cArr[62] = '+';
        cArr[63] = '/';
    }

    public static String encode(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length * 8;
        if (length == 0) {
            return "";
        }
        int i2 = length % TWENTYFOURBITGROUP;
        int i4 = length / TWENTYFOURBITGROUP;
        char[] cArr = new char[(i2 != 0 ? i4 + 1 : i4) * 4];
        int i5 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i5 < i4) {
            int i9 = i7 + 1;
            byte b = bArr[i7];
            int i10 = i9 + 1;
            byte b2 = bArr[i9];
            int i11 = i10 + 1;
            byte b3 = bArr[i10];
            byte b4 = (byte) (b2 & 15);
            byte b5 = (byte) (b & 3);
            int i12 = b & (-128);
            int i13 = b >> 2;
            if (i12 != 0) {
                i13 ^= 192;
            }
            byte b6 = (byte) i13;
            int i14 = b2 & (-128);
            int i15 = b2 >> 4;
            if (i14 != 0) {
                i15 ^= 240;
            }
            byte b7 = (byte) i15;
            int i16 = (b3 & (-128)) == 0 ? b3 >> 6 : (b3 >> 6) ^ 252;
            int i17 = i8 + 1;
            char[] cArr2 = lookUpBase64Alphabet;
            cArr[i8] = cArr2[b6];
            int i18 = i17 + 1;
            cArr[i17] = cArr2[(b5 << 4) | b7];
            int i19 = i18 + 1;
            cArr[i18] = cArr2[(b4 << 2) | ((byte) i16)];
            cArr[i19] = cArr2[b3 & 63];
            i5++;
            i8 = i19 + 1;
            i7 = i11;
        }
        if (i2 == 8) {
            byte b8 = bArr[i7];
            byte b9 = (byte) (b8 & 3);
            int i20 = b8 & (-128);
            int i21 = b8 >> 2;
            if (i20 != 0) {
                i21 ^= 192;
            }
            int i22 = i8 + 1;
            char[] cArr3 = lookUpBase64Alphabet;
            cArr[i8] = cArr3[(byte) i21];
            int i23 = i22 + 1;
            cArr[i22] = cArr3[b9 << 4];
            cArr[i23] = PAD;
            cArr[i23 + 1] = PAD;
        } else if (i2 == 16) {
            byte b10 = bArr[i7];
            byte b11 = bArr[i7 + 1];
            byte b12 = (byte) (b11 & 15);
            byte b13 = (byte) (b10 & 3);
            int i24 = b10 & (-128);
            int i25 = b10 >> 2;
            if (i24 != 0) {
                i25 ^= 192;
            }
            byte b14 = (byte) i25;
            int i26 = b11 & (-128);
            int i27 = b11 >> 4;
            if (i26 != 0) {
                i27 ^= 240;
            }
            int i28 = i8 + 1;
            char[] cArr4 = lookUpBase64Alphabet;
            cArr[i8] = cArr4[b14];
            int i29 = i28 + 1;
            cArr[i28] = cArr4[((byte) i27) | (b13 << 4)];
            cArr[i29] = cArr4[b12 << 2];
            cArr[i29 + 1] = PAD;
        }
        return new String(cArr);
    }

    private static boolean isData(char c) {
        return c < BASELENGTH && base64Alphabet[c] != -1;
    }
}
