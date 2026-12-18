package mi;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import mi.e;

/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class e<N extends e<N>> {
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_next");
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_prev");
    private volatile Object _next;
    private volatile Object _prev;

    public abstract boolean h();

    public final void b() {
        b.lazySet(this, null);
    }

    public final Object f() {
        return a.get(this);
    }

    public final N g() {
        return (N) b.get(this);
    }

    public final boolean j() {
        return androidx.concurrent.futures.a.a(a, this, null, d.a);
    }

    public final boolean l(N n) {
        return androidx.concurrent.futures.a.a(a, this, null, n);
    }

    public e(N n) {
        this._prev = n;
    }

    public final N c() {
        N n = (N) g();
        while (n != null && n.h()) {
            n = (N) b.get(n);
        }
        return n;
    }

    public final N d() {
        e eVarE;
        N n = (N) e();
        wh.p.d(n);
        while (n.h() && (eVarE = n.e()) != null) {
            n = (N) eVarE;
        }
        return n;
    }

    public final N e() {
        Object objF = f();
        if (objF == d.a) {
            return null;
        }
        return (N) objF;
    }

    public final boolean i() {
        if (e() == null) {
            return true;
        }
        return false;
    }

    public final void k() {
        Object obj;
        e eVar;
        if (i()) {
            return;
        }
        while (true) {
            e eVarC = c();
            e eVarD = d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            do {
                obj = atomicReferenceFieldUpdater.get(eVarD);
                if (((e) obj) == null) {
                    eVar = null;
                } else {
                    eVar = eVarC;
                }
            } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, eVarD, obj, eVar));
            if (eVarC != null) {
                a.set(eVarC, eVarD);
            }
            if (!eVarD.h() || eVarD.i()) {
                if (eVarC == null || !eVarC.h()) {
                    return;
                }
            }
        }
    }
}
