package oi;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: WorkQueue.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class m {
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "lastScheduledTask");
    public static final AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(m.class, "producerIndex");
    public static final AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(m.class, "consumerIndex");
    public static final AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(m.class, "blockingTasksInBuffer");
    public final AtomicReferenceArray<g> a = new AtomicReferenceArray<>(128);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    public final g h() {
        return k(true);
    }

    public final long n(int i, Ref.ObjectRef<g> objectRef) {
        g gVarI = i == 3 ? i() : l(i);
        if (gVarI == null) {
            return o(i, objectRef);
        }
        objectRef.element = gVarI;
        return -1L;
    }

    public final g a(g gVar, boolean z) {
        if (z) {
            return b(gVar);
        }
        g gVar2 = (g) b.getAndSet(this, gVar);
        if (gVar2 == null) {
            return null;
        }
        return b(gVar2);
    }

    public final void c(g gVar) {
        if (gVar != null) {
            if (gVar.b.b() == 1) {
                e.decrementAndGet(this);
            }
        }
    }

    public final int d() {
        return c.get(this) - d.get(this);
    }

    public final int e() {
        return b.get(this) != null ? d() + 1 : d();
    }

    public final void f(c cVar) {
        g gVar = (g) b.getAndSet(this, null);
        if (gVar != null) {
            cVar.a(gVar);
        }
        while (j(cVar)) {
        }
    }

    public final g g() {
        g gVar = (g) b.getAndSet(this, null);
        return gVar == null ? i() : gVar;
    }

    public final g i() {
        g andSet;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i - c.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1) && (andSet = this.a.getAndSet(i2, null)) != null) {
                c(andSet);
                return andSet;
            }
        }
    }

    public final g k(boolean z) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        g gVar;
        do {
            atomicReferenceFieldUpdater = b;
            gVar = (g) atomicReferenceFieldUpdater.get(this);
            if (gVar != null) {
                if ((gVar.b.b() == 1) == z) {
                    continue;
                }
            }
            int i = d.get(this);
            int i2 = c.get(this);
            while (i != i2) {
                if (z && e.get(this) == 0) {
                    return null;
                }
                i2--;
                g gVarM = m(i2, z);
                if (gVarM != null) {
                    return gVarM;
                }
            }
            return null;
        } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, gVar, null));
        return gVar;
    }

    public final g l(int i) {
        int i2 = d.get(this);
        int i3 = c.get(this);
        boolean z = i == 1;
        while (i2 != i3) {
            if (z && e.get(this) == 0) {
                return null;
            }
            int i4 = i2 + 1;
            g gVarM = m(i2, z);
            if (gVarM != null) {
                return gVarM;
            }
            i2 = i4;
        }
        return null;
    }

    public final g m(int i, boolean z) {
        int i2 = i & 127;
        g gVar = this.a.get(i2);
        if (gVar != null) {
            if ((gVar.b.b() == 1) == z && ji.e.a(this.a, i2, gVar, null)) {
                if (z) {
                    e.decrementAndGet(this);
                }
                return gVar;
            }
        }
        return null;
    }

    public final long o(int i, Ref.ObjectRef<g> objectRef) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        g gVar;
        do {
            atomicReferenceFieldUpdater = b;
            gVar = (g) atomicReferenceFieldUpdater.get(this);
            if (gVar == null) {
                return -2L;
            }
            if (((gVar.b.b() == 1 ? 1 : 2) & i) == 0) {
                return -2L;
            }
            long jA = k.f.a() - gVar.a;
            long j = k.b;
            if (jA < j) {
                return j - jA;
            }
        } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, gVar, null));
        objectRef.element = gVar;
        return -1L;
    }

    public final g b(g gVar) {
        if (d() == 127) {
            return gVar;
        }
        boolean z = true;
        if (gVar.b.b() != 1) {
            z = false;
        }
        if (z) {
            e.incrementAndGet(this);
        }
        int i = c.get(this) & 127;
        while (this.a.get(i) != null) {
            Thread.yield();
        }
        this.a.lazySet(i, gVar);
        c.incrementAndGet(this);
        return null;
    }

    public final boolean j(c cVar) {
        g gVarI = i();
        if (gVarI == null) {
            return false;
        }
        cVar.a(gVarI);
        return true;
    }
}
