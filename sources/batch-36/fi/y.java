package fi;

import java.util.Comparator;

/* JADX INFO: compiled from: StringsJVM.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class y extends x {
    public static /* synthetic */ boolean A(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return z(str, str2, z);
    }

    public static final boolean B(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean C(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return B(str, str2, z);
    }

    public static final Comparator<String> D(wh.v vVar) {
        wh.p.g(vVar, "<this>");
        Comparator<String> comparator = String.CASE_INSENSITIVE_ORDER;
        wh.p.f(comparator, "CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    public static final boolean E(String str, int i, String str2, int i2, int i3, boolean z) {
        wh.p.g(str, "<this>");
        wh.p.g(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static /* synthetic */ boolean F(String str, int i, String str2, int i2, int i3, boolean z, int i5, Object obj) {
        if ((i5 & 16) != 0) {
            z = false;
        }
        return E(str, i, str2, i2, i3, z);
    }

    public static final String G(CharSequence charSequence, int i) {
        wh.p.g(charSequence, "<this>");
        int i2 = 1;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        }
        if (i == 0) {
            return "";
        }
        if (i == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i];
            for (int i3 = 0; i3 < i; i3++) {
                cArr[i3] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i);
        if (1 <= i) {
            while (true) {
                sb.append(charSequence);
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        String string = sb.toString();
        wh.p.d(string);
        return string;
    }

    public static final String H(String str, char c, char c2, boolean z) {
        wh.p.g(str, "<this>");
        if (!z) {
            String strReplace = str.replace(c, c2);
            wh.p.f(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (b.f(cCharAt, c, z)) {
                cCharAt = c2;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static final String I(String str, String str2, String str3, boolean z) {
        wh.p.g(str, "<this>");
        wh.p.g(str2, "oldValue");
        wh.p.g(str3, "newValue");
        int i = 0;
        int iE0 = b0.e0(str, str2, 0, z);
        if (iE0 < 0) {
            return str;
        }
        int length = str2.length();
        int iB = ci.i.b(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, iE0);
            sb.append(str3);
            i = iE0 + length;
            if (iE0 >= str.length()) {
                break;
            }
            iE0 = b0.e0(str, str2, iE0 + iB, z);
        } while (iE0 > 0);
        sb.append((CharSequence) str, i, str.length());
        String string = sb.toString();
        wh.p.f(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String J(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return H(str, c, c2, z);
    }

    public static /* synthetic */ String K(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return I(str, str2, str3, z);
    }

    public static final boolean L(String str, String str2, int i, boolean z) {
        wh.p.g(str, "<this>");
        wh.p.g(str2, "prefix");
        return !z ? str.startsWith(str2, i) : E(str, i, str2, 0, str2.length(), z);
    }

    public static final boolean M(String str, String str2, boolean z) {
        wh.p.g(str, "<this>");
        wh.p.g(str2, "prefix");
        return !z ? str.startsWith(str2) : E(str, 0, str2, 0, str2.length(), z);
    }

    public static /* synthetic */ boolean N(String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return L(str, str2, i, z);
    }

    public static /* synthetic */ boolean O(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return M(str, str2, z);
    }

    public static final String u(char[] cArr) {
        wh.p.g(cArr, "<this>");
        return new String(cArr);
    }

    public static final String v(char[] cArr, int i, int i2) {
        wh.p.g(cArr, "<this>");
        jh.d.Companion.a(i, i2, cArr.length);
        return new String(cArr, i, i2 - i);
    }

    public static final boolean w(CharSequence charSequence, CharSequence charSequence2) {
        return (!(charSequence instanceof String) || charSequence2 == null) ? b0.W(charSequence, charSequence2) : ((String) charSequence).contentEquals(charSequence2);
    }

    public static final boolean x(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        return z ? b0.V(charSequence, charSequence2) : w(charSequence, charSequence2);
    }

    public static final String y(byte[] bArr) {
        wh.p.g(bArr, "<this>");
        return new String(bArr, c.b);
    }

    public static final boolean z(String str, String str2, boolean z) {
        wh.p.g(str, "<this>");
        wh.p.g(str2, "suffix");
        return !z ? str.endsWith(str2) : E(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }
}
