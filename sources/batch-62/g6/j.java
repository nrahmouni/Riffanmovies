package g6;

import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.util.Arrays;

/* JADX INFO: compiled from: HighLevelEncoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class j {
    public static String b(String str, SymbolShapeHint symbolShapeHint, w5.c cVar, w5.c cVar2) {
        int iE = 0;
        g[] gVarArr = {new a(), new c(), new l(), new m(), new f(), new b()};
        h hVar = new h(str);
        hVar.n(symbolShapeHint);
        hVar.l(cVar, cVar2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            hVar.r((char) 236);
            hVar.m(2);
            hVar.f += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            hVar.r((char) 237);
            hVar.m(2);
            hVar.f += 7;
        }
        while (hVar.i()) {
            gVarArr[iE].a(hVar);
            if (hVar.e() >= 0) {
                iE = hVar.e();
                hVar.j();
            }
        }
        int iA = hVar.a();
        hVar.p();
        int iA2 = hVar.g().a();
        if (iA < iA2 && iE != 0 && iE != 5 && iE != 4) {
            hVar.r((char) 254);
        }
        StringBuilder sbB = hVar.b();
        if (sbB.length() < iA2) {
            sbB.append((char) 129);
        }
        while (sbB.length() < iA2) {
            sbB.append(o(sbB.length() + 1));
        }
        return hVar.b().toString();
    }

    public static int c(float[] fArr, int[] iArr, int i2, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        for (int i4 = 0; i4 < 6; i4++) {
            int iCeil = (int) Math.ceil(fArr[i4]);
            iArr[i4] = iCeil;
            if (i2 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i2 = iCeil;
            }
            if (i2 == iCeil) {
                bArr[i4] = (byte) (bArr[i4] + 1);
            }
        }
        return i2;
    }

    public static int d(byte[] bArr) {
        int i2 = 0;
        for (int i4 = 0; i4 < 6; i4++) {
            i2 += bArr[i4];
        }
        return i2;
    }

    public static boolean f(char c) {
        return c >= '0' && c <= '9';
    }

    public static boolean g(char c) {
        return c >= 128 && c <= 255;
    }

    public static boolean h(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    public static boolean i(char c) {
        return c >= ' ' && c <= '^';
    }

    public static boolean j(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    public static boolean l(char c) {
        return false;
    }

    public static boolean m(char c) {
        return c == '\r' || c == '*' || c == '>';
    }

    public static int n(CharSequence charSequence, int i2, int i4) {
        float[] fArr;
        char c;
        if (i2 >= charSequence.length()) {
            return i4;
        }
        int i5 = 6;
        if (i4 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[]{1.0f, 2.0f, 2.0f, 2.0f, 2.0f, 2.25f};
            fArr[i4] = 0.0f;
        }
        int i7 = 0;
        while (true) {
            int i8 = i2 + i7;
            if (i8 == charSequence.length()) {
                byte[] bArr = new byte[i5];
                int[] iArr = new int[i5];
                int iC = c(fArr, iArr, Integer.MAX_VALUE, bArr);
                int iD = d(bArr);
                if (iArr[0] == iC) {
                    return 0;
                }
                if (iD == 1 && bArr[5] > 0) {
                    return 5;
                }
                if (iD == 1 && bArr[4] > 0) {
                    return 4;
                }
                if (iD != 1 || bArr[2] <= 0) {
                    return (iD != 1 || bArr[3] <= 0) ? 1 : 3;
                }
                return 2;
            }
            char cCharAt = charSequence.charAt(i8);
            i7++;
            if (f(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (g(cCharAt)) {
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + 2.0f;
            } else {
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + 1.0f;
            }
            if (h(cCharAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (g(cCharAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (j(cCharAt)) {
                fArr[2] = fArr[2] + 0.6666667f;
            } else if (g(cCharAt)) {
                fArr[2] = fArr[2] + 2.6666667f;
            } else {
                fArr[2] = fArr[2] + 1.3333334f;
            }
            if (k(cCharAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (g(cCharAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (i(cCharAt)) {
                fArr[4] = fArr[4] + 0.75f;
            } else if (g(cCharAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            if (l(cCharAt)) {
                c = 5;
                fArr[5] = fArr[5] + 4.0f;
            } else {
                c = 5;
                fArr[5] = fArr[5] + 1.0f;
            }
            if (i7 >= 4) {
                int[] iArr2 = new int[i5];
                byte[] bArr2 = new byte[i5];
                c(fArr, iArr2, Integer.MAX_VALUE, bArr2);
                int iD2 = d(bArr2);
                int i9 = iArr2[0];
                int i10 = iArr2[c];
                if (i9 < i10 && i9 < iArr2[1] && i9 < iArr2[2] && i9 < iArr2[3] && i9 < iArr2[4]) {
                    return 0;
                }
                if (i10 < i9) {
                    return 5;
                }
                byte b = bArr2[1];
                byte b2 = bArr2[2];
                byte b3 = bArr2[3];
                byte b4 = bArr2[4];
                if (b + b2 + b3 + b4 == 0) {
                    return 5;
                }
                if (iD2 == 1 && b4 > 0) {
                    return 4;
                }
                if (iD2 == 1 && b2 > 0) {
                    return 2;
                }
                if (iD2 == 1 && b3 > 0) {
                    return 3;
                }
                int i11 = iArr2[1];
                if (i11 + 1 < i9 && i11 + 1 < i10 && i11 + 1 < iArr2[4] && i11 + 1 < iArr2[2]) {
                    int i12 = iArr2[3];
                    if (i11 < i12) {
                        return 1;
                    }
                    if (i11 == i12) {
                        for (int i13 = i2 + i7 + 1; i13 < charSequence.length(); i13++) {
                            char cCharAt2 = charSequence.charAt(i13);
                            if (m(cCharAt2)) {
                                return 3;
                            }
                            if (!k(cCharAt2)) {
                                break;
                            }
                        }
                        return 1;
                    }
                }
            }
            i5 = 6;
        }
    }

    public static char o(int i2) {
        int i4 = ((i2 * 149) % 253) + 1 + 129;
        if (i4 > 254) {
            i4 -= 254;
        }
        return (char) i4;
    }

    public static int a(CharSequence charSequence, int i2) {
        int length = charSequence.length();
        int i4 = 0;
        if (i2 < length) {
            char cCharAt = charSequence.charAt(i2);
            while (f(cCharAt) && i2 < length) {
                i4++;
                i2++;
                if (i2 < length) {
                    cCharAt = charSequence.charAt(i2);
                }
            }
        }
        return i4;
    }

    public static void e(char c) {
        String hexString = Integer.toHexString(c);
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    public static boolean k(char c) {
        if (!m(c) && c != ' ') {
            if (c < '0' || c > '9') {
                if (c < 'A' || c > 'Z') {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
