package fj;

import ej.k;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Danmakus.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class e implements k {
    public Collection<ej.c> a;
    public e b;
    public ej.c c;
    public ej.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ej.c f54e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ej.c f55f;
    public volatile AtomicInteger g;
    public int h;
    public k.a i;
    public boolean j;
    public Object k;

    public e() {
        this(0, false);
    }

    public boolean f(ej.c cVar) {
        if (cVar == null) {
            return false;
        }
        if (cVar.r()) {
            cVar.C(false);
        }
        synchronized (this.k) {
            if (!this.a.remove(cVar)) {
                return false;
            }
            this.g.decrementAndGet();
            return true;
        }
    }

    public e(int i) {
        this(i, false);
    }

    public boolean a(ej.c cVar) {
        synchronized (this.k) {
            Collection<ej.c> collection = this.a;
            if (collection != null) {
                try {
                    if (collection.add(cVar)) {
                        this.g.incrementAndGet();
                        return true;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return false;
        }
    }

    public k b(long j, long j2) {
        Collection<ej.c> collection = this.a;
        if (collection == null || collection.size() == 0) {
            return null;
        }
        if (this.b == null) {
            if (this.h == 4) {
                e eVar = new e(4);
                this.b = eVar;
                eVar.k = this.k;
                synchronized (this.k) {
                    this.b.i(this.a);
                }
            } else {
                e eVar2 = new e(this.j);
                this.b = eVar2;
                eVar2.k = this.k;
            }
        }
        if (this.h == 4) {
            return this.b;
        }
        if (this.c == null) {
            this.c = h("start");
        }
        if (this.d == null) {
            this.d = h("end");
        }
        if (this.b != null && j - this.c.b() >= 0 && j2 <= this.d.b()) {
            return this.b;
        }
        this.c.A(j);
        this.d.A(j2);
        synchronized (this.k) {
            this.b.i(((SortedSet) this.a).subSet(this.c, this.d));
        }
        return this.b;
    }

    public void c(k.b<? super ej.c, ?> bVar) {
        synchronized (this.k) {
            g(bVar);
        }
    }

    public void clear() {
        synchronized (this.k) {
            Collection<ej.c> collection = this.a;
            if (collection != null) {
                collection.clear();
                this.g.set(0);
            }
        }
        if (this.b != null) {
            this.b = null;
            this.c = h("start");
            this.d = h("end");
        }
    }

    public boolean d(ej.c cVar) {
        Collection<ej.c> collection = this.a;
        return collection != null && collection.contains(cVar);
    }

    public ej.c first() {
        Collection<ej.c> collection = this.a;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        return this.h == 4 ? (ej.c) ((LinkedList) this.a).peek() : (ej.c) ((SortedSet) this.a).first();
    }

    public final ej.c h(String str) {
        return new ej.d(str);
    }

    public void i(Collection<ej.c> collection) {
        if (!this.j || this.h == 4) {
            this.a = collection;
        } else {
            synchronized (this.k) {
                this.a.clear();
                this.a.addAll(collection);
                collection = this.a;
            }
        }
        if (collection instanceof List) {
            this.h = 4;
        }
        this.g.set(collection == null ? 0 : collection.size());
    }

    public boolean isEmpty() {
        Collection<ej.c> collection = this.a;
        return collection == null || collection.isEmpty();
    }

    public final Collection<ej.c> j(long j, long j2) {
        Collection<ej.c> collection;
        if (this.h == 4 || (collection = this.a) == null || collection.size() == 0) {
            return null;
        }
        if (this.b == null) {
            e eVar = new e(this.j);
            this.b = eVar;
            eVar.k = this.k;
        }
        if (this.f55f == null) {
            this.f55f = h("start");
        }
        if (this.f54e == null) {
            this.f54e = h("end");
        }
        this.f55f.A(j);
        this.f54e.A(j2);
        return ((SortedSet) this.a).subSet(this.f55f, this.f54e);
    }

    public ej.c last() {
        Collection<ej.c> collection = this.a;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        return this.h == 4 ? (ej.c) ((LinkedList) this.a).peekLast() : (ej.c) ((SortedSet) this.a).last();
    }

    public int size() {
        return this.g.get();
    }

    public e(int i, boolean z) {
        this(i, z, null);
    }

    public k e(long j, long j2) {
        Collection<ej.c> collectionJ = j(j, j2);
        if (collectionJ != null && !collectionJ.isEmpty()) {
            return new e(new LinkedList(collectionJ));
        }
        return null;
    }

    public void g(k.b<? super ej.c, ?> bVar) {
        bVar.c();
        Iterator<ej.c> it = this.a.iterator();
        while (it.hasNext()) {
            ej.c next = it.next();
            if (next != null) {
                int iA = bVar.a(next);
                if (iA == 1) {
                    break;
                }
                if (iA == 2) {
                    it.remove();
                    this.g.decrementAndGet();
                } else if (iA == 3) {
                    it.remove();
                    this.g.decrementAndGet();
                    break;
                }
            }
        }
        bVar.b();
    }

    public e(int i, boolean z, k.a aVar) {
        this.g = new AtomicInteger(0);
        this.h = 0;
        this.k = new Object();
        if (i == 0) {
            if (aVar == null) {
                aVar = new k.d(z);
            }
        } else if (i == 1) {
            aVar = new k.e(z);
        } else {
            aVar = i == 2 ? new k.f(z) : null;
        }
        if (i == 4) {
            this.a = new LinkedList();
        } else {
            this.j = z;
            aVar.b(z);
            this.a = new TreeSet(aVar);
            this.i = aVar;
        }
        this.h = i;
        this.g.set(0);
    }

    public e(Collection<ej.c> collection) {
        this.g = new AtomicInteger(0);
        this.h = 0;
        this.k = new Object();
        i(collection);
    }

    public e(boolean z) {
        this(0, z);
    }
}
