package kotlinx.coroutines.sync;

import androidx.concurrent.futures.a;
import hi.n;
import hi.o2;
import ih.s;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ji.e;
import mi.a0;
import mi.b0;
import pi.h;
import qi.c;
import qi.d;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class SemaphoreImpl {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "head");
    public static final AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx");
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "tail");
    public static final AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx");
    public static final AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits");
    private volatile int _availablePermits;
    public final int a;
    public final l<Throwable, s> b;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    public final boolean k() {
        Object objC;
        boolean z;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        d dVar = (d) atomicReferenceFieldUpdater.get(this);
        long andIncrement = d.getAndIncrement(this);
        long jF = andIncrement / ((long) c.f());
        SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE;
        do {
            objC = mi.d.c(dVar, jF, semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1);
            if (b0.c(objC)) {
                break;
            }
            a0 a0VarB = b0.b(objC);
            while (true) {
                a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                if (a0Var.c < a0VarB.c) {
                    if (!a0VarB.q()) {
                        z = false;
                        break;
                    }
                    if (a.a(atomicReferenceFieldUpdater, this, a0Var, a0VarB)) {
                        if (a0Var.m()) {
                            a0Var.k();
                        }
                    } else if (a0VarB.m()) {
                        a0VarB.k();
                    }
                }
                z = true;
                break;
            }
        } while (!z);
        d dVar2 = (d) b0.b(objC);
        dVar2.b();
        if (((a0) dVar2).c > jF) {
            return false;
        }
        int iF = (int) (andIncrement % ((long) c.f()));
        Object andSet = dVar2.r().getAndSet(iF, c.e());
        if (andSet != null) {
            if (andSet == c.c()) {
                return false;
            }
            return j(andSet);
        }
        int iD = c.d();
        for (int i = 0; i < iD; i++) {
            if (dVar2.r().get(iF) == c.g()) {
                return true;
            }
        }
        return !e.a(dVar2.r(), iF, c.e(), c.b());
    }

    public final boolean d(o2 o2Var) {
        Object objC;
        boolean z;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        d dVar = (d) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f.getAndIncrement(this);
        SemaphoreImpl$addAcquireToQueue$createNewSegment$1 semaphoreImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreImpl$addAcquireToQueue$createNewSegment$1.INSTANCE;
        long jF = andIncrement / ((long) c.f());
        do {
            objC = mi.d.c(dVar, jF, semaphoreImpl$addAcquireToQueue$createNewSegment$1);
            if (!b0.c(objC)) {
                a0 a0VarB = b0.b(objC);
                while (true) {
                    a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                    if (a0Var.c < a0VarB.c) {
                        if (!a0VarB.q()) {
                            z = false;
                            break;
                        }
                        if (a.a(atomicReferenceFieldUpdater, this, a0Var, a0VarB)) {
                            if (a0Var.m()) {
                                a0Var.k();
                            }
                        } else if (a0VarB.m()) {
                            a0VarB.k();
                        }
                    }
                    z = true;
                    break;
                }
            } else {
                break;
            }
        } while (!z);
        d dVar2 = (d) b0.b(objC);
        int iF = (int) (andIncrement % ((long) c.f()));
        if (e.a(dVar2.r(), iF, null, o2Var)) {
            o2Var.e(dVar2, iF);
            return true;
        }
        if (!e.a(dVar2.r(), iF, c.e(), c.g())) {
            return false;
        }
        if (o2Var instanceof n) {
            p.e(o2Var, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((n) o2Var).K(s.a, this.b);
            return true;
        }
        if (o2Var instanceof h) {
            ((h) o2Var).d(s.a);
            return true;
        }
        throw new IllegalStateException(("unexpected: " + o2Var).toString());
    }

    public final void e() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        int i2;
        do {
            atomicIntegerFieldUpdater = g;
            i = atomicIntegerFieldUpdater.get(this);
            i2 = this.a;
            if (i <= i2) {
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
    }

    public final int f() {
        int andDecrement;
        do {
            andDecrement = g.getAndDecrement(this);
        } while (andDecrement > this.a);
        return andDecrement;
    }

    public int g() {
        return Math.max(g.get(this), 0);
    }

    public void h() {
        do {
            int andIncrement = g.getAndIncrement(this);
            if (andIncrement >= this.a) {
                e();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!k());
    }

    public boolean i() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i > this.a) {
                e();
            } else {
                if (i <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i, i - 1)) {
                    return true;
                }
            }
        }
    }

    public final boolean j(Object obj) {
        if (!(obj instanceof n)) {
            if (obj instanceof h) {
                return ((h) obj).f(this, s.a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        n nVar = (n) obj;
        Object objR = nVar.r(s.a, null, this.b);
        if (objR == null) {
            return false;
        }
        nVar.B(objR);
        return true;
    }

    public SemaphoreImpl(int i, int i2) {
        boolean z;
        this.a = i;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i2 >= 0 && i2 <= i) {
                d dVar = new d(0L, null, 2);
                this.head = dVar;
                this.tail = dVar;
                this._availablePermits = i - i2;
                this.b = new l<Throwable, s>() { // from class: kotlinx.coroutines.sync.SemaphoreImpl$onCancellationRelease$1
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return s.a;
                    }

                    public final void invoke(Throwable th) {
                        this.this$0.h();
                    }
                };
                return;
            }
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i).toString());
        }
        throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i).toString());
    }

    public final void c(n<? super s> nVar) {
        while (f() <= 0) {
            p.e(nVar, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (d((o2) nVar)) {
                return;
            }
        }
        nVar.K(s.a, this.b);
    }
}
