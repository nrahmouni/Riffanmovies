package j6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import io.bidmachine.util.network.NetworkUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: Code93Reader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class f extends q {
    public static final char[] c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();
    public static final int[] d;
    public static final int e;
    public final StringBuilder a = new StringBuilder(20);
    public final int[] b = new int[6];

    public static char k(int i) throws NotFoundException {
        int i3 = 0;
        while (true) {
            int[] iArr = d;
            if (i3 >= iArr.length) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (iArr[i3] == i) {
                return c[i3];
            }
            i3++;
        }
    }

    public static int l(int[] iArr) {
        int i = 0;
        for (int i3 : iArr) {
            i += i3;
        }
        int length = iArr.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            int iRound = Math.round((iArr[i5] * 9.0f) / i);
            if (iRound <= 0 || iRound > 4) {
                return -1;
            }
            if ((i5 & 1) == 0) {
                for (int i6 = 0; i6 < iRound; i6++) {
                    i4 = (i4 << 1) | 1;
                }
            } else {
                i4 <<= iRound;
            }
        }
        return i4;
    }

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, NetworkUtils.HTTP_PERMANENT_REDIRECT, 282, 344, 332, 326, 300, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        d = iArr;
        e = iArr[47];
    }

    public static void h(CharSequence charSequence, int i, int i3) throws ChecksumException {
        int iIndexOf = 0;
        int i4 = 1;
        for (int i5 = i - 1; i5 >= 0; i5--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i5)) * i4;
            i4++;
            if (i4 > i3) {
                i4 = 1;
            }
        }
        if (charSequence.charAt(i) != c[iIndexOf % 47]) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    public static void g(CharSequence charSequence) throws ChecksumException {
        int length = charSequence.length();
        h(charSequence, length - 2, 20);
        h(charSequence, length - 1, 15);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x002c */
    public static String i(CharSequence charSequence) throws FormatException {
        int i;
        char c2;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i3 = 0;
        while (i3 < length) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt >= 'a' && cCharAt <= 'd') {
                if (i3 < length - 1) {
                    i3++;
                    char cCharAt2 = charSequence.charAt(i3);
                    switch (cCharAt) {
                        case 'a':
                            if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                                i = cCharAt2 - '@';
                                c2 = (char) i;
                                sb.append(c2);
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                            break;
                        case 'b':
                            if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                                i = cCharAt2 - '&';
                            } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                                i = cCharAt2 - 11;
                            } else if (cCharAt2 >= 'K' && cCharAt2 <= 'O') {
                                i = cCharAt2 + 16;
                            } else {
                                if (cCharAt2 >= 'P' && cCharAt2 <= 'T') {
                                    i = cCharAt2 + '+';
                                } else if (cCharAt2 == 'U') {
                                    c2 = 0;
                                } else if (cCharAt2 == 'V') {
                                    c2 = '@';
                                } else if (cCharAt2 == 'W') {
                                    c2 = '`';
                                } else if (cCharAt2 >= 'X' && cCharAt2 <= 'Z') {
                                    c2 = 127;
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                                sb.append(c2);
                            }
                            c2 = (char) i;
                            sb.append(c2);
                            break;
                        case 'c':
                            if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                                i = cCharAt2 - ' ';
                                c2 = (char) i;
                            } else if (cCharAt2 == 'Z') {
                                c2 = ':';
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                            sb.append(c2);
                            break;
                        case 'd':
                            if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                                i = cCharAt2 + ' ';
                                c2 = (char) i;
                                sb.append(c2);
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                            break;
                        default:
                            c2 = 0;
                            sb.append(c2);
                            break;
                    }
                } else {
                    throw FormatException.getFormatInstance();
                }
            } else {
                sb.append(cCharAt);
            }
            i3++;
        }
        return sb.toString();
    }

    @Override // j6.q
    public w5.i b(int i, a6.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int[] iArrJ = j(aVar);
        int iJ = aVar.j(iArrJ[1]);
        int iL = aVar.l();
        int[] iArr = this.b;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.a;
        sb.setLength(0);
        while (true) {
            q.e(aVar, iJ, iArr);
            int iL2 = l(iArr);
            if (iL2 >= 0) {
                char cK = k(iL2);
                sb.append(cK);
                int i3 = iJ;
                for (int i4 : iArr) {
                    i3 += i4;
                }
                int iJ2 = aVar.j(i3);
                if (cK == '*') {
                    sb.deleteCharAt(sb.length() - 1);
                    int i5 = 0;
                    for (int i6 : iArr) {
                        i5 += i6;
                    }
                    if (iJ2 != iL && aVar.g(iJ2)) {
                        if (sb.length() >= 2) {
                            g(sb);
                            sb.setLength(sb.length() - 2);
                            float f = i;
                            return new w5.i(i(sb), null, new w5.j[]{new w5.j((iArrJ[1] + iArrJ[0]) / 2.0f, f), new w5.j(iJ + (i5 / 2.0f), f)}, BarcodeFormat.CODE_93);
                        }
                        throw NotFoundException.getNotFoundInstance();
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                iJ = iJ2;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    public final int[] j(a6.a aVar) throws NotFoundException {
        int iL = aVar.l();
        int iJ = aVar.j(0);
        Arrays.fill(this.b, 0);
        int[] iArr = this.b;
        int length = iArr.length;
        boolean z = false;
        int i = 0;
        int i3 = iJ;
        while (iJ < iL) {
            if (aVar.g(iJ) != z) {
                iArr[i] = iArr[i] + 1;
            } else {
                if (i == length - 1) {
                    if (l(iArr) == e) {
                        return new int[]{i3, iJ};
                    }
                    i3 += iArr[0] + iArr[1];
                    int i4 = i - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i4);
                    iArr[i4] = 0;
                    iArr[i] = 0;
                    i--;
                } else {
                    i++;
                }
                iArr[i] = 1;
                z = !z;
            }
            iJ++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
