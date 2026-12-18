package rk;

import gh.v;
import hh.i;
import hh.j;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.servlet.SessionTrackingMode;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionEvent;
import nk.p;
import nk.s;
import nk.t;

/* JADX INFO: compiled from: AbstractSessionManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class c extends uk.a implements t {
    public static final vk.c K = g.t;
    public static final i L = new a();
    public int B;
    public boolean C;
    public boolean D;
    public String E;
    public Set<SessionTrackingMode> F;
    public boolean G;
    public g m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public s f53o;
    public ClassLoader t;
    public pk.c.d u;
    public String y;
    public String z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Set<SessionTrackingMode> f51j = Collections.unmodifiableSet(new HashSet(Arrays.asList(SessionTrackingMode.COOKIE, SessionTrackingMode.URL)));
    public boolean k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f52l = -1;
    public boolean n = false;
    public boolean p = false;
    public boolean q = true;
    public final List<hh.g> r = new CopyOnWriteArrayList();
    public final List<j> s = new CopyOnWriteArrayList();
    public String v = "JSESSIONID";
    public String w = "jsessionid";
    public String x = ";" + this.w + "=";
    public int A = -1;
    public final zk.a H = new zk.a();
    public final zk.b I = new zk.b();
    public v J = new b();

    /* JADX INFO: compiled from: AbstractSessionManager.java */
    public static class a implements i {
    }

    /* JADX INFO: compiled from: AbstractSessionManager.java */
    public class b implements v {
        public b() {
        }

        public boolean a() {
            return c.this.n;
        }

        public boolean c() {
            return c.this.p;
        }

        public int getMaxAge() {
            return c.this.A;
        }

        public String getName() {
            return c.this.v;
        }
    }

    /* JADX INFO: renamed from: rk.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractSessionManager.java */
    public interface InterfaceC0018c extends hh.e {
        rk.a getSession();
    }

    public abstract void m0(rk.a aVar);

    public abstract rk.a q0(String str);

    public abstract void t0() throws Exception;

    public abstract rk.a v0(hh.a aVar);

    public abstract boolean x0(String str);

    public static hh.e y0(hh.a aVar, hh.e eVar, boolean z) {
        HashMap map = new HashMap();
        Enumeration enumerationB = eVar.b();
        while (enumerationB.hasMoreElements()) {
            String str = (String) enumerationB.nextElement();
            map.put(str, eVar.getAttribute(str));
            eVar.removeAttribute(str);
        }
        eVar.invalidate();
        hh.e eVarP = aVar.p(true);
        if (z) {
            eVarP.a("org.eclipse.jetty.security.sessionKnownOnlytoAuthenticated", Boolean.TRUE);
        }
        for (Map.Entry entry : map.entrySet()) {
            eVarP.a((String) entry.getKey(), entry.getValue());
        }
        return eVarP;
    }

    public v A() {
        return this.J;
    }

    public void A0(Set<SessionTrackingMode> set) {
        HashSet hashSet = new HashSet(set);
        this.F = hashSet;
        this.k = hashSet.contains(SessionTrackingMode.COOKIE);
        this.G = this.F.contains(SessionTrackingMode.URL);
    }

    public void B(g gVar) {
        this.m = gVar;
    }

    public boolean I(hh.e eVar) {
        return ((InterfaceC0018c) eVar).getSession().v();
    }

    public boolean O() {
        return this.G;
    }

    public boolean Q() {
        return this.k;
    }

    public void Y(hh.e eVar) {
        ((InterfaceC0018c) eVar).getSession().g();
    }

    public String Z() {
        return this.x;
    }

    public pk.c.d getContext() {
        return this.u;
    }

    public void n0(rk.a aVar, boolean z) {
        synchronized (this.f53o) {
            this.f53o.u(aVar);
            m0(aVar);
        }
        if (z) {
            this.H.c();
            if (this.s != null) {
                HttpSessionEvent httpSessionEvent = new HttpSessionEvent(aVar);
                Iterator<j> it = this.s.iterator();
                while (it.hasNext()) {
                    it.next().p(httpSessionEvent);
                }
            }
        }
    }

    public void o0(rk.a aVar, String str, Object obj, Object obj2) {
        if (this.r.isEmpty()) {
            return;
        }
        HttpSessionBindingEvent httpSessionBindingEvent = new HttpSessionBindingEvent(aVar, str, obj == null ? obj2 : obj);
        for (hh.g gVar : this.r) {
            if (obj == null) {
                gVar.e(httpSessionBindingEvent);
            } else if (obj2 == null) {
                gVar.a(httpSessionBindingEvent);
            } else {
                gVar.B(httpSessionBindingEvent);
            }
        }
    }

    public int p0() {
        return this.B;
    }

    public g r0() {
        return this.m;
    }

    public s s0() {
        return this.f53o;
    }

    public boolean u0() {
        return this.q;
    }

    public boolean w() {
        return this.D;
    }

    public String y(hh.e eVar) {
        return ((InterfaceC0018c) eVar).getSession().s();
    }

    public void z0(String str) {
        String str2 = null;
        this.w = (str == null || "none".equals(str)) ? null : str;
        if (str != null && !"none".equals(str)) {
            str2 = ";" + this.w + "=";
        }
        this.x = str2;
    }

    public c() {
        A0(this.f51j);
    }

    public hk.g W(hh.e eVar, boolean z) {
        String strG;
        long jCurrentTimeMillis = System.currentTimeMillis();
        rk.a session = ((InterfaceC0018c) eVar).getSession();
        if (session.c(jCurrentTimeMillis) && Q()) {
            if (session.u() || (A().getMaxAge() > 0 && p0() > 0 && (jCurrentTimeMillis - session.p()) / 1000 > p0())) {
                pk.c.d dVar = this.u;
                if (dVar == null) {
                    strG = "/";
                } else {
                    strG = dVar.g();
                }
                hk.g gVarV = v(eVar, strG, z);
                session.h();
                session.w(false);
                return gVarV;
            }
            return null;
        }
        return null;
    }

    public void d0() throws Exception {
        String strC;
        this.u = pk.c.V0();
        this.t = Thread.currentThread().getContextClassLoader();
        if (this.f53o == null) {
            p pVarB = r0().b();
            synchronized (pVarB) {
                s sVarH0 = pVarB.H0();
                this.f53o = sVarH0;
                if (sVarH0 == null) {
                    d dVar = new d();
                    this.f53o = dVar;
                    pVarB.T0(dVar);
                }
            }
        }
        if (!this.f53o.isStarted()) {
            this.f53o.start();
        }
        pk.c.d dVar2 = this.u;
        if (dVar2 != null) {
            String strC2 = dVar2.c("org.eclipse.jetty.servlet.SessionCookie");
            if (strC2 != null) {
                this.v = strC2;
            }
            String strC3 = this.u.c("org.eclipse.jetty.servlet.SessionIdPathParameterName");
            if (strC3 != null) {
                z0(strC3);
            }
            if (this.A == -1 && (strC = this.u.c("org.eclipse.jetty.servlet.MaxAge")) != null) {
                this.A = Integer.parseInt(strC.trim());
            }
            if (this.y == null) {
                this.y = this.u.c("org.eclipse.jetty.servlet.SessionDomain");
            }
            if (this.z == null) {
                this.z = this.u.c("org.eclipse.jetty.servlet.SessionPath");
            }
            String strC4 = this.u.c("org.eclipse.jetty.servlet.CheckingRemoteSessionIdEncoding");
            if (strC4 != null) {
                this.D = Boolean.parseBoolean(strC4);
            }
        }
        super.d0();
    }

    public void e0() throws Exception {
        super.e0();
        t0();
        this.t = null;
    }

    public hh.e k(String str) {
        rk.a aVarQ0 = q0(s0().c0(str));
        if (aVarQ0 != null && !aVarQ0.s().equals(str)) {
            aVarQ0.w(true);
        }
        return aVarQ0;
    }

    public hh.e o(hh.a aVar) {
        rk.a aVarV0 = v0(aVar);
        aVarV0.x(this.f52l);
        n0(aVarV0, true);
        return aVarV0;
    }

    public hk.g v(hh.e eVar, String str, boolean z) {
        hk.g gVar;
        boolean z2;
        boolean z3;
        if (Q()) {
            String str2 = this.z;
            if (str2 != null) {
                str = str2;
            }
            if (str == null || str.length() == 0) {
                str = "/";
            }
            String str3 = str;
            String strY = y(eVar);
            if (this.E == null) {
                String str4 = this.v;
                String str5 = this.y;
                int maxAge = this.J.getMaxAge();
                boolean zA = this.J.a();
                if (!this.J.c() && (!u0() || !z)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                gVar = new hk.g(str4, strY, str5, str3, maxAge, zA, z3);
            } else {
                String str6 = this.v;
                String str7 = this.y;
                int maxAge2 = this.J.getMaxAge();
                boolean zA2 = this.J.a();
                if (!this.J.c() && (!u0() || !z)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                gVar = new hk.g(str6, strY, str7, str3, maxAge2, zA2, z2, this.E, 1);
            }
            return gVar;
        }
        return null;
    }

    public void w0(rk.a aVar, boolean z) {
        if (x0(aVar.o())) {
            this.H.b();
            this.I.a(Math.round((System.currentTimeMillis() - aVar.q()) / 1000.0d));
            this.f53o.g(aVar);
            if (z) {
                this.f53o.D(aVar.o());
            }
            if (z && this.s != null) {
                HttpSessionEvent httpSessionEvent = new HttpSessionEvent(aVar);
                Iterator<j> it = this.s.iterator();
                while (it.hasNext()) {
                    it.next().f(httpSessionEvent);
                }
            }
        }
    }
}
