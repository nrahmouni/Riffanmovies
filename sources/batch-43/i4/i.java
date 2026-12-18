package i4;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import j3.u0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ConcatenatingMediaSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class i extends i4.e<e> {

    @GuardedBy("this")
    public final List<e> i;

    @GuardedBy("this")
    public final Set<d> j;

    @Nullable
    @GuardedBy("this")
    public Handler k;
    public final List<e> l;
    public final Map<q, e> m;
    public final Map<Object, e> n;
    public final Set<e> o;
    public final boolean p;
    public final boolean q;
    public boolean r;
    public Set<d> s;
    public k0 t;

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    public static final class b extends i4.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f135e;
        public final int f;
        public final int[] g;
        public final int[] h;
        public final u0[] i;
        public final Object[] j;
        public final HashMap<Object, Integer> k;

        @Override // i4.a
        public int A(int i) {
            return this.h[i];
        }

        @Override // i4.a
        public u0 D(int i) {
            return this.i[i];
        }

        @Override // j3.u0
        public int i() {
            return this.f;
        }

        @Override // j3.u0
        public int p() {
            return this.f135e;
        }

        @Override // i4.a
        public int s(Object obj) {
            Integer num = this.k.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // i4.a
        public int t(int i) {
            return e5.h0.g(this.g, i + 1, false, false);
        }

        @Override // i4.a
        public int u(int i) {
            return e5.h0.g(this.h, i + 1, false, false);
        }

        @Override // i4.a
        public Object x(int i) {
            return this.j[i];
        }

        @Override // i4.a
        public int z(int i) {
            return this.g[i];
        }

        public b(Collection<e> collection, k0 k0Var, boolean z) {
            super(z, k0Var);
            int size = collection.size();
            this.g = new int[size];
            this.h = new int[size];
            this.i = new u0[size];
            this.j = new Object[size];
            this.k = new HashMap<>();
            int iP = 0;
            int i = 0;
            int i2 = 0;
            for (e eVar : collection) {
                this.i[i2] = eVar.a.K();
                this.h[i2] = iP;
                this.g[i2] = i;
                iP += this.i[i2].p();
                i += this.i[i2].i();
                Object[] objArr = this.j;
                Object obj = eVar.b;
                objArr[i2] = obj;
                this.k.put(obj, Integer.valueOf(i2));
                i2++;
            }
            this.f135e = iP;
            this.f = i;
        }
    }

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    public static final class c extends i4.b {
        public c() {
        }

        @Override // i4.r
        public void a(q qVar) {
        }

        @Override // i4.r
        @Nullable
        public Object getTag() {
            return null;
        }

        @Override // i4.r
        public void maybeThrowSourceInfoRefreshError() throws IOException {
        }

        @Override // i4.b
        public void s(@Nullable c5.q qVar) {
        }

        @Override // i4.b
        public void u() {
        }

        @Override // i4.r
        public q h(r.a aVar, c5.b bVar, long j) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    public static final class d {
        public final Handler a;
        public final Runnable b;

        public void a() {
            this.a.post(this.b);
        }

        public d(Handler handler, Runnable runnable) {
            this.a = handler;
            this.b = runnable;
        }
    }

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    public static final class e {
        public final p a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f136d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f137e;
        public boolean f;
        public final List<r.a> c = new ArrayList();
        public final Object b = new Object();

        public void a(int i, int i2) {
            this.f136d = i;
            this.f137e = i2;
            this.f = false;
            this.c.clear();
        }

        public e(r rVar, boolean z) {
            this.a = new p(rVar, z);
        }
    }

    public synchronized void H(int i, r rVar) {
        L(i, Collections.singletonList(rVar), null, null);
    }

    public synchronized void I(r rVar) {
        H(this.i.size(), rVar);
    }

    @GuardedBy("this")
    public final void L(int i, Collection<r> collection, @Nullable Handler handler, @Nullable Runnable runnable) {
        e5.a.a((handler == null) == (runnable == null));
        Handler handler2 = this.k;
        Iterator<r> it = collection.iterator();
        while (it.hasNext()) {
            e5.a.e(it.next());
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<r> it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(new e(it2.next(), this.q));
        }
        this.i.addAll(i, arrayList);
        if (handler2 != null && !collection.isEmpty()) {
            handler2.obtainMessage(0, new f(i, arrayList, N(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    public final synchronized void P(Set<d> set) {
        Iterator<d> it = set.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.j.removeAll(set);
    }

    @Nullable
    /* JADX INFO: renamed from: S, reason: from bridge method before code generation */
    public r.a y(e eVar, r.a aVar) {
        for (int i = 0; i < eVar.c.size(); i++) {
            if (eVar.c.get(i).f142d == aVar.f142d) {
                return aVar.a(V(eVar, aVar.a));
            }
        }
        return null;
    }

    public synchronized r T(int i) {
        return this.i.get(i).a;
    }

    public synchronized int X() {
        return this.i.size();
    }

    public synchronized r d0(int i) {
        r rVarT;
        rVarT = T(i);
        f0(i, i + 1, null, null);
        return rVarT;
    }

    @GuardedBy("this")
    public final void f0(int i, int i2, @Nullable Handler handler, @Nullable Runnable runnable) {
        e5.a.a((handler == null) == (runnable == null));
        Handler handler2 = this.k;
        e5.h0.p0(this.i, i, i2);
        if (handler2 != null) {
            handler2.obtainMessage(1, new f(i, Integer.valueOf(i2), N(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    public final void g0() {
        h0(null);
    }

    @Override // i4.r
    @Nullable
    public Object getTag() {
        return null;
    }

    public final void j0() {
        this.r = false;
        Set<d> set = this.s;
        this.s = new HashSet();
        t(new b(this.l, this.t, this.p));
        W().obtainMessage(5, set).sendToTarget();
    }

    @Override // i4.b
    public void q() {
    }

    @Override // i4.b
    public synchronized void s(@Nullable c5.q qVar) {
        super.s(qVar);
        this.k = new Handler(new Handler.Callback() { // from class: i4.h
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.a.Z(message);
            }
        });
        if (this.i.isEmpty()) {
            j0();
        } else {
            this.t = this.t.cloneAndInsert(0, this.i.size());
            K(0, this.i);
            g0();
        }
    }

    @Override // i4.b
    public synchronized void u() {
        super.u();
        this.l.clear();
        this.o.clear();
        this.n.clear();
        this.t = this.t.cloneAndClear();
        Handler handler = this.k;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.k = null;
        }
        this.r = false;
        this.s.clear();
        P(this.j);
    }

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    public static final class f<T> {
        public final int a;
        public final T b;

        @Nullable
        public final d c;

        public f(int i, T t, @Nullable d dVar) {
            this.a = i;
            this.b = t;
            this.c = dVar;
        }
    }

    public static Object V(e eVar, Object obj) {
        return i4.a.y(eVar.b, obj);
    }

    public final void J(int i, e eVar) {
        if (i > 0) {
            e eVar2 = this.l.get(i - 1);
            eVar.a(i, eVar2.f137e + eVar2.a.K().p());
        } else {
            eVar.a(i, 0);
        }
        M(i, 1, eVar.a.K().p());
        this.l.add(i, eVar);
        this.n.put(eVar.b, eVar);
        D(eVar, eVar.a);
        if (r() && this.m.isEmpty()) {
            this.o.add(eVar);
        } else {
            w(eVar);
        }
    }

    public final void M(int i, int i2, int i3) {
        while (i < this.l.size()) {
            e eVar = this.l.get(i);
            eVar.f136d += i2;
            eVar.f137e += i3;
            i++;
        }
    }

    @Nullable
    @GuardedBy("this")
    public final d N(@Nullable Handler handler, @Nullable Runnable runnable) {
        if (handler == null || runnable == null) {
            return null;
        }
        d dVar = new d(handler, runnable);
        this.j.add(dVar);
        return dVar;
    }

    public final void O() {
        Iterator<e> it = this.o.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.c.isEmpty()) {
                w(next);
                it.remove();
            }
        }
    }

    public final void Q(e eVar) {
        this.o.add(eVar);
        x(eVar);
    }

    public final Handler W() {
        return (Handler) e5.a.e(this.k);
    }

    /* JADX INFO: renamed from: Y, reason: from bridge method before code generation */
    public int A(e eVar, int i) {
        return i + eVar.f137e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Z(Message message) {
        int i = message.what;
        if (i == 0) {
            f fVar = (f) e5.h0.i(message.obj);
            this.t = this.t.cloneAndInsert(fVar.a, ((Collection) fVar.b).size());
            K(fVar.a, (Collection) fVar.b);
            h0(fVar.c);
        } else if (i == 1) {
            f fVar2 = (f) e5.h0.i(message.obj);
            int i2 = fVar2.a;
            int iIntValue = ((Integer) fVar2.b).intValue();
            if (i2 == 0 && iIntValue == this.t.getLength()) {
                this.t = this.t.cloneAndClear();
            } else {
                this.t = this.t.cloneAndRemove(i2, iIntValue);
            }
            for (int i3 = iIntValue - 1; i3 >= i2; i3--) {
                e0(i3);
            }
            h0(fVar2.c);
        } else if (i == 2) {
            f fVar3 = (f) e5.h0.i(message.obj);
            k0 k0Var = this.t;
            int i5 = fVar3.a;
            k0 k0VarCloneAndRemove = k0Var.cloneAndRemove(i5, i5 + 1);
            this.t = k0VarCloneAndRemove;
            this.t = k0VarCloneAndRemove.cloneAndInsert(((Integer) fVar3.b).intValue(), 1);
            b0(fVar3.a, ((Integer) fVar3.b).intValue());
            h0(fVar3.c);
        } else if (i == 3) {
            f fVar4 = (f) e5.h0.i(message.obj);
            this.t = (k0) fVar4.b;
            h0(fVar4.c);
        } else if (i == 4) {
            j0();
        } else {
            if (i != 5) {
                throw new IllegalStateException();
            }
            P((Set) e5.h0.i(message.obj));
        }
        return true;
    }

    @Override // i4.r
    public void a(q qVar) {
        e eVar = (e) e5.a.e(this.m.remove(qVar));
        eVar.a.a(qVar);
        eVar.c.remove(((o) qVar).b);
        if (!this.m.isEmpty()) {
            O();
        }
        a0(eVar);
    }

    public final void a0(e eVar) {
        if (eVar.f && eVar.c.isEmpty()) {
            this.o.remove(eVar);
            E(eVar);
        }
    }

    public final void e0(int i) {
        e eVarRemove = this.l.remove(i);
        this.n.remove(eVarRemove.b);
        M(i, -1, -eVarRemove.a.K().p());
        eVarRemove.f = true;
        a0(eVarRemove);
    }

    @Override // i4.r
    public q h(r.a aVar, c5.b bVar, long j) {
        Object objU = U(aVar.a);
        r.a aVarA = aVar.a(R(aVar.a));
        e eVar = this.n.get(objU);
        if (eVar == null) {
            eVar = new e(new c(), this.q);
            eVar.f = true;
            D(eVar, eVar.a);
        }
        Q(eVar);
        eVar.c.add(aVarA);
        o oVarH = eVar.a.h(aVarA, bVar, j);
        this.m.put(oVarH, eVar);
        O();
        return oVarH;
    }

    public final void h0(@Nullable d dVar) {
        if (!this.r) {
            W().obtainMessage(4).sendToTarget();
            this.r = true;
        }
        if (dVar != null) {
            this.s.add(dVar);
        }
    }

    public final void i0(e eVar, u0 u0Var) {
        if (eVar == null) {
            throw new IllegalArgumentException();
        }
        if (eVar.f136d + 1 < this.l.size()) {
            int iP = u0Var.p() - (this.l.get(eVar.f136d + 1).f137e - eVar.f137e);
            if (iP != 0) {
                M(eVar.f136d + 1, 0, iP);
            }
        }
        g0();
    }

    public static Object R(Object obj) {
        return i4.a.v(obj);
    }

    public static Object U(Object obj) {
        return i4.a.w(obj);
    }

    public final void K(int i, Collection<e> collection) {
        Iterator<e> it = collection.iterator();
        while (it.hasNext()) {
            J(i, it.next());
            i++;
        }
    }

    public final void b0(int i, int i2) {
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int iP = this.l.get(iMin).f137e;
        List<e> list = this.l;
        list.add(i2, list.remove(i));
        while (iMin <= iMax) {
            e eVar = this.l.get(iMin);
            eVar.f136d = iMin;
            eVar.f137e = iP;
            iP += eVar.a.K().p();
            iMin++;
        }
    }

    /* JADX INFO: renamed from: c0, reason: from bridge method before code generation */
    public void C(e eVar, r rVar, u0 u0Var) {
        i0(eVar, u0Var);
    }

    @Override // i4.b
    public void p() {
        super.p();
        this.o.clear();
    }
}
