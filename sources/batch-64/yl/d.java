package yl;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.enterprise.context.ApplicationScoped;
import ql.j;
import ul.s;
import ul.z;

/* JADX INFO: compiled from: RegistryImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@ApplicationScoped
public class d implements c {
    public static Logger i = Logger.getLogger(c.class.getName());
    public bl.b a;
    public h b;
    public final Set<kl.c> c = new HashSet();
    public final Set<g> d = new HashSet();
    public final Set<e<URI, sl.c>> e = new HashSet();
    public final List<Runnable> f = new ArrayList();
    public final i g = new i(this);
    public final yl.b h = new yl.b(this);

    /* JADX INFO: compiled from: RegistryImpl.java */
    public class a implements Runnable {
        public final /* synthetic */ g a;
        public final /* synthetic */ ql.i b;

        public a(g gVar, ql.i iVar) {
            this.a = gVar;
            this.b = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.f(d.this, this.b);
        }
    }

    /* JADX INFO: compiled from: RegistryImpl.java */
    public class b implements Runnable {
        public final /* synthetic */ g a;
        public final /* synthetic */ ql.i b;
        public final /* synthetic */ Exception c;

        public b(g gVar, ql.i iVar, Exception exc) {
            this.a = gVar;
            this.b = iVar;
            this.c = exc;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(d.this, this.b, this.c);
        }
    }

    @Override // yl.c
    public synchronized ql.a A(z zVar, boolean z) {
        ql.a aVarE = this.h.e(zVar, z);
        if (aVarE != null) {
            return aVarE;
        }
        ql.i iVarE = this.g.e(zVar, z);
        if (iVarE != null) {
            return iVarE;
        }
        return null;
    }

    @Override // yl.c
    public synchronized void B(kl.b bVar) {
        this.h.a(bVar);
    }

    @Override // yl.c
    public synchronized <T extends sl.c> T C(Class<T> cls, URI uri) throws IllegalArgumentException {
        T t = (T) d(uri);
        if (t == null || !cls.isAssignableFrom(t.getClass())) {
            return null;
        }
        return t;
    }

    @Override // yl.c
    public synchronized void D(ql.i iVar) {
        this.g.k(iVar);
    }

    public synchronized void E(sl.c cVar) {
        F(cVar, 0);
    }

    public synchronized void F(sl.c cVar, int i2) {
        e<URI, sl.c> eVar = new e<>(cVar.b(), cVar, i2);
        this.e.remove(eVar);
        this.e.add(eVar);
    }

    public synchronized void H(Runnable runnable) {
        this.f.add(runnable);
    }

    public synchronized void L() {
        if (i.isLoggable(Level.FINEST)) {
            i.finest("Maintaining registry...");
        }
        Iterator<e<URI, sl.c>> it = this.e.iterator();
        while (it.hasNext()) {
            e<URI, sl.c> next = it.next();
            if (next.a().d()) {
                if (i.isLoggable(Level.FINER)) {
                    i.finer("Removing expired resource: " + next);
                }
                it.remove();
            }
        }
        for (e<URI, sl.c> eVar : this.e) {
            eVar.b().c(this.f, eVar.a());
        }
        this.g.l();
        this.h.s();
        N(true);
    }

    public synchronized boolean M(sl.c cVar) {
        return this.e.remove(new e(cVar.b()));
    }

    public synchronized void N(boolean z) {
        if (i.isLoggable(Level.FINEST)) {
            i.finest("Executing pending operations: " + this.f.size());
        }
        for (Runnable runnable : this.f) {
            if (z) {
                I().h().execute(runnable);
            } else {
                runnable.run();
            }
        }
        if (this.f.size() > 0) {
            this.f.clear();
        }
    }

    @Override // yl.c
    public synchronized kl.b a(String str) {
        return (kl.b) this.h.g(str);
    }

    @Override // yl.c
    public synchronized boolean b(ql.i iVar) {
        if (K().getRegistry().h(((j) iVar.r()).b(), true) == null) {
            Iterator<g> it = getListeners().iterator();
            while (it.hasNext()) {
                I().p().execute(new a(it.next(), iVar));
            }
            return true;
        }
        i.finer("Not notifying listeners, already registered: " + iVar);
        return false;
    }

    @Override // yl.c
    public synchronized Collection<ql.a> c() {
        HashSet hashSet;
        hashSet = new HashSet();
        hashSet.addAll(this.h.b());
        hashSet.addAll(this.g.b());
        return Collections.unmodifiableCollection(hashSet);
    }

    @Override // yl.c
    public synchronized sl.c d(URI uri) throws IllegalArgumentException {
        if (uri.isAbsolute()) {
            throw new IllegalArgumentException("Resource URI can not be absolute, only path and query:" + uri);
        }
        Iterator<e<URI, sl.c>> it = this.e.iterator();
        while (it.hasNext()) {
            sl.c cVarB = it.next().b();
            if (cVarB.d(uri)) {
                return cVarB;
            }
        }
        if (uri.getPath().endsWith("/")) {
            URI uriCreate = URI.create(uri.toString().substring(0, uri.toString().length() - 1));
            Iterator<e<URI, sl.c>> it2 = this.e.iterator();
            while (it2.hasNext()) {
                sl.c cVarB2 = it2.next().b();
                if (cVarB2.d(uriCreate)) {
                    return cVarB2;
                }
            }
        }
        return null;
    }

    @Override // yl.c
    public synchronized boolean f(kl.b bVar) {
        return this.h.i(bVar);
    }

    @Override // yl.c
    public synchronized void g(kl.c cVar) {
        this.g.i(cVar);
    }

    @Override // yl.c
    public synchronized Collection<g> getListeners() {
        return Collections.unmodifiableCollection(this.d);
    }

    @Override // yl.c
    public synchronized Collection<sl.c> getResources() {
        HashSet hashSet;
        hashSet = new HashSet();
        Iterator<e<URI, sl.c>> it = this.e.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().b());
        }
        return hashSet;
    }

    @Override // yl.c
    public synchronized ql.i h(z zVar, boolean z) {
        return this.g.e(zVar, z);
    }

    @Override // yl.c
    public synchronized boolean j(ql.i iVar) {
        return this.g.m(iVar);
    }

    @Override // yl.c
    public synchronized void k(g gVar) {
        this.d.add(gVar);
    }

    @Override // yl.c
    public synchronized boolean m(z zVar) {
        ql.a aVarA = A(zVar, true);
        if (aVarA != null && (aVarA instanceof ql.e)) {
            return q((ql.e) aVarA);
        }
        if (aVarA == null || !(aVarA instanceof ql.i)) {
            return false;
        }
        return j((ql.i) aVarA);
    }

    @Override // yl.c
    public synchronized il.c n(z zVar) {
        return this.h.p(zVar);
    }

    @Override // yl.c
    public synchronized Collection<ql.a> o(s sVar) {
        HashSet hashSet;
        hashSet = new HashSet();
        hashSet.addAll(this.h.d(sVar));
        hashSet.addAll(this.g.d(sVar));
        return Collections.unmodifiableCollection(hashSet);
    }

    @Override // yl.c
    public synchronized kl.c p(String str) {
        return this.g.g(str);
    }

    @Override // yl.c
    public synchronized boolean q(ql.e eVar) {
        return this.h.t(eVar);
    }

    @Override // yl.c
    public synchronized boolean r(kl.b bVar) {
        return this.h.j(bVar);
    }

    @Override // yl.c
    public synchronized void s(ql.i iVar, Exception exc) {
        Iterator<g> it = getListeners().iterator();
        while (it.hasNext()) {
            I().p().execute(new b(it.next(), iVar, exc));
        }
    }

    @Override // yl.c
    public synchronized void shutdown() {
        i.fine("Shutting down registry...");
        h hVar = this.b;
        if (hVar != null) {
            hVar.stop();
        }
        i.finest("Executing final pending operations on shutdown: " + this.f.size());
        N(false);
        Iterator<g> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().c(this);
        }
        Set<e<URI, sl.c>> set = this.e;
        for (e eVar : (e[]) set.toArray(new e[set.size()])) {
            ((sl.c) eVar.b()).e();
        }
        this.g.q();
        this.h.x();
        Iterator<g> it2 = this.d.iterator();
        while (it2.hasNext()) {
            it2.next().b();
        }
    }

    @Override // yl.c
    public synchronized void t(kl.c cVar) {
        this.g.j(cVar);
    }

    @Override // yl.c
    public synchronized void u(ql.e eVar) {
        this.h.l(eVar);
    }

    @Override // yl.c
    public synchronized boolean update(j jVar) {
        return this.g.update(jVar);
    }

    @Override // yl.c
    public synchronized Collection<ql.a> v(ul.j jVar) {
        HashSet hashSet;
        hashSet = new HashSet();
        hashSet.addAll(this.h.c(jVar));
        hashSet.addAll(this.g.c(jVar));
        return Collections.unmodifiableCollection(hashSet);
    }

    @Override // yl.c
    public synchronized Collection<ql.e> w() {
        return Collections.unmodifiableCollection(this.h.b());
    }

    @Override // yl.c
    public synchronized void x(g gVar) {
        this.d.remove(gVar);
    }

    @Override // yl.c
    public synchronized void y(kl.c cVar) {
        this.g.a(cVar);
    }

    @Override // yl.c
    public synchronized ql.e z(z zVar, boolean z) {
        return (ql.e) this.h.e(zVar, z);
    }

    public h G() {
        return new h(this, I().a());
    }

    public bl.b K() {
        return this.a;
    }

    @Override // yl.c
    public void e(kl.c cVar) {
        synchronized (this.c) {
            this.c.add(cVar);
        }
    }

    @Override // yl.c
    public void i(kl.c cVar) {
        synchronized (this.c) {
            if (this.c.remove(cVar)) {
                this.c.notifyAll();
            }
        }
    }

    @Override // yl.c
    public kl.c l(String str) {
        kl.c cVarP;
        synchronized (this.c) {
            cVarP = p(str);
            while (cVarP == null && !this.c.isEmpty()) {
                try {
                    i.finest("Subscription not found, waiting for pending subscription procedure to terminate.");
                    this.c.wait();
                } catch (InterruptedException unused) {
                }
                cVarP = p(str);
            }
        }
        return cVarP;
    }

    public d(bl.b bVar) {
        i.fine("Creating Registry: " + getClass().getName());
        this.a = bVar;
        i.fine("Starting registry background maintenance...");
        h hVarG = G();
        this.b = hVarG;
        if (hVarG != null) {
            I().i().execute(this.b);
        }
    }

    public bl.c I() {
        return K().getConfiguration();
    }

    public vl.a J() {
        return K().a();
    }

    @Override // yl.c
    public synchronized <T extends sl.c> Collection<T> getResources(Class<T> cls) {
        HashSet hashSet;
        hashSet = new HashSet();
        for (e<URI, sl.c> eVar : this.e) {
            if (cls.isAssignableFrom(eVar.b().getClass())) {
                hashSet.add(eVar.b());
            }
        }
        return hashSet;
    }
}
