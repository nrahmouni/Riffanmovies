package kotlinx.coroutines.channels;

import fi.d0;
import hi.n;
import hi.o;
import hi.o2;
import ih.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ji.c;
import ji.f;
import ji.k;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import mi.a0;
import mi.b0;
import mi.c0;
import mi.d;
import mi.e;
import mi.m;
import pi.h;
import vh.l;
import vh.q;
import wh.p;
import wh.w;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class BufferedChannel<E> implements ji.a<E> {
    public static final AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus");
    public static final AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers");
    public static final AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd");
    public static final AtomicLongFieldUpdater g = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag");
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment");
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment");
    public static final AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f13k = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f14l = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler");
    private volatile Object _closeCause;
    public final int a;
    public final l<E, s> b;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    public final q<h<?>, Object, Object, l<Throwable, s>> c;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    /* JADX INFO: compiled from: BufferedChannel.kt */
    public final class a implements c<E>, o2 {
        public Object a = BufferedChannelKt.m();
        public o<? super Boolean> b;

        public a() {
        }

        public Object a(mh.c<? super Boolean> cVar) {
            f<E> fVar;
            BufferedChannel<E> bufferedChannel = BufferedChannel.this;
            f<E> fVar2 = (f) BufferedChannel.i.get(bufferedChannel);
            while (!bufferedChannel.b0()) {
                long andIncrement = BufferedChannel.e.getAndIncrement(bufferedChannel);
                int i = BufferedChannelKt.b;
                long j = andIncrement / ((long) i);
                int i2 = (int) (andIncrement % ((long) i));
                if (((a0) fVar2).c != j) {
                    f<E> fVarN = bufferedChannel.N(j, fVar2);
                    if (fVarN == null) {
                        continue;
                    } else {
                        fVar = fVarN;
                    }
                } else {
                    fVar = fVar2;
                }
                Object objM0 = bufferedChannel.M0(fVar, i2, andIncrement, null);
                if (objM0 == BufferedChannelKt.r()) {
                    throw new IllegalStateException("unreachable".toString());
                }
                if (objM0 != BufferedChannelKt.h()) {
                    if (objM0 == BufferedChannelKt.s()) {
                        return f(fVar, i2, andIncrement, cVar);
                    }
                    fVar.b();
                    this.a = objM0;
                    return oh.a.a(true);
                }
                if (andIncrement < bufferedChannel.U()) {
                    fVar.b();
                }
                fVar2 = fVar;
            }
            return oh.a.a(g());
        }

        public void e(a0<?> a0Var, int i) {
            o<? super Boolean> oVar = this.b;
            if (oVar != null) {
                oVar.e(a0Var, i);
            }
        }

        public final Object f(f<E> fVar, int i, long j, mh.c<? super Boolean> cVar) {
            Boolean boolA;
            BufferedChannel<E> bufferedChannel = BufferedChannel.this;
            o oVarB = hi.q.b(IntrinsicsKt__IntrinsicsJvmKt.d(cVar));
            try {
                this.b = oVarB;
                Object objM0 = bufferedChannel.M0(fVar, i, j, this);
                if (objM0 != BufferedChannelKt.r()) {
                    l lVarA = null;
                    if (objM0 == BufferedChannelKt.h()) {
                        if (j < bufferedChannel.U()) {
                            fVar.b();
                        }
                        f fVar2 = (f) BufferedChannel.i.get(bufferedChannel);
                        while (true) {
                            if (bufferedChannel.b0()) {
                                h();
                                break;
                            }
                            long andIncrement = BufferedChannel.e.getAndIncrement(bufferedChannel);
                            int i2 = BufferedChannelKt.b;
                            long j2 = andIncrement / ((long) i2);
                            int i3 = (int) (andIncrement % ((long) i2));
                            if (((a0) fVar2).c != j2) {
                                f fVarN = bufferedChannel.N(j2, fVar2);
                                if (fVarN != null) {
                                    fVar2 = fVarN;
                                }
                            }
                            Object objM1 = bufferedChannel.M0(fVar2, i3, andIncrement, this);
                            if (objM1 == BufferedChannelKt.r()) {
                                bufferedChannel.t0(this, fVar2, i3);
                                break;
                            }
                            if (objM1 == BufferedChannelKt.h()) {
                                if (andIncrement < bufferedChannel.U()) {
                                    fVar2.b();
                                }
                            } else {
                                if (objM1 == BufferedChannelKt.s()) {
                                    throw new IllegalStateException("unexpected".toString());
                                }
                                fVar2.b();
                                this.a = objM1;
                                this.b = null;
                                boolA = oh.a.a(true);
                                l<E, s> lVar = bufferedChannel.b;
                                if (lVar != null) {
                                    lVarA = OnUndeliveredElementKt.a(lVar, objM1, oVarB.getContext());
                                }
                            }
                        }
                    } else {
                        fVar.b();
                        this.a = objM0;
                        this.b = null;
                        boolA = oh.a.a(true);
                        l<E, s> lVar2 = bufferedChannel.b;
                        if (lVar2 != null) {
                            lVarA = OnUndeliveredElementKt.a(lVar2, objM0, oVarB.getContext());
                        }
                    }
                    oVarB.K(boolA, lVarA);
                    break;
                }
                bufferedChannel.t0(this, fVar, i);
                Object objY = oVarB.y();
                if (objY == nh.a.f()) {
                    oh.f.c(cVar);
                }
                return objY;
            } catch (Throwable th) {
                oVarB.P();
                throw th;
            }
        }

        public final void h() {
            o<? super Boolean> oVar = this.b;
            p.d(oVar);
            this.b = null;
            this.a = BufferedChannelKt.z();
            Throwable thQ = BufferedChannel.this.Q();
            if (thQ == null) {
                Result.a aVar = Result.Companion;
                oVar.resumeWith(Result.constructor-impl(Boolean.FALSE));
            } else {
                Result.a aVar2 = Result.Companion;
                oVar.resumeWith(Result.constructor-impl(kotlin.c.a(thQ)));
            }
        }

        public final boolean i(E e) {
            o<? super Boolean> oVar = this.b;
            p.d(oVar);
            this.b = null;
            this.a = e;
            Boolean bool = Boolean.TRUE;
            l<E, s> lVar = BufferedChannel.this.b;
            return BufferedChannelKt.u(oVar, bool, lVar != null ? OnUndeliveredElementKt.a(lVar, e, oVar.getContext()) : null);
        }

        public final void j() {
            o<? super Boolean> oVar = this.b;
            p.d(oVar);
            this.b = null;
            this.a = BufferedChannelKt.z();
            Throwable thQ = BufferedChannel.this.Q();
            if (thQ == null) {
                Result.a aVar = Result.Companion;
                oVar.resumeWith(Result.constructor-impl(Boolean.FALSE));
            } else {
                Result.a aVar2 = Result.Companion;
                oVar.resumeWith(Result.constructor-impl(kotlin.c.a(thQ)));
            }
        }

        public E next() throws Throwable {
            E e = (E) this.a;
            if (!(e != BufferedChannelKt.m())) {
                throw new IllegalStateException("`hasNext()` has not been invoked".toString());
            }
            this.a = BufferedChannelKt.m();
            if (e != BufferedChannelKt.z()) {
                return e;
            }
            throw c0.a(BufferedChannel.this.R());
        }

        public final boolean g() throws Throwable {
            this.a = BufferedChannelKt.z();
            Throwable thQ = BufferedChannel.this.Q();
            if (thQ == null) {
                return false;
            }
            throw c0.a(thQ);
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    public static final class b implements o2 {
        public final n<Boolean> a;
        public final /* synthetic */ o<Boolean> b;

        public void e(a0<?> a0Var, int i) {
            this.b.e(a0Var, i);
        }

        public final n<Boolean> a() {
            return this.a;
        }
    }

    public final void C(f<E> fVar, long j2) {
        Object objB = m.b(null, 1, null);
        loop0: while (fVar != null) {
            for (int i2 = BufferedChannelKt.b - 1; -1 < i2; i2--) {
                if ((((a0) fVar).c * ((long) BufferedChannelKt.b)) + ((long) i2) < j2) {
                    break loop0;
                }
                while (true) {
                    Object objW = fVar.w(i2);
                    if (objW != null && objW != BufferedChannelKt.k()) {
                        if (!(objW instanceof ji.n)) {
                            if (!(objW instanceof o2)) {
                                break;
                            }
                            if (fVar.r(i2, objW, BufferedChannelKt.z())) {
                                objB = m.c(objB, objW);
                                fVar.x(i2, true);
                                break;
                            }
                        } else {
                            if (fVar.r(i2, objW, BufferedChannelKt.z())) {
                                objB = m.c(objB, ((ji.n) objW).a);
                                fVar.x(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (fVar.r(i2, objW, BufferedChannelKt.z())) {
                            fVar.p();
                            break;
                        }
                    }
                }
            }
            fVar = (f) fVar.g();
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                C0((o2) objB);
                return;
            }
            p.e(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                C0((o2) arrayList.get(size));
            }
        }
    }

    public final void C0(o2 o2Var) {
        E0(o2Var, true);
    }

    public final void D0(o2 o2Var) {
        E0(o2Var, false);
    }

    public Object E(mh.c<? super E> cVar) {
        return w0(this, cVar);
    }

    public boolean J(Throwable th) {
        return F(th, false);
    }

    public final f<E> M(long j2, f<E> fVar, long j3) {
        Object objC;
        boolean z;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
        vh.p pVar = (vh.p) BufferedChannelKt.y();
        do {
            objC = d.c(fVar, j2, pVar);
            if (!b0.c(objC)) {
                a0 a0VarB = b0.b(objC);
                while (true) {
                    a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                    if (a0Var.c < a0VarB.c) {
                        if (!a0VarB.q()) {
                            z = false;
                            break;
                        }
                        if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, a0Var, a0VarB)) {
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
        if (b0.c(objC)) {
            I();
            k0(j2, fVar);
            X(this, 0L, 1, null);
            return null;
        }
        f<E> fVar2 = (f) b0.b(objC);
        long j4 = ((a0) fVar2).c;
        if (j4 <= j2) {
            return fVar2;
        }
        int i2 = BufferedChannelKt.b;
        if (f.compareAndSet(this, j3 + 1, ((long) i2) * j4)) {
            W((((a0) fVar2).c * ((long) i2)) - j3);
            return null;
        }
        X(this, 0L, 1, null);
        return null;
    }

    public final boolean c0(long j2) {
        return a0(j2, true);
    }

    public final boolean d0(long j2) {
        return a0(j2, false);
    }

    public boolean e0() {
        return false;
    }

    public void l0() {
    }

    public Object p(mh.c<? super kotlinx.coroutines.channels.a<? extends E>> cVar) {
        return x0(this, cVar);
    }

    public void r0() {
    }

    public void s0() {
    }

    public Object w(E e2, mh.c<? super s> cVar) {
        return F0(this, e2, cVar);
    }

    public static /* synthetic */ void X(BufferedChannel bufferedChannel, long j2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i2 & 1) != 0) {
            j2 = 1;
        }
        bufferedChannel.W(j2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static /* synthetic */ <E> Object x0(BufferedChannel<E> bufferedChannel, mh.c<? super kotlinx.coroutines.channels.a<? extends E>> cVar) {
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$1;
        f<E> fVar;
        if (cVar instanceof BufferedChannel$receiveCatching$1) {
            bufferedChannel$receiveCatching$1 = (BufferedChannel$receiveCatching$1) cVar;
            int i2 = bufferedChannel$receiveCatching$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatching$1.label = i2 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bufferedChannel, cVar);
            }
        } else {
            bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bufferedChannel, cVar);
        }
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$2 = bufferedChannel$receiveCatching$1;
        Object obj = bufferedChannel$receiveCatching$2.result;
        Object objF = nh.a.f();
        int i3 = bufferedChannel$receiveCatching$2.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            return ((kotlinx.coroutines.channels.a) obj).k();
        }
        kotlin.c.b(obj);
        f<E> fVar2 = (f) i.get(bufferedChannel);
        while (!bufferedChannel.b0()) {
            long andIncrement = e.getAndIncrement(bufferedChannel);
            int i4 = BufferedChannelKt.b;
            long j2 = andIncrement / ((long) i4);
            int i5 = (int) (andIncrement % ((long) i4));
            if (((a0) fVar2).c != j2) {
                f<E> fVarN = bufferedChannel.N(j2, fVar2);
                if (fVarN == null) {
                    continue;
                } else {
                    fVar = fVarN;
                }
            } else {
                fVar = fVar2;
            }
            Object objM0 = bufferedChannel.M0(fVar, i5, andIncrement, null);
            if (objM0 == BufferedChannelKt.r()) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (objM0 != BufferedChannelKt.h()) {
                if (objM0 != BufferedChannelKt.s()) {
                    fVar.b();
                    return kotlinx.coroutines.channels.a.b.c(objM0);
                }
                bufferedChannel$receiveCatching$2.label = 1;
                Object objY0 = bufferedChannel.y0(fVar, i5, andIncrement, bufferedChannel$receiveCatching$2);
                return objY0 == objF ? objF : objY0;
            }
            if (andIncrement < bufferedChannel.U()) {
                fVar.b();
            }
            fVar2 = fVar;
        }
        return kotlinx.coroutines.channels.a.b.a(bufferedChannel.Q());
    }

    public boolean A() {
        return d0(d.get(this));
    }

    public boolean B(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return F(th, true);
    }

    public final void B0(f<E> fVar) {
        l<E, s> lVar = this.b;
        UndeliveredElementException undeliveredElementExceptionC = null;
        Object objB = m.b(null, 1, null);
        loop0: do {
            for (int i2 = BufferedChannelKt.b - 1; -1 < i2; i2--) {
                long j2 = (((a0) fVar).c * ((long) BufferedChannelKt.b)) + ((long) i2);
                while (true) {
                    Object objW = fVar.w(i2);
                    if (objW == BufferedChannelKt.f()) {
                        break loop0;
                    }
                    if (objW != BufferedChannelKt.d) {
                        if (objW != BufferedChannelKt.k() && objW != null) {
                            if (!(objW instanceof o2) && !(objW instanceof ji.n)) {
                                if (objW != BufferedChannelKt.p() && objW != BufferedChannelKt.q()) {
                                    if (objW != BufferedChannelKt.p()) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j2 < S()) {
                                    break loop0;
                                }
                                o2 o2Var = objW instanceof ji.n ? ((ji.n) objW).a : (o2) objW;
                                if (fVar.r(i2, objW, BufferedChannelKt.z())) {
                                    if (lVar != null) {
                                        undeliveredElementExceptionC = OnUndeliveredElementKt.c(lVar, fVar.v(i2), undeliveredElementExceptionC);
                                    }
                                    objB = m.c(objB, o2Var);
                                    fVar.s(i2);
                                    fVar.p();
                                    break;
                                }
                            }
                        } else {
                            if (fVar.r(i2, objW, BufferedChannelKt.z())) {
                                fVar.p();
                                break;
                            }
                        }
                    } else {
                        if (j2 < S()) {
                            break loop0;
                        }
                        if (fVar.r(i2, objW, BufferedChannelKt.z())) {
                            if (lVar != null) {
                                undeliveredElementExceptionC = OnUndeliveredElementKt.c(lVar, fVar.v(i2), undeliveredElementExceptionC);
                            }
                            fVar.s(i2);
                            fVar.p();
                            break;
                        }
                    }
                }
            }
            fVar = (f) fVar.g();
        } while (fVar != null);
        if (objB != null) {
            if (objB instanceof ArrayList) {
                p.e(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
                ArrayList arrayList = (ArrayList) objB;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    D0((o2) arrayList.get(size));
                }
            } else {
                D0((o2) objB);
            }
        }
        if (undeliveredElementExceptionC != null) {
            throw undeliveredElementExceptionC;
        }
    }

    public final f<E> D() {
        Object obj = j.get(this);
        f fVar = (f) h.get(this);
        if (((a0) fVar).c > ((a0) ((f) obj)).c) {
            obj = fVar;
        }
        f fVar2 = (f) i.get(this);
        if (((a0) fVar2).c > ((a0) ((f) obj)).c) {
            obj = fVar2;
        }
        return (f) d.b((e) obj);
    }

    public final void E0(o2 o2Var, boolean z) {
        if (o2Var instanceof b) {
            n<Boolean> nVarA = ((b) o2Var).a();
            Result.a aVar = Result.Companion;
            nVarA.resumeWith(Result.constructor-impl(Boolean.FALSE));
            return;
        }
        if (o2Var instanceof n) {
            mh.c cVar = (mh.c) o2Var;
            Result.a aVar2 = Result.Companion;
            cVar.resumeWith(Result.constructor-impl(kotlin.c.a(z ? R() : T())));
        } else if (o2Var instanceof k) {
            o oVar = ((k) o2Var).a;
            Result.a aVar3 = Result.Companion;
            oVar.resumeWith(Result.constructor-impl(kotlinx.coroutines.channels.a.b(kotlinx.coroutines.channels.a.b.a(Q()))));
        } else if (o2Var instanceof a) {
            ((a) o2Var).j();
        } else {
            if (o2Var instanceof h) {
                ((h) o2Var).f(this, BufferedChannelKt.z());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + o2Var).toString());
        }
    }

    public boolean F(Throwable th, boolean z) {
        if (z) {
            h0();
        }
        boolean zA = androidx.concurrent.futures.a.a(f13k, this, BufferedChannelKt.l(), th);
        if (z) {
            i0();
        } else {
            j0();
        }
        I();
        l0();
        if (zA) {
            Y();
        }
        return zA;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0119 */
    /* JADX WARN: Code duplicated, block: B:63:0x0122 */
    /* JADX WARN: Code duplicated, block: B:64:0x0123 */
    public final Object G0(f<E> fVar, int i2, E e2, long j2, mh.c<? super s> cVar) {
        Object obj;
        Object objY;
        f fVar2;
        o oVarB = hi.q.b(IntrinsicsKt__IntrinsicsJvmKt.d(cVar));
        try {
            int iO0 = O0(fVar, i2, e2, j2, oVarB, false);
            if (iO0 == 0) {
                fVar.b();
                Result.a aVar = Result.Companion;
                obj = Result.constructor-impl(s.a);
            } else {
                if (iO0 != 1) {
                    if (iO0 != 2) {
                        if (iO0 != 4) {
                            if (iO0 != 5) {
                                throw new IllegalStateException("unexpected".toString());
                            }
                            fVar.b();
                            f fVar3 = (f) h.get(this);
                            while (true) {
                                long andIncrement = d.getAndIncrement(this);
                                long j3 = andIncrement & 1152921504606846975L;
                                boolean zD0 = d0(andIncrement);
                                int i3 = BufferedChannelKt.b;
                                long j4 = j3 / ((long) i3);
                                int i4 = (int) (j3 % ((long) i3));
                                if (((a0) fVar3).c != j4) {
                                    f fVarO = O(j4, fVar3);
                                    if (fVarO != null) {
                                        fVar2 = fVarO;
                                    } else if (zD0) {
                                    }
                                } else {
                                    fVar2 = fVar3;
                                }
                                f fVar4 = fVar2;
                                int iO1 = O0(fVar2, i4, e2, j3, oVarB, zD0);
                                if (iO1 == 0) {
                                    fVar4.b();
                                    Result.a aVar2 = Result.Companion;
                                    obj = Result.constructor-impl(s.a);
                                } else if (iO1 == 1) {
                                    Result.a aVar3 = Result.Companion;
                                    obj = Result.constructor-impl(s.a);
                                } else if (iO1 == 2) {
                                    if (!zD0) {
                                        o oVar = oVarB instanceof o2 ? oVarB : null;
                                        if (oVar == null) {
                                            break;
                                        }
                                        u0(oVar, fVar4, i4);
                                        break;
                                    }
                                    fVar4.p();
                                } else {
                                    if (iO1 == 3) {
                                        throw new IllegalStateException("unexpected".toString());
                                    }
                                    if (iO1 != 4) {
                                        if (iO1 == 5) {
                                            fVar4.b();
                                        }
                                        fVar3 = fVar4;
                                    } else if (j3 < S()) {
                                        fVar4.b();
                                    }
                                }
                            }
                        } else if (j2 < S()) {
                            fVar.b();
                        }
                        q0(e2, oVarB);
                        break;
                    } else {
                        u0(oVarB, fVar, i2);
                    }
                    objY = oVarB.y();
                    if (objY == nh.a.f()) {
                        oh.f.c(cVar);
                    }
                    if (objY == nh.a.f()) {
                        return objY;
                    }
                    return s.a;
                }
                Result.a aVar4 = Result.Companion;
                obj = Result.constructor-impl(s.a);
            }
            oVarB.resumeWith(obj);
            objY = oVarB.y();
            if (objY == nh.a.f()) {
                oh.f.c(cVar);
            }
            if (objY == nh.a.f()) {
                return objY;
            }
            return s.a;
        } catch (Throwable th) {
            oVarB.P();
            throw th;
        }
    }

    public final boolean I0(Object obj, E e2) {
        if (obj instanceof h) {
            return ((h) obj).f(this, e2);
        }
        if (obj instanceof k) {
            p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            k kVar = (k) obj;
            o oVar = kVar.a;
            kotlinx.coroutines.channels.a aVarB = kotlinx.coroutines.channels.a.b(kotlinx.coroutines.channels.a.b.c(e2));
            l<E, s> lVar = this.b;
            return BufferedChannelKt.u(oVar, aVarB, lVar != null ? OnUndeliveredElementKt.a(lVar, e2, kVar.a.getContext()) : null);
        }
        if (obj instanceof a) {
            p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(e2);
        }
        if (obj instanceof n) {
            p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            n nVar = (n) obj;
            l<E, s> lVar2 = this.b;
            return BufferedChannelKt.u(nVar, e2, lVar2 != null ? OnUndeliveredElementKt.a(lVar2, e2, nVar.getContext()) : null);
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    public final boolean J0(Object obj, f<E> fVar, int i2) {
        if (obj instanceof n) {
            p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return BufferedChannelKt.C((n) obj, s.a, null, 2, null);
        }
        if (obj instanceof h) {
            p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            TrySelectDetailedResult trySelectDetailedResultW = ((SelectImplementation) obj).w(this, s.a);
            if (trySelectDetailedResultW == TrySelectDetailedResult.REREGISTER) {
                fVar.s(i2);
            }
            return trySelectDetailedResultW == TrySelectDetailedResult.SUCCESSFUL;
        }
        if (obj instanceof b) {
            return BufferedChannelKt.C(((b) obj).a(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public final void K(long j2) {
        UndeliveredElementException undeliveredElementExceptionD;
        f<E> fVar = (f) i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = e;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.a) + j3, P())) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j3, j3 + 1)) {
                int i2 = BufferedChannelKt.b;
                long j4 = j3 / ((long) i2);
                int i3 = (int) (j3 % ((long) i2));
                if (((a0) fVar).c != j4) {
                    f<E> fVarN = N(j4, fVar);
                    if (fVarN == null) {
                        continue;
                    } else {
                        fVar = fVarN;
                    }
                }
                Object objM0 = M0(fVar, i3, j3, null);
                if (objM0 != BufferedChannelKt.h()) {
                    fVar.b();
                    l<E, s> lVar = this.b;
                    if (lVar != null && (undeliveredElementExceptionD = OnUndeliveredElementKt.d(lVar, objM0, null, 2, null)) != null) {
                        throw undeliveredElementExceptionD;
                    }
                } else if (j3 < U()) {
                    fVar.b();
                }
            }
        }
    }

    public final f<E> N(long j2, f<E> fVar) {
        Object objC;
        boolean z;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
        vh.p pVar = (vh.p) BufferedChannelKt.y();
        do {
            objC = d.c(fVar, j2, pVar);
            if (!b0.c(objC)) {
                a0 a0VarB = b0.b(objC);
                while (true) {
                    a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                    z = true;
                    if (a0Var.c >= a0VarB.c) {
                        break;
                    }
                    if (!a0VarB.q()) {
                        z = false;
                        break;
                    }
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, a0Var, a0VarB)) {
                        if (!a0Var.m()) {
                            break;
                        }
                        a0Var.k();
                        break;
                    }
                    if (a0VarB.m()) {
                        a0VarB.k();
                    }
                }
            } else {
                break;
            }
        } while (!z);
        if (b0.c(objC)) {
            I();
            if (((a0) fVar).c * ((long) BufferedChannelKt.b) >= U()) {
                return null;
            }
            fVar.b();
            return null;
        }
        f<E> fVar2 = (f) b0.b(objC);
        if (!f0() && j2 <= P() / ((long) BufferedChannelKt.b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = j;
            while (true) {
                a0 a0Var2 = (a0) atomicReferenceFieldUpdater2.get(this);
                if (a0Var2.c >= ((a0) fVar2).c || !fVar2.q()) {
                    break;
                }
                if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater2, this, a0Var2, fVar2)) {
                    if (!a0Var2.m()) {
                        break;
                    }
                    a0Var2.k();
                    break;
                }
                if (fVar2.m()) {
                    fVar2.k();
                }
            }
        }
        long j3 = ((a0) fVar2).c;
        if (j3 <= j2) {
            return fVar2;
        }
        int i2 = BufferedChannelKt.b;
        Q0(j3 * ((long) i2));
        if (((a0) fVar2).c * ((long) i2) >= U()) {
            return null;
        }
        fVar2.b();
        return null;
    }

    public final f<E> O(long j2, f<E> fVar) {
        Object objC;
        boolean z;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        vh.p pVar = (vh.p) BufferedChannelKt.y();
        do {
            objC = d.c(fVar, j2, pVar);
            if (!b0.c(objC)) {
                a0 a0VarB = b0.b(objC);
                while (true) {
                    a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                    z = true;
                    if (a0Var.c >= a0VarB.c) {
                        break;
                    }
                    if (!a0VarB.q()) {
                        z = false;
                        break;
                    }
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, a0Var, a0VarB)) {
                        if (!a0Var.m()) {
                            break;
                        }
                        a0Var.k();
                        break;
                    }
                    if (a0VarB.m()) {
                        a0VarB.k();
                    }
                }
            } else {
                break;
            }
        } while (!z);
        if (b0.c(objC)) {
            I();
            if (((a0) fVar).c * ((long) BufferedChannelKt.b) >= S()) {
                return null;
            }
            fVar.b();
            return null;
        }
        f<E> fVar2 = (f) b0.b(objC);
        long j3 = ((a0) fVar2).c;
        if (j3 <= j2) {
            return fVar2;
        }
        int i2 = BufferedChannelKt.b;
        R0(j3 * ((long) i2));
        if (((a0) fVar2).c * ((long) i2) >= S()) {
            return null;
        }
        fVar2.b();
        return null;
    }

    public final long P() {
        return f.get(this);
    }

    public final Throwable Q() {
        return (Throwable) f13k.get(this);
    }

    public final void Q0(long j2) {
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = e;
        do {
            j3 = atomicLongFieldUpdater.get(this);
            if (j3 >= j2) {
                return;
            }
        } while (!e.compareAndSet(this, j3, j2));
    }

    public final void R0(long j2) {
        long j3;
        long j4;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        do {
            j3 = atomicLongFieldUpdater.get(this);
            j4 = 1152921504606846975L & j3;
            if (j4 >= j2) {
                return;
            }
        } while (!d.compareAndSet(this, j3, BufferedChannelKt.b(j4, (int) (j3 >> 60))));
    }

    public final long S() {
        return e.get(this);
    }

    public final long U() {
        return d.get(this) & 1152921504606846975L;
    }

    public final boolean V() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            f<E> fVarN = (f) atomicReferenceFieldUpdater.get(this);
            long jS = S();
            if (U() <= jS) {
                return false;
            }
            int i2 = BufferedChannelKt.b;
            long j2 = jS / ((long) i2);
            if (((a0) fVarN).c == j2 || (fVarN = N(j2, fVarN)) != null) {
                fVarN.b();
                if (Z(fVarN, (int) (jS % ((long) i2)), jS)) {
                    return true;
                }
                e.compareAndSet(this, jS, jS + 1);
            } else if (((a0) ((f) atomicReferenceFieldUpdater.get(this))).c < j2) {
                return false;
            }
        }
    }

    public final void W(long j2) {
        if ((g.addAndGet(this, j2) & 4611686018427387904L) != 0) {
            do {
            } while ((g.get(this) & 4611686018427387904L) != 0);
        }
    }

    public final void Y() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, obj, obj == null ? BufferedChannelKt.d() : BufferedChannelKt.e()));
        if (obj == null) {
            return;
        }
        ((l) obj).invoke(Q());
    }

    public final boolean a0(long j2, boolean z) {
        int i2 = (int) (j2 >> 60);
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        if (i2 == 2) {
            H(j2 & 1152921504606846975L);
            if (z && V()) {
                return false;
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException(("unexpected close status: " + i2).toString());
            }
            G(j2 & 1152921504606846975L);
        }
        return true;
    }

    public boolean b0() {
        return c0(d.get(this));
    }

    public final long g0(f<E> fVar) {
        do {
            int i2 = BufferedChannelKt.b;
            while (true) {
                i2--;
                if (-1 < i2) {
                    long j2 = (((a0) fVar).c * ((long) BufferedChannelKt.b)) + ((long) i2);
                    if (j2 >= S()) {
                        while (true) {
                            Object objW = fVar.w(i2);
                            if (objW != null && objW != BufferedChannelKt.k()) {
                                if (objW != BufferedChannelKt.d) {
                                    break;
                                }
                                return j2;
                            }
                            if (fVar.r(i2, objW, BufferedChannelKt.z())) {
                                fVar.p();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            fVar = (f) fVar.g();
        } while (fVar != null);
        return -1L;
    }

    public final void h0() {
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            if (((int) (j2 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, BufferedChannelKt.b(1152921504606846975L & j2, 1)));
    }

    public final void i0() {
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        do {
            j2 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, BufferedChannelKt.b(1152921504606846975L & j2, 3)));
    }

    public c<E> iterator() {
        return new a();
    }

    public final void j0() {
        long j2;
        long jB;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            int i2 = (int) (j2 >> 60);
            if (i2 == 0) {
                jB = BufferedChannelKt.b(j2 & 1152921504606846975L, 2);
            } else if (i2 != 1) {
                return;
            } else {
                jB = BufferedChannelKt.b(j2 & 1152921504606846975L, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, jB));
    }

    public final void k0(long j2, f<E> fVar) {
        boolean z;
        f<E> fVar2;
        f<E> fVar3;
        while (((a0) fVar).c < j2 && (fVar3 = (f) fVar.e()) != null) {
            fVar = fVar3;
        }
        while (true) {
            if (!fVar.h() || (fVar2 = (f) fVar.e()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
                while (true) {
                    a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                    z = true;
                    if (a0Var.c >= ((a0) fVar).c) {
                        break;
                    }
                    if (!fVar.q()) {
                        z = false;
                        break;
                    } else if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, a0Var, fVar)) {
                        if (!a0Var.m()) {
                            break;
                        }
                        a0Var.k();
                        break;
                    } else if (fVar.m()) {
                        fVar.k();
                    }
                }
                if (z) {
                    return;
                }
            } else {
                fVar = fVar2;
            }
        }
    }

    public final void m0(n<? super kotlinx.coroutines.channels.a<? extends E>> nVar) {
        Result.a aVar = Result.Companion;
        nVar.resumeWith(Result.constructor-impl(kotlinx.coroutines.channels.a.b(kotlinx.coroutines.channels.a.b.a(Q()))));
    }

    public final void n0(n<? super E> nVar) {
        Result.a aVar = Result.Companion;
        nVar.resumeWith(Result.constructor-impl(kotlin.c.a(R())));
    }

    public Object o(E e2) {
        f fVar;
        if (H0(d.get(this))) {
            return kotlinx.coroutines.channels.a.b.b();
        }
        Object objJ = BufferedChannelKt.j();
        f fVar2 = (f) h.get(this);
        while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zD0 = d0(andIncrement);
            int i2 = BufferedChannelKt.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (((a0) fVar2).c != j3) {
                f fVarO = O(j3, fVar2);
                if (fVarO != null) {
                    fVar = fVarO;
                } else if (zD0) {
                    break;
                }
            } else {
                fVar = fVar2;
            }
            int iO0 = O0(fVar, i3, e2, j2, objJ, zD0);
            if (iO0 == 0) {
                fVar.b();
            } else if (iO0 != 1) {
                if (iO0 == 2) {
                    if (zD0) {
                        fVar.p();
                        break;
                    }
                    o2 o2Var = objJ instanceof o2 ? (o2) objJ : null;
                    if (o2Var != null) {
                        u0(o2Var, fVar, i3);
                    }
                    fVar.p();
                    return kotlinx.coroutines.channels.a.b.b();
                }
                if (iO0 == 3) {
                    throw new IllegalStateException("unexpected".toString());
                }
                if (iO0 == 4) {
                    if (j2 >= S()) {
                        break;
                    }
                    fVar.b();
                    break;
                }
                if (iO0 == 5) {
                    fVar.b();
                }
                fVar2 = fVar;
            }
            return kotlinx.coroutines.channels.a.b.c(s.a);
        }
        return kotlinx.coroutines.channels.a.b.a(T());
    }

    public final Object p0(E e2, mh.c<? super s> cVar) {
        UndeliveredElementException undeliveredElementExceptionD;
        o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        l<E, s> lVar = this.b;
        if (lVar == null || (undeliveredElementExceptionD = OnUndeliveredElementKt.d(lVar, e2, null, 2, null)) == null) {
            Throwable thT = T();
            Result.a aVar = Result.Companion;
            oVar.resumeWith(Result.constructor-impl(kotlin.c.a(thT)));
        } else {
            ih.d.a(undeliveredElementExceptionD, T());
            Result.a aVar2 = Result.Companion;
            oVar.resumeWith(Result.constructor-impl(kotlin.c.a(undeliveredElementExceptionD)));
        }
        Object objY = oVar.y();
        if (objY == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objY == nh.a.f() ? objY : s.a;
    }

    public final void q0(E e2, n<? super s> nVar) {
        l<E, s> lVar = this.b;
        if (lVar != null) {
            OnUndeliveredElementKt.b(lVar, e2, nVar.getContext());
        }
        Throwable thT = T();
        Result.a aVar = Result.Companion;
        nVar.resumeWith(Result.constructor-impl(kotlin.c.a(thT)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (d.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i3 = 0;
        List listK = jh.s.k(new f[]{i.get(this), h.get(this), j.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK) {
            if (((f) obj) != BufferedChannelKt.n()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((a0) ((f) next)).c;
            do {
                Object next2 = it.next();
                long j3 = ((a0) ((f) next2)).c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        f fVar = (f) next;
        long jS = S();
        long jU = U();
        loop2: while (true) {
            int i4 = BufferedChannelKt.b;
            for (int i5 = i3; i5 < i4; i5++) {
                long j4 = (((a0) fVar).c * ((long) BufferedChannelKt.b)) + ((long) i5);
                if (j4 >= jU && j4 >= jS) {
                    break loop2;
                }
                Object objW = fVar.w(i5);
                Object objV = fVar.v(i5);
                if (objW instanceof n) {
                    string = (j4 >= jS || j4 < jU) ? (j4 >= jU || j4 < jS) ? "cont" : "send" : "receive";
                } else if (objW instanceof h) {
                    string = (j4 >= jS || j4 < jU) ? (j4 >= jU || j4 < jS) ? "select" : "onSend" : "onReceive";
                } else if (objW instanceof k) {
                    string = "receiveCatching";
                } else if (objW instanceof b) {
                    string = "sendBroadcast";
                } else if (objW instanceof ji.n) {
                    string = "EB(" + objW + ')';
                } else if (p.b(objW, BufferedChannelKt.q()) ? true : p.b(objW, BufferedChannelKt.p())) {
                    string = "resuming_sender";
                } else {
                    if (!(objW == null ? true : p.b(objW, BufferedChannelKt.k()) ? true : p.b(objW, BufferedChannelKt.f()) ? true : p.b(objW, BufferedChannelKt.o()) ? true : p.b(objW, BufferedChannelKt.i()) ? true : p.b(objW, BufferedChannelKt.j()) ? true : p.b(objW, BufferedChannelKt.z()))) {
                        string = objW.toString();
                    }
                }
                if (objV != null) {
                    sb.append('(' + string + ',' + objV + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            fVar = (f) fVar.e();
            if (fVar == null) {
                break;
            }
            i3 = 0;
        }
        if (d0.h1(sb) == ',') {
            p.f(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
        }
        sb.append("]");
        return sb.toString();
    }

    public final void u0(o2 o2Var, f<E> fVar, int i2) {
        o2Var.e(fVar, i2 + BufferedChannelKt.b);
    }

    public pi.e<kotlinx.coroutines.channels.a<E>> v() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.INSTANCE;
        p.e(bufferedChannel$onReceiveCatching$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        q qVar = (q) w.d(bufferedChannel$onReceiveCatching$1, 3);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.INSTANCE;
        p.e(bufferedChannel$onReceiveCatching$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new pi.f(this, qVar, (q) w.d(bufferedChannel$onReceiveCatching$2, 3), this.c);
    }

    public Object x() {
        f fVar;
        long j2 = e.get(this);
        long j3 = d.get(this);
        if (c0(j3)) {
            return kotlinx.coroutines.channels.a.b.a(Q());
        }
        if (j2 >= (j3 & 1152921504606846975L)) {
            return kotlinx.coroutines.channels.a.b.b();
        }
        Object objI = BufferedChannelKt.i();
        f fVar2 = (f) i.get(this);
        while (!b0()) {
            long andIncrement = e.getAndIncrement(this);
            int i2 = BufferedChannelKt.b;
            long j4 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (((a0) fVar2).c != j4) {
                f fVarN = N(j4, fVar2);
                if (fVarN == null) {
                    continue;
                } else {
                    fVar = fVarN;
                }
            } else {
                fVar = fVar2;
            }
            Object objM0 = M0(fVar, i3, andIncrement, objI);
            if (objM0 == BufferedChannelKt.r()) {
                o2 o2Var = objI instanceof o2 ? (o2) objI : null;
                if (o2Var != null) {
                    t0(o2Var, fVar, i3);
                }
                S0(andIncrement);
                fVar.p();
                return kotlinx.coroutines.channels.a.b.b();
            }
            if (objM0 != BufferedChannelKt.h()) {
                if (objM0 == BufferedChannelKt.s()) {
                    throw new IllegalStateException("unexpected".toString());
                }
                fVar.b();
                return kotlinx.coroutines.channels.a.b.c(objM0);
            }
            if (andIncrement < U()) {
                fVar.b();
            }
            fVar2 = fVar;
        }
        return kotlinx.coroutines.channels.a.b.a(Q());
    }

    public void y(l<? super Throwable, s> lVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14l;
        if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, null, lVar)) {
            return;
        }
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != BufferedChannelKt.d()) {
                if (obj == BufferedChannelKt.e()) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!androidx.concurrent.futures.a.a(f14l, this, BufferedChannelKt.d(), BufferedChannelKt.e()));
        lVar.invoke(Q());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object y0(f<E> fVar, int i2, long j2, mh.c<? super kotlinx.coroutines.channels.a<? extends E>> cVar) {
        BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 bufferedChannel$receiveCatchingOnNoWaiterSuspend$1;
        kotlinx.coroutines.channels.a aVarB;
        if (cVar instanceof BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = (BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) cVar;
            int i3 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = i3 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, cVar);
            }
        } else {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, cVar);
        }
        Object objY = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.result;
        Object objF = nh.a.f();
        int i4 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
        if (i4 == 0) {
            kotlin.c.b(objY);
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$0 = this;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$1 = fVar;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.I$0 = i2;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.J$0 = j2;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = 1;
            o oVarB = hi.q.b(IntrinsicsKt__IntrinsicsJvmKt.d(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1));
            try {
                p.e(oVarB, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel.receiveCatchingOnNoWaiterSuspend_GKJJFZk$lambda$35>>");
                k kVar = new k(oVarB);
                Object objM0 = M0(fVar, i2, j2, kVar);
                if (objM0 != BufferedChannelKt.r()) {
                    l lVarA = null;
                    if (objM0 == BufferedChannelKt.h()) {
                        if (j2 < U()) {
                            fVar.b();
                        }
                        f fVar2 = (f) i.get(this);
                        while (true) {
                            if (b0()) {
                                m0(oVarB);
                                break;
                            }
                            long andIncrement = e.getAndIncrement(this);
                            int i5 = BufferedChannelKt.b;
                            long j3 = andIncrement / ((long) i5);
                            int i6 = (int) (andIncrement % ((long) i5));
                            if (((a0) fVar2).c != j3) {
                                f fVarN = N(j3, fVar2);
                                if (fVarN != null) {
                                    fVar2 = fVarN;
                                }
                            }
                            Object objM1 = M0(fVar2, i6, andIncrement, kVar);
                            if (objM1 == BufferedChannelKt.r()) {
                                t0(kVar, fVar2, i6);
                                break;
                            }
                            if (objM1 == BufferedChannelKt.h()) {
                                if (andIncrement < U()) {
                                    fVar2.b();
                                }
                            } else {
                                if (objM1 == BufferedChannelKt.s()) {
                                    throw new IllegalStateException("unexpected".toString());
                                }
                                fVar2.b();
                                aVarB = kotlinx.coroutines.channels.a.b(kotlinx.coroutines.channels.a.b.c(objM1));
                                l<E, s> lVar = this.b;
                                if (lVar != null) {
                                    lVarA = OnUndeliveredElementKt.a(lVar, objM1, oVarB.getContext());
                                }
                            }
                        }
                    } else {
                        fVar.b();
                        aVarB = kotlinx.coroutines.channels.a.b(kotlinx.coroutines.channels.a.b.c(objM0));
                        l<E, s> lVar2 = this.b;
                        if (lVar2 != null) {
                            lVarA = OnUndeliveredElementKt.a(lVar2, objM0, oVarB.getContext());
                        }
                    }
                    oVarB.K(aVarB, lVarA);
                    break;
                }
                t0(kVar, fVar, i2);
                objY = oVarB.y();
                if (objY == nh.a.f()) {
                    oh.f.c(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1);
                }
                if (objY == objF) {
                    return objF;
                }
            } catch (Throwable th) {
                oVarB.P();
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(objY);
        }
        return ((kotlinx.coroutines.channels.a) objY).k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [vh.l<? super E, ih.s>, vh.l<E, ih.s>] */
    public BufferedChannel(int i2, l<? super E, s> lVar) {
        boolean z;
        q qVar;
        this.a = i2;
        this.b = lVar;
        if (i2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.bufferEnd = BufferedChannelKt.t(i2);
            this.completedExpandBuffersAndPauseFlag = P();
            f fVar = new f(0L, null, this, 3);
            this.sendSegment = fVar;
            this.receiveSegment = fVar;
            if (f0()) {
                fVar = BufferedChannelKt.n();
                p.e(fVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
            }
            this.bufferEndSegment = fVar;
            if (lVar != 0) {
                qVar = new q<h<?>, Object, Object, l<? super Throwable, ? extends s>>(this) { // from class: kotlinx.coroutines.channels.BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1
                    public final /* synthetic */ BufferedChannel<E> this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                        this.this$0 = this;
                    }

                    public final l<Throwable, s> invoke(final h<?> hVar, Object obj, final Object obj2) {
                        final BufferedChannel<E> bufferedChannel = this.this$0;
                        return new l<Throwable, s>() { // from class: kotlinx.coroutines.channels.BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                invoke((Throwable) obj3);
                                return s.a;
                            }

                            public final void invoke(Throwable th) {
                                if (obj2 != BufferedChannelKt.z()) {
                                    OnUndeliveredElementKt.b(bufferedChannel.b, obj2, hVar.getContext());
                                }
                            }
                        };
                    }
                };
            } else {
                qVar = null;
            }
            this.c = qVar;
            this._closeCause = BufferedChannelKt.l();
            return;
        }
        throw new IllegalArgumentException(("Invalid channel capacity: " + i2 + ", should be >=0").toString());
    }

    public static /* synthetic */ <E> Object F0(BufferedChannel<E> bufferedChannel, E e2, mh.c<? super s> cVar) {
        f<E> fVar = (f) h.get(bufferedChannel);
        while (true) {
            long andIncrement = d.getAndIncrement(bufferedChannel);
            long j2 = 1152921504606846975L & andIncrement;
            boolean zD0 = bufferedChannel.d0(andIncrement);
            int i2 = BufferedChannelKt.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (((a0) fVar).c != j3) {
                f<E> fVarO = bufferedChannel.O(j3, fVar);
                if (fVarO == null) {
                    if (zD0) {
                        Object objP0 = bufferedChannel.p0(e2, cVar);
                        if (objP0 != nh.a.f()) {
                            break;
                        }
                        return objP0;
                    }
                } else {
                    fVar = fVarO;
                }
            }
            int iO0 = bufferedChannel.O0(fVar, i3, e2, j2, null, zD0);
            if (iO0 != 0) {
                if (iO0 != 1) {
                    if (iO0 != 2) {
                        if (iO0 != 3) {
                            if (iO0 != 4) {
                                if (iO0 == 5) {
                                    fVar.b();
                                }
                            } else {
                                if (j2 < bufferedChannel.S()) {
                                    fVar.b();
                                }
                                Object objP1 = bufferedChannel.p0(e2, cVar);
                                if (objP1 != nh.a.f()) {
                                    break;
                                }
                                return objP1;
                            }
                        } else {
                            Object objG0 = bufferedChannel.G0(fVar, i3, e2, j2, cVar);
                            if (objG0 != nh.a.f()) {
                                break;
                            }
                            return objG0;
                        }
                    } else {
                        if (!zD0) {
                            break;
                        }
                        fVar.p();
                        Object objP2 = bufferedChannel.p0(e2, cVar);
                        if (objP2 != nh.a.f()) {
                            break;
                        }
                        return objP2;
                    }
                } else {
                    break;
                }
            } else {
                fVar.b();
                break;
            }
        }
        return s.a;
    }

    public static /* synthetic */ <E> Object w0(BufferedChannel<E> bufferedChannel, mh.c<? super E> cVar) throws Throwable {
        f<E> fVar = (f) i.get(bufferedChannel);
        while (!bufferedChannel.b0()) {
            long andIncrement = e.getAndIncrement(bufferedChannel);
            int i2 = BufferedChannelKt.b;
            long j2 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (((a0) fVar).c != j2) {
                f<E> fVarN = bufferedChannel.N(j2, fVar);
                if (fVarN == null) {
                    continue;
                } else {
                    fVar = fVarN;
                }
            }
            Object objM0 = bufferedChannel.M0(fVar, i3, andIncrement, null);
            if (objM0 != BufferedChannelKt.r()) {
                if (objM0 == BufferedChannelKt.h()) {
                    if (andIncrement < bufferedChannel.U()) {
                        fVar.b();
                    }
                } else {
                    if (objM0 == BufferedChannelKt.s()) {
                        return bufferedChannel.z0(fVar, i3, andIncrement, cVar);
                    }
                    fVar.b();
                    return objM0;
                }
            } else {
                throw new IllegalStateException("unexpected".toString());
            }
        }
        throw c0.a(bufferedChannel.R());
    }

    public final void A0(h<?> hVar, Object obj) {
        o2 o2Var;
        f fVar = (f) i.get(this);
        while (!b0()) {
            long andIncrement = e.getAndIncrement(this);
            int i2 = BufferedChannelKt.b;
            long j2 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (((a0) fVar).c != j2) {
                f fVarN = N(j2, fVar);
                if (fVarN == null) {
                    continue;
                } else {
                    fVar = fVarN;
                }
            }
            Object objM0 = M0(fVar, i3, andIncrement, hVar);
            if (objM0 == BufferedChannelKt.r()) {
                if (hVar instanceof o2) {
                    o2Var = (o2) hVar;
                } else {
                    o2Var = null;
                }
                if (o2Var != null) {
                    t0(o2Var, fVar, i3);
                    return;
                }
                return;
            }
            if (objM0 == BufferedChannelKt.h()) {
                if (andIncrement < U()) {
                    fVar.b();
                }
            } else {
                if (objM0 != BufferedChannelKt.s()) {
                    fVar.b();
                    hVar.d(objM0);
                    return;
                }
                throw new IllegalStateException("unexpected".toString());
            }
        }
        o0(hVar);
    }

    public final void G(long j2) {
        B0(H(j2));
    }

    public final f<E> H(long j2) {
        f<E> fVarD = D();
        if (e0()) {
            long jG0 = g0(fVarD);
            if (jG0 != -1) {
                K(jG0);
            }
        }
        C(fVarD, j2);
        return fVarD;
    }

    public final boolean H0(long j2) {
        if (d0(j2)) {
            return false;
        }
        return !z(j2 & 1152921504606846975L);
    }

    public final void I() {
        A();
    }

    public final boolean K0(f<E> fVar, int i2, long j2) {
        Object objW = fVar.w(i2);
        if ((objW instanceof o2) && j2 >= e.get(this) && fVar.r(i2, objW, BufferedChannelKt.p())) {
            if (J0(objW, fVar, i2)) {
                fVar.A(i2, BufferedChannelKt.d);
                return true;
            }
            fVar.A(i2, BufferedChannelKt.j());
            fVar.x(i2, false);
            return false;
        }
        return L0(fVar, i2, j2);
    }

    public final void L() {
        if (f0()) {
            return;
        }
        f<E> fVar = (f) j.get(this);
        while (true) {
            long andIncrement = f.getAndIncrement(this);
            int i2 = BufferedChannelKt.b;
            long j2 = andIncrement / ((long) i2);
            if (U() <= andIncrement) {
                if (((a0) fVar).c < j2 && fVar.e() != null) {
                    k0(j2, fVar);
                }
                X(this, 0L, 1, null);
                return;
            }
            if (((a0) fVar).c != j2) {
                f<E> fVarM = M(j2, fVar, andIncrement);
                if (fVarM == null) {
                    continue;
                } else {
                    fVar = fVarM;
                }
            }
            if (K0(fVar, (int) (andIncrement % ((long) i2)), andIncrement)) {
                X(this, 0L, 1, null);
                return;
            }
            X(this, 0L, 1, null);
        }
    }

    public final boolean L0(f<E> fVar, int i2, long j2) {
        while (true) {
            Object objW = fVar.w(i2);
            if (objW instanceof o2) {
                if (j2 < e.get(this)) {
                    if (fVar.r(i2, objW, new ji.n((o2) objW))) {
                        return true;
                    }
                } else if (fVar.r(i2, objW, BufferedChannelKt.p())) {
                    if (J0(objW, fVar, i2)) {
                        fVar.A(i2, BufferedChannelKt.d);
                        return true;
                    }
                    fVar.A(i2, BufferedChannelKt.j());
                    fVar.x(i2, false);
                    return false;
                }
            } else {
                if (objW == BufferedChannelKt.j()) {
                    return false;
                }
                if (objW == null) {
                    if (fVar.r(i2, objW, BufferedChannelKt.k())) {
                        return true;
                    }
                } else {
                    if (objW == BufferedChannelKt.d || objW == BufferedChannelKt.o() || objW == BufferedChannelKt.f() || objW == BufferedChannelKt.i() || objW == BufferedChannelKt.z()) {
                        return true;
                    }
                    if (objW != BufferedChannelKt.q()) {
                        throw new IllegalStateException(("Unexpected cell state: " + objW).toString());
                    }
                }
            }
        }
    }

    public final Object M0(f<E> fVar, int i2, long j2, Object obj) {
        Object objW = fVar.w(i2);
        if (objW == null) {
            if (j2 >= (d.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return BufferedChannelKt.s();
                }
                if (fVar.r(i2, objW, obj)) {
                    L();
                    return BufferedChannelKt.r();
                }
            }
        } else if (objW == BufferedChannelKt.d && fVar.r(i2, objW, BufferedChannelKt.f())) {
            L();
            return fVar.y(i2);
        }
        return N0(fVar, i2, j2, obj);
    }

    public final Object N0(f<E> fVar, int i2, long j2, Object obj) {
        while (true) {
            Object objW = fVar.w(i2);
            if (objW != null && objW != BufferedChannelKt.k()) {
                if (objW == BufferedChannelKt.d) {
                    if (fVar.r(i2, objW, BufferedChannelKt.f())) {
                        L();
                        return fVar.y(i2);
                    }
                } else {
                    if (objW == BufferedChannelKt.j()) {
                        return BufferedChannelKt.h();
                    }
                    if (objW == BufferedChannelKt.o()) {
                        return BufferedChannelKt.h();
                    }
                    if (objW == BufferedChannelKt.z()) {
                        L();
                        return BufferedChannelKt.h();
                    }
                    if (objW != BufferedChannelKt.p() && fVar.r(i2, objW, BufferedChannelKt.q())) {
                        boolean z = objW instanceof ji.n;
                        if (z) {
                            objW = ((ji.n) objW).a;
                        }
                        if (J0(objW, fVar, i2)) {
                            fVar.A(i2, BufferedChannelKt.f());
                            L();
                            return fVar.y(i2);
                        }
                        fVar.A(i2, BufferedChannelKt.j());
                        fVar.x(i2, false);
                        if (z) {
                            L();
                        }
                        return BufferedChannelKt.h();
                    }
                }
            } else if (j2 < (d.get(this) & 1152921504606846975L)) {
                if (fVar.r(i2, objW, BufferedChannelKt.o())) {
                    L();
                    return BufferedChannelKt.h();
                }
            } else {
                if (obj == null) {
                    return BufferedChannelKt.s();
                }
                if (fVar.r(i2, objW, obj)) {
                    L();
                    return BufferedChannelKt.r();
                }
            }
        }
    }

    public final int O0(f<E> fVar, int i2, E e2, long j2, Object obj, boolean z) {
        fVar.B(i2, e2);
        if (z) {
            return P0(fVar, i2, e2, j2, obj, z);
        }
        Object objW = fVar.w(i2);
        if (objW == null) {
            if (z(j2)) {
                if (fVar.r(i2, null, BufferedChannelKt.d)) {
                    return 1;
                }
            } else {
                if (obj == null) {
                    return 3;
                }
                if (fVar.r(i2, null, obj)) {
                    return 2;
                }
            }
        } else if (objW instanceof o2) {
            fVar.s(i2);
            if (I0(objW, e2)) {
                fVar.A(i2, BufferedChannelKt.f());
                r0();
                return 0;
            }
            if (fVar.t(i2, BufferedChannelKt.i()) != BufferedChannelKt.i()) {
                fVar.x(i2, true);
            }
            return 5;
        }
        return P0(fVar, i2, e2, j2, obj, z);
    }

    public final int P0(f<E> fVar, int i2, E e2, long j2, Object obj, boolean z) {
        while (true) {
            Object objW = fVar.w(i2);
            if (objW == null) {
                if (z(j2) && !z) {
                    if (fVar.r(i2, null, BufferedChannelKt.d)) {
                        return 1;
                    }
                } else if (z) {
                    if (fVar.r(i2, null, BufferedChannelKt.j())) {
                        fVar.x(i2, false);
                        return 4;
                    }
                } else {
                    if (obj == null) {
                        return 3;
                    }
                    if (fVar.r(i2, null, obj)) {
                        return 2;
                    }
                }
            } else if (objW == BufferedChannelKt.k()) {
                if (fVar.r(i2, objW, BufferedChannelKt.d)) {
                    return 1;
                }
            } else {
                if (objW == BufferedChannelKt.i()) {
                    fVar.s(i2);
                    return 5;
                }
                if (objW == BufferedChannelKt.o()) {
                    fVar.s(i2);
                    return 5;
                }
                if (objW == BufferedChannelKt.z()) {
                    fVar.s(i2);
                    I();
                    return 4;
                }
                fVar.s(i2);
                if (objW instanceof ji.n) {
                    objW = ((ji.n) objW).a;
                }
                if (I0(objW, e2)) {
                    fVar.A(i2, BufferedChannelKt.f());
                    r0();
                    return 0;
                }
                if (fVar.t(i2, BufferedChannelKt.i()) != BufferedChannelKt.i()) {
                    fVar.x(i2, true);
                }
                return 5;
            }
        }
    }

    public final Throwable R() {
        Throwable thQ = Q();
        if (thQ == null) {
            return new ClosedReceiveChannelException("Channel was closed");
        }
        return thQ;
    }

    public final void S0(long j2) {
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        boolean z;
        long j4;
        if (f0()) {
            return;
        }
        while (P() <= j2) {
        }
        int iG = BufferedChannelKt.g();
        for (int i2 = 0; i2 < iG; i2++) {
            long jP = P();
            if (jP == (4611686018427387903L & g.get(this)) && jP == P()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = g;
        do {
            j3 = atomicLongFieldUpdater2.get(this);
        } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, BufferedChannelKt.a(j3 & 4611686018427387903L, true)));
        while (true) {
            long jP2 = P();
            atomicLongFieldUpdater = g;
            long j6 = atomicLongFieldUpdater.get(this);
            long j8 = j6 & 4611686018427387903L;
            if ((4611686018427387904L & j6) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (jP2 == j8 && jP2 == P()) {
                break;
            } else if (!z) {
                atomicLongFieldUpdater.compareAndSet(this, j6, BufferedChannelKt.a(j8, true));
            }
        }
        do {
            j4 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j4, BufferedChannelKt.a(j4 & 4611686018427387903L, false)));
    }

    public final Throwable T() {
        Throwable thQ = Q();
        if (thQ == null) {
            return new ClosedSendChannelException("Channel was closed");
        }
        return thQ;
    }

    public final boolean Z(f<E> fVar, int i2, long j2) {
        Object objW;
        do {
            objW = fVar.w(i2);
            if (objW != null && objW != BufferedChannelKt.k()) {
                if (objW == BufferedChannelKt.d) {
                    return true;
                }
                if (objW == BufferedChannelKt.j() || objW == BufferedChannelKt.z() || objW == BufferedChannelKt.f() || objW == BufferedChannelKt.o()) {
                    return false;
                }
                if (objW == BufferedChannelKt.p()) {
                    return true;
                }
                if (objW == BufferedChannelKt.q() || j2 != S()) {
                    return false;
                }
                return true;
            }
        } while (!fVar.r(i2, objW, BufferedChannelKt.o()));
        L();
        return false;
    }

    public final void a(CancellationException cancellationException) {
        B(cancellationException);
    }

    public final boolean f0() {
        long jP = P();
        if (jP != 0 && jP != Long.MAX_VALUE) {
            return false;
        }
        return true;
    }

    public final void o0(h<?> hVar) {
        hVar.d(BufferedChannelKt.z());
    }

    public final void t0(o2 o2Var, f<E> fVar, int i2) {
        s0();
        o2Var.e(fVar, i2);
    }

    public final Object v0(Object obj, Object obj2) {
        Object objC;
        if (obj2 == BufferedChannelKt.z()) {
            objC = kotlinx.coroutines.channels.a.b.a(Q());
        } else {
            objC = kotlinx.coroutines.channels.a.b.c(obj2);
        }
        return kotlinx.coroutines.channels.a.b(objC);
    }

    public final boolean z(long j2) {
        if (j2 >= P() && j2 >= S() + ((long) this.a)) {
            return false;
        }
        return true;
    }

    public final Object z0(f<E> fVar, int i2, long j2, mh.c<? super E> cVar) {
        o oVarB = hi.q.b(IntrinsicsKt__IntrinsicsJvmKt.d(cVar));
        try {
            Object objM0 = M0(fVar, i2, j2, oVarB);
            if (objM0 == BufferedChannelKt.r()) {
                t0(oVarB, fVar, i2);
            } else {
                l lVarA = null;
                lVarA = null;
                o oVar = null;
                if (objM0 == BufferedChannelKt.h()) {
                    if (j2 < U()) {
                        fVar.b();
                    }
                    f fVar2 = (f) i.get(this);
                    while (true) {
                        if (b0()) {
                            n0(oVarB);
                            break;
                        }
                        long andIncrement = e.getAndIncrement(this);
                        int i3 = BufferedChannelKt.b;
                        long j3 = andIncrement / ((long) i3);
                        int i4 = (int) (andIncrement % ((long) i3));
                        if (((a0) fVar2).c != j3) {
                            f fVarN = N(j3, fVar2);
                            if (fVarN != null) {
                                fVar2 = fVarN;
                            }
                        }
                        objM0 = M0(fVar2, i4, andIncrement, oVarB);
                        if (objM0 == BufferedChannelKt.r()) {
                            if (oVarB instanceof o2) {
                                oVar = oVarB;
                            }
                            if (oVar == null) {
                                break;
                            }
                            t0(oVar, fVar2, i4);
                            break;
                        }
                        if (objM0 == BufferedChannelKt.h()) {
                            if (andIncrement < U()) {
                                fVar2.b();
                            }
                        } else if (objM0 != BufferedChannelKt.s()) {
                            fVar2.b();
                            l<E, s> lVar = this.b;
                            if (lVar != null) {
                                lVarA = OnUndeliveredElementKt.a(lVar, objM0, oVarB.getContext());
                            }
                        } else {
                            throw new IllegalStateException("unexpected".toString());
                        }
                    }
                } else {
                    fVar.b();
                    l<E, s> lVar2 = this.b;
                    if (lVar2 != null) {
                        lVarA = OnUndeliveredElementKt.a(lVar2, objM0, oVarB.getContext());
                    }
                }
                oVarB.K(objM0, lVarA);
                break;
            }
            Object objY = oVarB.y();
            if (objY == nh.a.f()) {
                oh.f.c(cVar);
            }
            return objY;
        } catch (Throwable th) {
            oVarB.P();
            throw th;
        }
    }
}
