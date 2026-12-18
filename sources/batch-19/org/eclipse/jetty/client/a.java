package org.eclipse.jetty.client;

import ek.i;
import fk.e;
import hk.d;
import hk.l;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.eclipse.jetty.io.Buffers;
import uk.f;

/* JADX INFO: compiled from: HttpClient.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a extends uk.b implements d, tk.b {
    public ek.b A;
    public fk.a B;
    public Set<String> C;
    public int D;
    public int E;
    public LinkedList<String> F;
    public final yk.b G;
    public e H;
    public tk.c I;
    public final hk.e J;
    public int m;
    public boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f45o;
    public boolean p;
    public int q;
    public int r;
    public ConcurrentMap<ek.b, HttpDestination> s;
    public al.d t;
    public b u;
    public long v;
    public long w;
    public int x;
    public al.e y;
    public al.e z;

    /* JADX INFO: renamed from: org.eclipse.jetty.client.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpClient.java */
    public class RunnableC0014a implements Runnable {
        public RunnableC0014a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (a.this.isRunning()) {
                a.this.y.m(System.currentTimeMillis());
                a.this.z.m(a.this.y.e());
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: HttpClient.java */
    public interface b extends f {
        void J(HttpDestination httpDestination) throws IOException;
    }

    /* JADX INFO: compiled from: HttpClient.java */
    public static class c extends al.b {
        public c() {
        }

        public /* synthetic */ c(RunnableC0014a runnableC0014a) {
            this();
        }
    }

    public a() {
        this(new yk.b());
    }

    public a(yk.b bVar) {
        this.m = 2;
        this.n = true;
        this.f45o = true;
        this.p = false;
        this.q = Integer.MAX_VALUE;
        this.r = Integer.MAX_VALUE;
        this.s = new ConcurrentHashMap();
        this.v = 20000L;
        this.w = 320000L;
        this.x = 75000;
        this.y = new al.e();
        this.z = new al.e();
        this.D = 3;
        this.E = 20;
        this.I = new tk.c();
        hk.e eVar = new hk.e();
        this.J = eVar;
        this.G = bVar;
        m0(bVar);
        m0(eVar);
    }

    public int A0() {
        return this.x;
    }

    public HttpDestination C0(ek.b bVar, boolean z, yk.b bVar2) throws IOException {
        Set<String> set;
        if (bVar == null) {
            throw new UnknownHostException("Remote socket address cannot be null.");
        }
        HttpDestination httpDestination = this.s.get(bVar);
        if (httpDestination != null) {
            return httpDestination;
        }
        HttpDestination httpDestination2 = new HttpDestination(this, bVar, z, bVar2);
        if (this.A != null && ((set = this.C) == null || !set.contains(bVar.a()))) {
            httpDestination2.w(this.A);
            fk.a aVar = this.B;
            if (aVar != null) {
                httpDestination2.x(aVar);
            }
        }
        HttpDestination httpDestinationPutIfAbsent = this.s.putIfAbsent(bVar, httpDestination2);
        return httpDestinationPutIfAbsent != null ? httpDestinationPutIfAbsent : httpDestination2;
    }

    public long D0() {
        return this.v;
    }

    public int E0() {
        return this.q;
    }

    public int F0() {
        return this.r;
    }

    public e G0() {
        return this.H;
    }

    public LinkedList<String> H0() {
        return this.F;
    }

    public yk.b I0() {
        return this.G;
    }

    public al.d J0() {
        return this.t;
    }

    public long K0() {
        return this.w;
    }

    public boolean L0() {
        return this.H != null;
    }

    public boolean M0() {
        return this.f45o;
    }

    public Buffers N() {
        return this.J.N();
    }

    public boolean N0() {
        return this.p;
    }

    public int O0() {
        return this.D;
    }

    public void P0(HttpDestination httpDestination) {
        this.s.remove(httpDestination.f(), httpDestination);
    }

    public void Q0(al.e.a aVar) {
        this.y.g(aVar);
    }

    public void R0(al.e.a aVar, long j2) {
        al.e eVar = this.y;
        eVar.h(aVar, j2 - eVar.d());
    }

    public void S0(al.e.a aVar) {
        this.z.g(aVar);
    }

    public void T0(i iVar) throws IOException {
        B0(iVar.j(), l.b.I(iVar.r())).v(iVar);
    }

    public final void U0() {
        if (this.m == 0) {
            hk.e eVar = this.J;
            Buffers.Type type = Buffers.Type.BYTE_ARRAY;
            eVar.n0(type);
            this.J.o0(type);
            this.J.p0(type);
            this.J.q0(type);
            return;
        }
        hk.e eVar2 = this.J;
        Buffers.Type type2 = Buffers.Type.DIRECT;
        eVar2.n0(type2);
        this.J.o0(this.n ? type2 : Buffers.Type.INDIRECT);
        this.J.p0(type2);
        hk.e eVar3 = this.J;
        if (!this.n) {
            type2 = Buffers.Type.INDIRECT;
        }
        eVar3.q0(type2);
    }

    public void V0(int i) {
        this.x = i;
    }

    public void W0(int i) {
        this.D = i;
    }

    public Buffers X() {
        return this.J.X();
    }

    public void X0(al.d dVar) {
        w0(this.t);
        this.t = dVar;
        m0(dVar);
    }

    public void Y0(long j2) {
        this.w = j2;
    }

    public void a(String str, Object obj) {
        this.I.a(str, obj);
    }

    public void e0() throws Exception {
        Iterator<HttpDestination> it = this.s.values().iterator();
        while (it.hasNext()) {
            it.next().c();
        }
        this.y.b();
        this.z.b();
        super.e0();
        al.d dVar = this.t;
        if (dVar instanceof c) {
            w0(dVar);
            this.t = null;
        }
        w0(this.u);
    }

    public Object getAttribute(String str) {
        return this.I.getAttribute(str);
    }

    public void removeAttribute(String str) {
        this.I.removeAttribute(str);
    }

    public void x() {
        this.I.x();
    }

    public HttpDestination B0(ek.b bVar, boolean z) throws IOException {
        return C0(bVar, z, I0());
    }

    public void d0() throws Exception {
        b cVar;
        U0();
        this.y.i(this.w);
        this.y.j();
        this.z.i(this.v);
        this.z.j();
        if (this.t == null) {
            c cVar2 = new c(null);
            cVar2.D0(16);
            cVar2.C0(true);
            cVar2.E0("HttpClient");
            this.t = cVar2;
            n0(cVar2, true);
        }
        if (this.m == 2) {
            cVar = new org.eclipse.jetty.client.b(this);
        } else {
            cVar = new org.eclipse.jetty.client.c(this);
        }
        this.u = cVar;
        n0(cVar, true);
        super.d0();
        this.t.a0(new RunnableC0014a());
    }

    public void z0(al.e.a aVar) {
        aVar.d();
    }
}
