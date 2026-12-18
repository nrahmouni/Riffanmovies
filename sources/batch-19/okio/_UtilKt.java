package okio;

import fi.y;
import okio.internal._ByteStringKt;
import wh.p;

/* JADX INFO: compiled from: -Util.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class _UtilKt {
    private static final Buffer.UnsafeCursor DEFAULT__new_UnsafeCursor = new Buffer.UnsafeCursor();
    private static final int DEFAULT__ByteString_size = -1234567890;

    public static final int and(byte b, int i) {
        return b & i;
    }

    public static final long and(byte b, long j2) {
        return ((long) b) & j2;
    }

    public static final long and(int i, long j2) {
        return ((long) i) & j2;
    }

    public static /* synthetic */ void getDEFAULT__new_UnsafeCursor$annotations() {
    }

    public static final int leftRotate(int i, int i2) {
        return (i >>> (32 - i2)) | (i << i2);
    }

    public static final long minOf(long j2, int i) {
        return Math.min(j2, i);
    }

    public static final Buffer.UnsafeCursor resolveDefaultParameter(Buffer.UnsafeCursor unsafeCursor) {
        p.g(unsafeCursor, "unsafeCursor");
        return unsafeCursor == DEFAULT__new_UnsafeCursor ? new Buffer.UnsafeCursor() : unsafeCursor;
    }

    public static final int reverseBytes(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    public static final long reverseBytes(long j2) {
        return ((j2 & 255) << 56) | (((-72057594037927936L) & j2) >>> 56) | ((71776119061217280L & j2) >>> 40) | ((280375465082880L & j2) >>> 24) | ((1095216660480L & j2) >>> 8) | ((4278190080L & j2) << 8) | ((16711680 & j2) << 24) | ((65280 & j2) << 40);
    }

    public static final short reverseBytes(short s) {
        int i = s & 65535;
        return (short) (((i & 255) << 8) | ((65280 & i) >>> 8));
    }

    public static final long rightRotate(long j2, int i) {
        return (j2 << (64 - i)) | (j2 >>> i);
    }

    public static final int shl(byte b, int i) {
        return b << i;
    }

    public static final int shr(byte b, int i) {
        return b >> i;
    }

    public static final String toHexString(byte b) {
        return y.u(new char[]{_ByteStringKt.getHEX_DIGIT_CHARS()[(b >> 4) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[b & 15]});
    }

    public static final byte xor(byte b, byte b2) {
        return (byte) (b ^ b2);
    }

    public static final boolean arrayRangeEquals(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        p.g(bArr, "a");
        p.g(bArr2, "b");
        if (i3 <= 0) {
            return true;
        }
        int i4 = 0;
        while (true) {
            int i5 = i4 + 1;
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
            if (i5 >= i3) {
                return true;
            }
            i4 = i5;
        }
    }

    public static final void checkOffsetAndCount(long j2, long j4, long j5) {
        if ((j4 | j5) < 0 || j4 > j2 || j2 - j4 < j5) {
            throw new ArrayIndexOutOfBoundsException("size=" + j2 + " offset=" + j4 + " byteCount=" + j5);
        }
    }

    public static final int getDEFAULT__ByteString_size() {
        return DEFAULT__ByteString_size;
    }

    public static final Buffer.UnsafeCursor getDEFAULT__new_UnsafeCursor() {
        return DEFAULT__new_UnsafeCursor;
    }

    public static final long minOf(int i, long j2) {
        return Math.min(i, j2);
    }

    public static final int resolveDefaultParameter(ByteString byteString, int i) {
        p.g(byteString, "<this>");
        return i == DEFAULT__ByteString_size ? byteString.size() : i;
    }

    public static final String toHexString(int i) {
        if (i == 0) {
            return "0";
        }
        int i2 = 0;
        char[] cArr = {_ByteStringKt.getHEX_DIGIT_CHARS()[(i >> 28) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[(i >> 24) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[(i >> 20) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[(i >> 16) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[(i >> 12) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[(i >> 8) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[(i >> 4) & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[i & 15]};
        while (i2 < 8 && cArr[i2] == '0') {
            i2++;
        }
        return y.v(cArr, i2, 8);
    }

    public static final String toHexString(long j2) {
        if (j2 == 0) {
            return "0";
        }
        int i = 0;
        char[] cArr = {_ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 60) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 56) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 52) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 48) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 44) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 40) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 36) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 32) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 28) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 24) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 20) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 16) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 12) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 8) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) ((j2 >> 4) & 15)], _ByteStringKt.getHEX_DIGIT_CHARS()[(int) (j2 & 15)]};
        while (i < 16 && cArr[i] == '0') {
            i++;
        }
        return y.v(cArr, i, 16);
    }
}
