package hi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class t1 implements m1, v, c2 {
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(t1.class, Object.class, "_state");
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(t1.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: compiled from: JobSupport.kt */
    public static final class a<T> extends o<T> {
        public final t1 i;

        public a(mh.c<? super T> cVar, t1 t1Var) {
            super(cVar, 1);
            this.i = t1Var;
        }

        public String N() {
            return "AwaitContinuation";
        }

        public Throwable w(m1 m1Var) {
            Throwable thE;
            Object objM0 = this.i.m0();
            if (!(objM0 instanceof c) || (thE = ((c) objM0).e()) == null) {
                return objM0 instanceof b0 ? ((b0) objM0).a : m1Var.D();
            }
            return thE;
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    public static final class b extends s1 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final t1 f32e;
        public final c f;
        public final u g;
        public final Object h;

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            q((Throwable) obj);
            return ih.s.a;
        }

        public void q(Throwable th) {
            this.f32e.b0(this.f, this.g, this.h);
        }

        public b(t1 t1Var, c cVar, u uVar, Object obj) {
            this.f32e = t1Var;
            this.f = cVar;
            this.g = uVar;
            this.h = obj;
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    public static final class c implements h1 {
        public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting");
        public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause");
        public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder");
        private volatile Object _exceptionsHolder;
        private volatile int _isCompleting;
        private volatile Object _rootCause;
        public final y1 a;

        public y1 b() {
            return this.a;
        }

        public final ArrayList<Throwable> c() {
            return new ArrayList<>(4);
        }

        public final Object d() {
            return d.get(this);
        }

        public final Throwable e() {
            return (Throwable) c.get(this);
        }

        public final boolean g() {
            return b.get(this) != 0;
        }

        public final void j(boolean z) {
            b.set(this, z ? 1 : 0);
        }

        public final void k(Object obj) {
            d.set(this, obj);
        }

        public final void l(Throwable th) {
            c.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + f() + ", completing=" + g() + ", rootCause=" + e() + ", exceptions=" + d() + ", list=" + b() + ']';
        }

        public c(y1 y1Var, boolean z, Throwable th) {
            this.a = y1Var;
            this._isCompleting = z ? 1 : 0;
            this._rootCause = th;
        }

        public final void a(Throwable th) {
            Throwable thE = e();
            if (thE == null) {
                l(th);
                return;
            }
            if (th == thE) {
                return;
            }
            Object objD = d();
            if (objD == null) {
                k(th);
                return;
            }
            if (objD instanceof Throwable) {
                if (th == objD) {
                    return;
                }
                ArrayList<Throwable> arrayListC = c();
                arrayListC.add(objD);
                arrayListC.add(th);
                k(arrayListC);
                return;
            }
            if (objD instanceof ArrayList) {
                ((ArrayList) objD).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objD).toString());
        }

        public final boolean f() {
            if (e() != null) {
                return true;
            }
            return false;
        }

        public final boolean h() {
            if (d() == u1.f34e) {
                return true;
            }
            return false;
        }

        public final List<Throwable> i(Throwable th) {
            ArrayList<Throwable> arrayListC;
            Object objD = d();
            if (objD == null) {
                arrayListC = c();
            } else if (objD instanceof Throwable) {
                ArrayList<Throwable> arrayListC2 = c();
                arrayListC2.add(objD);
                arrayListC = arrayListC2;
            } else if (objD instanceof ArrayList) {
                arrayListC = (ArrayList) objD;
            } else {
                throw new IllegalStateException(("State is " + objD).toString());
            }
            Throwable thE = e();
            if (thE != null) {
                arrayListC.add(0, thE);
            }
            if (th != null && !wh.p.b(th, thE)) {
                arrayListC.add(th);
            }
            k(u1.f34e);
            return arrayListC;
        }

        public boolean isActive() {
            if (e() == null) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    public static final class d extends LockFreeLinkedListNode.a {
        public final /* synthetic */ t1 d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f33e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(LockFreeLinkedListNode lockFreeLinkedListNode, t1 t1Var, Object obj) {
            super(lockFreeLinkedListNode);
            this.d = t1Var;
            this.f33e = obj;
        }

        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public Object d(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (this.d.m0() == this.f33e) {
                return null;
            }
            return mi.p.a();
        }
    }

    public void B0(Throwable th) {
    }

    public void C0(Object obj) {
    }

    public void D0() {
    }

    public void Q(Object obj) {
    }

    public String Y() {
        return "Job was cancelled";
    }

    public boolean i0() {
        return true;
    }

    public boolean j0() {
        return false;
    }

    public boolean n0(Throwable th) {
        return false;
    }

    public boolean q0() {
        return false;
    }

    public final w0 s(vh.l<? super Throwable, ih.s> lVar) {
        return f(false, true, lVar);
    }

    public final Object t0(Object obj) throws Throwable {
        Throwable thC0 = null;
        while (true) {
            Object objM0 = m0();
            if (objM0 instanceof c) {
                synchronized (objM0) {
                    if (((c) objM0).h()) {
                        return u1.d;
                    }
                    boolean zF = ((c) objM0).f();
                    if (obj != null || !zF) {
                        if (thC0 == null) {
                            thC0 = c0(obj);
                        }
                        ((c) objM0).a(thC0);
                    }
                    Throwable thE = zF ^ true ? ((c) objM0).e() : null;
                    if (thE != null) {
                        z0(((c) objM0).b(), thE);
                    }
                    return u1.a;
                }
            }
            if (!(objM0 instanceof h1)) {
                return u1.d;
            }
            if (thC0 == null) {
                thC0 = c0(obj);
            }
            h1 h1Var = (h1) objM0;
            if (!h1Var.isActive()) {
                Object objP0 = P0(objM0, new b0(thC0, false, 2, null));
                if (objP0 == u1.a) {
                    throw new IllegalStateException(("Cannot happen in " + objM0).toString());
                }
                if (objP0 != u1.c) {
                    return objP0;
                }
            } else if (O0(h1Var, thC0)) {
                return u1.a;
            }
        }
    }

    public final s1 w0(vh.l<? super Throwable, ih.s> lVar, boolean z) {
        s1 l1Var;
        if (z) {
            l1Var = lVar instanceof n1 ? (n1) lVar : null;
            if (l1Var == null) {
                l1Var = new k1(lVar);
            }
        } else {
            l1Var = lVar instanceof s1 ? (s1) lVar : null;
            if (l1Var == null) {
                l1Var = new l1(lVar);
            }
        }
        l1Var.s(this);
        return l1Var;
    }

    public static /* synthetic */ CancellationException L0(t1 t1Var, Throwable th, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return t1Var.K0(th, str);
    }

    public final void E0(z0 z0Var) {
        y1 y1Var = new y1();
        Object g1Var = y1Var;
        if (!z0Var.isActive()) {
            g1Var = new g1(y1Var);
        }
        androidx.concurrent.futures.a.a(a, this, z0Var, g1Var);
    }

    public final void F0(s1 s1Var) {
        s1Var.e(new y1());
        androidx.concurrent.futures.a.a(a, this, s1Var, s1Var.j());
    }

    public final void H0(t tVar) {
        b.set(this, tVar);
    }

    public final int I0(Object obj) {
        if (obj instanceof z0) {
            if (((z0) obj).isActive()) {
                return 0;
            }
            if (!androidx.concurrent.futures.a.a(a, this, obj, u1.g)) {
                return -1;
            }
            D0();
            return 1;
        }
        if (!(obj instanceof g1)) {
            return 0;
        }
        if (!androidx.concurrent.futures.a.a(a, this, obj, ((g1) obj).b())) {
            return -1;
        }
        D0();
        return 1;
    }

    public final String J0(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof h1) {
                return ((h1) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof b0 ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.f()) {
            return "Cancelling";
        }
        return cVar.g() ? "Completing" : "Active";
    }

    public final CancellationException K0(Throwable th, String str) {
        CancellationException jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = Y();
            }
            jobCancellationException = new JobCancellationException(str, th, this);
        }
        return jobCancellationException;
    }

    public final String M0() {
        return x0() + '{' + J0(m0()) + '}';
    }

    public final boolean N0(h1 h1Var, Object obj) throws Throwable {
        if (!androidx.concurrent.futures.a.a(a, this, h1Var, u1.g(obj))) {
            return false;
        }
        B0(null);
        C0(obj);
        a0(h1Var, obj);
        return true;
    }

    public final boolean O(Object obj, y1 y1Var, s1 s1Var) {
        int iP;
        d dVar = new d(s1Var, this, obj);
        do {
            iP = y1Var.k().p(s1Var, y1Var, dVar);
            if (iP == 1) {
                return true;
            }
        } while (iP != 2);
        return false;
    }

    public final Object P0(Object obj, Object obj2) {
        if (!(obj instanceof h1)) {
            return u1.a;
        }
        if ((!(obj instanceof z0) && !(obj instanceof s1)) || (obj instanceof u) || (obj2 instanceof b0)) {
            return Q0((h1) obj, obj2);
        }
        return N0((h1) obj, obj2) ? obj2 : u1.c;
    }

    public final boolean R0(c cVar, u uVar, Object obj) {
        while (m1.a.d(uVar.e, false, false, new b(this, cVar, uVar, obj), 1, null) == a2.a) {
            uVar = y0(uVar);
            if (uVar == null) {
                return false;
            }
        }
        return true;
    }

    public final Object S(mh.c<Object> cVar) {
        a aVar = new a(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), this);
        aVar.E();
        q.a(aVar, s(new d2(aVar)));
        Object objY = aVar.y();
        if (objY == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objY;
    }

    public boolean Z(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return U(th) && i0();
    }

    public void a(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(Y(), null, this);
        }
        V(cancellationException);
    }

    public final t c(v vVar) {
        w0 w0VarD = m1.a.d(this, true, false, new u(vVar), 2, null);
        wh.p.e(w0VarD, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (t) w0VarD;
    }

    public final Throwable c0(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(Y(), null, this) : th;
        }
        wh.p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((c2) obj).H();
    }

    public final Object d0(c cVar, Object obj) throws Throwable {
        boolean zF;
        Throwable thH0;
        b0 b0Var = obj instanceof b0 ? (b0) obj : null;
        Throwable th = b0Var != null ? b0Var.a : null;
        synchronized (cVar) {
            zF = cVar.f();
            List<Throwable> listI = cVar.i(th);
            thH0 = h0(cVar, listI);
            if (thH0 != null) {
                P(thH0, listI);
            }
        }
        if (thH0 != null && thH0 != th) {
            obj = new b0(thH0, false, 2, null);
        }
        if (thH0 != null) {
            if (X(thH0) || n0(thH0)) {
                wh.p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                ((b0) obj).b();
            }
        }
        if (!zF) {
            B0(thH0);
        }
        C0(obj);
        androidx.concurrent.futures.a.a(a, this, cVar, u1.g(obj));
        a0(cVar, obj);
        return obj;
    }

    public final u e0(h1 h1Var) {
        u uVar = h1Var instanceof u ? (u) h1Var : null;
        if (uVar != null) {
            return uVar;
        }
        y1 y1VarB = h1Var.b();
        if (y1VarB != null) {
            return y0(y1VarB);
        }
        return null;
    }

    public final Throwable g0(Object obj) {
        b0 b0Var = obj instanceof b0 ? (b0) obj : null;
        if (b0Var != null) {
            return b0Var.a;
        }
        return null;
    }

    public final kotlin.coroutines.d.c<?> getKey() {
        return m1.X7;
    }

    public final t l0() {
        return (t) b.get(this);
    }

    public final Object m0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof mi.w)) {
                return obj;
            }
            ((mi.w) obj).a(this);
        }
    }

    public final void p0(m1 m1Var) {
        if (m1Var == null) {
            H0(a2.a);
            return;
        }
        m1Var.start();
        t tVarC = m1Var.c(this);
        H0(tVarC);
        if (d()) {
            tVarC.dispose();
            H0(a2.a);
        }
    }

    public final Object s0(mh.c<? super ih.s> cVar) {
        o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        q.a(oVar, s(new e2(oVar)));
        Object objY = oVar.y();
        if (objY == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objY == nh.a.f() ? objY : ih.s.a;
    }

    public String toString() {
        return M0() + '@' + k0.b(this);
    }

    public t1(boolean z) {
        this._state = z ? u1.g : u1.f;
    }

    public final void A0(y1 y1Var, Throwable th) throws Throwable {
        Object objI = y1Var.i();
        wh.p.e(objI, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeJ = (LockFreeLinkedListNode) objI; !wh.p.b(lockFreeLinkedListNodeJ, y1Var); lockFreeLinkedListNodeJ = lockFreeLinkedListNodeJ.j()) {
            if (lockFreeLinkedListNodeJ instanceof s1) {
                s1 s1Var = (s1) lockFreeLinkedListNodeJ;
                try {
                    s1Var.q(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        ih.d.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + s1Var + " for " + this, th2);
                        ih.s sVar = ih.s.a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            o0(completionHandlerException);
        }
    }

    public final CancellationException D() {
        Object objM0 = m0();
        if (objM0 instanceof c) {
            Throwable thE = ((c) objM0).e();
            if (thE != null) {
                CancellationException cancellationExceptionK0 = K0(thE, k0.a(this) + " is cancelling");
                if (cancellationExceptionK0 != null) {
                    return cancellationExceptionK0;
                }
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (!(objM0 instanceof h1)) {
            if (objM0 instanceof b0) {
                return L0(this, ((b0) objM0).a, null, 1, null);
            }
            return new JobCancellationException(k0.a(this) + " has completed normally", null, this);
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    public final void G(c2 c2Var) throws Throwable {
        U(c2Var);
    }

    public final void G0(s1 s1Var) {
        Object objM0;
        do {
            objM0 = m0();
            if (objM0 instanceof s1) {
                if (objM0 != s1Var) {
                    return;
                }
            } else {
                if ((objM0 instanceof h1) && ((h1) objM0).b() != null) {
                    s1Var.m();
                    return;
                }
                return;
            }
        } while (!androidx.concurrent.futures.a.a(a, this, objM0, u1.g));
    }

    public CancellationException H() {
        Throwable thE;
        Object objM0 = m0();
        CancellationException cancellationException = null;
        if (objM0 instanceof c) {
            thE = ((c) objM0).e();
        } else if (objM0 instanceof b0) {
            thE = ((b0) objM0).a;
        } else if (!(objM0 instanceof h1)) {
            thE = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + objM0).toString());
        }
        if (thE instanceof CancellationException) {
            cancellationException = (CancellationException) thE;
        }
        if (cancellationException == null) {
            return new JobCancellationException("Parent job is " + J0(objM0), thE, this);
        }
        return cancellationException;
    }

    public final boolean O0(h1 h1Var, Throwable th) throws Throwable {
        y1 y1VarK0 = k0(h1Var);
        if (y1VarK0 == null) {
            return false;
        }
        if (!androidx.concurrent.futures.a.a(a, this, h1Var, new c(y1VarK0, false, th))) {
            return false;
        }
        z0(y1VarK0, th);
        return true;
    }

    public final void P(Throwable th, List<? extends Throwable> list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        for (Throwable th2 : list) {
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                ih.d.a(th, th2);
            }
        }
    }

    public final Object Q0(h1 h1Var, Object obj) throws Throwable {
        c cVar;
        b0 b0Var;
        y1 y1VarK0 = k0(h1Var);
        if (y1VarK0 == null) {
            return u1.c;
        }
        Throwable th = null;
        if (h1Var instanceof c) {
            cVar = (c) h1Var;
        } else {
            cVar = null;
        }
        boolean z = false;
        if (cVar == null) {
            cVar = new c(y1VarK0, false, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (cVar) {
            if (cVar.g()) {
                return u1.a;
            }
            cVar.j(true);
            if (cVar != h1Var && !androidx.concurrent.futures.a.a(a, this, h1Var, cVar)) {
                return u1.c;
            }
            boolean zF = cVar.f();
            if (obj instanceof b0) {
                b0Var = (b0) obj;
            } else {
                b0Var = null;
            }
            if (b0Var != null) {
                cVar.a(b0Var.a);
            }
            Throwable thE = cVar.e();
            if (!zF) {
                z = true;
            }
            if (Boolean.valueOf(z).booleanValue()) {
                th = thE;
            }
            objectRef.element = th;
            ih.s sVar = ih.s.a;
            if (th != null) {
                z0(y1VarK0, th);
            }
            u uVarE0 = e0(h1Var);
            if (uVarE0 != null && R0(cVar, uVarE0, obj)) {
                return u1.b;
            }
            return d0(cVar, obj);
        }
    }

    public final Object R(mh.c<Object> cVar) throws Throwable {
        Object objM0;
        do {
            objM0 = m0();
            if (!(objM0 instanceof h1)) {
                if (!(objM0 instanceof b0)) {
                    return u1.h(objM0);
                }
                throw ((b0) objM0).a;
            }
        } while (I0(objM0) < 0);
        return S(cVar);
    }

    public final boolean T(Throwable th) {
        return U(th);
    }

    public final boolean U(Object obj) throws Throwable {
        Object objT0 = u1.a;
        if (j0() && (objT0 = W(obj)) == u1.b) {
            return true;
        }
        if (objT0 == u1.a) {
            objT0 = t0(obj);
        }
        if (objT0 == u1.a || objT0 == u1.b) {
            return true;
        }
        if (objT0 == u1.d) {
            return false;
        }
        Q(objT0);
        return true;
    }

    public void V(Throwable th) throws Throwable {
        U(th);
    }

    public final Object W(Object obj) {
        Object objP0;
        do {
            Object objM0 = m0();
            if (!(objM0 instanceof h1) || ((objM0 instanceof c) && ((c) objM0).g())) {
                return u1.a;
            }
            objP0 = P0(objM0, new b0(c0(obj), false, 2, null));
        } while (objP0 == u1.c);
        return objP0;
    }

    public final boolean X(Throwable th) {
        if (q0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        t tVarL0 = l0();
        if (tVarL0 != null && tVarL0 != a2.a) {
            if (tVarL0.a(th) || z) {
                return true;
            }
            return false;
        }
        return z;
    }

    public final void a0(h1 h1Var, Object obj) throws Throwable {
        b0 b0Var;
        t tVarL0 = l0();
        if (tVarL0 != null) {
            tVarL0.dispose();
            H0(a2.a);
        }
        Throwable th = null;
        if (obj instanceof b0) {
            b0Var = (b0) obj;
        } else {
            b0Var = null;
        }
        if (b0Var != null) {
            th = b0Var.a;
        }
        if (h1Var instanceof s1) {
            try {
                ((s1) h1Var).q(th);
                return;
            } catch (Throwable th2) {
                o0(new CompletionHandlerException("Exception in completion handler " + h1Var + " for " + this, th2));
                return;
            }
        }
        y1 y1VarB = h1Var.b();
        if (y1VarB != null) {
            A0(y1VarB, th);
        }
    }

    public final void b0(c cVar, u uVar, Object obj) {
        u uVarY0 = y0(uVar);
        if (uVarY0 != null && R0(cVar, uVarY0, obj)) {
            return;
        }
        Q(d0(cVar, obj));
    }

    public final boolean d() {
        return !(m0() instanceof h1);
    }

    public final w0 f(boolean z, boolean z2, vh.l<? super Throwable, ih.s> lVar) {
        b0 b0Var;
        s1 s1VarW0 = w0(lVar, z);
        while (true) {
            Object objM0 = m0();
            if (objM0 instanceof z0) {
                z0 z0Var = (z0) objM0;
                if (z0Var.isActive()) {
                    if (androidx.concurrent.futures.a.a(a, this, objM0, s1VarW0)) {
                        return s1VarW0;
                    }
                } else {
                    E0(z0Var);
                }
            } else {
                Throwable thE = null;
                if (objM0 instanceof h1) {
                    y1 y1VarB = ((h1) objM0).b();
                    if (y1VarB == null) {
                        wh.p.e(objM0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                        F0((s1) objM0);
                    } else {
                        w0 w0Var = a2.a;
                        if (z && (objM0 instanceof c)) {
                            synchronized (objM0) {
                                thE = ((c) objM0).e();
                                if (thE == null || ((lVar instanceof u) && !((c) objM0).g())) {
                                    if (O(objM0, y1VarB, s1VarW0)) {
                                        if (thE == null) {
                                            return s1VarW0;
                                        }
                                        w0Var = s1VarW0;
                                    }
                                }
                                ih.s sVar = ih.s.a;
                            }
                        }
                        if (thE != null) {
                            if (z2) {
                                lVar.invoke(thE);
                            }
                            return w0Var;
                        }
                        if (O(objM0, y1VarB, s1VarW0)) {
                            return s1VarW0;
                        }
                    }
                } else {
                    if (z2) {
                        if (objM0 instanceof b0) {
                            b0Var = (b0) objM0;
                        } else {
                            b0Var = null;
                        }
                        if (b0Var != null) {
                            thE = b0Var.a;
                        }
                        lVar.invoke(thE);
                    }
                    return a2.a;
                }
            }
        }
    }

    public final Object f0() throws Throwable {
        Object objM0 = m0();
        if (!(objM0 instanceof h1)) {
            if (!(objM0 instanceof b0)) {
                return u1.h(objM0);
            }
            throw ((b0) objM0).a;
        }
        throw new IllegalStateException("This job has not completed yet".toString());
    }

    public <R> R fold(R r, vh.p<? super R, ? super kotlin.coroutines.d.b, ? extends R> pVar) {
        return (R) m1.a.b(this, r, pVar);
    }

    public <E extends kotlin.coroutines.d.b> E get(kotlin.coroutines.d.c<E> cVar) {
        return (E) m1.a.c(this, cVar);
    }

    public m1 getParent() {
        t tVarL0 = l0();
        if (tVarL0 != null) {
            return tVarL0.getParent();
        }
        return null;
    }

    public final Throwable h0(c cVar, List<? extends Throwable> list) {
        Object next;
        boolean z;
        Object obj = null;
        if (list.isEmpty()) {
            if (!cVar.f()) {
                return null;
            }
            return new JobCancellationException(Y(), null, this);
        }
        Iterator<T> it = list.iterator();
        do {
            if (it.hasNext()) {
                next = it.next();
            } else {
                next = null;
                break;
            }
        } while (!(!(((Throwable) next) instanceof CancellationException)));
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = list.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            for (Object obj2 : list) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean isActive() {
        Object objM0 = m0();
        if ((objM0 instanceof h1) && ((h1) objM0).isActive()) {
            return true;
        }
        return false;
    }

    public final boolean isCancelled() {
        Object objM0 = m0();
        if (!(objM0 instanceof b0) && (!(objM0 instanceof c) || !((c) objM0).f())) {
            return false;
        }
        return true;
    }

    public final y1 k0(h1 h1Var) {
        y1 y1VarB = h1Var.b();
        if (y1VarB == null) {
            if (h1Var instanceof z0) {
                return new y1();
            }
            if (h1Var instanceof s1) {
                F0((s1) h1Var);
                return null;
            }
            throw new IllegalStateException(("State should have list: " + h1Var).toString());
        }
        return y1VarB;
    }

    public kotlin.coroutines.d minusKey(kotlin.coroutines.d.c<?> cVar) {
        return m1.a.e(this, cVar);
    }

    public kotlin.coroutines.d plus(kotlin.coroutines.d dVar) {
        return m1.a.f(this, dVar);
    }

    public final boolean r0() {
        Object objM0;
        do {
            objM0 = m0();
            if (!(objM0 instanceof h1)) {
                return false;
            }
        } while (I0(objM0) < 0);
        return true;
    }

    public final boolean start() {
        int iI0;
        do {
            iI0 = I0(m0());
            if (iI0 == 0) {
                return false;
            }
        } while (iI0 != 1);
        return true;
    }

    public final Object u(mh.c<? super ih.s> cVar) {
        if (!r0()) {
            p1.h(cVar.getContext());
            return ih.s.a;
        }
        Object objS0 = s0(cVar);
        if (objS0 == nh.a.f()) {
            return objS0;
        }
        return ih.s.a;
    }

    public final boolean u0(Object obj) {
        Object objP0;
        do {
            objP0 = P0(m0(), obj);
            if (objP0 == u1.a) {
                return false;
            }
            if (objP0 == u1.b) {
                return true;
            }
        } while (objP0 == u1.c);
        Q(objP0);
        return true;
    }

    public final Object v0(Object obj) {
        Object objP0;
        do {
            objP0 = P0(m0(), obj);
            if (objP0 == u1.a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, g0(obj));
            }
        } while (objP0 == u1.c);
        return objP0;
    }

    public String x0() {
        return k0.a(this);
    }

    public final u y0(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.l()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.k();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.j();
            if (!lockFreeLinkedListNode.l()) {
                if (lockFreeLinkedListNode instanceof u) {
                    return (u) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof y1) {
                    return null;
                }
            }
        }
    }

    public final void z0(y1 y1Var, Throwable th) throws Throwable {
        B0(th);
        Object objI = y1Var.i();
        wh.p.e(objI, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeJ = (LockFreeLinkedListNode) objI; !wh.p.b(lockFreeLinkedListNodeJ, y1Var); lockFreeLinkedListNodeJ = lockFreeLinkedListNodeJ.j()) {
            if (lockFreeLinkedListNodeJ instanceof n1) {
                s1 s1Var = (s1) lockFreeLinkedListNodeJ;
                try {
                    s1Var.q(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        ih.d.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + s1Var + " for " + this, th2);
                        ih.s sVar = ih.s.a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            o0(completionHandlerException);
        }
        X(th);
    }

    public void o0(Throwable th) throws Throwable {
        throw th;
    }
}
