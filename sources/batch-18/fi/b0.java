package fi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class b0 extends y {

    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a implements ei.g<String> {
        public final /* synthetic */ CharSequence a;

        public a(CharSequence charSequence) {
            this.a = charSequence;
        }

        public Iterator<String> iterator() {
            return new f(this.a);
        }
    }

    public static final Pair<Integer, String> b0(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        Object next;
        String str;
        Object next2;
        String str2;
        if (!z && collection.size() == 1) {
            String str3 = (String) jh.b0.r0(collection);
            int iI0 = !z2 ? i0(charSequence, str3, i, false, 4, null) : o0(charSequence, str3, i, false, 4, null);
            if (iI0 < 0) {
                return null;
            }
            return ih.i.a(Integer.valueOf(iI0), str3);
        }
        ci.e gVar = !z2 ? new ci.g(ci.i.b(i, 0), charSequence.length()) : ci.i.h(ci.i.d(i, c0(charSequence)), 0);
        if (charSequence instanceof String) {
            int iE = gVar.e();
            int iF = gVar.f();
            int iG = gVar.g();
            if ((iG > 0 && iE <= iF) || (iG < 0 && iF <= iE)) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        str2 = (String) next2;
                    } while (!y.E(str2, 0, (String) charSequence, iE, str2.length(), z));
                    String str4 = (String) next2;
                    if (str4 != null) {
                        return ih.i.a(Integer.valueOf(iE), str4);
                    }
                    if (iE != iF) {
                        iE += iG;
                    }
                }
            }
        } else {
            int iE2 = gVar.e();
            int iF2 = gVar.f();
            int iG2 = gVar.g();
            if ((iG2 > 0 && iE2 <= iF2) || (iG2 < 0 && iF2 <= iE2)) {
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        str = (String) next;
                    } while (!A0(str, 0, charSequence, iE2, str.length(), z));
                    String str5 = (String) next;
                    if (str5 != null) {
                        return ih.i.a(Integer.valueOf(iE2), str5);
                    }
                    if (iE2 != iF2) {
                        iE2 += iG2;
                    }
                }
            }
        }
        return null;
    }

    public static final int f0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        ci.e gVar = !z2 ? new ci.g(ci.i.b(i, 0), ci.i.d(i2, charSequence.length())) : ci.i.h(ci.i.d(i, c0(charSequence)), ci.i.b(i2, 0));
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int iE = gVar.e();
            int iF = gVar.f();
            int iG = gVar.g();
            if ((iG <= 0 || iE > iF) && (iG >= 0 || iF > iE)) {
                return -1;
            }
            while (!A0(charSequence2, 0, charSequence, iE, charSequence2.length(), z)) {
                if (iE == iF) {
                    return -1;
                }
                iE += iG;
            }
            return iE;
        }
        int iE2 = gVar.e();
        int iF2 = gVar.f();
        int iG2 = gVar.g();
        if ((iG2 <= 0 || iE2 > iF2) && (iG2 >= 0 || iF2 > iE2)) {
            return -1;
        }
        while (true) {
            String str = (String) charSequence2;
            if (y.E(str, 0, (String) charSequence, iE2, str.length(), z)) {
                return iE2;
            }
            if (iE2 == iF2) {
                return -1;
            }
            iE2 += iG2;
        }
    }

    public static final boolean A0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        wh.p.g(charSequence, "<this>");
        wh.p.g(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i6 = 0; i6 < i3; i6++) {
            if (!b.f(charSequence.charAt(i + i6), charSequence2.charAt(i2 + i6), z)) {
                return false;
            }
        }
        return true;
    }

    public static final String B0(String str, CharSequence charSequence) {
        wh.p.g(str, "<this>");
        wh.p.g(charSequence, "prefix");
        if (!O0(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length());
        wh.p.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String C0(String str, CharSequence charSequence) {
        wh.p.g(str, "<this>");
        wh.p.g(charSequence, "suffix");
        if (!a0(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - charSequence.length());
        wh.p.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String D0(String str, CharSequence charSequence) {
        wh.p.g(str, "<this>");
        wh.p.g(charSequence, "delimiter");
        return E0(str, charSequence, charSequence);
    }

    public static final String E0(String str, CharSequence charSequence, CharSequence charSequence2) {
        wh.p.g(str, "<this>");
        wh.p.g(charSequence, "prefix");
        wh.p.g(charSequence2, "suffix");
        if (str.length() < charSequence.length() + charSequence2.length() || !O0(str, charSequence, false, 2, null) || !a0(str, charSequence2, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length(), str.length() - charSequence2.length());
        wh.p.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void F0(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i).toString());
    }

    public static final List<String> G0(CharSequence charSequence, char[] cArr, boolean z, int i) {
        wh.p.g(charSequence, "<this>");
        wh.p.g(cArr, "delimiters");
        if (cArr.length == 1) {
            return I0(charSequence, String.valueOf(cArr[0]), z, i);
        }
        Iterable iterableN = SequencesKt___SequencesKt.n(w0(charSequence, cArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(jh.t.r(iterableN, 10));
        Iterator it = iterableN.iterator();
        while (it.hasNext()) {
            arrayList.add(P0(charSequence, (ci.g) it.next()));
        }
        return arrayList;
    }

    public static final List<String> H0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        wh.p.g(charSequence, "<this>");
        wh.p.g(strArr, "delimiters");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (!(str.length() == 0)) {
                return I0(charSequence, str, z, i);
            }
        }
        Iterable iterableN = SequencesKt___SequencesKt.n(x0(charSequence, strArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(jh.t.r(iterableN, 10));
        Iterator it = iterableN.iterator();
        while (it.hasNext()) {
            arrayList.add(P0(charSequence, (ci.g) it.next()));
        }
        return arrayList;
    }

    public static /* synthetic */ List J0(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return G0(charSequence, cArr, z, i);
    }

    public static /* synthetic */ List K0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return H0(charSequence, strArr, z, i);
    }

    public static final boolean L0(CharSequence charSequence, char c, boolean z) {
        wh.p.g(charSequence, "<this>");
        return charSequence.length() > 0 && b.f(charSequence.charAt(0), c, z);
    }

    public static final boolean M0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        wh.p.g(charSequence, "<this>");
        wh.p.g(charSequence2, "prefix");
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? y.O((String) charSequence, (String) charSequence2, false, 2, null) : A0(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean N0(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return L0(charSequence, c, z);
    }

    public static /* synthetic */ boolean O0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return M0(charSequence, charSequence2, z);
    }

    public static final String P0(CharSequence charSequence, ci.g gVar) {
        wh.p.g(charSequence, "<this>");
        wh.p.g(gVar, "range");
        return charSequence.subSequence(gVar.m().intValue(), gVar.l().intValue() + 1).toString();
    }

    public static final String Q0(String str, char c, String str2) {
        wh.p.g(str, "<this>");
        wh.p.g(str2, "missingDelimiterValue");
        int iH0 = h0(str, c, 0, false, 6, null);
        if (iH0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iH0 + 1, str.length());
        wh.p.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean R(CharSequence charSequence, char c, boolean z) {
        wh.p.g(charSequence, "<this>");
        return h0(charSequence, c, 0, z, 2, null) >= 0;
    }

    public static final String R0(String str, String str2, String str3) {
        wh.p.g(str, "<this>");
        wh.p.g(str2, "delimiter");
        wh.p.g(str3, "missingDelimiterValue");
        int iI0 = i0(str, str2, 0, false, 6, null);
        if (iI0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(iI0 + str2.length(), str.length());
        wh.p.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean S(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        wh.p.g(charSequence, "<this>");
        wh.p.g(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (i0(charSequence, (String) charSequence2, 0, z, 2, null) >= 0) {
                return true;
            }
        } else if (g0(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ String S0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return Q0(str, c, str2);
    }

    public static /* synthetic */ boolean T(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return R(charSequence, c, z);
    }

    public static /* synthetic */ String T0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return R0(str, str2, str3);
    }

    public static /* synthetic */ boolean U(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return S(charSequence, charSequence2, z);
    }

    public static final String U0(String str, char c, String str2) {
        wh.p.g(str, "<this>");
        wh.p.g(str2, "missingDelimiterValue");
        int iN0 = n0(str, c, 0, false, 6, null);
        if (iN0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iN0 + 1, str.length());
        wh.p.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean V(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return y.B((String) charSequence, (String) charSequence2, true);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!b.f(charSequence.charAt(i), charSequence2.charAt(i), true)) {
                return false;
            }
        }
        return true;
    }

    public static final String V0(String str, String str2, String str3) {
        wh.p.g(str, "<this>");
        wh.p.g(str2, "delimiter");
        wh.p.g(str3, "missingDelimiterValue");
        int iO0 = o0(str, str2, 0, false, 6, null);
        if (iO0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(iO0 + str2.length(), str.length());
        wh.p.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean W(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return wh.p.b(charSequence, charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ String W0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return U0(str, c, str2);
    }

    public static final boolean X(CharSequence charSequence, char c, boolean z) {
        wh.p.g(charSequence, "<this>");
        return charSequence.length() > 0 && b.f(charSequence.charAt(c0(charSequence)), c, z);
    }

    public static /* synthetic */ String X0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return V0(str, str2, str3);
    }

    public static final boolean Y(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        wh.p.g(charSequence, "<this>");
        wh.p.g(charSequence2, "suffix");
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? y.A((String) charSequence, (String) charSequence2, false, 2, null) : A0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z);
    }

    public static final String Y0(String str, char c, String str2) {
        wh.p.g(str, "<this>");
        wh.p.g(str2, "missingDelimiterValue");
        int iH0 = h0(str, c, 0, false, 6, null);
        if (iH0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iH0);
        wh.p.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ boolean Z(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return X(charSequence, c, z);
    }

    public static final String Z0(String str, String str2, String str3) {
        wh.p.g(str, "<this>");
        wh.p.g(str2, "delimiter");
        wh.p.g(str3, "missingDelimiterValue");
        int iI0 = i0(str, str2, 0, false, 6, null);
        if (iI0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iI0);
        wh.p.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ boolean a0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return Y(charSequence, charSequence2, z);
    }

    public static /* synthetic */ String a1(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return Y0(str, c, str2);
    }

    public static /* synthetic */ String b1(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return Z0(str, str2, str3);
    }

    public static final int c0(CharSequence charSequence) {
        wh.p.g(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final String c1(String str, String str2, String str3) {
        wh.p.g(str, "<this>");
        wh.p.g(str2, "delimiter");
        wh.p.g(str3, "missingDelimiterValue");
        int iO0 = o0(str, str2, 0, false, 6, null);
        if (iO0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iO0);
        wh.p.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final int d0(CharSequence charSequence, char c, int i, boolean z) {
        wh.p.g(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? j0(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ String d1(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return c1(str, str2, str3);
    }

    public static final int e0(CharSequence charSequence, String str, int i, boolean z) {
        wh.p.g(charSequence, "<this>");
        wh.p.g(str, "string");
        return (z || !(charSequence instanceof String)) ? g0(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    public static final CharSequence e1(CharSequence charSequence) {
        wh.p.g(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zC = fi.a.c(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static final String f1(String str, char... cArr) {
        wh.p.g(str, "<this>");
        wh.p.g(cArr, "chars");
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zS = jh.n.s(cArr, str.charAt(!z ? i : length));
            if (z) {
                if (!zS) {
                    break;
                }
                length--;
            } else if (zS) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static /* synthetic */ int g0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        return f0(charSequence, charSequence2, i, i2, z, z2);
    }

    public static /* synthetic */ int h0(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return d0(charSequence, c, i, z);
    }

    public static /* synthetic */ int i0(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return e0(charSequence, str, i, z);
    }

    public static final int j0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        boolean z2;
        wh.p.g(charSequence, "<this>");
        wh.p.g(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(jh.n.Q(cArr), i);
        }
        int iB = ci.i.b(i, 0);
        int iC0 = c0(charSequence);
        if (iB > iC0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iB);
            int length = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z2 = false;
                    break;
                }
                if (b.f(cArr[i2], cCharAt, z)) {
                    z2 = true;
                    break;
                }
                i2++;
            }
            if (z2) {
                return iB;
            }
            if (iB == iC0) {
                return -1;
            }
            iB++;
        }
    }

    public static final boolean k0(CharSequence charSequence) {
        wh.p.g(charSequence, "<this>");
        for (int i = 0; i < charSequence.length(); i++) {
            if (!fi.a.c(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static final int l0(CharSequence charSequence, char c, int i, boolean z) {
        wh.p.g(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? p0(charSequence, new char[]{c}, i, z) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static final int m0(CharSequence charSequence, String str, int i, boolean z) {
        wh.p.g(charSequence, "<this>");
        wh.p.g(str, "string");
        return (z || !(charSequence instanceof String)) ? f0(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    public static /* synthetic */ int n0(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = c0(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return l0(charSequence, c, i, z);
    }

    public static /* synthetic */ int o0(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = c0(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m0(charSequence, str, i, z);
    }

    public static final int p0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        wh.p.g(charSequence, "<this>");
        wh.p.g(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(jh.n.Q(cArr), i);
        }
        for (int iD = ci.i.d(i, c0(charSequence)); -1 < iD; iD--) {
            char cCharAt = charSequence.charAt(iD);
            boolean z2 = false;
            for (char c : cArr) {
                if (b.f(c, cCharAt, z)) {
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                return iD;
            }
        }
        return -1;
    }

    public static final ei.g<String> q0(CharSequence charSequence) {
        wh.p.g(charSequence, "<this>");
        return new a(charSequence);
    }

    public static final List<String> r0(CharSequence charSequence) {
        wh.p.g(charSequence, "<this>");
        return SequencesKt___SequencesKt.F(q0(charSequence));
    }

    public static final CharSequence s0(CharSequence charSequence, int i, char c) {
        wh.p.g(charSequence, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException("Desired length " + i + " is less than zero.");
        }
        if (i <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i);
        int length = i - charSequence.length();
        int i2 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c);
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        sb.append(charSequence);
        return sb;
    }

    public static final String t0(String str, int i, char c) {
        wh.p.g(str, "<this>");
        return s0(str, i, c).toString();
    }

    public static /* synthetic */ ei.g w0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return u0(charSequence, cArr, i, z, i2);
    }

    public static /* synthetic */ ei.g x0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return v0(charSequence, strArr, i, z, i2);
    }

    public static final Pair y0(char[] cArr, boolean z, CharSequence charSequence, int i) {
        wh.p.g(charSequence, "$this$DelimitedRangesSequence");
        int iJ0 = j0(charSequence, cArr, i, z);
        if (iJ0 < 0) {
            return null;
        }
        return ih.i.a(Integer.valueOf(iJ0), 1);
    }

    public static final Pair z0(List list, boolean z, CharSequence charSequence, int i) {
        wh.p.g(charSequence, "$this$DelimitedRangesSequence");
        Pair<Integer, String> pairB0 = b0(charSequence, list, i, z, false);
        if (pairB0 != null) {
            return ih.i.a(pairB0.getFirst(), Integer.valueOf(((String) pairB0.getSecond()).length()));
        }
        return null;
    }

    public static final List<String> I0(CharSequence charSequence, String str, boolean z, int i) {
        boolean z2;
        F0(i);
        int length = 0;
        int iE0 = e0(charSequence, str, 0, z);
        if (iE0 != -1 && i != 1) {
            if (i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int iD = 10;
            if (z2) {
                iD = ci.i.d(i, 10);
            }
            ArrayList arrayList = new ArrayList(iD);
            do {
                arrayList.add(charSequence.subSequence(length, iE0).toString());
                length = str.length() + iE0;
                if (z2 && arrayList.size() == i - 1) {
                    break;
                }
                iE0 = e0(charSequence, str, length, z);
            } while (iE0 != -1);
            arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
            return arrayList;
        }
        return jh.r.b(charSequence.toString());
    }

    public static final ei.g<ci.g> u0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2) {
        F0(i2);
        return new d(charSequence, i, i2, new z(cArr, z));
    }

    public static final ei.g<ci.g> v0(CharSequence charSequence, String[] strArr, int i, final boolean z, int i2) {
        F0(i2);
        final List listD = jh.l.d(strArr);
        return new d(charSequence, i, i2, new vh.p() { // from class: fi.a0
            public final Object invoke(Object obj, Object obj2) {
                return b0.z0(listD, z, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }
}
