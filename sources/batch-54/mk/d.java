package mk;

import gh.h;
import gh.p;
import gh.t;
import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Locale;
import javax.servlet.ServletException;
import lk.g;
import lk.l;
import nk.n;
import nk.v;
import org.eclipse.jetty.security.ServerAuthException;
import org.eclipse.jetty.security.authentication.SessionAuthentication;
import org.eclipse.jetty.util.MultiMap;
import tk.o;
import tk.q;

/* JADX INFO: compiled from: FormAuthenticator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class d extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final vk.c f30j = vk.b.a(d.class);
    public String d;
    public String e;
    public String f;
    public String g;
    public boolean h;
    public boolean i;

    /* JADX INFO: compiled from: FormAuthenticator.java */
    public static class a extends l implements nk.d.g {
        @Override // lk.l
        public String toString() {
            return "Form" + super.toString();
        }

        public a(String str, v vVar) {
            super(str, vVar);
        }
    }

    /* JADX INFO: compiled from: FormAuthenticator.java */
    public static class b extends hh.b {
        public String m(String str) {
            if (str.toLowerCase(Locale.ENGLISH).startsWith("if-")) {
                return null;
            }
            return super.m(str);
        }

        public Enumeration o(String str) {
            return str.toLowerCase(Locale.ENGLISH).startsWith("if-") ? Collections.enumeration(Collections.EMPTY_LIST) : super.o(str);
        }

        public long u(String str) {
            if (str.toLowerCase(Locale.ENGLISH).startsWith("if-")) {
                return -1L;
            }
            return super.u(str);
        }

        public b(hh.a aVar) {
            super(aVar);
        }

        public Enumeration k() {
            return Collections.enumeration(Collections.list(super.k()));
        }
    }

    /* JADX INFO: compiled from: FormAuthenticator.java */
    public static class c extends hh.d {
        public final boolean s(String str) {
            return ("Cache-Control".equalsIgnoreCase(str) || "Pragma".equalsIgnoreCase(str) || "ETag".equalsIgnoreCase(str) || "Expires".equalsIgnoreCase(str) || "Last-Modified".equalsIgnoreCase(str) || "Age".equalsIgnoreCase(str)) ? false : true;
        }

        public c(hh.c cVar) {
            super(cVar);
        }

        public void c(String str, String str2) {
            if (s(str)) {
                super.c(str, str2);
            }
        }

        public void d(String str, long j4) {
            if (s(str)) {
                super.d(str, j4);
            }
        }

        public void j(String str, String str2) {
            if (s(str)) {
                super.j(str, str2);
            }
        }
    }

    @Override // lk.a
    public boolean a(p pVar, t tVar, boolean z, nk.d.h hVar) throws ServerAuthException {
        return true;
    }

    @Override // lk.a
    public nk.d c(p pVar, t tVar, boolean z) throws ServerAuthException {
        g gVar;
        String strG;
        hh.a aVar = (hh.a) pVar;
        hh.c cVar = (hh.c) tVar;
        String strV = aVar.v();
        if (strV == null) {
            strV = "/";
        }
        if (!z && !g(strV)) {
            return new mk.c(this);
        }
        if (h(q.a(aVar.t(), aVar.l())) && !mk.c.d(cVar)) {
            return new mk.c(this);
        }
        hh.e eVarP = aVar.p(true);
        try {
            if (g(strV)) {
                String parameter = aVar.getParameter("j_username");
                v vVarE = e(parameter, aVar.getParameter("j_password"), aVar);
                hh.e eVarP2 = aVar.p(true);
                if (vVarE != null) {
                    synchronized (eVarP2) {
                        strG = (String) eVarP2.getAttribute("org.eclipse.jetty.security.form_URI");
                        if (strG == null || strG.length() == 0) {
                            strG = aVar.g();
                            if (strG.length() == 0) {
                                strG = "/";
                            }
                        }
                    }
                    cVar.p(0);
                    cVar.g(cVar.n(strG));
                    return new a(getAuthMethod(), vVarE);
                }
                vk.c cVar2 = f30j;
                if (cVar2.f()) {
                    cVar2.i("Form authentication FAILED for " + o.e(parameter), new Object[0]);
                }
                String str = this.d;
                if (str == null) {
                    if (cVar != null) {
                        cVar.o(403);
                    }
                } else if (this.h) {
                    h hVarD = aVar.d(str);
                    cVar.j("Cache-Control", "No-cache");
                    cVar.d("Expires", 1L);
                    hVarD.a(new b(aVar), new c(cVar));
                } else {
                    cVar.g(cVar.n(q.a(aVar.g(), this.d)));
                }
                return nk.d.d8;
            }
            nk.d dVar = (nk.d) eVarP.getAttribute("org.eclipse.jetty.security.UserIdentity");
            if (dVar != null) {
                if (!(dVar instanceof nk.d.h) || (gVar = this.a) == null || gVar.b(((nk.d.h) dVar).getUserIdentity())) {
                    String str2 = (String) eVarP.getAttribute("org.eclipse.jetty.security.form_URI");
                    if (str2 != null) {
                        MultiMap multiMap = (MultiMap) eVarP.getAttribute("org.eclipse.jetty.security.form_POST");
                        if (multiMap != null) {
                            StringBuffer stringBufferR = aVar.r();
                            if (aVar.e() != null) {
                                stringBufferR.append("?");
                                stringBufferR.append(aVar.e());
                            }
                            if (str2.equals(stringBufferR.toString())) {
                                eVarP.removeAttribute("org.eclipse.jetty.security.form_POST");
                                n nVarW = pVar instanceof n ? (n) pVar : nk.b.o().w();
                                nVarW.n0("POST");
                                nVarW.o0(multiMap);
                            }
                        } else {
                            eVarP.removeAttribute("org.eclipse.jetty.security.form_URI");
                        }
                    }
                    return dVar;
                }
                eVarP.removeAttribute("org.eclipse.jetty.security.UserIdentity");
            }
            if (mk.c.d(cVar)) {
                f30j.i("auth deferred {}", new Object[]{eVarP.getId()});
                return nk.d.a8;
            }
            synchronized (eVarP) {
                if (eVarP.getAttribute("org.eclipse.jetty.security.form_URI") == null || this.i) {
                    StringBuffer stringBufferR2 = aVar.r();
                    if (aVar.e() != null) {
                        stringBufferR2.append("?");
                        stringBufferR2.append(aVar.e());
                    }
                    eVarP.a("org.eclipse.jetty.security.form_URI", stringBufferR2.toString());
                    if ("application/x-www-form-urlencoded".equalsIgnoreCase(pVar.getContentType()) && "POST".equals(aVar.getMethod())) {
                        n nVarW2 = pVar instanceof n ? (n) pVar : nk.b.o().w();
                        nVarW2.x();
                        eVarP.a("org.eclipse.jetty.security.form_POST", new MultiMap(nVarW2.I()));
                    }
                }
            }
            if (this.h) {
                h hVarD2 = aVar.d(this.f);
                cVar.j("Cache-Control", "No-cache");
                cVar.d("Expires", 1L);
                hVarD2.a(new b(aVar), new c(cVar));
            } else {
                cVar.g(cVar.n(q.a(aVar.g(), this.f)));
            }
            return nk.d.c8;
        } catch (IOException e) {
            throw new ServerAuthException(e);
        } catch (ServletException e2) {
            throw new ServerAuthException(e2);
        }
    }

    @Override // lk.a
    public String getAuthMethod() {
        return "FORM";
    }

    public boolean g(String str) {
        int iIndexOf = str.indexOf("/j_security_check");
        if (iIndexOf < 0) {
            return false;
        }
        int i = iIndexOf + 17;
        if (i == str.length()) {
            return true;
        }
        char cCharAt = str.charAt(i);
        return cCharAt == ';' || cCharAt == '#' || cCharAt == '/' || cCharAt == '?';
    }

    public boolean h(String str) {
        return str != null && (str.equals(this.e) || str.equals(this.g));
    }

    public final void i(String str) {
        if (str == null || str.trim().length() == 0) {
            this.e = null;
            this.d = null;
            return;
        }
        if (!str.startsWith("/")) {
            f30j.g("form-error-page must start with /", new Object[0]);
            str = "/" + str;
        }
        this.d = str;
        this.e = str;
        if (str.indexOf(63) > 0) {
            String str2 = this.e;
            this.e = str2.substring(0, str2.indexOf(63));
        }
    }

    public final void j(String str) {
        if (!str.startsWith("/")) {
            f30j.g("form-login-page must start with /", new Object[0]);
            str = "/" + str;
        }
        this.f = str;
        this.g = str;
        if (str.indexOf(63) > 0) {
            String str2 = this.g;
            this.g = str2.substring(0, str2.indexOf(63));
        }
    }

    @Override // mk.e, lk.a
    public void b(lk.a.InterfaceC0009a interfaceC0009a) {
        boolean zBooleanValue;
        super.b(interfaceC0009a);
        String initParameter = interfaceC0009a.getInitParameter("org.eclipse.jetty.security.form_login_page");
        if (initParameter != null) {
            j(initParameter);
        }
        String initParameter2 = interfaceC0009a.getInitParameter("org.eclipse.jetty.security.form_error_page");
        if (initParameter2 != null) {
            i(initParameter2);
        }
        String initParameter3 = interfaceC0009a.getInitParameter("org.eclipse.jetty.security.dispatch");
        if (initParameter3 == null) {
            zBooleanValue = this.h;
        } else {
            zBooleanValue = Boolean.valueOf(initParameter3).booleanValue();
        }
        this.h = zBooleanValue;
    }

    @Override // mk.e
    public v e(String str, Object obj, p pVar) {
        v vVarE = super.e(str, obj, pVar);
        if (vVarE != null) {
            ((hh.a) pVar).p(true).a("org.eclipse.jetty.security.UserIdentity", new SessionAuthentication(getAuthMethod(), vVarE, obj));
        }
        return vVarE;
    }
}
