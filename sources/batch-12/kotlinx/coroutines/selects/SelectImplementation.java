package kotlinx.coroutines.selects;

import hi.l;
import hi.n;
import hi.o;
import hi.w0;
import ih.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import jh.b0;
import jh.r;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import mh.c;
import mi.a0;
import oh.f;
import pi.b;
import pi.e;
import pi.h;
import pi.i;
import vh.q;
import wh.p;

/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class SelectImplementation<R> extends l implements b<R>, i<R> {
    public static final AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(SelectImplementation.class, Object.class, "state");
    public final d a;
    public Object c;
    private volatile Object state = SelectKt.g();
    public List<SelectImplementation<R>.a> b = new ArrayList(2);
    public int d = -1;
    public Object e = SelectKt.d();

    /* JADX INFO: compiled from: Select.kt */
    public final class a {
        public final Object a;
        public final q<Object, h<?>, Object, s> b;
        public final q<Object, Object, Object, Object> c;
        public final Object d;
        public final Object e;
        public final q<h<?>, Object, Object, vh.l<Throwable, s>> f;
        public Object g;
        public int h = -1;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Object obj, q<Object, ? super h<?>, Object, s> qVar, q<Object, Object, Object, ? extends Object> qVar2, Object obj2, Object obj3, q<? super h<?>, Object, Object, ? extends vh.l<? super Throwable, s>> qVar3) {
            this.a = obj;
            this.b = qVar;
            this.c = qVar2;
            this.d = obj2;
            this.e = obj3;
            this.f = qVar3;
        }

        public final vh.l<Throwable, s> a(h<?> hVar, Object obj) {
            q<h<?>, Object, Object, vh.l<Throwable, s>> qVar = this.f;
            if (qVar != null) {
                return (vh.l) qVar.invoke(hVar, this.d, obj);
            }
            return null;
        }

        public final void b() {
            Object obj = this.g;
            SelectImplementation<R> selectImplementation = SelectImplementation.this;
            if (obj instanceof a0) {
                ((a0) obj).o(this.h, null, selectImplementation.getContext());
                return;
            }
            w0 w0Var = obj instanceof w0 ? (w0) obj : null;
            if (w0Var != null) {
                w0Var.dispose();
            }
        }

        public final Object c(Object obj, c<? super R> cVar) {
            Object obj2 = this.e;
            if (this.d == SelectKt.i()) {
                p.e(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
                return ((vh.l) obj2).invoke(cVar);
            }
            p.e(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((vh.p) obj2).invoke(obj, cVar);
        }

        public final Object d(Object obj) {
            return this.c.invoke(this.a, this.d, obj);
        }

        public final boolean e(SelectImplementation<R> selectImplementation) {
            this.b.invoke(this.a, selectImplementation, this.d);
            return selectImplementation.e == SelectKt.d();
        }
    }

    public Object o(c<? super R> cVar) {
        return p(this, cVar);
    }

    public static /* synthetic */ void u(SelectImplementation selectImplementation, a aVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        selectImplementation.t(aVar, z);
    }

    public void a(w0 w0Var) {
        this.c = w0Var;
    }

    public <Q> void b(e<? extends Q> eVar, vh.p<? super Q, ? super c<? super R>, ? extends Object> pVar) {
        u(this, new a(eVar.d(), eVar.c(), eVar.b(), null, pVar, eVar.a()), false, 1, null);
    }

    public void c(pi.c cVar, vh.l<? super c<? super R>, ? extends Object> lVar) {
        u(this, new a(cVar.d(), cVar.c(), cVar.b(), SelectKt.i(), lVar, cVar.a()), false, 1, null);
    }

    public void d(Object obj) {
        this.e = obj;
    }

    public void e(a0<?> a0Var, int i) {
        this.c = a0Var;
        this.d = i;
    }

    public void g(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == SelectKt.f()) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, obj, SelectKt.e()));
        List<SelectImplementation<R>.a> list = this.b;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((a) it.next()).b();
        }
        this.e = SelectKt.d();
        this.b = null;
    }

    public d getContext() {
        return this.a;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        g((Throwable) obj);
        return s.a;
    }

    public final void l(Object obj) {
        List<SelectImplementation<R>.a> list = this.b;
        p.d(list);
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
            } while (!(((a) it.next()).a == obj));
        } else {
            z = true;
            break;
        }
        if (z) {
            return;
        }
        throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
    }

    public final void m(SelectImplementation<R>.a aVar) {
        List<SelectImplementation<R>.a> list = this.b;
        if (list == null) {
            return;
        }
        for (SelectImplementation<R>.a aVar2 : list) {
            if (aVar2 != aVar) {
                aVar2.b();
            }
        }
        f.set(this, SelectKt.f());
        this.e = SelectKt.d();
        this.b = null;
    }

    public final Object n(c<? super R> cVar) {
        Object obj = f.get(this);
        p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        SelectImplementation<R>.a aVar = (a) obj;
        Object obj2 = this.e;
        m(aVar);
        return aVar.c(aVar.d(obj2), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object q(c<? super R> cVar) {
        SelectImplementation$doSelectSuspend$1 selectImplementation$doSelectSuspend$1;
        SelectImplementation selectImplementation;
        if (cVar instanceof SelectImplementation$doSelectSuspend$1) {
            selectImplementation$doSelectSuspend$1 = (SelectImplementation$doSelectSuspend$1) cVar;
            int i = selectImplementation$doSelectSuspend$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                selectImplementation$doSelectSuspend$1.label = i - Integer.MIN_VALUE;
            } else {
                selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, cVar);
            }
        } else {
            selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, cVar);
        }
        Object objN = selectImplementation$doSelectSuspend$1.result;
        Object objF = nh.a.f();
        int i2 = selectImplementation$doSelectSuspend$1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                SelectImplementation selectImplementation2 = (SelectImplementation) selectImplementation$doSelectSuspend$1.L$0;
                kotlin.c.b(objN);
                selectImplementation = selectImplementation2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(objN);
            }
            return objN;
        }
        kotlin.c.b(objN);
        selectImplementation$doSelectSuspend$1.L$0 = this;
        selectImplementation$doSelectSuspend$1.label = 1;
        if (y(selectImplementation$doSelectSuspend$1) == objF) {
            return objF;
        }
        selectImplementation = this;
        selectImplementation$doSelectSuspend$1.L$0 = null;
        selectImplementation$doSelectSuspend$1.label = 2;
        objN = selectImplementation.n(selectImplementation$doSelectSuspend$1);
        if (objN == objF) {
            return objF;
        }
        return objN;
    }

    public final SelectImplementation<R>.a r(Object obj) {
        List<SelectImplementation<R>.a> list = this.b;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        for (Object obj3 : list) {
            if (((a) obj3).a == obj) {
                obj2 = obj3;
                break;
            }
        }
        SelectImplementation<R>.a aVar = (a) obj2;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    public final boolean s() {
        return f.get(this) instanceof a;
    }

    public final void t(SelectImplementation<R>.a aVar, boolean z) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        if (atomicReferenceFieldUpdater.get(this) instanceof a) {
            return;
        }
        if (!z) {
            l(aVar.a);
        }
        if (!aVar.e(this)) {
            atomicReferenceFieldUpdater.set(this, aVar);
            return;
        }
        if (!z) {
            List<SelectImplementation<R>.a> list = this.b;
            p.d(list);
            list.add(aVar);
        }
        aVar.g = this.c;
        aVar.h = this.d;
        this.c = null;
        this.d = -1;
    }

    public final int x(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 instanceof n) {
                SelectImplementation<R>.a aVarR = r(obj);
                if (aVarR == null) {
                    continue;
                } else {
                    vh.l<Throwable, s> lVarA = aVarR.a(this, obj2);
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, obj3, aVarR)) {
                        this.e = obj2;
                        if (SelectKt.h((n) obj3, lVarA)) {
                            return 0;
                        }
                        this.e = null;
                        return 2;
                    }
                }
            } else {
                if (p.b(obj3, SelectKt.f()) ? true : obj3 instanceof a) {
                    return 3;
                }
                if (p.b(obj3, SelectKt.e())) {
                    return 2;
                }
                if (p.b(obj3, SelectKt.g())) {
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, obj3, r.b(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, obj3, b0.o0((Collection) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }

    public final Object y(c<? super s> cVar) {
        o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == SelectKt.g()) {
                if (androidx.concurrent.futures.a.a(f, this, obj, oVar)) {
                    oVar.z(this);
                    break;
                }
            } else {
                if (!(obj instanceof List)) {
                    if (obj instanceof a) {
                        oVar.K(s.a, ((a) obj).a(this, this.e));
                        break;
                    }
                    throw new IllegalStateException(("unexpected state: " + obj).toString());
                }
                if (androidx.concurrent.futures.a.a(f, this, obj, SelectKt.g())) {
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        v(it.next());
                    }
                }
            }
        }
        Object objY = oVar.y();
        if (objY == nh.a.f()) {
            f.c(cVar);
        }
        return objY == nh.a.f() ? objY : s.a;
    }

    public SelectImplementation(d dVar) {
        this.a = dVar;
    }

    public static /* synthetic */ <R> Object p(SelectImplementation<R> selectImplementation, c<? super R> cVar) {
        if (selectImplementation.s()) {
            return selectImplementation.n(cVar);
        }
        return selectImplementation.q(cVar);
    }

    public boolean f(Object obj, Object obj2) {
        if (x(obj, obj2) == 0) {
            return true;
        }
        return false;
    }

    public final void v(Object obj) {
        SelectImplementation<R>.a aVarR = r(obj);
        p.d(aVarR);
        aVarR.g = null;
        aVarR.h = -1;
        t(aVarR, true);
    }

    public final TrySelectDetailedResult w(Object obj, Object obj2) {
        return SelectKt.b(x(obj, obj2));
    }
}
