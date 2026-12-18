package fi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Indent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class r extends o {
    public static final String e(String str) {
        wh.p.g(str, "line");
        return str;
    }

    public static final String f(String str, String str2) {
        wh.p.g(str2, "line");
        return str + str2;
    }

    public static final String h(String str, String str2) {
        String str3;
        wh.p.g(str, "<this>");
        wh.p.g(str2, "newIndent");
        List listR0 = b0.r0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR0) {
            if (!b0.k0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jh.t.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(g((String) it.next())));
        }
        Integer num = (Integer) jh.b0.k0(arrayList2);
        int i = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * listR0.size());
        vh.l<String, String> lVarD = d(str2);
        int iJ = jh.s.j(listR0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listR0) {
            int i2 = i + 1;
            if (i < 0) {
                jh.s.q();
            }
            String str4 = (String) obj2;
            if ((i == 0 || i == iJ) && b0.k0(str4)) {
                str4 = null;
            } else {
                String strG1 = d0.g1(str4, iIntValue);
                if (strG1 != null && (str3 = (String) lVarD.invoke(strG1)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList3.add(str4);
            }
            i = i2;
        }
        return ((StringBuilder) jh.b0.d0(arrayList3, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
    }

    public static final String i(String str, String str2, String str3) {
        int i;
        String str4;
        wh.p.g(str, "<this>");
        wh.p.g(str2, "newIndent");
        wh.p.g(str3, "marginPrefix");
        if (!(!b0.k0(str3))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List listR0 = b0.r0(str);
        int length = str.length() + (str2.length() * listR0.size());
        vh.l<String, String> lVarD = d(str2);
        int iJ = jh.s.j(listR0);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : listR0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                jh.s.q();
            }
            String str5 = (String) obj;
            String strSubstring = null;
            if ((i2 == 0 || i2 == iJ) && b0.k0(str5)) {
                str5 = null;
            } else {
                int length2 = str5.length();
                int i5 = 0;
                while (true) {
                    if (i5 >= length2) {
                        i = -1;
                        break;
                    }
                    if (!a.c(str5.charAt(i5))) {
                        i = i5;
                        break;
                    }
                    i5++;
                }
                if (i != -1) {
                    int i6 = i;
                    if (y.N(str5, str3, i, false, 4, null)) {
                        int length3 = i6 + str3.length();
                        wh.p.e(str5, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str5.substring(length3);
                        wh.p.f(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (str4 = (String) lVarD.invoke(strSubstring)) != null) {
                    str5 = str4;
                }
            }
            if (str5 != null) {
                arrayList.add(str5);
            }
            i2 = i3;
        }
        return ((StringBuilder) jh.b0.d0(arrayList, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
    }

    public static final String j(String str) {
        wh.p.g(str, "<this>");
        return h(str, "");
    }

    public static final String k(String str, String str2) {
        wh.p.g(str, "<this>");
        wh.p.g(str2, "marginPrefix");
        return i(str, "", str2);
    }

    public static /* synthetic */ String l(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return k(str, str2);
    }

    public static final vh.l<String, String> d(final String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new vh.l() { // from class: fi.p
                public final Object invoke(Object obj) {
                    return r.e((String) obj);
                }
            };
        }
        return new vh.l() { // from class: fi.q
            public final Object invoke(Object obj) {
                return r.f(str, (String) obj);
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b */
    /* JADX WARN: Code duplicated, block: B:15:? */
    public static final int g(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (!(!a.c(str.charAt(i)))) {
                i++;
            } else {
                if (i == -1) {
                    return str.length();
                }
                return i;
            }
        }
        i = -1;
        if (i == -1) {
            return str.length();
        }
        return i;
    }
}
