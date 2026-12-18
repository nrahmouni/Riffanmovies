package rk;

import java.io.IOException;
import java.util.EnumSet;
import javax.servlet.DispatcherType;
import javax.servlet.ServletException;
import javax.servlet.SessionTrackingMode;
import javax.servlet.http.Cookie;
import nk.i;
import nk.n;
import nk.p;
import nk.t;
import pk.h;

/* JADX INFO: compiled from: SessionHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class g extends h {
    public static final vk.c t = vk.b.b("org.eclipse.jetty.server.session");
    public static final EnumSet<SessionTrackingMode> u = EnumSet.of(SessionTrackingMode.COOKIE, SessionTrackingMode.URL);
    public t s;

    public g() {
        this(new e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [hh.e] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [nk.t] */
    public void D0(String str, n nVar, hh.a aVar, hh.c cVar) throws Throwable {
        Throwable th;
        t tVarS;
        hh.e eVarP;
        hh.e eVarP2;
        ?? r0 = 0;
        hh.e eVar = null;
        r0 = 0;
        r0 = 0;
        try {
            tVarS = nVar.S();
            try {
                eVarP = nVar.p(false);
                try {
                    t tVar = this.s;
                    if (tVarS != tVar) {
                        nVar.D0(tVar);
                        nVar.C0(null);
                        H0(nVar, aVar);
                    }
                    t tVar2 = this.s;
                    try {
                        if (tVar2 != null) {
                            eVarP2 = nVar.p(false);
                            if (eVarP2 == null) {
                                eVarP2 = nVar.a0(this.s);
                                if (eVarP2 != null) {
                                    nVar.C0(eVarP2);
                                }
                                hh.e eVar2 = eVarP2;
                                eVarP2 = null;
                                eVar = eVar2;
                            } else if (eVarP2 != eVarP) {
                                hk.g gVarW = this.s.W(eVarP2, aVar.c());
                                if (gVarW != null) {
                                    nVar.M().q(gVarW);
                                }
                                eVar = eVarP2;
                            } else {
                                hh.e eVar3 = eVarP2;
                                eVarP2 = null;
                                eVar = eVar3;
                            }
                        } else {
                            eVarP2 = null;
                        }
                        vk.c cVar2 = t;
                        if (cVar2.f()) {
                            cVar2.i("sessionManager=" + this.s, new Object[0]);
                            cVar2.i("session=" + eVar, new Object[0]);
                        }
                        h hVar = ((h) this).q;
                        if (hVar != null) {
                            hVar.D0(str, nVar, aVar, cVar);
                        } else {
                            h hVar2 = ((h) this).p;
                            if (hVar2 != null) {
                                hVar2.C0(str, nVar, aVar, cVar);
                            } else {
                                C0(str, nVar, aVar, cVar);
                            }
                        }
                        if (eVarP2 != null) {
                            this.s.Y(eVarP2);
                        }
                        hh.e eVarP3 = nVar.p(false);
                        if (eVarP3 != null && eVarP == null && eVarP3 != eVarP2) {
                            this.s.Y(eVarP3);
                        }
                        if (tVarS == null || tVarS == this.s) {
                            return;
                        }
                        nVar.D0(tVarS);
                        nVar.C0(eVarP);
                    } catch (Throwable th2) {
                        th = th2;
                        r0 = tVar2;
                        if (r0 != 0) {
                            this.s.Y(r0);
                        }
                        hh.e eVarP4 = nVar.p(false);
                        if (eVarP4 != null && eVarP == null && eVarP4 != r0) {
                            this.s.Y(eVarP4);
                        }
                        if (tVarS != null && tVarS != this.s) {
                            nVar.D0(tVarS);
                            nVar.C0(eVarP);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                eVarP = null;
            }
        } catch (Throwable th5) {
            th = th5;
            tVarS = null;
            eVarP = null;
        }
    }

    public g(t tVar) {
        J0(tVar);
    }

    public t I0() {
        return this.s;
    }

    @Override // uk.a
    public void d0() throws Exception {
        this.s.start();
        super.d0();
    }

    @Override // uk.a
    public void e0() throws Exception {
        this.s.stop();
        super.e0();
    }

    public void C0(String str, n nVar, hh.a aVar, hh.c cVar) throws ServletException, IOException {
        if (E0()) {
            F0(str, nVar, aVar, cVar);
            return;
        }
        h hVar = ((h) this).q;
        if (hVar != null && hVar == ((pk.g) this).o) {
            hVar.C0(str, nVar, aVar, cVar);
            return;
        }
        i iVar = ((pk.g) this).o;
        if (iVar != null) {
            iVar.L(str, nVar, aVar, cVar);
        }
    }

    public void H0(n nVar, hh.a aVar) {
        boolean z;
        int iIndexOf;
        char cCharAt;
        Cookie[] cookieArrJ;
        String strN = aVar.n();
        t tVarI0 = I0();
        if (strN != null && tVarI0 != null) {
            hh.e eVarK = tVarI0.k(strN);
            if (eVarK != null && tVarI0.I(eVarK)) {
                nVar.C0(eVarK);
                return;
            }
            return;
        }
        if (!DispatcherType.REQUEST.equals(nVar.F())) {
            return;
        }
        hh.e eVarK2 = null;
        boolean z2 = true;
        if (this.s.Q() && (cookieArrJ = aVar.j()) != null && cookieArrJ.length > 0) {
            String name = tVarI0.A().getName();
            z = false;
            for (int i = 0; i < cookieArrJ.length; i++) {
                if (name.equalsIgnoreCase(cookieArrJ[i].getName())) {
                    strN = cookieArrJ[i].getValue();
                    vk.c cVar = t;
                    cVar.i("Got Session ID {} from cookie", new Object[]{strN});
                    if (strN != null) {
                        eVarK2 = tVarI0.k(strN);
                        if (eVarK2 != null && tVarI0.I(eVarK2)) {
                            z = true;
                            break;
                        }
                    } else {
                        cVar.g("null session id from cookie", new Object[0]);
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (strN == null || eVarK2 == null) {
            String strV = aVar.v();
            String strZ = tVarI0.Z();
            if (strZ != null && (iIndexOf = strV.indexOf(strZ)) >= 0) {
                int length = iIndexOf + strZ.length();
                int i2 = length;
                while (i2 < strV.length() && (cCharAt = strV.charAt(i2)) != ';' && cCharAt != '#' && cCharAt != '?' && cCharAt != '/') {
                    i2++;
                }
                strN = strV.substring(length, i2);
                eVarK2 = tVarI0.k(strN);
                vk.c cVar2 = t;
                if (cVar2.f()) {
                    cVar2.i("Got Session ID {} from URL", new Object[]{strN});
                }
                z = false;
            }
        }
        nVar.w0(strN);
        if (strN == null || !z) {
            z2 = false;
        }
        nVar.x0(z2);
        if (eVarK2 != null && tVarI0.I(eVarK2)) {
            nVar.C0(eVarK2);
        }
    }

    public void J0(t tVar) {
        if (!isStarted()) {
            t tVar2 = this.s;
            if (b() != null) {
                b().E0().update(this, tVar2, tVar, "sessionManager", true);
            }
            if (tVar != null) {
                tVar.B(this);
            }
            this.s = tVar;
            if (tVar2 != null) {
                tVar2.B(null);
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    public void d(p pVar) {
        p pVarB = b();
        if (pVarB != null && pVarB != pVar) {
            pVarB.E0().update(this, this.s, null, "sessionManager", true);
        }
        super.d(pVar);
        if (pVar != null && pVar != pVarB) {
            pVar.E0().update(this, null, this.s, "sessionManager", true);
        }
    }
}
