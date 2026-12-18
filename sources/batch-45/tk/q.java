package tk;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: URIUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class q implements Cloneable {
    public static final String a = System.getProperty("org.eclipse.jetty.util.URI.charset", "UTF-8");

    public static String d(String str) {
        String str2;
        String str3;
        int i;
        char[] cArr = null;
        if (str == null) {
            return null;
        }
        int length = str.length();
        byte[] bArr = null;
        int length2 = 0;
        int i2 = 0;
        int length3 = 0;
        while (true) {
            if (length2 < length) {
                char cCharAt = str.charAt(length2);
                if (cCharAt == '%' && (i = length2 + 2) < length) {
                    if (cArr == null) {
                        cArr = new char[length];
                        bArr = new byte[length];
                        str.getChars(0, length2, cArr, 0);
                    }
                    bArr[i2] = (byte) (p.e(str, length2 + 1, 2, 16) & 255);
                    i2++;
                    length2 = i;
                } else if (cCharAt == ';') {
                    if (cArr == null) {
                        cArr = new char[length];
                        str.getChars(0, length2, cArr, 0);
                        break;
                    }
                } else if (bArr == null) {
                    length3++;
                } else {
                    if (i2 > 0) {
                        try {
                            str3 = new String(bArr, 0, i2, a);
                        } catch (UnsupportedEncodingException unused) {
                            str3 = new String(bArr, 0, i2);
                        }
                        str3.getChars(0, str3.length(), cArr, length3);
                        length3 += str3.length();
                        i2 = 0;
                    }
                    cArr[length3] = cCharAt;
                    length3++;
                }
                length2++;
            }
            length2 = length3;
            break;
        }
        if (cArr == null) {
            return str;
        }
        if (i2 > 0) {
            try {
                str2 = new String(bArr, 0, i2, a);
            } catch (UnsupportedEncodingException unused2) {
                str2 = new String(bArr, 0, i2);
            }
            str2.getChars(0, str2.length(), cArr, length2);
            length2 += str2.length();
        }
        return new String(cArr, 0, length2);
    }

    public static String e(byte[] bArr, int i, int i2) {
        int i3;
        byte[] bArr2 = null;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            int i6 = i4 + i;
            byte bF = bArr[i6];
            if (bF == 37 && (i3 = i4 + 2) < i2) {
                bF = (byte) (p.f(bArr, i6 + 1, 2, 16) & 255);
                i4 = i3;
            } else {
                if (bF == 59) {
                    i2 = i4;
                    break;
                }
                if (bArr2 == null) {
                    i5++;
                }
                i4++;
            }
            if (bArr2 == null) {
                bArr2 = new byte[i2];
                for (int i7 = 0; i7 < i5; i7++) {
                    bArr2[i7] = bArr[i7 + i];
                }
            }
            bArr2[i5] = bF;
            i5++;
            i4++;
        }
        return bArr2 == null ? o.h(bArr, i, i2, a) : o.h(bArr2, 0, i5, a);
    }

    public static boolean h(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == ':') {
                return true;
            }
            if ((cCharAt < 'a' || cCharAt > 'z') && ((cCharAt < 'A' || cCharAt > 'Z') && (i <= 0 || !((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '.' || cCharAt == '+' || cCharAt == '-')))) {
                break;
            }
        }
        return false;
    }

    public static String i(String str) {
        int iLastIndexOf;
        if (str == null || "/".equals(str) || (iLastIndexOf = str.lastIndexOf(47, str.length() - 2)) < 0) {
            return null;
        }
        return str.substring(0, iLastIndexOf + 1);
    }

    public static String a(String str, String str2) {
        if (str == null || str.length() == 0) {
            return (str == null || str2 != null) ? str2 : str;
        }
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        int iIndexOf = str.indexOf(59);
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(63);
        }
        if (iIndexOf == 0) {
            return str2 + str;
        }
        if (iIndexOf < 0) {
            iIndexOf = str.length();
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length() + 2);
        sb.append(str);
        int i = iIndexOf - 1;
        if (sb.charAt(i) == '/') {
            if (str2.startsWith("/")) {
                sb.deleteCharAt(i);
                sb.insert(i, str2);
            } else {
                sb.insert(iIndexOf, str2);
            }
        } else if (str2.startsWith("/")) {
            sb.insert(iIndexOf, str2);
        } else {
            sb.insert(iIndexOf, '/');
            sb.insert(iIndexOf + 1, str2);
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0128 */
    /* JADX WARN: Code duplicated, block: B:113:0x0131 */
    /* JADX WARN: Code duplicated, block: B:114:0x0134 */
    /* JADX WARN: Code duplicated, block: B:117:0x013a */
    /* JADX WARN: Code duplicated, block: B:38:0x0072 */
    public static String b(String str) {
        int i;
        if (str == null || str.length() == 0) {
            return str;
        }
        int length = str.length();
        length = str.lastIndexOf(47, length);
        while (length > 0) {
            int i2 = length - length;
            if (i2 == 2) {
                if (str.charAt(length + 1) == '.') {
                    break;
                }
                int i3 = length;
                length = str.lastIndexOf(47, length - 1);
                length = i3;
            } else {
                if (i2 == 3 && str.charAt(length + 1) == '.' && str.charAt(length + 2) == '.') {
                    break;
                }
                int i4 = length;
                length = str.lastIndexOf(47, length - 1);
                length = i4;
            }
        }
        if (length >= length) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        int i5 = 0;
        int i6 = -1;
        int i7 = -1;
        while (length > 0) {
            int i8 = length - length;
            if (i8 == 2) {
                int i9 = length + 1;
                if (sb.charAt(i9) == '.') {
                    if (length >= 0 || sb.length() <= 2 || sb.charAt(1) != '/' || sb.charAt(2) != '/') {
                        if (i6 < 0) {
                            i6 = length;
                        }
                        if (length < 0 || (length == 0 && sb.charAt(length) == '/')) {
                            if (i6 < sb.length() && sb.charAt(i6) == '/') {
                                i6++;
                            }
                            i7 = i9;
                        } else {
                            i7 = length == sb.length() ? i9 : length;
                            i = length - 1;
                            while (i >= 0 && sb.charAt(i) != '/') {
                                i--;
                            }
                        }
                    }
                    length = i;
                } else if (i5 > 0 && (i5 = i5 - 1) == 0) {
                    i7 = length >= 0 ? length : 0;
                    if (i7 > 0 && i6 == sb.length() && sb.charAt(i6 - 1) == '.') {
                        i7++;
                    }
                }
                if (i5 <= 0) {
                    sb.delete(i7, i6);
                    if (i5 > 0) {
                        i6 = length;
                        i7 = -1;
                    } else {
                        i6 = -1;
                        i7 = -1;
                    }
                }
                i = length - 1;
                while (i >= 0) {
                    i--;
                }
                length = i;
            } else if (i8 != 3) {
                if (i5 > 0 && (i5 = i5 - 1) == 0) {
                    i7 = length >= 0 ? length : 0;
                    if (i6 == sb.length() && sb.charAt(i6 - 1) == '.') {
                        i7++;
                    }
                }
                if (i5 <= 0 && i7 >= 0 && i6 >= i7) {
                    sb.delete(i7, i6);
                    if (i5 > 0) {
                        i6 = length;
                        i7 = -1;
                    } else {
                        i6 = -1;
                        i7 = -1;
                    }
                }
                i = length - 1;
                while (i >= 0 && sb.charAt(i) != '/') {
                    i--;
                }
                length = i;
            } else if (sb.charAt(length + 1) == '.' && sb.charAt(length + 2) == '.') {
                if (i6 < 0) {
                    i6 = length;
                }
                i5++;
                int i10 = length - 1;
                while (i10 >= 0 && sb.charAt(i10) != '/') {
                    i10--;
                }
                i7 = length;
                length = i10;
            } else {
                if (i5 > 0 && (i5 = i5 - 1) == 0) {
                    i7 = length >= 0 ? length : 0;
                    if (i7 > 0 && i6 == sb.length() && sb.charAt(i6 - 1) == '.') {
                        i7++;
                    }
                }
                if (i5 <= 0) {
                    sb.delete(i7, i6);
                    if (i5 > 0) {
                        i6 = length;
                        i7 = -1;
                    } else {
                        i6 = -1;
                        i7 = -1;
                    }
                }
                i = length - 1;
                while (i >= 0) {
                    i--;
                }
                length = i;
            }
        }
        if (i5 > 0) {
            return null;
        }
        if (i6 >= 0) {
            sb.delete(i7, i6);
        }
        return sb.toString();
    }

    public static String c(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '/') {
                i2++;
                if (i2 == 2) {
                    break;
                }
            } else {
                if (cCharAt == '?') {
                    return str;
                }
                i2 = 0;
            }
            i++;
        }
        if (i2 < 2) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str.length());
        stringBuffer.append((CharSequence) str, 0, i);
        while (i < length) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 == '/') {
                int i3 = i2 + 1;
                if (i2 == 0) {
                    stringBuffer.append(cCharAt2);
                }
                i2 = i3;
            } else {
                if (cCharAt2 == '?') {
                    stringBuffer.append((CharSequence) str, i, length);
                    break;
                }
                stringBuffer.append(cCharAt2);
                i2 = 0;
            }
            i++;
        }
        return stringBuffer.toString();
    }

    public static String f(String str) {
        StringBuilder sbG;
        return (str == null || str.length() == 0 || (sbG = g(null, str)) == null) ? str : sbG.toString();
    }

    public static StringBuilder g(StringBuilder sb, String str) {
        StringBuilder sb2;
        byte[] bytes;
        byte[] bArr = null;
        int i = 0;
        if (sb == null) {
            int i2 = 0;
            while (true) {
                if (i2 < str.length()) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt == ' ' || cCharAt == '%' || cCharAt == '\'' || cCharAt == '\"' || cCharAt == '#' || cCharAt == ';' || cCharAt == '<' || cCharAt == '>' || cCharAt == '?') {
                        sb2 = new StringBuilder(str.length() * 2);
                    } else {
                        if (cCharAt > 127) {
                            try {
                                bytes = str.getBytes(a);
                                sb2 = new StringBuilder(str.length() * 2);
                                break;
                            } catch (UnsupportedEncodingException e) {
                                throw new IllegalStateException(e);
                            }
                        }
                        i2++;
                    }
                } else {
                    sb2 = sb;
                }
                bytes = null;
                break;
            }
            if (sb2 == null) {
                return null;
            }
            bArr = bytes;
        } else {
            sb2 = sb;
        }
        synchronized (sb2) {
            try {
                if (bArr != null) {
                    while (i < bArr.length) {
                        byte b = bArr[i];
                        if (b == 32) {
                            sb2.append("%20");
                        } else if (b == 37) {
                            sb2.append("%25");
                        } else if (b == 39) {
                            sb2.append("%27");
                        } else if (b == 34) {
                            sb2.append("%22");
                        } else if (b == 35) {
                            sb2.append("%23");
                        } else if (b == 59) {
                            sb2.append("%3B");
                        } else if (b == 60) {
                            sb2.append("%3C");
                        } else if (b == 62) {
                            sb2.append("%3E");
                        } else if (b == 63) {
                            sb2.append("%3F");
                        } else if (b < 0) {
                            sb2.append('%');
                            p.g(b, sb2);
                        } else {
                            sb2.append((char) b);
                        }
                        i++;
                    }
                } else {
                    while (i < str.length()) {
                        char cCharAt2 = str.charAt(i);
                        if (cCharAt2 == ' ') {
                            sb2.append("%20");
                        } else if (cCharAt2 == '%') {
                            sb2.append("%25");
                        } else if (cCharAt2 == '\'') {
                            sb2.append("%27");
                        } else if (cCharAt2 == '\"') {
                            sb2.append("%22");
                        } else if (cCharAt2 == '#') {
                            sb2.append("%23");
                        } else if (cCharAt2 == ';') {
                            sb2.append("%3B");
                        } else if (cCharAt2 == '<') {
                            sb2.append("%3C");
                        } else if (cCharAt2 == '>') {
                            sb2.append("%3E");
                        } else if (cCharAt2 != '?') {
                            sb2.append(cCharAt2);
                        } else {
                            sb2.append("%3F");
                        }
                        i++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb2;
    }
}
