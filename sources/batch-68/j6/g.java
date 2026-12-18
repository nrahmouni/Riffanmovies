package j6;

import com.google.zxing.BarcodeFormat;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: Code93Writer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class g extends r {
    public static int h(boolean[] zArr, int i, int i3) {
        for (int i4 = 0; i4 < 9; i4++) {
            boolean z = true;
            int i5 = i + i4;
            if (((1 << (8 - i4)) & i3) == 0) {
                z = false;
            }
            zArr[i5] = z;
        }
        return 9;
    }

    @Override // j6.r
    public Collection<BarcodeFormat> f() {
        return Collections.singleton(BarcodeFormat.CODE_93);
    }

    public static int i(String str, int i) {
        int iIndexOf = 0;
        int i3 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i3;
            i3++;
            if (i3 > i) {
                i3 = 1;
            }
        }
        return iIndexOf % 47;
    }

    public static String j(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length << 1);
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == 0) {
                sb.append("bU");
            } else if (cCharAt <= 26) {
                sb.append('a');
                sb.append((char) ((cCharAt + 'A') - 1));
            } else if (cCharAt <= 31) {
                sb.append('b');
                sb.append((char) ((cCharAt + 'A') - 27));
            } else if (cCharAt != ' ' && cCharAt != '$' && cCharAt != '%' && cCharAt != '+') {
                if (cCharAt <= ',') {
                    sb.append('c');
                    sb.append((char) ((cCharAt + 'A') - 33));
                } else if (cCharAt <= '9') {
                    sb.append(cCharAt);
                } else if (cCharAt == ':') {
                    sb.append("cZ");
                } else if (cCharAt <= '?') {
                    sb.append('b');
                    sb.append((char) ((cCharAt + 'F') - 59));
                } else if (cCharAt == '@') {
                    sb.append("bV");
                } else if (cCharAt <= 'Z') {
                    sb.append(cCharAt);
                } else if (cCharAt <= '_') {
                    sb.append('b');
                    sb.append((char) ((cCharAt + 'K') - 91));
                } else if (cCharAt == '`') {
                    sb.append("bW");
                } else if (cCharAt <= 'z') {
                    sb.append('d');
                    sb.append((char) ((cCharAt + 'A') - 97));
                } else if (cCharAt <= 127) {
                    sb.append('b');
                    sb.append((char) ((cCharAt + 'P') - 123));
                } else {
                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + cCharAt + "'");
                }
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    @Override // j6.r
    public boolean[] d(String str) {
        String strJ = j(str);
        int length = strJ.length();
        if (length <= 80) {
            boolean[] zArr = new boolean[((strJ.length() + 2 + 2) * 9) + 1];
            int iH = h(zArr, 0, f.e);
            for (int i = 0; i < length; i++) {
                iH += h(zArr, iH, f.d["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(strJ.charAt(i))]);
            }
            int i3 = i(strJ, 20);
            int[] iArr = f.d;
            int iH2 = iH + h(zArr, iH, iArr[i3]);
            int iH3 = iH2 + h(zArr, iH2, iArr[i(strJ + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(i3), 15)]);
            zArr[iH3 + h(zArr, iH3, f.e)] = true;
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long after converting to extended encoding, but got ".concat(String.valueOf(length)));
    }
}
