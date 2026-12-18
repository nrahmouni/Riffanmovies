package org.eclipse.jetty.client;

import ek.f;
import ek.i;
import hk.g;
import ik.d;
import ik.h;
import ik.k;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import org.eclipse.jetty.http.PathMap;
import uk.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class HttpDestination implements e {
    public static final vk.c r = vk.b.a(HttpDestination.class);
    public final org.eclipse.jetty.client.a e;
    public final ek.b f;
    public final boolean g;
    public final yk.b h;
    public final h i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile int f21j;
    public volatile int k;
    public volatile ek.b n;
    public fk.a o;
    public PathMap p;
    public List<g> q;
    public final List<i> a = new LinkedList();
    public final List<ek.a> b = new LinkedList();
    public final BlockingQueue<Object> c = new ArrayBlockingQueue(10, true);
    public final List<ek.a> d = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f22l = 0;
    public int m = 0;

    public class a extends f {
        public final b.c E;

        public a(ek.b bVar, b.c cVar) {
            this.E = cVar;
            O("CONNECT");
            String string = bVar.toString();
            U(string);
            c("Host", string);
            c("Proxy-Connection", "keep-alive");
            c("User-Agent", "Jetty-Client");
        }

        public void A() {
            i iVar;
            synchronized (HttpDestination.this) {
                iVar = !HttpDestination.this.a.isEmpty() ? (i) HttpDestination.this.a.remove(0) : null;
            }
            if (iVar == null || !iVar.Y(8)) {
                return;
            }
            iVar.k().h();
        }

        public void y(Throwable th) {
            HttpDestination.this.o(th);
        }

        public void z(Throwable th) {
            i iVar;
            synchronized (HttpDestination.this) {
                iVar = !HttpDestination.this.a.isEmpty() ? (i) HttpDestination.this.a.remove(0) : null;
            }
            if (iVar == null || !iVar.Y(9)) {
                return;
            }
            iVar.k().e(th);
        }

        public void D() throws IOException {
            int iF0 = f0();
            if (iF0 == 200) {
                this.E.b();
                return;
            }
            if (iF0 == 504) {
                A();
                return;
            }
            z(new ProtocolException("Proxy: " + this.E.f() + ":" + this.E.q() + " didn't return http return code 200, but " + iF0));
        }
    }

    public void b(String str, fk.a aVar) {
        synchronized (this) {
            if (this.p == null) {
                this.p = new PathMap();
            }
            this.p.put(str, aVar);
        }
    }

    public void c() throws IOException {
        synchronized (this) {
            Iterator<ek.a> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().l();
            }
        }
    }

    public void d(i iVar) throws IOException {
        boolean z;
        fk.a aVar;
        synchronized (this) {
            List<g> list = this.q;
            if (list != null) {
                StringBuilder sb2 = null;
                for (g gVar : list) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder();
                    } else {
                        sb2.append("; ");
                    }
                    sb2.append(gVar.d());
                    sb2.append("=");
                    sb2.append(gVar.f());
                }
                if (sb2 != null) {
                    iVar.c("Cookie", sb2.toString());
                }
            }
        }
        PathMap pathMap = this.p;
        if (pathMap != null && (aVar = (fk.a) pathMap.match(iVar.q())) != null) {
            aVar.a(iVar);
        }
        iVar.L(this);
        ek.a aVarI = i();
        if (aVarI != null) {
            u(aVarI, iVar);
            return;
        }
        synchronized (this) {
            if (this.a.size() == this.k) {
                throw new RejectedExecutionException("Queue full for address " + this.f);
            }
            this.a.add(iVar);
            z = this.b.size() + this.f22l < this.f21j;
        }
        if (z) {
            y();
        }
    }

    public void e(i iVar) {
        synchronized (this) {
            this.a.remove(iVar);
        }
    }

    public ek.a i() throws IOException {
        ek.a aVarRemove = null;
        do {
            synchronized (this) {
                if (aVarRemove != null) {
                    this.b.remove(aVarRemove);
                    aVarRemove.l();
                    aVarRemove = null;
                }
                if (this.d.size() > 0) {
                    List<ek.a> list = this.d;
                    aVarRemove = list.remove(list.size() - 1);
                }
            }
            if (aVarRemove == null) {
                return null;
            }
        } while (!aVarRemove.k());
        return aVarRemove;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042 */
    public void o(Throwable th) {
        boolean z;
        synchronized (this) {
            z = true;
            this.f22l--;
            int i = this.m;
            if (i > 0) {
                this.m = i - 1;
                z = false;
            } else {
                if (this.a.size() > 0) {
                    i iVarRemove = this.a.remove(0);
                    if (iVarRemove.Y(9)) {
                        iVarRemove.k().b(th);
                    }
                    if (this.a.isEmpty() || !this.e.isStarted()) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                th = null;
            }
        }
        if (z) {
            y();
        }
        if (th != null) {
            try {
                this.c.put(th);
            } catch (InterruptedException e) {
                r.h(e);
            }
        }
    }

    public void p(Throwable th) {
        synchronized (this) {
            this.f22l--;
            if (this.a.size() > 0) {
                i iVarRemove = this.a.remove(0);
                if (iVarRemove.Y(9)) {
                    iVarRemove.k().e(th);
                }
            }
        }
    }

    public void q(ek.a aVar) throws IOException {
        synchronized (this) {
            this.f22l--;
            this.b.add(aVar);
            int i = this.m;
            if (i > 0) {
                this.m = i - 1;
            } else {
                k kVarF = aVar.f();
                if (m() && (kVarF instanceof b.c)) {
                    a aVar2 = new a(f(), (b.c) kVarF);
                    aVar2.M(j());
                    r.i("Establishing tunnel to {} via {}", new Object[]{f(), j()});
                    u(aVar, aVar2);
                } else if (this.a.size() == 0) {
                    r.i("No exchanges for new connection {}", new Object[]{aVar});
                    aVar.t();
                    this.d.add(aVar);
                } else {
                    u(aVar, this.a.remove(0));
                }
                aVar = null;
            }
        }
        if (aVar != null) {
            try {
                this.c.put(aVar);
            } catch (InterruptedException e) {
                r.h(e);
            }
        }
    }

    public synchronized String toString() {
        return String.format("HttpDestination@%x//%s:%d(%d/%d,%d,%d/%d)%n", Integer.valueOf(hashCode()), this.f.a(), Integer.valueOf(this.f.b()), Integer.valueOf(this.b.size()), Integer.valueOf(this.f21j), Integer.valueOf(this.d.size()), Integer.valueOf(this.a.size()), Integer.valueOf(this.k));
    }

    public void u(ek.a aVar, i iVar) throws IOException {
        synchronized (this) {
            if (!aVar.r(iVar)) {
                if (iVar.s() <= 1) {
                    this.a.add(0, iVar);
                }
                t(aVar);
            }
        }
    }

    public void v(i iVar) throws IOException {
        iVar.Y(1);
        LinkedList linkedListH0 = this.e.H0();
        if (linkedListH0 != null) {
            for (int size = linkedListH0.size(); size > 0; size--) {
                String str = (String) linkedListH0.get(size - 1);
                try {
                    iVar.N((ek.g) Class.forName(str).getDeclaredConstructor(HttpDestination.class, i.class).newInstance(this, iVar));
                } catch (Exception e) {
                    throw new IOException("Unable to instantiate registered listener for destination: " + str, e) { // from class: org.eclipse.jetty.client.HttpDestination.1
                        public final /* synthetic */ Exception val$e;

                        {
                            this.val$e = e;
                            initCause(e);
                        }
                    };
                }
            }
        }
        if (this.e.L0()) {
            iVar.N(new fk.f(this, iVar));
        }
        d(iVar);
    }

    public void y() {
        try {
            synchronized (this) {
                this.f22l++;
            }
            org.eclipse.jetty.client.a.b bVar = this.e.u;
            if (bVar != null) {
                bVar.J(this);
            }
        } catch (Exception e) {
            r.a(e);
            o(e);
        }
    }

    @Override // uk.e
    public void z(Appendable appendable, String str) throws IOException {
        synchronized (this) {
            appendable.append(String.valueOf(this));
            appendable.append("idle=");
            appendable.append(String.valueOf(this.d.size()));
            appendable.append(" pending=");
            appendable.append(String.valueOf(this.f22l));
            appendable.append("\n");
            uk.b.p0(appendable, str, new Collection[]{this.b});
        }
    }

    public ek.b f() {
        return this.f;
    }

    public d g() {
        return this.i;
    }

    public org.eclipse.jetty.client.a h() {
        return this.e;
    }

    public ek.b j() {
        return this.n;
    }

    public fk.a k() {
        return this.o;
    }

    public yk.b l() {
        return this.h;
    }

    public boolean m() {
        return this.n != null;
    }

    public boolean n() {
        return this.g;
    }

    public void w(ek.b bVar) {
        this.n = bVar;
    }

    public void x(fk.a aVar) {
        this.o = aVar;
    }

    public HttpDestination(org.eclipse.jetty.client.a aVar, ek.b bVar, boolean z, yk.b bVar2) {
        int i;
        this.e = aVar;
        this.f = bVar;
        this.g = z;
        this.h = bVar2;
        this.f21j = aVar.E0();
        this.k = aVar.F0();
        String strA = bVar.a();
        int iB = bVar.b();
        if (z) {
            i = 443;
        } else {
            i = 80;
        }
        if (iB != i) {
            strA = strA + ":" + bVar.b();
        }
        this.i = new h(strA);
    }

    public void r(i iVar) throws IOException {
        iVar.k().c();
        iVar.K();
        d(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008e */
    public void s(ek.a aVar, boolean z) throws IOException {
        boolean z2;
        List<g> list;
        boolean z3 = false;
        if (aVar.o()) {
            aVar.u(false);
        }
        if (z) {
            try {
                aVar.l();
            } catch (IOException e) {
                r.h(e);
            }
        }
        if (!this.e.isStarted()) {
            return;
        }
        if (!z && aVar.f().isOpen()) {
            synchronized (this) {
                if (this.a.size() == 0) {
                    aVar.t();
                    this.d.add(aVar);
                } else {
                    u(aVar, this.a.remove(0));
                }
                notifyAll();
            }
            return;
        }
        synchronized (this) {
            this.b.remove(aVar);
            z2 = true;
            if (this.a.isEmpty()) {
                if (!this.e.N0() || (((list = this.q) != null && !list.isEmpty()) || !this.b.isEmpty() || !this.d.isEmpty())) {
                    z2 = false;
                }
            } else if (this.e.isStarted()) {
                z3 = true;
                z2 = false;
            } else {
                z2 = false;
            }
        }
        if (z3) {
            y();
        }
        if (z2) {
            this.e.P0(this);
        }
    }

    public void t(ek.a aVar) {
        long jE;
        boolean z;
        boolean z2;
        List<g> list;
        if (aVar.f() != null) {
            jE = aVar.f().e();
        } else {
            jE = -1;
        }
        aVar.a(jE);
        synchronized (this) {
            this.d.remove(aVar);
            this.b.remove(aVar);
            z = true;
            z2 = false;
            if (this.a.isEmpty()) {
                if (!this.e.N0() || (((list = this.q) != null && !list.isEmpty()) || !this.b.isEmpty() || !this.d.isEmpty())) {
                    z = false;
                }
                z2 = z;
                z = false;
            } else if (!this.e.isStarted()) {
                z = false;
            }
        }
        if (z) {
            y();
        }
        if (z2) {
            this.e.P0(this);
        }
    }
}
