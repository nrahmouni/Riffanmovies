package j6;

import com.google.zxing.BarcodeFormat;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: Code39Writer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class e extends r {
    public static void h(int i, int[] iArr) {
        for (int i3 = 0; i3 < 9; i3++) {
            int i4 = 1;
            if (((1 << (8 - i3)) & i) != 0) {
                i4 = 2;
            }
            iArr[i3] = i4;
        }
    }

    @Override // j6.r
    public Collection<BarcodeFormat> f() {
        return Collections.singleton(BarcodeFormat.CODE_39);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ec */
    public static String i(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != 0) {
                if (cCharAt != ' ') {
                    if (cCharAt != '@') {
                        if (cCharAt != '`') {
                            if (cCharAt != '-' && cCharAt != '.') {
                                if (cCharAt <= 26) {
                                    sb.append('$');
                                    sb.append((char) ((cCharAt - 1) + 65));
                                } else if (cCharAt < ' ') {
                                    sb.append('%');
                                    sb.append((char) ((cCharAt - 27) + 65));
                                } else if (cCharAt > ',' && cCharAt != '/' && cCharAt != ':') {
                                    if (cCharAt <= '9') {
                                        sb.append((char) ((cCharAt - '0') + 48));
                                    } else if (cCharAt <= '?') {
                                        sb.append('%');
                                        sb.append((char) ((cCharAt - ';') + 70));
                                    } else if (cCharAt <= 'Z') {
                                        sb.append((char) ((cCharAt - 'A') + 65));
                                    } else if (cCharAt <= '_') {
                                        sb.append('%');
                                        sb.append((char) ((cCharAt - '[') + 75));
                                    } else if (cCharAt <= 'z') {
                                        sb.append('+');
                                        sb.append((char) ((cCharAt - 'a') + 65));
                                    } else if (cCharAt <= 127) {
                                        sb.append('%');
                                        sb.append((char) ((cCharAt - '{') + 80));
                                    } else {
                                        throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i) + "'");
                                    }
                                } else {
                                    sb.append('/');
                                    sb.append((char) ((cCharAt - '!') + 65));
                                }
                            } else {
                                sb.append(cCharAt);
                            }
                        } else {
                            sb.append("%W");
                        }
                    } else {
                        sb.append("%V");
                    }
                } else {
                    sb.append(cCharAt);
                }
            } else {
                sb.append("%U");
            }
        }
        return sb.toString();
    }

    @Override // j6.r
    public boolean[] d(String str) {
        int length = str.length();
        if (length <= 80) {
            for (int i = 0; i < length; i++) {
                if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i)) < 0) {
                    str = i(str);
                    length = str.length();
                    if (length <= 80) {
                        break;
                    }
                    throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length + " (extended full ASCII mode)");
                }
            }
            int[] iArr = new int[9];
            boolean[] zArr = new boolean[(length * 13) + 25];
            h(148, iArr);
            int iB = r.b(zArr, 0, iArr, true);
            int[] iArr2 = {1};
            int iB2 = iB + r.b(zArr, iB, iArr2, false);
            for (int i3 = 0; i3 < length; i3++) {
                h(d.e["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i3))], iArr);
                int iB3 = iB2 + r.b(zArr, iB2, iArr, true);
                iB2 = iB3 + r.b(zArr, iB3, iArr2, false);
            }
            h(148, iArr);
            r.b(zArr, iB2, iArr, true);
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
    }
}
