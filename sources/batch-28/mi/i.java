package mi;

import hi.a1;
import hi.k2;
import hi.r0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class i<T> extends r0<T> implements oh.c, mh.c<T> {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;
    public final CoroutineDispatcher d;
    public final mh.c<T> e;
    public Object f;
    public final Object g;

    /* JADX WARN: Multi-variable type inference failed */
    public i(CoroutineDispatcher coroutineDispatcher, mh.c<? super T> cVar) {
        super(-1);
        this.d = coroutineDispatcher;
        this.e = cVar;
        this.f = j.a;
        this.g = ThreadContextKt.b(getContext());
    }

    public mh.c<T> c() {
        return this;
    }

    public kotlin.coroutines.d getContext() {
        return this.e.getContext();
    }

    public void a(Object obj, Throwable th) {
        if (obj instanceof hi.c0) {
            ((hi.c0) obj).b.invoke(th);
        }
    }

    public oh.c getCallerFrame() {
        mh.c<T> cVar = this.e;
        if (cVar instanceof oh.c) {
            return (oh.c) cVar;
        }
        return null;
    }

    public Object i() {
        Object obj = this.f;
        this.f = j.a;
        return obj;
    }

    public final void l() {
        while (h.get(this) == j.b) {
        }
    }

    public final hi.o<T> m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                h.set(this, j.b);
                return null;
            }
            if (obj instanceof hi.o) {
                if (androidx.concurrent.futures.a.a(h, this, obj, j.b)) {
                    return (hi.o) obj;
                }
            } else if (obj != j.b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void o(kotlin.coroutines.d dVar, T t) {
        this.f = t;
        ((r0) this).c = 1;
        this.d.dispatchYield(dVar, this);
    }

    public final hi.o<?> p() {
        Object obj = h.get(this);
        if (obj instanceof hi.o) {
            return (hi.o) obj;
        }
        return null;
    }

    public final boolean q() {
        return h.get(this) != null;
    }

    public void resumeWith(Object obj) {
        kotlin.coroutines.d context = this.e.getContext();
        Object objD = hi.e0.d(obj, null, 1, null);
        if (this.d.isDispatchNeeded(context)) {
            this.f = objD;
            ((r0) this).c = 0;
            this.d.dispatch(context, this);
            return;
        }
        a1 a1VarB = k2.a.b();
        if (a1VarB.B()) {
            this.f = objD;
            ((r0) this).c = 0;
            a1VarB.x(this);
            return;
        }
        a1VarB.z(true);
        try {
            kotlin.coroutines.d context2 = getContext();
            Object objC = ThreadContextKt.c(context2, this.g);
            try {
                this.e.resumeWith(obj);
                ih.s sVar = ih.s.a;
                ThreadContextKt.a(context2, objC);
                while (a1VarB.I()) {
                }
            } catch (Throwable th) {
                ThreadContextKt.a(context2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                h(th2, null);
            } finally {
                a1VarB.r(true);
            }
        }
    }

    public final boolean s(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            d0 d0Var = j.b;
            if (wh.p.b(obj, d0Var)) {
                if (androidx.concurrent.futures.a.a(h, this, d0Var, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.a.a(h, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.d + ", " + hi.k0.c(this.e) + ']';
    }

    public final Throwable v(hi.n<?> nVar) {
        d0 d0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            d0Var = j.b;
            if (obj != d0Var) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.a.a(h, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.a.a(h, this, d0Var, nVar));
        return null;
    }

    public final void u() {
        l();
        hi.o<?> oVarP = p();
        if (oVarP != null) {
            oVarP.s();
        }
    }
}
