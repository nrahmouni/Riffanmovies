package okio.internal;

import fi.y;
import ih.s;
import java.util.Arrays;
import jh.l;
import kf.b;
import okio.Buffer;
import okio.ByteString;
import okio._Base64Kt;
import okio._JvmPlatformKt;
import okio._UtilKt;
import wh.p;

/* JADX INFO: compiled from: -ByteString.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class _ByteStringKt {
    private static final char[] HEX_DIGIT_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final boolean commonEndsWith(ByteString byteString, ByteString byteString2) {
        p.g(byteString, "<this>");
        p.g(byteString2, "suffix");
        return byteString.rangeEquals(byteString.size() - byteString2.size(), byteString2, 0, byteString2.size());
    }

    public static final int commonLastIndexOf(ByteString byteString, ByteString byteString2, int i) {
        p.g(byteString, "<this>");
        p.g(byteString2, "other");
        return byteString.lastIndexOf(byteString2.internalArray$okio(), i);
    }

    public static final boolean commonRangeEquals(ByteString byteString, int i, ByteString byteString2, int i2, int i3) {
        p.g(byteString, "<this>");
        p.g(byteString2, "other");
        return byteString2.rangeEquals(i2, byteString.getData$okio(), i, i3);
    }

    public static final boolean commonStartsWith(ByteString byteString, ByteString byteString2) {
        p.g(byteString, "<this>");
        p.g(byteString2, "prefix");
        return byteString.rangeEquals(0, byteString2, 0, byteString2.size());
    }

    public static /* synthetic */ void getHEX_DIGIT_CHARS$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x00db */
    /* JADX WARN: Code duplicated, block: B:103:0x00df */
    /* JADX WARN: Code duplicated, block: B:104:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:162:0x0163 */
    /* JADX WARN: Code duplicated, block: B:164:0x0167 */
    /* JADX WARN: Code duplicated, block: B:167:0x016d */
    /* JADX WARN: Code duplicated, block: B:169:0x0171 */
    /* JADX WARN: Code duplicated, block: B:170:0x0174 */
    /* JADX WARN: Code duplicated, block: B:23:0x0041 */
    /* JADX WARN: Code duplicated, block: B:241:0x020e */
    /* JADX WARN: Code duplicated, block: B:243:0x0212 */
    /* JADX WARN: Code duplicated, block: B:246:0x0218 */
    /* JADX WARN: Code duplicated, block: B:248:0x021c */
    /* JADX WARN: Code duplicated, block: B:249:0x021f */
    /* JADX WARN: Code duplicated, block: B:262:0x0081 */
    /* JADX WARN: Code duplicated, block: B:269:0x00da */
    /* JADX WARN: Code duplicated, block: B:277:0x016c */
    /* JADX WARN: Code duplicated, block: B:288:0x0217 */
    /* JADX WARN: Code duplicated, block: B:52:0x007b */
    /* JADX WARN: Code duplicated, block: B:54:0x007f */
    /* JADX WARN: Code duplicated, block: B:56:0x0082 */
    /* JADX WARN: Code duplicated, block: B:57:0x0084 */
    /* JADX WARN: Code duplicated, block: B:58:0x0087 */
    /* JADX WARN: Code duplicated, block: B:97:0x00d4 */
    /* JADX WARN: Code duplicated, block: B:99:0x00d8 */
    public static final int codePointIndexToCharIndex(byte[] bArr, int i) {
        byte b;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        int i6;
        boolean z5;
        int length = bArr.length;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < length) {
            byte b2 = bArr[i7];
            if (b2 >= 0) {
                int i10 = i9 + 1;
                if (i9 == i) {
                    return i8;
                }
                if (b2 != 10 && b2 != 13) {
                    if (b2 >= 0 && b2 <= 31) {
                        z2 = true;
                    } else {
                        if (127 <= b2 && b2 <= 159) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (!z2) {
                    }
                    return -1;
                }
                if (b2 == 65533) {
                    return -1;
                }
                i8 += b2 < 65536 ? 1 : 2;
                i7++;
                while (true) {
                    i9 = i10;
                    if (i7 >= length || (b = bArr[i7]) < 0) {
                        break;
                    }
                    i7++;
                    i10 = i9 + 1;
                    if (i9 == i) {
                        return i8;
                    }
                    if (b != 10 && b != 13) {
                        if (b >= 0 && b <= 31) {
                            z = true;
                        } else {
                            if (127 <= b && b <= 159) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (!z) {
                            if (b == 65533) {
                                if (b < 65536) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                i8 += i2;
                            }
                        }
                    } else if (b == 65533) {
                        if (b < 65536) {
                            i2 = 1;
                        } else {
                            i2 = 2;
                        }
                        i8 += i2;
                    }
                    return -1;
                }
            }
            if ((b2 >> 5) == -2) {
                int i11 = i7 + 1;
                if (length <= i11) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                byte b3 = bArr[i11];
                if (!((b3 & 192) == 128)) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                int i12 = (b3 ^ 3968) ^ (b2 << 6);
                if (i12 < 128) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                i3 = i9 + 1;
                if (i9 == i) {
                    return i8;
                }
                if (i12 != 10 && i12 != 13) {
                    if (i12 >= 0 && i12 <= 31) {
                        z5 = true;
                    } else {
                        if (127 <= i12 && i12 <= 159) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                    if (!z5) {
                        if (i12 == 65533) {
                            if (i12 < 65536) {
                                i6 = 1;
                            } else {
                                i6 = 2;
                            }
                            i8 += i6;
                            s sVar = s.a;
                            i7 += 2;
                        }
                    }
                } else if (i12 == 65533) {
                    if (i12 < 65536) {
                        i6 = 1;
                    } else {
                        i6 = 2;
                    }
                    i8 += i6;
                    s sVar2 = s.a;
                    i7 += 2;
                }
                return -1;
            }
            if ((b2 >> 4) == -2) {
                int i13 = i7 + 2;
                if (length <= i13) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                byte b4 = bArr[i7 + 1];
                if (!((b4 & 192) == 128)) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                byte b5 = bArr[i13];
                if (!((b5 & 192) == 128)) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                int i14 = ((b5 ^ (-123008)) ^ (b4 << 6)) ^ (b2 << 12);
                if (i14 < 2048) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                if (55296 <= i14 && i14 <= 57343) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                i3 = i9 + 1;
                if (i9 == i) {
                    return i8;
                }
                if (i14 != 10 && i14 != 13) {
                    if (i14 >= 0 && i14 <= 31) {
                        z4 = true;
                    } else {
                        if (127 <= i14 && i14 <= 159) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        if (i14 == 65533) {
                            if (i14 < 65536) {
                                i5 = 1;
                            } else {
                                i5 = 2;
                            }
                            i8 += i5;
                            s sVar3 = s.a;
                            i7 += 3;
                        }
                    }
                } else if (i14 == 65533) {
                    if (i14 < 65536) {
                        i5 = 1;
                    } else {
                        i5 = 2;
                    }
                    i8 += i5;
                    s sVar4 = s.a;
                    i7 += 3;
                }
                return -1;
            }
            if ((b2 >> 3) != -2) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            int i15 = i7 + 3;
            if (length <= i15) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            byte b6 = bArr[i7 + 1];
            if (!((b6 & 192) == 128)) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            byte b7 = bArr[i7 + 2];
            if (!((b7 & 192) == 128)) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            byte b8 = bArr[i15];
            if (!((b8 & 192) == 128)) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            int i16 = (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12)) ^ (b2 << 18);
            if (i16 > 1114111) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            if (55296 <= i16 && i16 <= 57343) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            if (i16 < 65536) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            i3 = i9 + 1;
            if (i9 == i) {
                return i8;
            }
            if (i16 != 10 && i16 != 13) {
                if (i16 >= 0 && i16 <= 31) {
                    z3 = true;
                } else {
                    if (127 <= i16 && i16 <= 159) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                if (!z3) {
                    if (i16 == 65533) {
                        if (i16 < 65536) {
                            i4 = 1;
                        } else {
                            i4 = 2;
                        }
                        i8 += i4;
                        s sVar5 = s.a;
                        i7 += 4;
                    }
                }
            } else if (i16 == 65533) {
                if (i16 < 65536) {
                    i4 = 1;
                } else {
                    i4 = 2;
                }
                i8 += i4;
                s sVar6 = s.a;
                i7 += 4;
            }
            return -1;
            i9 = i3;
        }
        return i8;
    }

    public static final String commonBase64(ByteString byteString) {
        p.g(byteString, "<this>");
        return _Base64Kt.encodeBase64$default(byteString.getData$okio(), null, 1, null);
    }

    public static final String commonBase64Url(ByteString byteString) {
        p.g(byteString, "<this>");
        return _Base64Kt.encodeBase64(byteString.getData$okio(), _Base64Kt.getBASE64_URL_SAFE());
    }

    public static final int commonCompareTo(ByteString byteString, ByteString byteString2) {
        p.g(byteString, "<this>");
        p.g(byteString2, "other");
        int size = byteString.size();
        int size2 = byteString2.size();
        int iMin = Math.min(size, size2);
        for (int i = 0; i < iMin; i++) {
            int i2 = byteString.getByte(i) & 255;
            int i3 = byteString2.getByte(i) & 255;
            if (i2 != i3) {
                return i2 < i3 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    public static final void commonCopyInto(ByteString byteString, int i, byte[] bArr, int i2, int i3) {
        p.g(byteString, "<this>");
        p.g(bArr, "target");
        l.e(byteString.getData$okio(), bArr, i2, i, i3 + i);
    }

    public static final ByteString commonDecodeBase64(String str) {
        p.g(str, "<this>");
        byte[] bArrDecodeBase64ToArray = _Base64Kt.decodeBase64ToArray(str);
        if (bArrDecodeBase64ToArray != null) {
            return new ByteString(bArrDecodeBase64ToArray);
        }
        return null;
    }

    public static final ByteString commonDecodeHex(String str) {
        p.g(str, "<this>");
        int i = 0;
        if (!(str.length() % 2 == 0)) {
            throw new IllegalArgumentException(p.p("Unexpected hex string: ", str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        int i2 = length - 1;
        if (i2 >= 0) {
            while (true) {
                int i3 = i + 1;
                int i4 = i * 2;
                bArr[i] = (byte) ((decodeHexDigit(str.charAt(i4)) << 4) + decodeHexDigit(str.charAt(i4 + 1)));
                if (i3 > i2) {
                    break;
                }
                i = i3;
            }
        }
        return new ByteString(bArr);
    }

    public static final ByteString commonEncodeUtf8(String str) {
        p.g(str, "<this>");
        ByteString byteString = new ByteString(_JvmPlatformKt.asUtf8ToByteArray(str));
        byteString.setUtf8$okio(str);
        return byteString;
    }

    public static final boolean commonEndsWith(ByteString byteString, byte[] bArr) {
        p.g(byteString, "<this>");
        p.g(bArr, "suffix");
        return byteString.rangeEquals(byteString.size() - bArr.length, bArr, 0, bArr.length);
    }

    public static final boolean commonEquals(ByteString byteString, Object obj) {
        p.g(byteString, "<this>");
        if (obj == byteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString2 = (ByteString) obj;
            if (byteString2.size() == byteString.getData$okio().length && byteString2.rangeEquals(0, byteString.getData$okio(), 0, byteString.getData$okio().length)) {
                return true;
            }
        }
        return false;
    }

    public static final byte commonGetByte(ByteString byteString, int i) {
        p.g(byteString, "<this>");
        return byteString.getData$okio()[i];
    }

    public static final int commonGetSize(ByteString byteString) {
        p.g(byteString, "<this>");
        return byteString.getData$okio().length;
    }

    public static final int commonHashCode(ByteString byteString) {
        p.g(byteString, "<this>");
        int hashCode$okio = byteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int iHashCode = Arrays.hashCode(byteString.getData$okio());
        byteString.setHashCode$okio(iHashCode);
        return iHashCode;
    }

    public static final String commonHex(ByteString byteString) {
        p.g(byteString, "<this>");
        char[] cArr = new char[byteString.getData$okio().length * 2];
        byte[] data$okio = byteString.getData$okio();
        int length = data$okio.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b = data$okio[i];
            i++;
            int i3 = i2 + 1;
            cArr[i2] = getHEX_DIGIT_CHARS()[(b >> 4) & 15];
            i2 = i3 + 1;
            cArr[i3] = getHEX_DIGIT_CHARS()[b & 15];
        }
        return y.u(cArr);
    }

    public static final int commonIndexOf(ByteString byteString, byte[] bArr, int i) {
        p.g(byteString, "<this>");
        p.g(bArr, "other");
        int length = byteString.getData$okio().length - bArr.length;
        int iMax = Math.max(i, 0);
        if (iMax > length) {
            return -1;
        }
        while (true) {
            int i2 = iMax + 1;
            if (_UtilKt.arrayRangeEquals(byteString.getData$okio(), iMax, bArr, 0, bArr.length)) {
                return iMax;
            }
            if (iMax == length) {
                return -1;
            }
            iMax = i2;
        }
    }

    public static final byte[] commonInternalArray(ByteString byteString) {
        p.g(byteString, "<this>");
        return byteString.getData$okio();
    }

    public static final int commonLastIndexOf(ByteString byteString, byte[] bArr, int i) {
        p.g(byteString, "<this>");
        p.g(bArr, "other");
        int iMin = Math.min(_UtilKt.resolveDefaultParameter(byteString, i), byteString.getData$okio().length - bArr.length);
        if (iMin < 0) {
            return -1;
        }
        while (true) {
            int i2 = iMin - 1;
            if (_UtilKt.arrayRangeEquals(byteString.getData$okio(), iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
            if (i2 < 0) {
                return -1;
            }
            iMin = i2;
        }
    }

    public static final ByteString commonOf(byte[] bArr) {
        p.g(bArr, b.TAG_DATA);
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        p.f(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        return new ByteString(bArrCopyOf);
    }

    public static final boolean commonRangeEquals(ByteString byteString, int i, byte[] bArr, int i2, int i3) {
        p.g(byteString, "<this>");
        p.g(bArr, "other");
        return i >= 0 && i <= byteString.getData$okio().length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && _UtilKt.arrayRangeEquals(byteString.getData$okio(), i, bArr, i2, i3);
    }

    public static final boolean commonStartsWith(ByteString byteString, byte[] bArr) {
        p.g(byteString, "<this>");
        p.g(bArr, "prefix");
        return byteString.rangeEquals(0, bArr, 0, bArr.length);
    }

    public static final ByteString commonSubstring(ByteString byteString, int i, int i2) {
        p.g(byteString, "<this>");
        int iResolveDefaultParameter = _UtilKt.resolveDefaultParameter(byteString, i2);
        if (!(i >= 0)) {
            throw new IllegalArgumentException("beginIndex < 0".toString());
        }
        if (iResolveDefaultParameter <= byteString.getData$okio().length) {
            if (iResolveDefaultParameter - i >= 0) {
                return (i == 0 && iResolveDefaultParameter == byteString.getData$okio().length) ? byteString : new ByteString(l.i(byteString.getData$okio(), i, iResolveDefaultParameter));
            }
            throw new IllegalArgumentException("endIndex < beginIndex".toString());
        }
        throw new IllegalArgumentException(("endIndex > length(" + byteString.getData$okio().length + ')').toString());
    }

    public static final ByteString commonToAsciiLowercase(ByteString byteString) {
        byte b;
        p.g(byteString, "<this>");
        for (int i = 0; i < byteString.getData$okio().length; i++) {
            byte b2 = byteString.getData$okio()[i];
            byte b3 = (byte) 65;
            if (b2 >= b3 && b2 <= (b = (byte) 90)) {
                byte[] data$okio = byteString.getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                p.f(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                bArrCopyOf[i] = (byte) (b2 + 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b4 = bArrCopyOf[i2];
                    if (b4 >= b3 && b4 <= b) {
                        bArrCopyOf[i2] = (byte) (b4 + 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return byteString;
    }

    public static final ByteString commonToAsciiUppercase(ByteString byteString) {
        byte b;
        p.g(byteString, "<this>");
        for (int i = 0; i < byteString.getData$okio().length; i++) {
            byte b2 = byteString.getData$okio()[i];
            byte b3 = (byte) 97;
            if (b2 >= b3 && b2 <= (b = (byte) 122)) {
                byte[] data$okio = byteString.getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                p.f(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                bArrCopyOf[i] = (byte) (b2 - 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b4 = bArrCopyOf[i2];
                    if (b4 >= b3 && b4 <= b) {
                        bArrCopyOf[i2] = (byte) (b4 - 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return byteString;
    }

    public static final byte[] commonToByteArray(ByteString byteString) {
        p.g(byteString, "<this>");
        byte[] data$okio = byteString.getData$okio();
        byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
        p.f(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        return bArrCopyOf;
    }

    public static final ByteString commonToByteString(byte[] bArr, int i, int i2) {
        p.g(bArr, "<this>");
        _UtilKt.checkOffsetAndCount(bArr.length, i, i2);
        return new ByteString(l.i(bArr, i, i2 + i));
    }

    public static final String commonToString(ByteString byteString) {
        ByteString byteString2 = byteString;
        p.g(byteString2, "<this>");
        if (byteString.getData$okio().length == 0) {
            return "[size=0]";
        }
        int iCodePointIndexToCharIndex = codePointIndexToCharIndex(byteString.getData$okio(), 64);
        if (iCodePointIndexToCharIndex != -1) {
            String strUtf8 = byteString.utf8();
            if (strUtf8 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring = strUtf8.substring(0, iCodePointIndexToCharIndex);
            p.f(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String strK = y.K(y.K(y.K(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iCodePointIndexToCharIndex >= strUtf8.length()) {
                return "[text=" + strK + ']';
            }
            return "[size=" + byteString.getData$okio().length + " text=" + strK + "…]";
        }
        if (byteString.getData$okio().length <= 64) {
            return "[hex=" + byteString.hex() + ']';
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[size=");
        sb.append(byteString.getData$okio().length);
        sb.append(" hex=");
        int iResolveDefaultParameter = _UtilKt.resolveDefaultParameter(byteString2, 64);
        if (!(iResolveDefaultParameter <= byteString.getData$okio().length)) {
            throw new IllegalArgumentException(("endIndex > length(" + byteString.getData$okio().length + ')').toString());
        }
        if (!(iResolveDefaultParameter + 0 >= 0)) {
            throw new IllegalArgumentException("endIndex < beginIndex".toString());
        }
        if (iResolveDefaultParameter != byteString.getData$okio().length) {
            byteString2 = new ByteString(l.i(byteString.getData$okio(), 0, iResolveDefaultParameter));
        }
        sb.append(byteString2.hex());
        sb.append("…]");
        return sb.toString();
    }

    public static final String commonUtf8(ByteString byteString) {
        p.g(byteString, "<this>");
        String utf8$okio = byteString.getUtf8$okio();
        if (utf8$okio != null) {
            return utf8$okio;
        }
        String utf8String = _JvmPlatformKt.toUtf8String(byteString.internalArray$okio());
        byteString.setUtf8$okio(utf8String);
        return utf8String;
    }

    public static final void commonWrite(ByteString byteString, Buffer buffer, int i, int i2) {
        p.g(byteString, "<this>");
        p.g(buffer, "buffer");
        buffer.write(byteString.getData$okio(), i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int decodeHexDigit(char c) {
        if ('0' <= c && c <= '9') {
            return c - '0';
        }
        char c2 = 'a';
        if (!('a' <= c && c <= 'f')) {
            c2 = 'A';
            if (!('A' <= c && c <= 'F')) {
                throw new IllegalArgumentException(p.p("Unexpected hex digit: ", Character.valueOf(c)));
            }
        }
        return (c - c2) + 10;
    }

    public static final char[] getHEX_DIGIT_CHARS() {
        return HEX_DIGIT_CHARS;
    }
}
