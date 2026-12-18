package nk;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.EventListener;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import javax.servlet.DispatcherType;
import javax.servlet.ServletException;
import javax.servlet.ServletRequestAttributeEvent;
import javax.servlet.ServletRequestEvent;
import javax.servlet.http.Cookie;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiException;
import org.eclipse.jetty.util.MultiMap;
import org.eclipse.jetty.util.UrlEncoded;
import sg.bigo.ads.api.AdError;

/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class n implements hh.a {
    public static final vk.c R = vk.b.a(n.class);
    public static final Collection S = Collections.singleton(Locale.getDefault());
    public String A;
    public String B;
    public Object C;
    public String D;
    public String F;
    public Map<Object, hh.e> G;
    public v.a I;
    public String J;
    public String K;
    public hh.e L;
    public t M;
    public long N;
    public ik.d O;
    public hk.n P;
    public tk.l Q;
    public volatile tk.b c;
    public d d;
    public MultiMap<String> e;
    public String f;
    public b g;
    public pk.c.d h;
    public boolean i;
    public String j;
    public g k;
    public DispatcherType m;
    public ik.k o;
    public String r;
    public MultiMap<String> s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f18t;
    public String u;
    public int v;
    public String x;
    public String y;
    public BufferedReader z;
    public final c a = new c();
    public boolean b = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f16l = false;
    public boolean n = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f17p = false;
    public int q = 0;
    public String w = "HTTP/1.1";
    public boolean E = false;
    public String H = "http";

    public n() {
    }

    /* JADX INFO: compiled from: Request.java */
    public static class a implements gh.r {
        public void l(ServletRequestEvent servletRequestEvent) {
        }

        public void v(ServletRequestEvent servletRequestEvent) {
            tk.l lVar = (tk.l) servletRequestEvent.getServletRequest().getAttribute("org.eclipse.multiPartInputStream");
            if (lVar != null && ((pk.c.d) servletRequestEvent.getServletRequest().getAttribute("org.eclipse.multiPartContext")) == servletRequestEvent.getServletContext()) {
                try {
                    lVar.a();
                } catch (MultiException e) {
                    servletRequestEvent.getServletContext().h("Errors deleting multipart tmp files", e);
                }
            }
        }
    }

    public String A() {
        d dVar = this.d;
        if (dVar instanceof d.f) {
            g0(((d.f) dVar).j(this));
        }
        d dVar2 = this.d;
        if (dVar2 instanceof d.h) {
            return ((d.h) dVar2).getAuthMethod();
        }
        return null;
    }

    public void A0(int i) {
        this.v = i;
    }

    public d B() {
        return this.d;
    }

    public void B0(String str) {
        this.K = str;
    }

    public String C() {
        return this.f;
    }

    public void C0(hh.e eVar) {
        this.L = eVar;
    }

    public b D() {
        return this.g;
    }

    public void D0(t tVar) {
        this.M = tVar;
    }

    public int E() {
        return (int) this.g.x().v(hk.i.j);
    }

    public void E0(long j) {
        this.N = j;
    }

    public DispatcherType F() {
        return this.m;
    }

    public void F0(hk.n nVar) {
        this.P = nVar;
    }

    public String G() {
        ik.k kVar = this.o;
        if (kVar == null) {
            return null;
        }
        if (this.n) {
            return kVar.s();
        }
        String strH = kVar.h();
        if (strH == null || strH.indexOf(58) < 0) {
            return strH;
        }
        return "[" + strH + "]";
    }

    public void G0(v.a aVar) {
        this.I = aVar;
    }

    public int H() {
        ik.k kVar = this.o;
        if (kVar == null) {
            return 0;
        }
        return kVar.c();
    }

    public boolean H0() {
        boolean z = this.i;
        this.i = false;
        return z;
    }

    public MultiMap<String> I() {
        return this.s;
    }

    public String K() {
        return this.x;
    }

    public v L() {
        d dVar = this.d;
        if (dVar instanceof d.h) {
            return ((d.h) dVar).getUserIdentity();
        }
        return null;
    }

    public o M() {
        return this.g.n;
    }

    public StringBuilder N() {
        StringBuilder sb = new StringBuilder(48);
        String strO = O();
        int iP = P();
        sb.append(strO);
        sb.append("://");
        sb.append(s());
        if (iP > 0 && ((strO.equalsIgnoreCase("http") && iP != 80) || (strO.equalsIgnoreCase("https") && iP != 443))) {
            sb.append(':');
            sb.append(iP);
        }
        return sb;
    }

    public String O() {
        return this.H;
    }

    public int P() {
        hk.n nVar;
        if (this.v <= 0) {
            if (this.J == null) {
                s();
            }
            if (this.v <= 0) {
                if (this.J == null || (nVar = this.P) == null) {
                    ik.k kVar = this.o;
                    this.v = kVar == null ? 0 : kVar.c();
                } else {
                    this.v = nVar.j();
                }
            }
        }
        int i = this.v;
        if (i <= 0) {
            return O().equalsIgnoreCase("https") ? 443 : 80;
        }
        return i;
    }

    public String Q() {
        v.a aVar = this.I;
        if (aVar != null) {
            return aVar.getName();
        }
        return null;
    }

    public gh.t R() {
        return this.g.B();
    }

    public t S() {
        return this.M;
    }

    public long T() {
        return this.N;
    }

    public ik.d U() {
        if (this.O == null) {
            long j = this.N;
            if (j > 0) {
                this.O = org.eclipse.jetty.http.a.e.g(j);
            }
        }
        return this.O;
    }

    public v.a V() {
        return this.I;
    }

    public boolean W() {
        return this.b;
    }

    public boolean X() {
        return this.f17p;
    }

    public boolean Y() {
        return this.D != null && this.E;
    }

    public void Z(String str) {
        boolean z;
        MultiMap<String> multiMap = new MultiMap<>();
        UrlEncoded.decodeTo(str, multiMap, "UTF-8");
        if (!this.f18t) {
            x();
        }
        MultiMap<String> multiMap2 = this.s;
        if (multiMap2 == null || multiMap2.size() <= 0) {
            z = false;
        } else {
            z = false;
            for (Map.Entry entry : this.s.entrySet()) {
                String str2 = (String) entry.getKey();
                if (multiMap.containsKey(str2)) {
                    z = true;
                }
                Object value = entry.getValue();
                for (int i = 0; i < LazyList.size(value); i++) {
                    multiMap.add(str2, LazyList.get(value, i));
                }
            }
        }
        String str3 = this.y;
        if (str3 != null && str3.length() > 0) {
            if (z) {
                StringBuilder sb = new StringBuilder();
                MultiMap multiMap3 = new MultiMap();
                UrlEncoded.decodeTo(this.y, multiMap3, K());
                MultiMap multiMap4 = new MultiMap();
                UrlEncoded.decodeTo(str, multiMap4, "UTF-8");
                for (Map.Entry entry2 : multiMap3.entrySet()) {
                    String str4 = (String) entry2.getKey();
                    if (!multiMap4.containsKey(str4)) {
                        Object value2 = entry2.getValue();
                        for (int i2 = 0; i2 < LazyList.size(value2); i2++) {
                            sb.append("&");
                            sb.append(str4);
                            sb.append("=");
                            sb.append(LazyList.get(value2, i2));
                        }
                    }
                }
                str = str + ((Object) sb);
            } else {
                str = str + "&" + this.y;
            }
        }
        o0(multiMap);
        s0(str);
    }

    public void a(String str, Object obj) {
        Object attribute = this.c == null ? null : this.c.getAttribute(str);
        if (str.startsWith("org.eclipse.jetty.")) {
            if ("org.eclipse.jetty.server.Request.queryEncoding".equals(str)) {
                r0(obj != null ? obj.toString() : null);
            } else if ("org.eclipse.jetty.server.sendContent".equals(str)) {
                try {
                    ((b.C0008b) R().e()).j(obj);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else if ("org.eclipse.jetty.server.ResponseBuffer".equals(str)) {
                try {
                    ByteBuffer byteBuffer = (ByteBuffer) obj;
                    synchronized (byteBuffer) {
                        try {
                            ((b.C0008b) R().e()).k(byteBuffer.isDirect() ? new kk.b(byteBuffer, true) : new kk.c(byteBuffer, true));
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            } else if ("org.eclipse.jetty.io.EndPoint.maxIdleTime".equalsIgnoreCase(str)) {
                try {
                    D().f().r(Integer.valueOf(obj.toString()).intValue());
                } catch (IOException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        if (this.c == null) {
            this.c = new tk.c();
        }
        this.c.a(str, obj);
        if (this.C != null) {
            ServletRequestAttributeEvent servletRequestAttributeEvent = new ServletRequestAttributeEvent(this.h, this, str, attribute == null ? obj : attribute);
            int size = LazyList.size(this.C);
            for (int i = 0; i < size; i++) {
                gh.q qVar = (gh.q) LazyList.get(this.C, i);
                if (qVar instanceof gh.q) {
                    if (attribute == null) {
                        qVar.r(servletRequestAttributeEvent);
                    } else if (obj == null) {
                        qVar.s(servletRequestAttributeEvent);
                    } else {
                        qVar.A(servletRequestAttributeEvent);
                    }
                }
            }
        }
    }

    public hh.e a0(Object obj) {
        Map<Object, hh.e> map = this.G;
        if (map == null) {
            return null;
        }
        return map.get(obj);
    }

    public gh.m b() throws IOException {
        int i = this.q;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("READER");
        }
        this.q = 1;
        return this.g.r();
    }

    public void b0() {
        if (this.q == 2) {
            try {
                int i = this.z.read();
                while (i != -1) {
                    i = this.z.read();
                }
            } catch (Exception e) {
                R.h(e);
                this.z = null;
            }
        }
        g0(d.b8);
        this.a.v();
        this.b = true;
        this.f17p = false;
        if (this.h != null) {
            throw new IllegalStateException("Request in context!");
        }
        if (this.c != null) {
            this.c.x();
        }
        this.f = null;
        this.j = null;
        g gVar = this.k;
        if (gVar != null) {
            gVar.d();
        }
        this.f16l = false;
        this.h = null;
        this.J = null;
        this.r = null;
        this.u = null;
        this.v = 0;
        this.w = "HTTP/1.1";
        this.x = null;
        this.y = null;
        this.D = null;
        this.E = false;
        this.L = null;
        this.M = null;
        this.F = null;
        this.I = null;
        this.H = "http";
        this.K = null;
        this.N = 0L;
        this.O = null;
        this.P = null;
        MultiMap<String> multiMap = this.e;
        if (multiMap != null) {
            multiMap.clear();
        }
        this.s = null;
        this.f18t = false;
        this.q = 0;
        Map<Object, hh.e> map = this.G;
        if (map != null) {
            map.clear();
        }
        this.G = null;
        this.Q = null;
    }

    public boolean c() {
        return this.g.G(this);
    }

    public void c0(String str) {
        Object attribute = this.c == null ? null : this.c.getAttribute(str);
        if (this.c != null) {
            this.c.removeAttribute(str);
        }
        if (attribute == null || this.C == null) {
            return;
        }
        ServletRequestAttributeEvent servletRequestAttributeEvent = new ServletRequestAttributeEvent(this.h, this, str, attribute);
        int size = LazyList.size(this.C);
        for (int i = 0; i < size; i++) {
            gh.q qVar = (gh.q) LazyList.get(this.C, i);
            if (qVar instanceof gh.q) {
                qVar.s(servletRequestAttributeEvent);
            }
        }
    }

    public void d0(EventListener eventListener) {
        this.C = LazyList.remove(this.C, eventListener);
    }

    public String e() {
        hk.n nVar;
        if (this.y == null && (nVar = this.P) != null) {
            String str = this.x;
            if (str == null) {
                this.y = nVar.k();
            } else {
                this.y = nVar.l(str);
            }
        }
        return this.y;
    }

    public void e0(boolean z) {
        this.b = z;
    }

    public String f() {
        String str = this.A;
        if (str != null) {
            return str;
        }
        ik.k kVar = this.o;
        if (kVar == null) {
            return null;
        }
        return kVar.f();
    }

    public void f0(tk.b bVar) {
        this.c = bVar;
    }

    public String g() {
        return this.j;
    }

    public void g0(d dVar) {
        this.d = dVar;
    }

    public Object getAttribute(String str) {
        if ("org.eclipse.jetty.io.EndPoint.maxIdleTime".equalsIgnoreCase(str)) {
            return new Long(D().f().e());
        }
        Object attribute = this.c == null ? null : this.c.getAttribute(str);
        return (attribute == null && "org.eclipse.jetty.continuation".equals(str)) ? this.a : attribute;
    }

    public String getContentType() {
        return this.g.x().w(hk.i.z);
    }

    public pk.c.d getContext() {
        return this.h;
    }

    public String getMethod() {
        return this.r;
    }

    public String getParameter(String str) {
        if (!this.f18t) {
            x();
        }
        return (String) this.s.getValue(str, 0);
    }

    public String getProtocol() {
        return this.w;
    }

    public gh.k getServletContext() {
        return this.h;
    }

    public boolean h() {
        return this.a.p();
    }

    public void h0(String str) {
        this.f = str;
    }

    public gh.a i() {
        if (!this.a.s() || this.a.p()) {
            return this.a;
        }
        throw new IllegalStateException(this.a.m());
    }

    public final void i0(b bVar) {
        this.g = bVar;
        this.a.y(bVar);
        this.o = bVar.f();
        this.n = bVar.A();
    }

    public Cookie[] j() {
        if (this.f16l) {
            g gVar = this.k;
            if (gVar == null) {
                return null;
            }
            return gVar.b();
        }
        this.f16l = true;
        Enumeration enumerationY = this.g.x().y(hk.i.h0);
        if (enumerationY != null) {
            if (this.k == null) {
                this.k = new g();
            }
            while (enumerationY.hasMoreElements()) {
                this.k.a((String) enumerationY.nextElement());
            }
        }
        g gVar2 = this.k;
        if (gVar2 == null) {
            return null;
        }
        return gVar2.b();
    }

    public void j0(pk.c.d dVar) {
        this.i = this.h != dVar;
        this.h = dVar;
    }

    public Enumeration k() {
        return this.g.x().t();
    }

    public void k0(String str) {
        this.j = str;
    }

    public String l() {
        return this.u;
    }

    public void l0(DispatcherType dispatcherType) {
        this.m = dispatcherType;
    }

    public String m(String str) {
        return this.g.x().x(str);
    }

    public void m0(boolean z) {
        this.f17p = z;
    }

    public String n() {
        return this.D;
    }

    public void n0(String str) {
        this.r = str;
    }

    public Enumeration o(String str) {
        Enumeration enumerationZ = this.g.x().z(str);
        return enumerationZ == null ? Collections.enumeration(Collections.EMPTY_LIST) : enumerationZ;
    }

    public void o0(MultiMap<String> multiMap) {
        if (multiMap == null) {
            multiMap = this.e;
        }
        this.s = multiMap;
        if (this.f18t && multiMap == null) {
            throw new IllegalStateException();
        }
    }

    public hh.e p(boolean z) {
        hh.e eVar = this.L;
        if (eVar != null) {
            t tVar = this.M;
            if (tVar == null || tVar.I(eVar)) {
                return this.L;
            }
            this.L = null;
        }
        if (!z) {
            return null;
        }
        t tVar2 = this.M;
        if (tVar2 == null) {
            throw new IllegalStateException("No SessionManager");
        }
        hh.e eVarO = tVar2.o(this);
        this.L = eVarO;
        hk.g gVarV = this.M.v(eVarO, g(), c());
        if (gVarV != null) {
            this.g.B().q(gVarV);
        }
        return this.L;
    }

    public void p0(String str) {
        this.u = str;
    }

    public gh.a q() throws IllegalStateException {
        if (!this.b) {
            throw new IllegalStateException("!asyncSupported");
        }
        this.a.z();
        return this.a;
    }

    public void q0(String str) {
        this.w = str;
    }

    public StringBuffer r() {
        StringBuffer stringBuffer = new StringBuffer(48);
        synchronized (stringBuffer) {
            String strO = O();
            int iP = P();
            stringBuffer.append(strO);
            stringBuffer.append("://");
            stringBuffer.append(s());
            if (this.v > 0 && ((strO.equalsIgnoreCase("http") && iP != 80) || (strO.equalsIgnoreCase("https") && iP != 443))) {
                stringBuffer.append(':');
                stringBuffer.append(this.v);
            }
            stringBuffer.append(v());
        }
        return stringBuffer;
    }

    public void r0(String str) {
        this.x = str;
        this.y = null;
    }

    public String s() {
        String str = this.J;
        if (str != null) {
            return str;
        }
        hk.n nVar = this.P;
        if (nVar == null) {
            throw new IllegalStateException("No uri");
        }
        this.J = nVar.g();
        this.v = this.P.j();
        String str2 = this.J;
        if (str2 != null) {
            return str2;
        }
        ik.d dVarO = this.g.x().o(hk.i.e);
        if (dVarO == null) {
            if (this.g != null) {
                this.J = G();
                this.v = H();
                String str3 = this.J;
                if (str3 != null && !"0.0.0.0".equals(str3)) {
                    return this.J;
                }
            }
            try {
                this.J = InetAddress.getLocalHost().getHostAddress();
            } catch (UnknownHostException e) {
                R.h(e);
            }
            return this.J;
        }
        int iP = dVarO.P();
        while (true) {
            int i = iP - 1;
            if (iP <= dVarO.getIndex()) {
                break;
            }
            char cN = (char) (dVarO.N(i) & 255);
            if (cN == ':') {
                this.J = ik.g.f(dVarO.K(dVarO.getIndex(), i - dVarO.getIndex()));
                try {
                    this.v = ik.g.h(dVarO.K(i + 1, (dVarO.P() - i) - 1));
                } catch (NumberFormatException unused) {
                    try {
                        b bVar = this.g;
                        if (bVar != null) {
                            bVar.f13l.B(400, "Bad Host header", null, true);
                        }
                    } catch (IOException e2) {
                        throw new RuntimeException(e2);
                    }
                }
                return this.J;
            }
            if (cN == ']') {
                break;
            }
            iP = i;
        }
        if (this.J == null || this.v < 0) {
            this.J = ik.g.f(dVarO);
            this.v = 0;
        }
        return this.J;
    }

    public void s0(String str) {
        this.y = str;
        this.x = null;
    }

    public String t() {
        if (this.K == null) {
            this.K = "";
        }
        return this.K;
    }

    public void t0(String str) {
        this.A = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f17p ? "[" : "(");
        sb.append(getMethod());
        sb.append(" ");
        sb.append(this.P);
        sb.append(this.f17p ? "]@" : ")@");
        sb.append(hashCode());
        sb.append(" ");
        sb.append(super.toString());
        return sb.toString();
    }

    public long u(String str) {
        return this.g.x().p(str);
    }

    public void u0(String str) {
        this.B = str;
    }

    public String v() {
        hk.n nVar;
        if (this.F == null && (nVar = this.P) != null) {
            this.F = nVar.i();
        }
        return this.F;
    }

    public void v0(String str) {
        this.F = str;
    }

    public void w(EventListener eventListener) {
        if (eventListener instanceof gh.q) {
            this.C = LazyList.add(this.C, eventListener);
        }
        if (eventListener instanceof gk.b) {
            throw new IllegalArgumentException(eventListener.getClass().toString());
        }
        if (eventListener instanceof gh.c) {
            throw new IllegalArgumentException(eventListener.getClass().toString());
        }
    }

    public void w0(String str) {
        this.D = str;
    }

    public void x() {
        int iE;
        int iIntValue;
        int iIntValue2;
        if (this.e == null) {
            this.e = new MultiMap<>(16);
        }
        if (this.f18t) {
            if (this.s == null) {
                this.s = this.e;
                return;
            }
            return;
        }
        this.f18t = true;
        try {
            hk.n nVar = this.P;
            if (nVar != null && nVar.n()) {
                String str = this.x;
                if (str == null) {
                    this.P.b(this.e);
                } else {
                    try {
                        this.P.c(this.e, str);
                    } catch (UnsupportedEncodingException e) {
                        vk.c cVar = R;
                        if (cVar.f()) {
                            cVar.e(e);
                        } else {
                            cVar.g(e.toString(), new Object[0]);
                        }
                    }
                }
            }
            String strC = C();
            String contentType = getContentType();
            if (contentType != null && contentType.length() > 0) {
                contentType = org.eclipse.jetty.http.a.L(contentType, null);
                if ("application/x-www-form-urlencoded".equalsIgnoreCase(contentType) && this.q == 0 && (("POST".equals(getMethod()) || "PUT".equals(getMethod())) && (iE = E()) != 0)) {
                    try {
                        pk.c.d dVar = this.h;
                        if (dVar != null) {
                            iIntValue = dVar.b().a1();
                            iIntValue2 = this.h.b().b1();
                        } else {
                            iIntValue = -1;
                            iIntValue2 = -1;
                        }
                        if (iIntValue < 0) {
                            Object attribute = this.g.n().b().getAttribute("org.eclipse.jetty.server.Request.maxFormContentSize");
                            if (attribute == null) {
                                iIntValue = 200000;
                            } else if (attribute instanceof Number) {
                                iIntValue = ((Number) attribute).intValue();
                            } else if (attribute instanceof String) {
                                iIntValue = Integer.valueOf((String) attribute).intValue();
                            }
                        }
                        if (iIntValue2 < 0) {
                            Object attribute2 = this.g.n().b().getAttribute("org.eclipse.jetty.server.Request.maxFormKeys");
                            if (attribute2 == null) {
                                iIntValue2 = AdError.ERROR_CODE_UNINITIALIZED;
                            } else if (attribute2 instanceof Number) {
                                iIntValue2 = ((Number) attribute2).intValue();
                            } else if (attribute2 instanceof String) {
                                iIntValue2 = Integer.valueOf((String) attribute2).intValue();
                            }
                        }
                        if (iE > iIntValue && iIntValue > 0) {
                            throw new IllegalStateException("Form too large " + iE + ">" + iIntValue);
                        }
                        UrlEncoded.decodeTo(b(), this.e, strC, iE < 0 ? iIntValue : -1, iIntValue2);
                    } catch (IOException e2) {
                        vk.c cVar2 = R;
                        if (cVar2.f()) {
                            cVar2.e(e2);
                        } else {
                            cVar2.g(e2.toString(), new Object[0]);
                        }
                    }
                }
            }
            MultiMap<String> multiMap = this.s;
            if (multiMap == null) {
                this.s = this.e;
            } else {
                MultiMap<String> multiMap2 = this.e;
                if (multiMap != multiMap2) {
                    for (Map.Entry entry : multiMap2.entrySet()) {
                        String str2 = (String) entry.getKey();
                        Object value = entry.getValue();
                        for (int i = 0; i < LazyList.size(value); i++) {
                            this.s.add(str2, LazyList.get(value, i));
                        }
                    }
                }
            }
            if (contentType != null && contentType.length() > 0 && contentType.startsWith("multipart/form-data") && getAttribute("org.eclipse.multipartConfig") != null) {
                try {
                    J();
                } catch (IOException e3) {
                    if (R.f()) {
                        R.e(e3);
                    } else {
                        R.g(e3.toString(), new Object[0]);
                    }
                } catch (ServletException e4) {
                    if (R.f()) {
                        R.e(e4);
                    } else {
                        R.g(e4.toString(), new Object[0]);
                    }
                }
            }
            if (this.s == null) {
                this.s = this.e;
            }
        } catch (Throwable th2) {
            if (this.s == null) {
                this.s = this.e;
            }
            throw th2;
        }
    }

    public void x0(boolean z) {
        this.E = z;
    }

    public c y() {
        return this.a;
    }

    public void y0(String str) {
        this.H = str;
    }

    public tk.b z() {
        if (this.c == null) {
            this.c = new tk.c();
        }
        return this.c;
    }

    public void z0(String str) {
        this.J = str;
    }

    public Collection<hh.m> J() throws Throwable {
        File file;
        String strA;
        Throwable th2;
        if (getContentType() != null && getContentType().startsWith("multipart/form-data")) {
            if (this.Q == null) {
                this.Q = (tk.l) getAttribute("org.eclipse.multiPartInputStream");
            }
            if (this.Q == null) {
                gh.g gVar = (gh.g) getAttribute("org.eclipse.multipartConfig");
                if (gVar != null) {
                    gh.m mVarB = b();
                    String contentType = getContentType();
                    pk.c.d dVar = this.h;
                    ByteArrayOutputStream byteArrayOutputStream = null;
                    if (dVar != null) {
                        file = (File) dVar.getAttribute("javax.servlet.context.tempdir");
                    } else {
                        file = null;
                    }
                    tk.l lVar = new tk.l(mVarB, contentType, gVar, file);
                    this.Q = lVar;
                    a("org.eclipse.multiPartInputStream", lVar);
                    a("org.eclipse.multiPartContext", this.h);
                    Iterator it = this.Q.d().iterator();
                    while (it.hasNext()) {
                        tk.l.c cVar = (tk.l.c) ((hh.m) it.next());
                        if (cVar.d() == null) {
                            if (cVar.e() != null) {
                                strA = hk.p.a(new ik.h(cVar.e()));
                            } else {
                                strA = null;
                            }
                            InputStream inputStreamF = cVar.f();
                            try {
                                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                try {
                                    tk.j.c(inputStreamF, byteArrayOutputStream2);
                                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                    if (strA == null) {
                                        strA = "UTF-8";
                                    }
                                    Object str = new String(byteArray, strA);
                                    getParameter("");
                                    I().add(cVar.g(), str);
                                    tk.j.b(byteArrayOutputStream2);
                                    tk.j.a(inputStreamF);
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    byteArrayOutputStream = byteArrayOutputStream2;
                                    tk.j.b(byteArrayOutputStream);
                                    tk.j.a(inputStreamF);
                                    throw th2;
                                }
                            } catch (Throwable th4) {
                                th2 = th4;
                            }
                        }
                    }
                } else {
                    throw new IllegalStateException("No multipart config for servlet");
                }
            }
            return this.Q.d();
        }
        throw new ServletException("Content-Type != multipart/form-data");
    }

    public gh.h d(String str) {
        String strC = tk.q.c(str);
        if (strC != null && this.h != null) {
            String strSubstring = "/";
            if (!strC.startsWith("/")) {
                String strA = tk.q.a(this.K, this.u);
                int iLastIndexOf = strA.lastIndexOf("/");
                if (iLastIndexOf > 1) {
                    strSubstring = strA.substring(0, iLastIndexOf + 1);
                }
                strC = tk.q.a(strSubstring, strC);
            }
            return this.h.d(strC);
        }
        return null;
    }

    public n(b bVar) {
        i0(bVar);
    }
}
