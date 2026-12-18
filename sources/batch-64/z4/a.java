package z4;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import e5.h0;
import e5.r;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: CssParser.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public final r a = new r();
    public final StringBuilder b = new StringBuilder();

    public static String e(r rVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int iC = rVar.c();
        int iD = rVar.d();
        while (iC < iD && !z) {
            char c2 = (char) rVar.a[iC];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                iC++;
                sb.append(c2);
            }
        }
        rVar.M(iC - rVar.c());
        return sb.toString();
    }

    public static void m(r rVar) {
        while (true) {
            for (boolean z = true; rVar.a() > 0 && z; z = false) {
                if (!c(rVar) && !b(rVar)) {
                }
            }
            return;
        }
    }

    @Nullable
    public static String g(r rVar, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int iC = rVar.c();
            String strF = f(rVar, sb);
            if (strF == null) {
                return null;
            }
            if ("}".equals(strF) || ";".equals(strF)) {
                rVar.L(iC);
                z = true;
            } else {
                sb2.append(strF);
            }
        }
        return sb2.toString();
    }

    public static char j(r rVar, int i) {
        return (char) rVar.a[i];
    }

    public final void a(d dVar, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                dVar.v(matcher.group(1));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrU0 = h0.u0(str, "\\.");
        String str2 = strArrU0[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            dVar.u(str2.substring(0, iIndexOf2));
            dVar.t(str2.substring(iIndexOf2 + 1));
        } else {
            dVar.u(str2);
        }
        if (strArrU0.length > 1) {
            dVar.s((String[]) h0.l0(strArrU0, 1, strArrU0.length));
        }
    }

    public List<d> d(r rVar) {
        this.b.setLength(0);
        int iC = rVar.c();
        l(rVar);
        this.a.J(rVar.a, rVar.c());
        this.a.L(iC);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strH = h(this.a, this.b);
            if (strH == null) {
                return arrayList;
            }
            if (!"{".equals(f(this.a, this.b))) {
                return arrayList;
            }
            d dVar = new d();
            a(dVar, strH);
            String str = null;
            boolean z = false;
            while (!z) {
                int iC2 = this.a.c();
                String strF = f(this.a, this.b);
                boolean z2 = strF == null || "}".equals(strF);
                if (!z2) {
                    this.a.L(iC2);
                    i(this.a, dVar, this.b);
                }
                str = strF;
                z = z2;
            }
            if ("}".equals(str)) {
                arrayList.add(dVar);
            }
        }
    }

    public static boolean b(r rVar) {
        int iC = rVar.c();
        int iD = rVar.d();
        byte[] bArr = rVar.a;
        if (iC + 2 <= iD) {
            int i = iC + 1;
            if (bArr[iC] == 47) {
                int i2 = i + 1;
                if (bArr[i] != 42) {
                    return false;
                }
                while (true) {
                    int i3 = i2 + 1;
                    if (i3 < iD) {
                        if (((char) bArr[i2]) == '*' && ((char) bArr[i3]) == '/') {
                            i2 = i3 + 1;
                            iD = i2;
                        } else {
                            i2 = i3;
                        }
                    } else {
                        rVar.M(iD - rVar.c());
                        return true;
                    }
                }
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public static boolean c(r rVar) {
        char cJ = j(rVar, rVar.c());
        if (cJ != '\t' && cJ != '\n' && cJ != '\f' && cJ != '\r' && cJ != ' ') {
            return false;
        }
        rVar.M(1);
        return true;
    }

    @Nullable
    public static String f(r rVar, StringBuilder sb) {
        m(rVar);
        if (rVar.a() == 0) {
            return null;
        }
        String strE = e(rVar, sb);
        if (!"".equals(strE)) {
            return strE;
        }
        return "" + ((char) rVar.y());
    }

    @Nullable
    public static String h(r rVar, StringBuilder sb) {
        String strK;
        m(rVar);
        if (rVar.a() < 5 || !"::cue".equals(rVar.v(5))) {
            return null;
        }
        int iC = rVar.c();
        String strF = f(rVar, sb);
        if (strF == null) {
            return null;
        }
        if ("{".equals(strF)) {
            rVar.L(iC);
            return "";
        }
        if ("(".equals(strF)) {
            strK = k(rVar);
        } else {
            strK = null;
        }
        if (!")".equals(f(rVar, sb))) {
            return null;
        }
        return strK;
    }

    public static void i(r rVar, d dVar, StringBuilder sb) {
        m(rVar);
        String strE = e(rVar, sb);
        if ("".equals(strE) || !":".equals(f(rVar, sb))) {
            return;
        }
        m(rVar);
        String strG = g(rVar, sb);
        if (strG != null && !"".equals(strG)) {
            int iC = rVar.c();
            String strF = f(rVar, sb);
            if (!";".equals(strF)) {
                if ("}".equals(strF)) {
                    rVar.L(iC);
                } else {
                    return;
                }
            }
            if ("color".equals(strE)) {
                dVar.p(e5.d.c(strG));
                return;
            }
            if ("background-color".equals(strE)) {
                dVar.n(e5.d.c(strG));
                return;
            }
            if ("text-decoration".equals(strE)) {
                if ("underline".equals(strG)) {
                    dVar.w(true);
                }
            } else {
                if ("font-family".equals(strE)) {
                    dVar.q(strG);
                    return;
                }
                if ("font-weight".equals(strE)) {
                    if ("bold".equals(strG)) {
                        dVar.o(true);
                    }
                } else if ("font-style".equals(strE) && "italic".equals(strG)) {
                    dVar.r(true);
                }
            }
        }
    }

    public static String k(r rVar) {
        int iC = rVar.c();
        int iD = rVar.d();
        boolean z = false;
        while (iC < iD && !z) {
            int i = iC + 1;
            if (((char) rVar.a[iC]) == ')') {
                z = true;
            } else {
                z = false;
            }
            iC = i;
        }
        return rVar.v((iC - 1) - rVar.c()).trim();
    }

    public static void l(r rVar) {
        while (!TextUtils.isEmpty(rVar.l())) {
        }
    }
}
