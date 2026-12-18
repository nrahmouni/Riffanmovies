package org.eclipse.jetty.servlet;

import gh.g;
import gh.i;
import gh.k;
import gh.o;
import gh.p;
import gh.t;
import gh.w;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.Stack;
import javax.servlet.ServletException;
import javax.servlet.UnavailableException;
import lk.f;
import lk.j;
import nk.n;
import nk.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class ServletHolder extends Holder<i> implements v.a, Comparable {
    public static final vk.c E = vk.b.a(ServletHolder.class);
    public static final Map<String, String> F = Collections.emptyMap();
    public transient a A;
    public transient long B;
    public transient boolean C;
    public transient UnavailableException D;
    public int s;
    public boolean t;
    public String u;
    public String v;
    public j w;
    public f x;
    public o y;
    public transient i z;

    public class a extends Holder<i>.b implements gh.j {
        public a() {
            super(ServletHolder.this);
        }

        public String getServletName() {
            return ServletHolder.this.getName();
        }
    }

    public class b extends Holder<i>.c implements o {
        public g b;

        public b() {
            super(ServletHolder.this);
        }

        public g a() {
            return this.b;
        }
    }

    public class c implements i {
        public Stack<i> a;

        public c() {
            this.a = new Stack<>();
        }

        public void destroy() {
            synchronized (this) {
                while (this.a.size() > 0) {
                    try {
                        this.a.pop().destroy();
                    } catch (Exception e) {
                        ServletHolder.E.e(e);
                    }
                }
            }
        }

        public void init(gh.j jVar) throws ServletException {
            synchronized (this) {
                if (this.a.size() == 0) {
                    try {
                        i iVarN0 = ServletHolder.this.N0();
                        iVarN0.init(jVar);
                        this.a.push(iVarN0);
                    } catch (ServletException e) {
                        throw e;
                    } catch (Exception e2) {
                        throw new ServletException(e2);
                    }
                }
            }
        }

        public void service(p pVar, t tVar) throws ServletException, IOException {
            i iVarN0;
            synchronized (this) {
                if (this.a.size() > 0) {
                    iVarN0 = this.a.pop();
                } else {
                    try {
                        iVarN0 = ServletHolder.this.N0();
                        iVarN0.init(ServletHolder.this.A);
                    } catch (ServletException e) {
                        throw e;
                    } catch (Exception e2) {
                        throw new ServletException(e2);
                    }
                }
            }
            try {
                iVarN0.service(pVar, tVar);
                synchronized (this) {
                    this.a.push(iVarN0);
                }
            } catch (Throwable th) {
                synchronized (this) {
                    this.a.push(iVarN0);
                    throw th;
                }
            }
        }
    }

    public ServletHolder() {
        this(Holder.Source.EMBEDDED);
    }

    public synchronized i D0() throws ServletException {
        long j2 = this.B;
        if (j2 != 0) {
            if (j2 < 0 || (j2 > 0 && System.currentTimeMillis() < this.B)) {
                throw this.D;
            }
            this.B = 0L;
            this.D = null;
        }
        if (this.z == null) {
            H0();
        }
        return this.z;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x008b: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:140), block:B:49:0x008b */
    public final void H0() throws Throwable {
        Throwable th;
        Exception e;
        ServletException e2;
        UnavailableException e3;
        Object obj;
        Object obj2 = null;
        try {
            try {
                if (this.z == null) {
                    this.z = N0();
                }
                if (this.A == null) {
                    this.A = new a();
                }
                f fVar = this.x;
                Object objE = fVar != null ? fVar.e(fVar.a(), this.w) : null;
                try {
                    if (J0()) {
                        F0();
                    }
                    G0();
                    this.z.init(this.A);
                    f fVar2 = this.x;
                    if (fVar2 != null) {
                        fVar2.c(objE);
                    }
                } catch (UnavailableException e4) {
                    e3 = e4;
                    M0(e3);
                    this.z = null;
                    this.A = null;
                    throw e3;
                } catch (ServletException e5) {
                    e2 = e5;
                    L0(e2.getCause() == null ? e2 : e2.getCause());
                    this.z = null;
                    this.A = null;
                    throw e2;
                } catch (Exception e6) {
                    e = e6;
                    L0(e);
                    this.z = null;
                    this.A = null;
                    throw new ServletException(toString(), e);
                } catch (Throwable th2) {
                    Object obj3 = objE;
                    th = th2;
                    obj2 = obj3;
                    f fVar3 = this.x;
                    if (fVar3 != null) {
                        fVar3.c(obj2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                obj2 = obj;
            }
        } catch (UnavailableException e7) {
            e3 = e7;
        } catch (ServletException e8) {
            e2 = e8;
        } catch (Exception e9) {
            e = e9;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public synchronized void O0(i iVar) {
        if (iVar == null || (iVar instanceof w)) {
            throw new IllegalArgumentException();
        }
        ((Holder) this).n = true;
        this.z = iVar;
        t0(iVar.getClass());
        if (getName() == null) {
            v0(iVar.getClass().getName() + "-" + super.hashCode());
        }
    }

    public ServletHolder(Holder.Source source) {
        super(source);
        this.t = false;
        this.C = true;
    }

    public void A0(Object obj) throws Exception {
        if (obj == null) {
            return;
        }
        i iVar = (i) obj;
        p0().K0(iVar);
        iVar.destroy();
    }

    public String B0() {
        return this.u;
    }

    public o C0() {
        if (this.y == null) {
            this.y = new b();
        }
        return this.y;
    }

    public void E0(n nVar, p pVar, t tVar) throws ServletException, IOException {
        if (((Holder) this).k == null) {
            throw new UnavailableException("Servlet Not Initialized");
        }
        i iVarD0 = this.z;
        synchronized (this) {
            if (!isStarted()) {
                throw new UnavailableException("Servlet not initialized", -1);
            }
            if (this.B != 0 || !this.t) {
                iVarD0 = D0();
            }
            if (iVarD0 == null) {
                throw new UnavailableException("Could not instantiate " + ((Holder) this).k);
            }
        }
        Object objE = null;
        boolean zW = nVar.W();
        try {
            try {
                String str = this.u;
                if (str != null) {
                    pVar.a("org.apache.catalina.jsp_file", str);
                }
                f fVar = this.x;
                objE = fVar != null ? fVar.e(nVar.L(), this.w) : null;
                if (!r0()) {
                    nVar.e0(false);
                }
                g gVarA = ((b) C0()).a();
                if (gVarA != null) {
                    pVar.a("org.eclipse.multipartConfig", gVarA);
                }
                iVarD0.service(pVar, tVar);
                nVar.e0(zW);
                f fVar2 = this.x;
                if (fVar2 != null) {
                    fVar2.c(objE);
                }
            } catch (UnavailableException e) {
                M0(e);
                throw this.D;
            }
        } catch (Throwable th) {
            nVar.e0(zW);
            f fVar3 = this.x;
            if (fVar3 != null) {
                fVar3.c(objE);
            }
            pVar.a("javax.servlet.error.servlet_name", getName());
            throw th;
        }
    }

    public boolean I0() {
        return this.C;
    }

    public final boolean J0() {
        i iVar = this.z;
        boolean zK0 = false;
        if (iVar == null) {
            return false;
        }
        for (Class<?> superclass = iVar.getClass(); superclass != null && !zK0; superclass = superclass.getSuperclass()) {
            zK0 = K0(superclass.getName());
        }
        return zK0;
    }

    public final boolean K0(String str) {
        if (str == null) {
            return false;
        }
        return "org.apache.jasper.servlet.JspServlet".equals(str);
    }

    public final void L0(Throwable th) {
        if (th instanceof UnavailableException) {
            M0((UnavailableException) th);
            return;
        }
        k kVarP0 = ((Holder) this).q.P0();
        if (kVarP0 == null) {
            E.b("unavailable", th);
        } else {
            kVarP0.h("unavailable", th);
        }
        this.D = new UnavailableException(String.valueOf(th), -1, th) { // from class: org.eclipse.jetty.servlet.ServletHolder.1
            public final /* synthetic */ Throwable val$e;

            {
                this.val$e = th;
                initCause(th);
            }
        };
        this.B = -1L;
    }

    public final void M0(UnavailableException unavailableException) {
        if (this.D != unavailableException || this.B == 0) {
            ((Holder) this).q.P0().h("unavailable", unavailableException);
            this.D = unavailableException;
            this.B = -1L;
            if (unavailableException.isPermanent()) {
                this.B = -1L;
            } else if (this.D.getUnavailableSeconds() > 0) {
                this.B = System.currentTimeMillis() + ((long) (this.D.getUnavailableSeconds() * 1000));
            } else {
                this.B = System.currentTimeMillis() + 5000;
            }
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        String str;
        if (!(obj instanceof ServletHolder)) {
            return 1;
        }
        ServletHolder servletHolder = (ServletHolder) obj;
        int iCompareTo = 0;
        if (servletHolder == this) {
            return 0;
        }
        int i = servletHolder.s;
        int i2 = this.s;
        if (i < i2) {
            return 1;
        }
        if (i > i2) {
            return -1;
        }
        String str2 = ((Holder) this).m;
        if (str2 != null && (str = ((Holder) servletHolder).m) != null) {
            iCompareTo = str2.compareTo(str);
        }
        return iCompareTo == 0 ? ((Holder) this).p.compareTo(((Holder) servletHolder).p) : iCompareTo;
    }

    public void d0() throws Exception {
        String str;
        this.B = 0L;
        if (this.C) {
            try {
                super.d0();
                try {
                    z0();
                    f fVarF = ((Holder) this).q.f();
                    this.x = fVarF;
                    if (fVarF != null && (str = this.v) != null) {
                        this.w = fVarF.f(str);
                    }
                    this.A = new a();
                    Class cls = ((Holder) this).k;
                    if (cls != null && w.class.isAssignableFrom(cls)) {
                        this.z = new c();
                    }
                    if (((Holder) this).n || this.t) {
                        try {
                            H0();
                        } catch (Exception e) {
                            if (!((Holder) this).q.U0()) {
                                throw e;
                            }
                            E.h(e);
                        }
                    }
                } catch (UnavailableException e2) {
                    M0(e2);
                    if (!((Holder) this).q.U0()) {
                        throw e2;
                    }
                    E.h(e2);
                }
            } catch (UnavailableException e3) {
                M0(e3);
                if (!((Holder) this).q.U0()) {
                    throw e3;
                }
                E.h(e3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0043 */
    public void e0() throws Exception {
        Throwable th;
        Exception e;
        Object obj;
        f fVar;
        Object obj2 = null;
        if (this.z != null) {
            try {
                f fVar2 = this.x;
                Object objE = fVar2 != null ? fVar2.e(fVar2.a(), this.w) : null;
                try {
                    A0(this.z);
                    f fVar3 = this.x;
                    if (fVar3 != null) {
                        fVar3.c(objE);
                    }
                } catch (Exception e2) {
                    obj = objE;
                    e = e2;
                    try {
                        E.e(e);
                        f fVar4 = this.x;
                        if (fVar4 != null) {
                            fVar4.c(obj);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj2 = obj;
                        fVar = this.x;
                        if (fVar != null) {
                            fVar.c(obj2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    obj2 = objE;
                    th = th3;
                    fVar = this.x;
                    if (fVar != null) {
                        fVar.c(obj2);
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                obj = null;
            } catch (Throwable th4) {
                th = th4;
            }
        }
        if (!((Holder) this).n) {
            this.z = null;
        }
        this.A = null;
    }

    public int hashCode() {
        String str = ((Holder) this).p;
        return str == null ? System.identityHashCode(this) : str.hashCode();
    }

    public void z0() throws UnavailableException {
        Class cls = ((Holder) this).k;
        if (cls == null || !i.class.isAssignableFrom(cls)) {
            throw new UnavailableException("Servlet " + ((Holder) this).k + " is not a javax.servlet.Servlet");
        }
    }

    public void F0() throws Exception {
        pk.c cVarB = ((pk.c.d) p0().P0()).b();
        cVarB.a("org.apache.catalina.jsp_classpath", cVarB.T0());
        u0("com.sun.appserv.jsp.classpath", tk.k.a(cVarB.S0().getParent()));
        if ("?".equals(getInitParameter("classpath"))) {
            String strT0 = cVarB.T0();
            E.i("classpath=" + strT0, new Object[0]);
            if (strT0 != null) {
                u0("classpath", strT0);
            }
        }
    }

    public void G0() throws Exception {
        if (((b) C0()).a() != null) {
            ((pk.c.d) p0().P0()).b().N0(new n.a());
        }
    }

    public i N0() throws IllegalAccessException, ServletException, InstantiationException {
        try {
            k kVarP0 = p0().P0();
            if (kVarP0 == null) {
                return (i) n0().newInstance();
            }
            return ((org.eclipse.jetty.servlet.b.a) kVarP0).k(n0());
        } catch (ServletException e) {
            Throwable rootCause = e.getRootCause();
            if (!(rootCause instanceof InstantiationException)) {
                if (rootCause instanceof IllegalAccessException) {
                    throw ((IllegalAccessException) rootCause);
                }
                throw e;
            }
            throw ((InstantiationException) rootCause);
        }
    }

    public boolean equals(Object obj) {
        if (compareTo(obj) == 0) {
            return true;
        }
        return false;
    }

    public ServletHolder(i iVar) {
        this(Holder.Source.EMBEDDED);
        O0(iVar);
    }
}
