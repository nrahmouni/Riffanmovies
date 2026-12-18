package hi;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class o<T> extends r0<T> implements n<T>, oh.c, o2 {
    public static final AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(o.class, "_decisionAndIndex");
    public static final AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_state");
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mh.c<T> f126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.coroutines.d f127e;

    public String N() {
        return "CancellableContinuation";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void S(o oVar, Object obj, int i, vh.l lVar, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i2 & 4) != 0) {
            lVar = null;
        }
        oVar.R(obj, i, lVar);
    }

    public final Object A() {
        return g.get(this);
    }

    @Override // hi.n
    public void B(Object obj) {
        v(((r0) this).c);
    }

    @Override // hi.n
    public Object F(Throwable th) {
        return V(new b0(th, false, 2, null), null, null);
    }

    public final void H(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof d)) {
                if (obj2 instanceof l ? true : obj2 instanceof mi.a0) {
                    M(obj, obj2);
                } else {
                    boolean z = obj2 instanceof b0;
                    if (z) {
                        b0 b0Var = (b0) obj2;
                        if (!b0Var.b()) {
                            M(obj, obj2);
                        }
                        if (obj2 instanceof r) {
                            if (!z) {
                                b0Var = null;
                            }
                            Throwable th = b0Var != null ? b0Var.a : null;
                            if (obj instanceof l) {
                                m((l) obj, th);
                                return;
                            } else {
                                wh.p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                                p((mi.a0) obj, th);
                                return;
                            }
                        }
                        return;
                    }
                    if (obj2 instanceof a0) {
                        a0 a0Var = (a0) obj2;
                        if (a0Var.b != null) {
                            M(obj, obj2);
                        }
                        if (obj instanceof mi.a0) {
                            return;
                        }
                        wh.p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        l lVar = (l) obj;
                        if (a0Var.c()) {
                            m(lVar, a0Var.e);
                            return;
                        } else {
                            if (androidx.concurrent.futures.a.a(g, this, obj2, a0.b(a0Var, null, lVar, null, null, null, 29, null))) {
                                return;
                            }
                        }
                    } else {
                        if (obj instanceof mi.a0) {
                            return;
                        }
                        wh.p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        if (androidx.concurrent.futures.a.a(g, this, obj2, new a0(obj2, (l) obj, null, null, null, 28, null))) {
                            return;
                        }
                    }
                }
            } else if (androidx.concurrent.futures.a.a(g, this, obj2, obj)) {
                return;
            }
        }
    }

    @Override // hi.n
    public void I(CoroutineDispatcher coroutineDispatcher, T t) {
        mh.c<T> cVar = this.f126d;
        mi.i iVar = cVar instanceof mi.i ? (mi.i) cVar : null;
        S(this, t, (iVar != null ? iVar.d : null) == coroutineDispatcher ? 4 : ((r0) this).c, null, 4, null);
    }

    public final boolean J() {
        if (s0.c(((r0) this).c)) {
            mh.c<T> cVar = this.f126d;
            wh.p.e(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (((mi.i) cVar).q()) {
                return true;
            }
        }
        return false;
    }

    @Override // hi.n
    public void K(T t, vh.l<? super Throwable, ih.s> lVar) {
        R(t, ((r0) this).c, lVar);
    }

    public final l L(vh.l<? super Throwable, ih.s> lVar) {
        return lVar instanceof l ? (l) lVar : new j1(lVar);
    }

    public final void M(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public final void P() {
        Throwable thV;
        mh.c<T> cVar = this.f126d;
        mi.i iVar = cVar instanceof mi.i ? (mi.i) cVar : null;
        if (iVar == null || (thV = iVar.v(this)) == null) {
            return;
        }
        s();
        n(thV);
    }

    public final boolean Q() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if ((obj instanceof a0) && ((a0) obj).d != null) {
            s();
            return false;
        }
        f.set(this, 536870911);
        atomicReferenceFieldUpdater.set(this, d.a);
        return true;
    }

    public final void R(Object obj, int i, vh.l<? super Throwable, ih.s> lVar) {
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        do {
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof b2)) {
                if (obj2 instanceof r) {
                    r rVar = (r) obj2;
                    if (rVar.c()) {
                        if (lVar != null) {
                            o(lVar, ((b0) rVar).a);
                            return;
                        }
                        return;
                    }
                }
                l(obj);
                throw new KotlinNothingValueException();
            }
        } while (!androidx.concurrent.futures.a.a(g, this, obj2, T((b2) obj2, obj, i, lVar, null)));
        u();
        v(i);
    }

    public final Object T(b2 b2Var, Object obj, int i, vh.l<? super Throwable, ih.s> lVar, Object obj2) {
        if (obj instanceof b0) {
            return obj;
        }
        if (!s0.b(i) && obj2 == null) {
            return obj;
        }
        if (lVar == null && !(b2Var instanceof l) && obj2 == null) {
            return obj;
        }
        return new a0(obj, b2Var instanceof l ? (l) b2Var : null, lVar, obj2, null, 16, null);
    }

    public final boolean U() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f.compareAndSet(this, i, 1073741824 + (536870911 & i)));
        return true;
    }

    public final mi.d0 V(Object obj, Object obj2, vh.l<? super Throwable, ih.s> lVar) {
        Object obj3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        do {
            obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof b2)) {
                if ((obj3 instanceof a0) && obj2 != null && ((a0) obj3).d == obj2) {
                    return p.a;
                }
                return null;
            }
        } while (!androidx.concurrent.futures.a.a(g, this, obj3, T((b2) obj3, obj, ((r0) this).c, lVar, obj2)));
        u();
        return p.a;
    }

    public final boolean W() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f.compareAndSet(this, i, 536870912 + (536870911 & i)));
        return true;
    }

    public void a(Object obj, Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof b2) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof b0) {
                return;
            }
            if (obj2 instanceof a0) {
                a0 a0Var = (a0) obj2;
                if (!(!a0Var.c())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (androidx.concurrent.futures.a.a(g, this, obj2, a0.b(a0Var, null, null, null, null, th, 15, null))) {
                    a0Var.d(this, th);
                    return;
                }
            } else if (androidx.concurrent.futures.a.a(g, this, obj2, new a0(obj2, null, null, null, th, 14, null))) {
                return;
            }
        }
    }

    public final mh.c<T> c() {
        return this.f126d;
    }

    public void e(mi.a0<?> a0Var, int i) {
        int i2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i2 = atomicIntegerFieldUpdater.get(this);
            if (!((i2 & 536870911) == 536870911)) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        H(a0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T g(Object obj) {
        return obj instanceof a0 ? (T) ((a0) obj).a : obj;
    }

    public oh.c getCallerFrame() {
        mh.c<T> cVar = this.f126d;
        if (cVar instanceof oh.c) {
            return (oh.c) cVar;
        }
        return null;
    }

    @Override // hi.n, mh.c
    public kotlin.coroutines.d getContext() {
        return this.f127e;
    }

    public final Void l(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    @Override // hi.n
    public boolean n(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof b2)) {
                return false;
            }
        } while (!androidx.concurrent.futures.a.a(g, this, obj, new r(this, th, (obj instanceof l) || (obj instanceof mi.a0))));
        b2 b2Var = (b2) obj;
        if (b2Var instanceof l) {
            m((l) obj, th);
        } else if (b2Var instanceof mi.a0) {
            p((mi.a0) obj, th);
        }
        u();
        v(((r0) this).c);
        return true;
    }

    public final void p(mi.a0<?> a0Var, Throwable th) {
        int i = f.get(this) & 536870911;
        if (!(i != 536870911)) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
        try {
            a0Var.o(i, th, getContext());
        } catch (Throwable th2) {
            h0.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public String toString() {
        return N() + '(' + k0.c(this.f126d) + "){" + D() + "}@" + k0.b(this);
    }

    public final w0 x() {
        return (w0) h.get(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o(mh.c<? super T> cVar, int i) {
        super(i);
        this.f126d = cVar;
        this.f127e = cVar.getContext();
        this._decisionAndIndex = 536870911;
        this._state = d.a;
    }

    public final String D() {
        Object objA = A();
        if (objA instanceof b2) {
            return "Active";
        }
        if (objA instanceof r) {
            return "Cancelled";
        }
        return "Completed";
    }

    public void E() {
        w0 w0VarG = G();
        if (w0VarG != null && d()) {
            w0VarG.dispose();
            h.set(this, a2.a);
        }
    }

    public final w0 G() {
        m1 m1Var = (m1) getContext().get(m1.X7);
        if (m1Var == null) {
            return null;
        }
        w0 w0VarD = m1.a.d(m1Var, true, false, new s(this), 2, null);
        androidx.concurrent.futures.a.a(h, this, null, w0VarD);
        return w0VarD;
    }

    public final void O(Throwable th) {
        if (q(th)) {
            return;
        }
        n(th);
        u();
    }

    @Override // hi.n
    public boolean d() {
        return !(A() instanceof b2);
    }

    public Throwable f(Object obj) {
        Throwable thF = super.f(obj);
        if (thF == null) {
            return null;
        }
        return thF;
    }

    public Object i() {
        return A();
    }

    @Override // hi.n
    public boolean isActive() {
        return A() instanceof b2;
    }

    public final void m(l lVar, Throwable th) {
        try {
            lVar.g(th);
        } catch (Throwable th2) {
            h0.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void o(vh.l<? super Throwable, ih.s> lVar, Throwable th) {
        try {
            lVar.invoke(th);
        } catch (Throwable th2) {
            h0.a(getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final boolean q(Throwable th) {
        if (!J()) {
            return false;
        }
        mh.c<T> cVar = this.f126d;
        wh.p.e(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((mi.i) cVar).s(th);
    }

    @Override // hi.n
    public Object r(T t, Object obj, vh.l<? super Throwable, ih.s> lVar) {
        return V(t, obj, lVar);
    }

    @Override // mh.c
    public void resumeWith(Object obj) {
        S(this, e0.b(obj, this), ((r0) this).c, null, 4, null);
    }

    public final void s() {
        w0 w0VarX = x();
        if (w0VarX == null) {
            return;
        }
        w0VarX.dispose();
        h.set(this, a2.a);
    }

    public final void u() {
        if (!J()) {
            s();
        }
    }

    public final void v(int i) {
        if (U()) {
            return;
        }
        s0.a(this, i);
    }

    public Throwable w(m1 m1Var) {
        return m1Var.D();
    }

    public final Object y() throws Throwable {
        m1 m1Var;
        boolean zJ = J();
        if (W()) {
            if (x() == null) {
                G();
            }
            if (zJ) {
                P();
            }
            return nh.a.f();
        }
        if (zJ) {
            P();
        }
        Object objA = A();
        if (!(objA instanceof b0)) {
            if (s0.b(((r0) this).c) && (m1Var = (m1) getContext().get(m1.X7)) != null && !m1Var.isActive()) {
                CancellationException cancellationExceptionD = m1Var.D();
                a(objA, cancellationExceptionD);
                throw cancellationExceptionD;
            }
            return g(objA);
        }
        throw ((b0) objA).a;
    }

    @Override // hi.n
    public void z(vh.l<? super Throwable, ih.s> lVar) {
        H(L(lVar));
    }
}
