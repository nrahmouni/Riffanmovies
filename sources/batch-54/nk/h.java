package nk;

import java.io.IOException;
import javax.servlet.DispatcherType;
import javax.servlet.ServletException;
import org.eclipse.jetty.util.MultiMap;

/* JADX INFO: compiled from: Dispatcher.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class h implements gh.h {
    public final pk.c a;
    public final String b;
    public final String c;
    public final String d;
    public final String e = null;

    /* JADX INFO: compiled from: Dispatcher.java */
    public class a implements tk.b {
        public final tk.b a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;

        public void removeAttribute(String str) {
            a(str, null);
        }

        public a(tk.b bVar) {
            this.a = bVar;
        }

        public void a(String str, Object obj) {
            if (h.this.e != null || !str.startsWith("javax.servlet.")) {
                if (obj == null) {
                    this.a.removeAttribute(str);
                    return;
                } else {
                    this.a.a(str, obj);
                    return;
                }
            }
            if (str.equals("javax.servlet.forward.path_info")) {
                this.e = (String) obj;
                return;
            }
            if (str.equals("javax.servlet.forward.request_uri")) {
                this.b = (String) obj;
                return;
            }
            if (str.equals("javax.servlet.forward.servlet_path")) {
                this.d = (String) obj;
                return;
            }
            if (str.equals("javax.servlet.forward.context_path")) {
                this.c = (String) obj;
                return;
            }
            if (str.equals("javax.servlet.forward.query_string")) {
                this.f = (String) obj;
            } else if (obj == null) {
                this.a.removeAttribute(str);
            } else {
                this.a.a(str, obj);
            }
        }

        public Object getAttribute(String str) {
            if (h.this.e == null) {
                if (str.equals("javax.servlet.forward.path_info")) {
                    return this.e;
                }
                if (str.equals("javax.servlet.forward.request_uri")) {
                    return this.b;
                }
                if (str.equals("javax.servlet.forward.servlet_path")) {
                    return this.d;
                }
                if (str.equals("javax.servlet.forward.context_path")) {
                    return this.c;
                }
                if (str.equals("javax.servlet.forward.query_string")) {
                    return this.f;
                }
            }
            if (str.startsWith("javax.servlet.include.")) {
                return null;
            }
            return this.a.getAttribute(str);
        }

        public String toString() {
            return "FORWARD+" + this.a.toString();
        }

        public void x() {
            throw new IllegalStateException();
        }
    }

    public void a(gh.p pVar, gh.t tVar) throws ServletException, IOException {
        e(pVar, tVar, DispatcherType.FORWARD);
    }

    public void d(gh.p pVar, gh.t tVar) throws ServletException, IOException {
        e(pVar, tVar, DispatcherType.ERROR);
    }

    public void e(gh.p pVar, gh.t tVar, DispatcherType dispatcherType) throws ServletException, IOException {
        n nVarW = pVar instanceof n ? (n) pVar : b.o().w();
        o oVarM = nVarW.M();
        tVar.b();
        oVarM.t();
        if (!(pVar instanceof hh.a)) {
            pVar = new q(pVar);
        }
        if (!(tVar instanceof hh.c)) {
            tVar = new r(tVar);
        }
        boolean zX = nVarW.X();
        String strV = nVarW.v();
        String strG = nVarW.g();
        String strT = nVarW.t();
        String strL = nVarW.l();
        String strE = nVarW.e();
        tk.b bVarZ = nVarW.z();
        DispatcherType dispatcherTypeF = nVarW.F();
        MultiMap multiMapI = nVarW.I();
        try {
            nVarW.m0(false);
            nVarW.l0(dispatcherType);
            String str = this.e;
            if (str != null) {
                this.a.L(str, nVarW, (hh.a) pVar, (hh.c) tVar);
            } else {
                String str2 = this.d;
                if (str2 != null) {
                    if (multiMapI == null) {
                        nVarW.x();
                        multiMapI = nVarW.I();
                    }
                    nVarW.Z(str2);
                }
                a aVar = new a(bVarZ);
                if (bVarZ.getAttribute("javax.servlet.forward.request_uri") != null) {
                    aVar.e = (String) bVarZ.getAttribute("javax.servlet.forward.path_info");
                    aVar.f = (String) bVarZ.getAttribute("javax.servlet.forward.query_string");
                    aVar.b = (String) bVarZ.getAttribute("javax.servlet.forward.request_uri");
                    aVar.c = (String) bVarZ.getAttribute("javax.servlet.forward.context_path");
                    aVar.d = (String) bVarZ.getAttribute("javax.servlet.forward.servlet_path");
                } else {
                    aVar.e = strL;
                    aVar.f = strE;
                    aVar.b = strV;
                    aVar.c = strG;
                    aVar.d = strT;
                }
                nVarW.v0(this.b);
                nVarW.k0(this.a.U0());
                nVarW.B0(null);
                nVarW.p0(this.b);
                nVarW.f0(aVar);
                this.a.L(this.c, nVarW, (hh.a) pVar, (hh.c) tVar);
                if (!nVarW.y().p()) {
                    c(tVar, nVarW);
                }
            }
        } finally {
            nVarW.m0(zX);
            nVarW.v0(strV);
            nVarW.k0(strG);
            nVarW.B0(strT);
            nVarW.p0(strL);
            nVarW.f0(bVarZ);
            nVarW.o0(multiMapI);
            nVarW.s0(strE);
            nVarW.l0(dispatcherTypeF);
        }
    }

    public h(pk.c cVar, String str, String str2, String str3) {
        this.a = cVar;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final void c(gh.t tVar, n nVar) throws IOException {
        if (nVar.M().x()) {
            try {
                tVar.h().close();
            } catch (IllegalStateException unused) {
                tVar.e().close();
            }
        } else {
            try {
                tVar.e().close();
            } catch (IllegalStateException unused2) {
                tVar.h().close();
            }
        }
    }
}
