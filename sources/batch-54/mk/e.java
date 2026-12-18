package mk;

import gh.p;
import lk.g;
import nk.v;

/* JADX INFO: compiled from: LoginAuthenticator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class e implements lk.a {
    public g a;
    public lk.f b;
    public boolean c;

    public hh.e f(hh.a aVar, hh.c cVar) {
        hh.e eVarP = aVar.p(false);
        if (this.c && eVarP != null && eVarP.getAttribute("org.eclipse.jetty.security.sessionKnownOnlytoAuthenticated") != Boolean.TRUE) {
            synchronized (this) {
                eVarP = rk.c.y0(aVar, eVarP, true);
            }
        }
        return eVarP;
    }

    public g d() {
        return this.a;
    }

    public v e(String str, Object obj, p pVar) {
        v vVarD = this.a.d(str, obj);
        if (vVarD == null) {
            return null;
        }
        f((hh.a) pVar, null);
        return vVarD;
    }

    @Override // lk.a
    public void b(lk.a.InterfaceC0009a interfaceC0009a) {
        g gVarT = interfaceC0009a.T();
        this.a = gVarT;
        if (gVarT != null) {
            lk.f fVarF = interfaceC0009a.f();
            this.b = fVarF;
            if (fVarF != null) {
                this.c = interfaceC0009a.C();
                return;
            }
            throw new IllegalStateException("No IdentityService for " + this + " in " + interfaceC0009a);
        }
        throw new IllegalStateException("No LoginService for " + this + " in " + interfaceC0009a);
    }
}
