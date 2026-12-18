package lk;

import java.io.IOException;
import java.security.Principal;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.DispatcherType;
import javax.servlet.http.HttpSessionEvent;
import nk.n;
import nk.o;
import nk.v;
import org.eclipse.jetty.security.ServerAuthException;

/* JADX INFO: compiled from: SecurityHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class k extends pk.g implements lk.a.a {
    public lk.a q;
    public String s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f7t;
    public g v;
    public boolean w;
    public f x;
    public static final vk.c z = vk.b.a(k.class);
    public static Principal A = new b();
    public static Principal B = new c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6p = false;
    public lk.a.b r = new lk.d();
    public final Map<String, String> u = new HashMap();
    public boolean y = true;

    /* JADX INFO: compiled from: SecurityHandler.java */
    public class a implements hh.j {
        public void f(HttpSessionEvent httpSessionEvent) {
        }

        public a() {
        }

        public void p(HttpSessionEvent httpSessionEvent) {
            n nVarW;
            nk.b bVarO = nk.b.o();
            if (bVarO != null && (nVarW = bVarO.w()) != null && nVarW.c()) {
                httpSessionEvent.getSession().a("org.eclipse.jetty.security.sessionKnownOnlytoAuthenticated", Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: compiled from: SecurityHandler.java */
    public static class b implements Principal {
        @Override // java.security.Principal
        public String getName() {
            return null;
        }

        @Override // java.security.Principal
        public String toString() {
            return "No User";
        }
    }

    public abstract boolean D0(String str, n nVar, o oVar, Object obj) throws IOException;

    public abstract boolean E0(String str, n nVar, o oVar, Object obj, v vVar) throws IOException;

    public abstract boolean K0(n nVar, o oVar, Object obj);

    public abstract Object M0(String str, n nVar);

    /* JADX INFO: compiled from: SecurityHandler.java */
    public static class c implements Principal {
        @Override // java.security.Principal
        public String getName() {
            return "Nobody";
        }

        @Override // java.security.Principal
        public String toString() {
            return getName();
        }
    }

    /* JADX INFO: compiled from: SecurityHandler.java */
    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DispatcherType.values().length];
            a = iArr;
            try {
                iArr[DispatcherType.REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DispatcherType.ASYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DispatcherType.FORWARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public boolean C() {
        return this.y;
    }

    public boolean C0(n nVar) {
        int i = d.a[nVar.F().ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        if (i != 3 || !this.f6p || nVar.getAttribute("org.eclipse.jetty.server.welcome") == null) {
            return false;
        }
        nVar.c0("org.eclipse.jetty.server.welcome");
        return true;
    }

    public lk.a H0() {
        return this.q;
    }

    public String J0() {
        return this.s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v7, types: [lk.f] */
    /* JADX WARN: Type inference failed for: r1v1, types: [lk.f] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    public void L(String str, n nVar, hh.a aVar, hh.c cVar) throws Throwable {
        Throwable th2;
        ServerAuthException e;
        hh.c cVar2;
        ?? r3;
        ?? r0;
        hh.a aVarB = aVar;
        hh.c cVarK = cVar;
        o oVarM = nVar.M();
        nk.i iVarA0 = A0();
        if (iVarA0 == null) {
            return;
        }
        lk.a aVar2 = this.q;
        if (!C0(nVar)) {
            iVarA0.L(str, nVar, aVarB, cVarK);
            return;
        }
        Object objM0 = M0(str, nVar);
        if (!D0(str, nVar, oVarM, objM0)) {
            if (nVar.X()) {
                return;
            }
            cVarK.o(403);
            nVar.m0(true);
            return;
        }
        boolean zK0 = K0(nVar, oVarM, objM0);
        if (zK0 && aVar2 == null) {
            z.g("No authenticator for: " + objM0, new Object[0]);
            if (nVar.X()) {
                return;
            }
            cVarK.o(403);
            nVar.m0(true);
            return;
        }
        ?? r4 = 0;
        ?? r5 = 0;
         = 0;
        ?? r7 = 0;
        try {
            try {
                nk.d dVarB = nVar.B();
                if (dVarB == null || dVarB == nk.d.b8) {
                    dVarB = aVar2 == null ? nk.d.a8 : aVar2.c(aVarB, cVarK, zK0);
                }
                if (dVarB instanceof nk.d.i) {
                    aVarB = ((nk.d.i) dVarB).b();
                    cVarK = ((nk.d.i) dVarB).k();
                }
                hh.a aVar3 = aVarB;
                cVar2 = cVarK;
                try {
                    if (dVarB instanceof nk.d.g) {
                        nVar.m0(true);
                    } else {
                        ?? C = dVarB instanceof nk.d.h;
                        try {
                            if (C != 0) {
                                nk.d.h hVar = (nk.d.h) dVarB;
                                nVar.g0(dVarB);
                                f fVar = this.x;
                                Object objD = fVar != null ? fVar.d(hVar.getUserIdentity()) : null;
                                if (zK0) {
                                    try {
                                        Object obj = objD;
                                        try {
                                            if (!E0(str, nVar, oVarM, objM0, hVar.getUserIdentity())) {
                                                cVar2.m(403, "!role");
                                                nVar.m0(true);
                                                f fVar2 = this.x;
                                                if (fVar2 != null) {
                                                    fVar2.b(obj);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (ServerAuthException e2) {
                                            e = e2;
                                            C = obj;
                                            r7 = C;
                                            cVar2.m(500, e.getMessage());
                                            f fVar3 = this.x;
                                            r0 = fVar3;
                                            r3 = r7;
                                            if (fVar3 == null) {
                                                return;
                                            }
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            C = obj;
                                            r4 = C;
                                            ?? r1 = this.x;
                                            if (r1 != 0) {
                                                r1.b(r4);
                                            }
                                            throw th2;
                                        }
                                    } catch (ServerAuthException e3) {
                                        e = e3;
                                        C = objD;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        C = objD;
                                    }
                                }
                                iVarA0.L(str, nVar, aVar3, cVar2);
                                C = objD;
                                if (aVar2 != null) {
                                    aVar2.a(aVar3, cVar2, zK0, hVar);
                                    C = objD;
                                }
                            } else {
                                if (dVarB instanceof nk.d.f) {
                                    mk.c cVar3 = (mk.c) dVarB;
                                    nVar.g0(dVarB);
                                    try {
                                        iVarA0.L(str, nVar, aVar3, cVar2);
                                        C = cVar3.c();
                                        if (aVar2 != null) {
                                            nk.d dVarB2 = nVar.B();
                                            if (dVarB2 instanceof nk.d.h) {
                                                aVar2.a(aVar3, cVar2, zK0, (nk.d.h) dVarB2);
                                                C = C;
                                            } else {
                                                aVar2.a(aVar3, cVar2, zK0, null);
                                                C = C;
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        cVar3.c();
                                        throw th5;
                                    }
                                } else {
                                    nVar.g0(dVarB);
                                    f fVar4 = this.x;
                                    Object objD2 = fVar4 != null ? fVar4.d(null) : null;
                                    iVarA0.L(str, nVar, aVar3, cVar2);
                                    C = objD2;
                                    if (aVar2 != null) {
                                        aVar2.a(aVar3, cVar2, zK0, null);
                                        C = objD2;
                                    }
                                }
                                r5 = C;
                            }
                            r5 = C;
                        } catch (ServerAuthException e4) {
                            e = e4;
                        } catch (Throwable th6) {
                            th2 = th6;
                        }
                    }
                    f fVar5 = this.x;
                    r0 = fVar5;
                    r3 = r5;
                    if (fVar5 == null) {
                        return;
                    }
                } catch (ServerAuthException e5) {
                    e = e5;
                }
            } catch (ServerAuthException e6) {
                e = e6;
                cVar2 = cVarK;
            }
            r0.b(r3);
        } catch (Throwable th7) {
            th2 = th7;
        }
    }

    public void L0(nk.d.h hVar) {
        z.i("logout {}", new Object[]{hVar});
        g gVarT = T();
        if (gVarT != null) {
            gVarT.c(hVar.getUserIdentity());
        }
        f fVarF = f();
        if (fVarF != null) {
            fVarF.b(null);
        }
    }

    public g T() {
        return this.v;
    }

    public f f() {
        return this.x;
    }

    public String getAuthMethod() {
        return this.f7t;
    }

    public String getInitParameter(String str) {
        return this.u.get(str);
    }

    public static k I0() {
        pk.c.d dVarV0 = pk.c.V0();
        if (dVarV0 == null) {
            return null;
        }
        return (k) dVarV0.b().z0(k.class);
    }

    public f F0() {
        return (f) b().t0(f.class);
    }

    public g G0() {
        List<g> listV0 = b().v0(g.class);
        String strJ0 = J0();
        if (strJ0 != null) {
            for (g gVar : listV0) {
                if (gVar.getName() != null && gVar.getName().equals(strJ0)) {
                    return gVar;
                }
            }
            return null;
        }
        if (listV0.size() == 1) {
            return (g) listV0.get(0);
        }
        return null;
    }

    public String N0(String str, String str2) {
        if (!isRunning()) {
            return this.u.put(str, str2);
        }
        throw new IllegalStateException("running");
    }

    public void d0() throws Exception {
        lk.a.b bVar;
        pk.c.d dVarV0 = pk.c.V0();
        if (dVarV0 != null) {
            Enumeration enumerationF = dVarV0.f();
            while (enumerationF != null && enumerationF.hasMoreElements()) {
                String str = (String) enumerationF.nextElement();
                if (str.startsWith("org.eclipse.jetty.security.") && getInitParameter(str) == null) {
                    N0(str, dVarV0.c(str));
                }
            }
            dVarV0.b().N0(new a());
        }
        if (this.v == null) {
            g gVarG0 = G0();
            this.v = gVarG0;
            if (gVarG0 != null) {
                this.w = true;
            }
        }
        if (this.x == null) {
            g gVar = this.v;
            if (gVar != null) {
                this.x = gVar.f();
            }
            if (this.x == null) {
                this.x = F0();
            }
            if (this.x == null && this.s != null) {
                this.x = new e();
            }
        }
        g gVar2 = this.v;
        if (gVar2 != null) {
            if (gVar2.f() == null) {
                this.v.a(this.x);
            } else if (this.v.f() != this.x) {
                throw new IllegalStateException("LoginService has different IdentityService to " + this);
            }
        }
        if (!this.w) {
            g gVar3 = this.v;
            if (gVar3 instanceof uk.f) {
                ((uk.f) gVar3).start();
            }
        }
        if (this.q == null && (bVar = this.r) != null && this.x != null) {
            lk.a aVarA = bVar.a(b(), pk.c.V0(), this, this.x, this.v);
            this.q = aVarA;
            if (aVarA != null) {
                this.f7t = aVarA.getAuthMethod();
            }
        }
        lk.a aVar = this.q;
        if (aVar == null) {
            if (this.s != null) {
                z.g("No ServerAuthentication for " + this, new Object[0]);
                throw new IllegalStateException("No ServerAuthentication");
            }
        } else {
            aVar.b(this);
            lk.a aVar2 = this.q;
            if (aVar2 instanceof uk.f) {
                ((uk.f) aVar2).start();
            }
        }
        super.d0();
    }

    public void e0() throws Exception {
        super.e0();
        if (!this.w) {
            g gVar = this.v;
            if (gVar instanceof uk.f) {
                ((uk.f) gVar).stop();
            }
        }
    }
}
