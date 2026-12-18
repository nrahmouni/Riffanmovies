package mk;

import gh.n;
import gh.p;
import java.io.IOException;
import java.io.PrintWriter;
import org.eclipse.jetty.security.ServerAuthException;
import tk.j;

/* JADX INFO: compiled from: DeferredAuthentication.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c implements nk.d.f {
    public static final vk.c c = vk.b.a(c.class);
    public static final hh.c d = new a();
    public static n e = new b();
    public final e a;
    public Object b;

    /* JADX INFO: compiled from: DeferredAuthentication.java */
    public static class b extends n {
        public void b(String str) throws IOException {
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }
    }

    /* JADX INFO: compiled from: DeferredAuthentication.java */
    public static class a implements hh.c {
        public boolean a() {
            return true;
        }

        public void b() {
        }

        public void c(String str, String str2) {
        }

        public void d(String str, long j4) {
        }

        public String f() {
            return null;
        }

        public void g(String str) throws IOException {
        }

        public boolean i(String str) {
            return false;
        }

        public void j(String str, String str2) {
        }

        public void k(int i) {
        }

        public void l(String str) {
        }

        public void m(int i, String str) throws IOException {
        }

        public String n(String str) {
            return null;
        }

        public void o(int i) throws IOException {
        }

        public void p(int i) {
        }

        public n e() throws IOException {
            return c.e;
        }

        public PrintWriter h() throws IOException {
            return j.g();
        }
    }

    public static boolean d(hh.c cVar) {
        return cVar == d;
    }

    public Object c() {
        return this.b;
    }

    public nk.d j(p pVar) {
        try {
            nk.d dVarC = this.a.c(pVar, d, true);
            if (dVarC != null && (dVarC instanceof nk.d.h) && !(dVarC instanceof nk.d.g)) {
                lk.f fVarF = this.a.d().f();
                if (fVarF != null) {
                    this.b = fVarF.d(((nk.d.h) dVarC).getUserIdentity());
                }
                return dVarC;
            }
        } catch (ServerAuthException e2) {
            c.a(e2);
        }
        return this;
    }

    public c(e eVar) {
        if (eVar != null) {
            this.a = eVar;
            return;
        }
        throw new NullPointerException("No Authenticator");
    }
}
