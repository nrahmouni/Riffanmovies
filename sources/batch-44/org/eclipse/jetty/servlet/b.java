package org.eclipse.jetty.servlet;

import gh.d;
import gh.i;
import gh.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletException;
import lk.k;
import nk.j;
import org.eclipse.jetty.util.LazyList;
import pk.e;
import pk.f;
import rk.g;

/* JADX INFO: compiled from: ServletContextHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b extends pk.c {
    public final List<InterfaceC0016b> Y;
    public Class<? extends k> Z;
    public g a0;
    public k b0;
    public c c0;
    public pk.g d0;
    public int e0;
    public Object f0;
    public boolean g0;

    /* JADX INFO: compiled from: ServletContextHandler.java */
    public class a extends pk.c.d {
        public a() {
            super(b.this);
        }

        public <T extends d> T j(Class<T> cls) throws ServletException {
            try {
                T tNewInstance = cls.newInstance();
                for (int size = b.this.Y.size() - 1; size >= 0; size--) {
                    tNewInstance = (T) b.this.Y.get(size).a(tNewInstance);
                }
                return tNewInstance;
            } catch (IllegalAccessException e) {
                throw new ServletException(e);
            } catch (InstantiationException e2) {
                throw new ServletException(e2);
            }
        }

        public <T extends i> T k(Class<T> cls) throws ServletException {
            try {
                T tNewInstance = cls.newInstance();
                for (int size = b.this.Y.size() - 1; size >= 0; size--) {
                    tNewInstance = (T) b.this.Y.get(size).e(tNewInstance);
                }
                return tNewInstance;
            } catch (IllegalAccessException e) {
                throw new ServletException(e);
            } catch (InstantiationException e2) {
                throw new ServletException(e2);
            }
        }
    }

    /* JADX INFO: renamed from: org.eclipse.jetty.servlet.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ServletContextHandler.java */
    public interface InterfaceC0016b {
        <T extends d> T a(T t) throws ServletException;

        void b(org.eclipse.jetty.servlet.a aVar) throws ServletException;

        void c(d dVar);

        void d(i iVar);

        <T extends i> T e(T t) throws ServletException;

        void f(ServletHolder servletHolder) throws ServletException;
    }

    public b() {
        this(null, null, null, null, null);
    }

    public void O0(l lVar, ServletContextEvent servletContextEvent) {
        try {
            if (LazyList.contains(this.f0, lVar)) {
                c1().i(false);
            }
            super.O0(lVar, servletContextEvent);
        } finally {
            c1().i(true);
        }
    }

    public b(int i) {
        this(null, null, i);
    }

    public void n1(d dVar) {
        Iterator<InterfaceC0016b> it = this.Y.iterator();
        while (it.hasNext()) {
            it.next().c(dVar);
        }
    }

    public void o1(i iVar) {
        Iterator<InterfaceC0016b> it = this.Y.iterator();
        while (it.hasNext()) {
            it.next().d(iVar);
        }
    }

    public k p1() {
        if (this.b0 == null && (this.e0 & 2) != 0 && !isStarted()) {
            this.b0 = s1();
        }
        return this.b0;
    }

    public c q1() {
        if (this.c0 == null && !isStarted()) {
            this.c0 = t1();
        }
        return this.c0;
    }

    public g r1() {
        if (this.a0 == null && (this.e0 & 1) != 0 && !isStarted()) {
            this.a0 = u1();
        }
        return this.a0;
    }

    public k s1() {
        try {
            return this.Z.newInstance();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public c t1() {
        return new c();
    }

    public g u1() {
        return new g();
    }

    public b(j jVar, String str, int i) {
        this(jVar, str, null, null, null, null);
        this.e0 = i;
    }

    @Override // uk.a
    public void e0() throws Exception {
        super.e0();
        List<InterfaceC0016b> list = this.Y;
        if (list != null) {
            list.clear();
        }
        pk.g gVar = this.d0;
        if (gVar != null) {
            gVar.B0(null);
        }
    }

    public void l1() throws Exception {
        r1();
        p1();
        q1();
        pk.g gVar = this.c0;
        k kVar = this.b0;
        if (kVar != null) {
            kVar.B0(gVar);
            gVar = this.b0;
        }
        g gVar2 = this.a0;
        if (gVar2 != null) {
            gVar2.B0(gVar);
            gVar = this.a0;
        }
        this.d0 = this;
        while (true) {
            pk.g gVar3 = this.d0;
            if (gVar3 == gVar || !(gVar3.A0() instanceof pk.g)) {
                break;
            } else {
                this.d0 = (pk.g) this.d0.A0();
            }
        }
        pk.g gVar4 = this.d0;
        if (gVar4 != gVar) {
            if (gVar4.A0() == null) {
                this.d0.B0(gVar);
            } else {
                throw new IllegalStateException("!ScopedHandler");
            }
        }
        super.l1();
        c cVar = this.c0;
        if (cVar != null && cVar.isStarted()) {
            for (int size = this.Y.size() - 1; size >= 0; size--) {
                InterfaceC0016b interfaceC0016b = this.Y.get(size);
                if (this.c0.N0() != null) {
                    for (org.eclipse.jetty.servlet.a aVar : this.c0.N0()) {
                        interfaceC0016b.b(aVar);
                    }
                }
                if (this.c0.R0() != null) {
                    for (ServletHolder servletHolder : this.c0.R0()) {
                        interfaceC0016b.f(servletHolder);
                    }
                }
            }
            this.c0.S0();
        }
    }

    public void m1(ServletHolder servletHolder, String str) {
        q1().I0(servletHolder, str);
    }

    public b(j jVar, g gVar, k kVar, c cVar, e eVar) {
        this(jVar, null, gVar, kVar, cVar, eVar);
    }

    public b(j jVar, String str, g gVar, k kVar, c cVar, e eVar) {
        super(null);
        this.Y = new ArrayList();
        this.Z = lk.c.class;
        this.g0 = true;
        ((pk.c) this).s = new a();
        this.a0 = gVar;
        this.b0 = kVar;
        this.c0 = cVar;
        if (eVar != null) {
            i1(eVar);
        }
        if (str != null) {
            h1(str);
        }
        if (jVar instanceof pk.g) {
            ((pk.g) jVar).B0(this);
        } else if (jVar instanceof f) {
            ((f) jVar).B0(this);
        }
    }
}
