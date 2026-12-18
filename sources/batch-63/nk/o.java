package nk;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;
import org.eclipse.jetty.http.HttpStatus;

/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class o implements hh.c {
    public static final vk.c l = vk.b.a(o.class);
    public final b a;
    public int b = 200;
    public String c;
    public Locale d;
    public String e;
    public ik.e.a f;
    public String g;
    public boolean h;
    public String i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile int f22j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PrintWriter f23k;

    public void k(int i) {
        C(i, null);
    }

    public void l(String str) {
        if (a() || this.a.J()) {
            return;
        }
        if (str == null) {
            if (this.d == null) {
                this.g = null;
            }
            this.e = null;
            this.f = null;
            this.i = null;
            this.a.C().I(hk.i.z);
            return;
        }
        int iIndexOf = str.indexOf(59);
        if (iIndexOf <= 0) {
            this.e = str;
            ik.e.a aVarC = hk.p.c.c(str);
            this.f = aVarC;
            String str2 = this.g;
            if (str2 == null) {
                if (aVarC != null) {
                    this.i = aVarC.toString();
                    this.a.C().B(hk.i.z, this.f);
                    return;
                } else {
                    this.i = str;
                    this.a.C().C(hk.i.z, this.i);
                    return;
                }
            }
            if (aVarC == null) {
                this.i = str + ";charset=" + tk.m.c(this.g, ";= ");
                this.a.C().C(hk.i.z, this.i);
                return;
            }
            ik.e.a aVarD = aVarC.d(str2);
            if (aVarD != null) {
                this.i = aVarD.toString();
                this.a.C().B(hk.i.z, aVarD);
                return;
            }
            this.i = this.e + ";charset=" + tk.m.c(this.g, ";= ");
            this.a.C().C(hk.i.z, this.i);
            return;
        }
        String strTrim = str.substring(0, iIndexOf).trim();
        this.e = strTrim;
        ik.e eVar = hk.p.c;
        this.f = eVar.c(strTrim);
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf("charset=", i);
        if (iIndexOf2 < 0) {
            this.f = null;
            if (this.g != null) {
                str = str + ";charset=" + tk.m.c(this.g, ";= ");
            }
            this.i = str;
            this.a.C().C(hk.i.z, this.i);
            return;
        }
        this.h = true;
        int i2 = iIndexOf2 + 8;
        int iIndexOf3 = str.indexOf(32, i2);
        if (this.f22j != 2) {
            if ((iIndexOf2 != i || iIndexOf3 >= 0) && !(iIndexOf2 == iIndexOf + 2 && iIndexOf3 < 0 && str.charAt(i) == ' ')) {
                if (iIndexOf3 > 0) {
                    this.g = tk.m.e(str.substring(i2, iIndexOf3));
                    this.i = str;
                    this.a.C().C(hk.i.z, this.i);
                    return;
                } else {
                    this.g = tk.m.e(str.substring(i2));
                    this.i = str;
                    this.a.C().C(hk.i.z, this.i);
                    return;
                }
            }
            this.f = eVar.c(this.e);
            String strE = tk.m.e(str.substring(i2));
            this.g = strE;
            ik.e.a aVar = this.f;
            if (aVar == null) {
                this.i = str;
                this.a.C().C(hk.i.z, this.i);
                return;
            }
            ik.e.a aVarD2 = aVar.d(strE);
            if (aVarD2 != null) {
                this.i = aVarD2.toString();
                this.a.C().B(hk.i.z, aVarD2);
                return;
            } else {
                this.i = str;
                this.a.C().C(hk.i.z, this.i);
                return;
            }
        }
        if ((iIndexOf2 != i || iIndexOf3 >= 0) && !(iIndexOf2 == iIndexOf + 2 && iIndexOf3 < 0 && str.charAt(i) == ' ')) {
            if (iIndexOf3 < 0) {
                this.i = str.substring(0, iIndexOf2) + ";charset=" + tk.m.c(this.g, ";= ");
                this.a.C().C(hk.i.z, this.i);
                return;
            }
            this.i = str.substring(0, iIndexOf2) + str.substring(iIndexOf3) + ";charset=" + tk.m.c(this.g, ";= ");
            this.a.C().C(hk.i.z, this.i);
            return;
        }
        ik.e.a aVar2 = this.f;
        if (aVar2 == null) {
            this.i = this.e + ";charset=" + this.g;
            this.a.C().C(hk.i.z, this.i);
            return;
        }
        ik.e.a aVarD3 = aVar2.d(this.g);
        if (aVarD3 != null) {
            this.i = aVarD3.toString();
            this.a.C().B(hk.i.z, aVarD3);
            return;
        }
        this.i = this.e + ";charset=" + this.g;
        this.a.C().C(hk.i.z, this.i);
    }

    public void o(int i) throws IOException {
        if (i == -1) {
            this.a.f().close();
        } else if (i != 102) {
            m(i, null);
        } else {
            A();
        }
    }

    public void A() throws IOException {
        if (!this.a.I() || a()) {
            return;
        }
        ((org.eclipse.jetty.http.b) this.a.q()).G(102);
    }

    public void B(String str) {
        ik.e.a aVarD;
        if (this.a.J() || this.f22j != 0 || a()) {
            return;
        }
        this.h = true;
        if (str == null) {
            if (this.g != null) {
                this.g = null;
                ik.e.a aVar = this.f;
                if (aVar != null) {
                    this.i = aVar.toString();
                } else {
                    String str2 = this.e;
                    if (str2 != null) {
                        this.i = str2;
                    } else {
                        this.i = null;
                    }
                }
                if (this.i == null) {
                    this.a.C().I(hk.i.z);
                    return;
                } else {
                    this.a.C().C(hk.i.z, this.i);
                    return;
                }
            }
            return;
        }
        this.g = str;
        String str3 = this.i;
        if (str3 != null) {
            int iIndexOf = str3.indexOf(59);
            if (iIndexOf < 0) {
                this.i = null;
                ik.e.a aVar2 = this.f;
                if (aVar2 != null && (aVarD = aVar2.d(this.g)) != null) {
                    this.i = aVarD.toString();
                    this.a.C().B(hk.i.z, aVarD);
                }
                if (this.i == null) {
                    this.i = this.e + ";charset=" + tk.m.c(this.g, ";= ");
                    this.a.C().C(hk.i.z, this.i);
                    return;
                }
                return;
            }
            int iIndexOf2 = this.i.indexOf("charset=", iIndexOf);
            if (iIndexOf2 < 0) {
                this.i += ";charset=" + tk.m.c(this.g, ";= ");
            } else {
                int i = iIndexOf2 + 8;
                int iIndexOf3 = this.i.indexOf(" ", i);
                if (iIndexOf3 < 0) {
                    this.i = this.i.substring(0, i) + tk.m.c(this.g, ";= ");
                } else {
                    this.i = this.i.substring(0, i) + tk.m.c(this.g, ";= ") + this.i.substring(iIndexOf3);
                }
            }
            this.a.C().C(hk.i.z, this.i);
        }
    }

    public void C(int i, String str) {
        if (i <= 0) {
            throw new IllegalArgumentException();
        }
        if (this.a.J()) {
            return;
        }
        this.b = i;
        this.c = str;
    }

    public boolean a() {
        return this.a.K();
    }

    public void c(String str, String str2) {
        if (this.a.J()) {
            if (!str.startsWith("org.eclipse.jetty.server.include.")) {
                return;
            } else {
                str = str.substring(33);
            }
        }
        if ("Content-Type".equalsIgnoreCase(str)) {
            l(str2);
            return;
        }
        this.a.C().e(str, str2);
        if ("Content-Length".equalsIgnoreCase(str)) {
            this.a.l.C(Long.parseLong(str2));
        }
    }

    public void d(String str, long j2) {
        if (this.a.J()) {
            return;
        }
        this.a.C().F(str, j2);
    }

    public gh.n e() throws IOException {
        if (this.f22j != 0 && this.f22j != 1) {
            throw new IllegalStateException("WRITER");
        }
        gh.n nVarT = this.a.t();
        this.f22j = 1;
        return nVarT;
    }

    public String f() {
        if (this.g == null) {
            this.g = "ISO-8859-1";
        }
        return this.g;
    }

    public void g(String str) throws IOException {
        String strB;
        if (this.a.J()) {
            return;
        }
        if (str == null) {
            throw new IllegalArgumentException();
        }
        if (!tk.q.h(str)) {
            StringBuilder sbN = this.a.w().N();
            if (str.startsWith("/")) {
                strB = tk.q.b(str);
            } else {
                String strV = this.a.w().v();
                if (!strV.endsWith("/")) {
                    strV = tk.q.i(strV);
                }
                strB = tk.q.b(tk.q.a(strV, str));
                if (!strB.startsWith("/")) {
                    sbN.append('/');
                }
            }
            if (strB == null) {
                throw new IllegalStateException("path cannot be above root");
            }
            sbN.append(strB);
            str = sbN.toString();
        }
        b();
        j("Location", str);
        k(302);
        r();
    }

    public PrintWriter h() throws IOException {
        if (this.f22j != 0 && this.f22j != 2) {
            throw new IllegalStateException("STREAM");
        }
        if (this.f23k == null) {
            String strA = this.g;
            if (strA == null) {
                ik.e.a aVar = this.f;
                if (aVar != null) {
                    strA = hk.p.a(aVar);
                }
                if (strA == null) {
                    strA = "ISO-8859-1";
                }
                B(strA);
            }
            this.f23k = this.a.v(strA);
        }
        this.f22j = 2;
        return this.f23k;
    }

    public boolean i(String str) {
        return this.a.C().j(str);
    }

    public void j(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            l(str2);
            return;
        }
        if (this.a.J()) {
            if (!str.startsWith("org.eclipse.jetty.server.include.")) {
                return;
            } else {
                str = str.substring(33);
            }
        }
        this.a.C().D(str, str2);
        if ("Content-Length".equalsIgnoreCase(str)) {
            if (str2 == null) {
                this.a.l.C(-1L);
            } else {
                this.a.l.C(Long.parseLong(str2));
            }
        }
    }

    public void m(int i, String str) throws IOException {
        if (this.a.J()) {
            return;
        }
        if (a()) {
            l.g("Committed before " + i + " " + str, new Object[0]);
        }
        b();
        this.g = null;
        j("Expires", null);
        j("Last-Modified", null);
        j("Cache-Control", null);
        j("Content-Type", null);
        j("Content-Length", null);
        this.f22j = 0;
        C(i, str);
        if (str == null) {
            str = HttpStatus.b(i);
        }
        if (i != 204 && i != 304 && i != 206 && i >= 200) {
            n nVarW = this.a.w();
            pk.c.d context = nVarW.getContext();
            pk.e eVarX0 = context != null ? context.b().X0() : null;
            if (eVarX0 == null) {
                eVarX0 = (pk.e) this.a.n().b().t0(pk.e.class);
            }
            if (eVarX0 != null) {
                nVarW.a("javax.servlet.error.status_code", new Integer(i));
                nVarW.a("javax.servlet.error.message", str);
                nVarW.a("javax.servlet.error.request_uri", nVarW.v());
                nVarW.a("javax.servlet.error.servlet_name", nVarW.Q());
                eVarX0.L(null, this.a.w(), this.a.w(), this);
            } else {
                j("Cache-Control", "must-revalidate,no-cache,no-store");
                l("text/html;charset=ISO-8859-1");
                tk.f fVar = new tk.f(2048);
                if (str != null) {
                    str = tk.o.f(tk.o.f(tk.o.f(str, "&", "&amp;"), "<", "&lt;"), ">", "&gt;");
                }
                String strV = nVarW.v();
                if (strV != null) {
                    strV = tk.o.f(tk.o.f(tk.o.f(strV, "&", "&amp;"), "<", "&lt;"), ">", "&gt;");
                }
                fVar.write("<html>\n<head>\n<meta http-equiv=\"Content-Type\" content=\"text/html;charset=ISO-8859-1\"/>\n");
                fVar.write("<title>Error ");
                fVar.write(Integer.toString(i));
                fVar.i(' ');
                if (str == null) {
                    str = HttpStatus.b(i);
                }
                fVar.write(str);
                fVar.write("</title>\n</head>\n<body>\n<h2>HTTP ERROR: ");
                fVar.write(Integer.toString(i));
                fVar.write("</h2>\n<p>Problem accessing ");
                fVar.write(strV);
                fVar.write(". Reason:\n<pre>    ");
                fVar.write(str);
                fVar.write("</pre>");
                fVar.write("</p>\n");
                if (this.a.D().G0()) {
                    fVar.write("<hr /><i><small>Powered by Jetty:// ");
                    fVar.write(p.K0());
                    fVar.write("</small></i>");
                }
                for (int i2 = 0; i2 < 20; i2++) {
                    fVar.write("\n                                                ");
                }
                fVar.write("\n</body>\n</html>\n");
                fVar.flush();
                p(fVar.h());
                fVar.k(e());
                fVar.d();
            }
        } else if (i != 206) {
            this.a.x().I(hk.i.z);
            this.a.x().I(hk.i.j);
            this.g = null;
            this.e = null;
            this.f = null;
        }
        r();
    }

    public void q(hk.g gVar) {
        this.a.C().f(gVar);
    }

    public void r() throws IOException {
        this.a.j();
    }

    public String s(String str) {
        hk.n nVar;
        n nVarW = this.a.w();
        t tVarS = nVarW.S();
        if (tVarS == null) {
            return str;
        }
        boolean zW = tVarS.w();
        String str2 = kf.b.ANONYMOUS_REGION_ID;
        if (zW && tk.q.h(str)) {
            nVar = new hk.n(str);
            String strH = nVar.h();
            if (strH == null) {
                strH = kf.b.ANONYMOUS_REGION_ID;
            }
            int iJ = nVar.j();
            if (iJ < 0) {
                iJ = "https".equalsIgnoreCase(nVar.m()) ? 443 : 80;
            }
            if (!nVarW.s().equalsIgnoreCase(nVar.g()) || nVarW.P() != iJ || !strH.startsWith(nVarW.g())) {
                return str;
            }
        } else {
            nVar = null;
        }
        String strZ = tVarS.Z();
        if (strZ == null) {
            return str;
        }
        if (str == null) {
            return null;
        }
        if ((tVarS.Q() && nVarW.Y()) || !tVarS.O()) {
            int iIndexOf = str.indexOf(strZ);
            if (iIndexOf == -1) {
                return str;
            }
            int iIndexOf2 = str.indexOf("?", iIndexOf);
            if (iIndexOf2 < 0) {
                iIndexOf2 = str.indexOf("#", iIndexOf);
            }
            if (iIndexOf2 <= iIndexOf) {
                return str.substring(0, iIndexOf);
            }
            return str.substring(0, iIndexOf) + str.substring(iIndexOf2);
        }
        hh.e eVarP = nVarW.p(false);
        if (eVarP == null || !tVarS.I(eVarP)) {
            return str;
        }
        String strY = tVarS.y(eVarP);
        if (nVar == null) {
            nVar = new hk.n(str);
        }
        int iIndexOf3 = str.indexOf(strZ);
        if (iIndexOf3 != -1) {
            int iIndexOf4 = str.indexOf("?", iIndexOf3);
            if (iIndexOf4 < 0) {
                iIndexOf4 = str.indexOf("#", iIndexOf3);
            }
            if (iIndexOf4 <= iIndexOf3) {
                return str.substring(0, iIndexOf3 + strZ.length()) + strY;
            }
            return str.substring(0, iIndexOf3 + strZ.length()) + strY + str.substring(iIndexOf4);
        }
        int iIndexOf5 = str.indexOf(63);
        if (iIndexOf5 < 0) {
            iIndexOf5 = str.indexOf(35);
        }
        if (iIndexOf5 < 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            if (("https".equalsIgnoreCase(nVar.m()) || "http".equalsIgnoreCase(nVar.m())) && nVar.h() == null) {
                str2 = "/";
            }
            sb.append(str2);
            sb.append(strZ);
            sb.append(strY);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str.substring(0, iIndexOf5));
        if (("https".equalsIgnoreCase(nVar.m()) || "http".equalsIgnoreCase(nVar.m())) && nVar.h() == null) {
            str2 = "/";
        }
        sb2.append(str2);
        sb2.append(strZ);
        sb2.append(strY);
        sb2.append(str.substring(iIndexOf5));
        return sb2.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HTTP/1.1 ");
        sb.append(this.b);
        sb.append(" ");
        String str = this.c;
        if (str == null) {
            str = kf.b.ANONYMOUS_REGION_ID;
        }
        sb.append(str);
        sb.append(System.getProperty("line.separator"));
        sb.append(this.a.C().toString());
        return sb.toString();
    }

    public String u() {
        return this.c;
    }

    public String v() {
        return this.g;
    }

    public int w() {
        return this.b;
    }

    public boolean x() {
        return this.f22j == 2;
    }

    public void y() {
        this.b = 200;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = null;
        this.f23k = null;
        this.f22j = 0;
    }

    public o(b bVar) {
        this.a = bVar;
    }

    public void b() {
        if (!a()) {
            this.a.q().b();
            return;
        }
        throw new IllegalStateException("Committed");
    }

    public String n(String str) {
        return s(str);
    }

    public void p(int i) {
        if (!a() && !this.a.J()) {
            long j2 = i;
            this.a.l.C(j2);
            if (i > 0) {
                this.a.C().H("Content-Length", j2);
                if (this.a.l.y()) {
                    if (this.f22j == 2) {
                        this.f23k.close();
                    } else if (this.f22j == 1) {
                        try {
                            e().close();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }
        }
    }

    public void t() {
        b();
        this.f23k = null;
        this.f22j = 0;
    }

    public void z() {
        b();
        t();
        this.b = 200;
        this.c = null;
        org.eclipse.jetty.http.a aVarC = this.a.C();
        aVarC.h();
        String strW = this.a.x().w(hk.i.k);
        if (strW != null) {
            String[] strArrSplit = strW.split(",");
            for (int i = 0; strArrSplit != null && i < strArrSplit.length; i++) {
                ik.e.a aVarC2 = hk.h.d.c(strArrSplit[0].trim());
                if (aVarC2 != null) {
                    int iE = aVarC2.e();
                    if (iE != 1) {
                        if (iE != 5) {
                            if (iE == 8) {
                                aVarC.C(hk.i.k, "TE");
                            }
                        } else if ("HTTP/1.0".equalsIgnoreCase(this.a.w().getProtocol())) {
                            aVarC.C(hk.i.k, "keep-alive");
                        }
                    } else {
                        aVarC.B(hk.i.k, hk.h.e);
                    }
                }
            }
        }
    }
}
