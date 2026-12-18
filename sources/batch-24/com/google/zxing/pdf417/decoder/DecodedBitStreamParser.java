package com.google.zxing.pdf417.decoder;

import a6.d;
import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import n6.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class DecodedBitStreamParser {
    public static final char[] a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();
    public static final char[] b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();
    public static final BigInteger[] c;

    public enum Mode {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0033. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0036. Please report as an issue. */
    public static int g(int[] iArr, int i, StringBuilder sb) {
        int i2 = iArr[0];
        int[] iArr2 = new int[(i2 - i) << 1];
        int[] iArr3 = new int[(i2 - i) << 1];
        boolean z = false;
        int i3 = 0;
        while (i < iArr[0] && !z) {
            int i4 = i + 1;
            int i5 = iArr[i];
            if (i5 < 900) {
                iArr2[i3] = i5 / 30;
                iArr2[i3 + 1] = i5 % 30;
                i3 += 2;
            } else if (i5 != 913) {
                if (i5 != 928) {
                    switch (i5) {
                        case 900:
                            iArr2[i3] = 900;
                            i3++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i5) {
                                case 922:
                                case 923:
                                case 924:
                                    break;
                                default:
                                    break;
                            }
                            break;
                    }
                }
                i = i4 - 1;
                z = true;
            } else {
                iArr2[i3] = 913;
                i = i4 + 1;
                iArr3[i3] = iArr[i4];
                i3++;
            }
            i = i4;
        }
        e(iArr2, iArr3, i3, sb);
        return i;
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Mode.values().length];
            a = iArr;
            try {
                iArr[Mode.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Mode.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Mode.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Mode.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Mode.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Mode.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = c;
            if (i >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i] = bigIntegerArr2[i - 1].multiply(bigIntegerValueOf);
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0045 */
    /* JADX WARN: Code duplicated, block: B:58:0x0021 */
    /* JADX WARN: Failed to find 'out' block for switch in B:34:0x0077. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:35:0x007a. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:29:0x0064 for B:34:0x0077 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:29:0x0064 for B:35:0x007a already processed. Defaulting to fallback option. */
    public static int a(int i, int[] iArr, Charset charset, int i2, StringBuilder sb) {
        int i3;
        int i4;
        int i5;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        long j = 900;
        int i6 = 6;
        int i7 = 0;
        if (i == 901) {
            int[] iArr2 = new int[6];
            int i8 = i2 + 1;
            int i9 = iArr[i2];
            boolean z = false;
            while (true) {
                long j2 = 0;
                while (true) {
                    i3 = iArr[0];
                    if (i8 >= i3 && !z) {
                        i7++;
                        iArr2[i7] = i9;
                        j2 = (j2 * j) + ((long) i9);
                        i5 = i8 + 1;
                        i9 = iArr[i8];
                        if (i9 != 928) {
                            switch (i9) {
                                case 900:
                                case 901:
                                case 902:
                                    break;
                                default:
                                    switch (i9) {
                                        case 922:
                                        case 923:
                                        case 924:
                                            break;
                                        default:
                                            if (i7 % 5 != 0 || i7 <= 0) {
                                                i8 = i5;
                                                j = 900;
                                                i6 = 6;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            i3 = iArr[0];
                            if (i8 >= i3) {
                            }
                        }
                        i8 = i5 - 1;
                        j = 900;
                        i6 = 6;
                        z = true;
                    }
                }
                int i10 = 0;
                while (i10 < i6) {
                    byteArrayOutputStream.write((byte) (j2 >> ((5 - i10) * 8)));
                    i10++;
                    i9 = i9;
                    i6 = 6;
                }
                i8 = i5;
                j = 900;
            }
            if (i8 == i3 && i9 < 900) {
                iArr2[i7] = i9;
                i7++;
            }
            while (i7 < i7) {
                byteArrayOutputStream.write((byte) iArr2[i7]);
                i7++;
            }
            i4 = i8;
        } else if (i != 924) {
            i4 = i2;
        } else {
            i4 = i2;
            boolean z2 = false;
            while (true) {
                long j3 = 0;
                while (true) {
                    if (i4 < iArr[0] && !z2) {
                        int i11 = i4 + 1;
                        int i12 = iArr[i4];
                        if (i12 < 900) {
                            i7++;
                            j3 = (j3 * 900) + ((long) i12);
                        } else {
                            if (i12 != 928) {
                                switch (i12) {
                                    default:
                                        switch (i12) {
                                        }
                                    case 900:
                                    case 901:
                                    case 902:
                                        i4 = i11 - 1;
                                        z2 = true;
                                        break;
                                }
                                if (i7 % 5 == 0 || i7 <= 0) {
                                }
                            }
                            i4 = i11 - 1;
                            z2 = true;
                            if (i7 % 5 == 0) {
                            }
                        }
                        i4 = i11;
                        if (i7 % 5 == 0) {
                        }
                    }
                }
                for (int i13 = 0; i13 < 6; i13++) {
                    byteArrayOutputStream.write((byte) (j3 >> ((5 - i13) * 8)));
                }
            }
        }
        sb.append(new String(byteArrayOutputStream.toByteArray(), charset));
        return i4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x004e */
    public static d b(int[] iArr, String str) throws FormatException {
        int iG;
        StringBuilder sb = new StringBuilder(iArr.length << 1);
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i = iArr[1];
        c cVar = new c();
        int i2 = 2;
        while (i2 < iArr[0]) {
            if (i != 913) {
                switch (i) {
                    case 900:
                        iG = g(iArr, i2, sb);
                        break;
                    case 901:
                        iG = a(i, iArr, charsetForName, i2, sb);
                        break;
                    case 902:
                        iG = f(iArr, i2, sb);
                        break;
                    default:
                        switch (i) {
                            case 922:
                            case 923:
                                throw FormatException.getFormatInstance();
                            case 924:
                                iG = a(i, iArr, charsetForName, i2, sb);
                                break;
                            case 925:
                                iG = i2 + 1;
                                break;
                            case 926:
                                iG = i2 + 2;
                                break;
                            case 927:
                                iG = i2 + 1;
                                charsetForName = Charset.forName(CharacterSetECI.getCharacterSetECIByValue(iArr[i2]).name());
                                break;
                            case 928:
                                iG = d(iArr, i2, cVar);
                                break;
                            default:
                                iG = g(iArr, i2 - 1, sb);
                                break;
                        }
                        break;
                }
            } else {
                iG = i2 + 1;
                sb.append((char) iArr[i2]);
            }
            if (iG >= iArr.length) {
                throw FormatException.getFormatInstance();
            }
            i2 = iG + 1;
            i = iArr[iG];
        }
        if (sb.length() == 0) {
            throw FormatException.getFormatInstance();
        }
        d dVar = new d(null, sb.toString(), null, str);
        dVar.m(cVar);
        return dVar;
    }

    public static String c(int[] iArr, int i) throws FormatException {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i2 = 0; i2 < i; i2++) {
            bigIntegerAdd = bigIntegerAdd.add(c[(i - i2) - 1].multiply(BigInteger.valueOf(iArr[i2])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw FormatException.getFormatInstance();
    }

    public static int d(int[] iArr, int i, c cVar) throws FormatException {
        if (i + 2 > iArr[0]) {
            throw FormatException.getFormatInstance();
        }
        int[] iArr2 = new int[2];
        int i2 = 0;
        while (i2 < 2) {
            iArr2[i2] = iArr[i];
            i2++;
            i++;
        }
        cVar.j(Integer.parseInt(c(iArr2, 2)));
        StringBuilder sb = new StringBuilder();
        int iG = g(iArr, i, sb);
        cVar.d(sb.toString());
        int i3 = iArr[iG] == 923 ? iG + 1 : -1;
        while (iG < iArr[0]) {
            int i4 = iArr[iG];
            if (i4 == 922) {
                iG++;
                cVar.g(true);
            } else {
                if (i4 != 923) {
                    throw FormatException.getFormatInstance();
                }
                int i5 = iG + 1;
                switch (iArr[i5]) {
                    case 0:
                        StringBuilder sb2 = new StringBuilder();
                        iG = g(iArr, i5 + 1, sb2);
                        cVar.e(sb2.toString());
                        break;
                    case 1:
                        StringBuilder sb3 = new StringBuilder();
                        iG = f(iArr, i5 + 1, sb3);
                        cVar.i(Integer.parseInt(sb3.toString()));
                        break;
                    case 2:
                        StringBuilder sb4 = new StringBuilder();
                        iG = f(iArr, i5 + 1, sb4);
                        cVar.l(Long.parseLong(sb4.toString()));
                        break;
                    case 3:
                        StringBuilder sb5 = new StringBuilder();
                        iG = g(iArr, i5 + 1, sb5);
                        cVar.k(sb5.toString());
                        break;
                    case 4:
                        StringBuilder sb6 = new StringBuilder();
                        iG = g(iArr, i5 + 1, sb6);
                        cVar.b(sb6.toString());
                        break;
                    case 5:
                        StringBuilder sb7 = new StringBuilder();
                        iG = f(iArr, i5 + 1, sb7);
                        cVar.f(Long.parseLong(sb7.toString()));
                        break;
                    case 6:
                        StringBuilder sb8 = new StringBuilder();
                        iG = f(iArr, i5 + 1, sb8);
                        cVar.c(Integer.parseInt(sb8.toString()));
                        break;
                    default:
                        throw FormatException.getFormatInstance();
                }
            }
        }
        if (i3 != -1) {
            int i6 = iG - i3;
            if (cVar.a()) {
                i6--;
            }
            cVar.h(Arrays.copyOfRange(iArr, i3, i6 + i3));
        }
        return iG;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x008d */
    public static void e(int[] iArr, int[] iArr2, int i, StringBuilder sb) {
        Mode mode;
        int i2;
        Mode mode2 = Mode.ALPHA;
        Mode mode3 = mode2;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = iArr[i3];
            char c2 = ' ';
            switch (a.a[mode2.ordinal()]) {
                case 1:
                    if (i4 < 26) {
                        i2 = i4 + 65;
                        c2 = (char) i2;
                    } else {
                        if (i4 == 900) {
                            mode2 = Mode.ALPHA;
                        } else if (i4 != 913) {
                            switch (i4) {
                                case 27:
                                    mode2 = Mode.LOWER;
                                    break;
                                case 28:
                                    mode2 = Mode.MIXED;
                                    break;
                                case 29:
                                    mode = Mode.PUNCT_SHIFT;
                                    c2 = 0;
                                    Mode mode4 = mode;
                                    mode3 = mode2;
                                    mode2 = mode4;
                                    break;
                            }
                        } else {
                            sb.append((char) iArr2[i3]);
                        }
                        c2 = 0;
                    }
                    break;
                case 2:
                    if (i4 < 26) {
                        i2 = i4 + 97;
                        c2 = (char) i2;
                    } else {
                        if (i4 == 900) {
                            mode2 = Mode.ALPHA;
                        } else if (i4 != 913) {
                            switch (i4) {
                                case 27:
                                    mode = Mode.ALPHA_SHIFT;
                                    c2 = 0;
                                    Mode mode5 = mode;
                                    mode3 = mode2;
                                    mode2 = mode5;
                                    break;
                                case 28:
                                    mode2 = Mode.MIXED;
                                    break;
                                case 29:
                                    mode = Mode.PUNCT_SHIFT;
                                    c2 = 0;
                                    Mode mode6 = mode;
                                    mode3 = mode2;
                                    mode2 = mode6;
                                    break;
                            }
                        } else {
                            sb.append((char) iArr2[i3]);
                        }
                        c2 = 0;
                    }
                    break;
                case 3:
                    if (i4 < 25) {
                        c2 = b[i4];
                    } else if (i4 == 900) {
                        mode2 = Mode.ALPHA;
                        c2 = 0;
                    } else {
                        if (i4 != 913) {
                            switch (i4) {
                                case 25:
                                    mode2 = Mode.PUNCT;
                                    break;
                                case 27:
                                    mode2 = Mode.LOWER;
                                    break;
                                case 28:
                                    mode2 = Mode.ALPHA;
                                    break;
                                case 29:
                                    mode = Mode.PUNCT_SHIFT;
                                    c2 = 0;
                                    Mode mode7 = mode;
                                    mode3 = mode2;
                                    mode2 = mode7;
                                    break;
                            }
                        } else {
                            sb.append((char) iArr2[i3]);
                        }
                        c2 = 0;
                    }
                    break;
                case 4:
                    if (i4 < 29) {
                        c2 = a[i4];
                    } else {
                        if (i4 == 29 || i4 == 900) {
                            mode2 = Mode.ALPHA;
                        } else if (i4 == 913) {
                            sb.append((char) iArr2[i3]);
                        }
                        c2 = 0;
                    }
                    break;
                case 5:
                    if (i4 < 26) {
                        c2 = (char) (i4 + 65);
                    } else if (i4 != 26) {
                        mode2 = i4 != 900 ? mode3 : Mode.ALPHA;
                        c2 = 0;
                    }
                    mode2 = mode3;
                    break;
                case 6:
                    if (i4 < 29) {
                        c2 = a[i4];
                    } else if (i4 == 29 || i4 == 900) {
                        mode2 = Mode.ALPHA;
                        c2 = 0;
                    } else {
                        if (i4 == 913) {
                            sb.append((char) iArr2[i3]);
                        }
                        c2 = 0;
                    }
                    mode2 = mode3;
                    break;
                default:
                    c2 = 0;
                    break;
            }
            if (c2 != 0) {
                sb.append(c2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002c */
    public static int f(int[] iArr, int i, StringBuilder sb) throws FormatException {
        int[] iArr2 = new int[15];
        boolean z = false;
        int i2 = 0;
        while (true) {
            int i3 = iArr[0];
            if (i < i3 && !z) {
                int i4 = i + 1;
                int i5 = iArr[i];
                if (i4 == i3) {
                    z = true;
                }
                if (i5 >= 900) {
                    if (i5 != 900 && i5 != 901 && i5 != 928) {
                        switch (i5) {
                            case 922:
                            case 923:
                            case 924:
                                i4--;
                                z = true;
                                break;
                        }
                    } else {
                        i4--;
                        z = true;
                    }
                } else {
                    iArr2[i2] = i5;
                    i2++;
                }
                if ((i2 % 15 == 0 || i5 == 902 || z) && i2 > 0) {
                    sb.append(c(iArr2, i2));
                    i2 = 0;
                }
                i = i4;
            }
        }
        return i;
    }
}
