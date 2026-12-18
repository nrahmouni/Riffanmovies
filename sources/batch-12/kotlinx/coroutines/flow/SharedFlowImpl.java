package kotlinx.coroutines.flow;

import hi.m1;
import hi.o;
import hi.p1;
import hi.q;
import hi.w0;
import ih.s;
import java.util.Arrays;
import ki.g;
import ki.m;
import ki.n;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.channels.BufferOverflow;
import li.i;
import mh.c;
import mi.d0;
import oh.d;
import oh.f;
import wh.p;

/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class SharedFlowImpl<T> extends li.a<n> implements g<T>, ki.b, i<T> {
    public final int e;
    public final int f;
    public final BufferOverflow g;
    public Object[] h;
    public long i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f9j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10k;
    public int l;

    /* JADX INFO: compiled from: SharedFlow.kt */
    public static final class a implements w0 {
        public final SharedFlowImpl<?> a;
        public long b;
        public final Object c;
        public final c<s> d;

        public void dispose() {
            this.a.y(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(SharedFlowImpl<?> sharedFlowImpl, long j2, Object obj, c<? super s> cVar) {
            this.a = sharedFlowImpl;
            this.b = j2;
            this.c = obj;
            this.d = cVar;
        }
    }

    /* JADX INFO: compiled from: SharedFlow.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            try {
                iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.SharedFlowImpl$collect$1, reason: invalid class name */
    /* JADX INFO: compiled from: SharedFlow.kt */
    @d(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", l = {372, 379, 382}, m = "collect$suspendImpl")
    public static final class AnonymousClass1<T> extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ SharedFlowImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SharedFlowImpl<T> sharedFlowImpl, c<? super AnonymousClass1> cVar) {
            super(cVar);
            this.this$0 = sharedFlowImpl;
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedFlowImpl.A(this.this$0, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [mh.c<ih.s>[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final c<s>[] I(c<s>[] cVarArr) {
        li.c[] cVarArrG;
        n nVar;
        c<? super s> cVar;
        int length = cVarArr.length;
        if (li.a.f(this) != 0 && (cVarArrG = li.a.g(this)) != null) {
            int i = 0;
            int length2 = cVarArrG.length;
            cVarArr = cVarArr;
            while (i < length2) {
                li.c cVar2 = cVarArrG[i];
                if (cVar2 != null && (cVar = (nVar = (n) cVar2).b) != null && T(nVar) >= 0) {
                    int length3 = cVarArr.length;
                    cVarArr = cVarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) cVarArr, Math.max(2, cVarArr.length * 2));
                        p.f(objArrCopyOf, "copyOf(this, newSize)");
                        cVarArr = objArrCopyOf;
                    }
                    ((c[]) cVarArr)[length] = cVar;
                    nVar.b = null;
                    length++;
                }
                i++;
                cVarArr = cVarArr;
            }
        }
        return (c[]) cVarArr;
    }

    public final Object[] Q(Object[] objArr, int i, int i2) {
        if (!(i2 > 0)) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i2];
        this.h = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jK = K();
        for (int i3 = 0; i3 < i; i3++) {
            long j2 = ((long) i3) + jK;
            m.g(objArr2, j2, m.f(objArr, j2));
        }
        return objArr2;
    }

    @Override // ki.g
    public void b() {
        synchronized (this) {
            V(J(), this.f9j, J(), N());
            s sVar = s.a;
        }
    }

    @Override // ki.l
    public Object collect(ki.c<? super T> cVar, c<?> cVar2) {
        return A(this, cVar, cVar2);
    }

    @Override // ki.g
    public Object emit(T t, c<? super s> cVar) {
        return F(this, t, cVar);
    }

    public final void y(a aVar) {
        synchronized (this) {
            if (aVar.b < K()) {
                return;
            }
            Object[] objArr = this.h;
            p.d(objArr);
            if (m.f(objArr, aVar.b) != aVar) {
                return;
            }
            m.g(objArr, aVar.b, m.a);
            z();
            s sVar = s.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Object, ki.c] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, ki.c<? super T>] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2, types: [li.c] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, ki.n] */
    /* JADX WARN: Type inference failed for: r9v9, types: [ki.n] */
    public static /* synthetic */ <T> Object A(SharedFlowImpl<T> sharedFlowImpl, ki.c<? super T> cVar, c<?> cVar2) throws Throwable {
        AnonymousClass1 anonymousClass1;
        SharedFlowImpl<T> sharedFlowImpl2;
        Throwable th;
        ?? r10;
        ?? r9;
        m1 m1Var;
        ?? r11;
        m1 m1Var2;
        ki.c cVar3;
        if (cVar2 instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar2;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(sharedFlowImpl, cVar2);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(sharedFlowImpl, cVar2);
        }
        Object obj = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        m1Var2 = (m1) anonymousClass1.L$3;
                        n nVar = (n) anonymousClass1.L$2;
                        cVar3 = (ki.c) anonymousClass1.L$1;
                        sharedFlowImpl2 = (SharedFlowImpl) anonymousClass1.L$0;
                        cVar = nVar;
                    } else {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        m1Var2 = (m1) anonymousClass1.L$3;
                        boolean z = (ki.c<? super T>) ((n) anonymousClass1.L$2);
                        cVar3 = (ki.c) anonymousClass1.L$1;
                        sharedFlowImpl2 = (SharedFlowImpl) anonymousClass1.L$0;
                        cVar = z;
                    }
                    try {
                        kotlin.c.b(obj);
                        r11 = cVar3;
                        m1Var = m1Var2;
                        sharedFlowImpl = sharedFlowImpl2;
                        cVar = cVar;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    cVar = (n) anonymousClass1.L$2;
                    ki.c cVar4 = (ki.c) anonymousClass1.L$1;
                    SharedFlowImpl<T> sharedFlowImpl3 = (SharedFlowImpl) anonymousClass1.L$0;
                    try {
                        kotlin.c.b(obj);
                        r10 = cVar4;
                        sharedFlowImpl = sharedFlowImpl3;
                        r9 = cVar;
                        m1Var = (m1) anonymousClass1.getContext().get(m1.X7);
                        cVar = r9;
                        r11 = r10;
                    } catch (Throwable th3) {
                        th = th3;
                        sharedFlowImpl2 = sharedFlowImpl3;
                    }
                }
                sharedFlowImpl2.k(cVar);
                throw th;
            }
            kotlin.c.b(obj);
            n nVar2 = (n) sharedFlowImpl.h();
            try {
                if (cVar instanceof SubscribedFlowCollector) {
                    anonymousClass1.L$0 = sharedFlowImpl;
                    anonymousClass1.L$1 = cVar;
                    anonymousClass1.L$2 = nVar2;
                    anonymousClass1.label = 1;
                    if (((SubscribedFlowCollector) cVar).d(anonymousClass1) == objF) {
                        return objF;
                    }
                }
                r10 = cVar;
                r9 = nVar2;
                m1Var = (m1) anonymousClass1.getContext().get(m1.X7);
                cVar = r9;
                r11 = r10;
            } catch (Throwable th4) {
                sharedFlowImpl2 = sharedFlowImpl;
                th = th4;
                cVar = nVar2;
            }
            while (true) {
                Object objU = sharedFlowImpl.U((n) cVar);
                if (objU == m.a) {
                    anonymousClass1.L$0 = sharedFlowImpl;
                    anonymousClass1.L$1 = r11;
                    anonymousClass1.L$2 = (Object) cVar;
                    anonymousClass1.L$3 = m1Var;
                    anonymousClass1.label = 2;
                    if (sharedFlowImpl.x((n) cVar, anonymousClass1) == objF) {
                        return objF;
                    }
                } else {
                    if (m1Var != null) {
                        p1.g(m1Var);
                    }
                    anonymousClass1.L$0 = sharedFlowImpl;
                    anonymousClass1.L$1 = r11;
                    anonymousClass1.L$2 = (Object) cVar;
                    anonymousClass1.L$3 = m1Var;
                    anonymousClass1.label = 3;
                    if (r11.emit(objU, anonymousClass1) == objF) {
                        return objF;
                    }
                }
            }
        } catch (Throwable th5) {
            sharedFlowImpl2 = sharedFlowImpl;
            th = th5;
        }
    }

    /* JADX INFO: renamed from: C, reason: from bridge method before code generation */
    public n i() {
        return new n();
    }

    /* JADX INFO: renamed from: D, reason: from bridge method before code generation */
    public n[] j(int i) {
        return new n[i];
    }

    public final void E() {
        Object[] objArr = this.h;
        p.d(objArr);
        m.g(objArr, K(), null);
        this.f10k--;
        long jK = K() + 1;
        if (this.i < jK) {
            this.i = jK;
        }
        if (this.f9j < jK) {
            B(jK);
        }
    }

    public final Object G(T t, c<? super s> cVar) {
        c[] cVarArrI;
        a aVar;
        o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        c[] cVarArrI2 = li.b.a;
        synchronized (this) {
            if (R(t)) {
                Result.a aVar2 = Result.Companion;
                oVar.resumeWith(Result.constructor-impl(s.a));
                cVarArrI = I(cVarArrI2);
                aVar = null;
            } else {
                a aVar3 = new a(this, ((long) P()) + K(), t, oVar);
                H(aVar3);
                this.l++;
                if (this.f == 0) {
                    cVarArrI2 = I(cVarArrI2);
                }
                cVarArrI = cVarArrI2;
                aVar = aVar3;
            }
        }
        if (aVar != null) {
            q.a(oVar, aVar);
        }
        for (c cVar2 : cVarArrI) {
            if (cVar2 != null) {
                Result.a aVar4 = Result.Companion;
                cVar2.resumeWith(Result.constructor-impl(s.a));
            }
        }
        Object objY = oVar.y();
        if (objY == nh.a.f()) {
            f.c(cVar);
        }
        return objY == nh.a.f() ? objY : s.a;
    }

    public final long K() {
        return Math.min(this.f9j, this.i);
    }

    public final T L() {
        Object[] objArr = this.h;
        p.d(objArr);
        return (T) m.f(objArr, (this.i + ((long) O())) - 1);
    }

    public final Object M(long j2) {
        Object[] objArr = this.h;
        p.d(objArr);
        Object objF = m.f(objArr, j2);
        return objF instanceof a ? ((a) objF).c : objF;
    }

    public final int P() {
        return this.f10k + this.l;
    }

    public final boolean S(T t) {
        if (this.e == 0) {
            return true;
        }
        H(t);
        int i = this.f10k + 1;
        this.f10k = i;
        if (i > this.e) {
            E();
        }
        this.f9j = K() + ((long) this.f10k);
        return true;
    }

    public final long T(n nVar) {
        long j2 = nVar.a;
        if (j2 < J()) {
            return j2;
        }
        if (this.f <= 0 && j2 <= K() && this.l != 0) {
            return j2;
        }
        return -1L;
    }

    public final Object U(n nVar) {
        Object obj;
        c<s>[] cVarArrW = li.b.a;
        synchronized (this) {
            long jT = T(nVar);
            if (jT < 0) {
                obj = m.a;
            } else {
                long j2 = nVar.a;
                Object objM = M(jT);
                nVar.a = jT + 1;
                cVarArrW = W(j2);
                obj = objM;
            }
        }
        for (c<s> cVar : cVarArrW) {
            if (cVar != null) {
                Result.a aVar = Result.Companion;
                cVar.resumeWith(Result.constructor-impl(s.a));
            }
        }
        return obj;
    }

    public final c<s>[] W(long j2) {
        long j3;
        long j4;
        long j5;
        li.c[] cVarArrG;
        if (j2 > this.f9j) {
            return li.b.a;
        }
        long jK = K();
        long j6 = ((long) this.f10k) + jK;
        if (this.f == 0 && this.l > 0) {
            j6++;
        }
        if (li.a.f(this) != 0 && (cVarArrG = li.a.g(this)) != null) {
            for (li.c cVar : cVarArrG) {
                if (cVar != null) {
                    long j7 = ((n) cVar).a;
                    if (j7 >= 0 && j7 < j6) {
                        j6 = j7;
                    }
                }
            }
        }
        if (j6 <= this.f9j) {
            return li.b.a;
        }
        long J = J();
        int iMin = l() > 0 ? Math.min(this.l, this.f - ((int) (J - j6))) : this.l;
        c<s>[] cVarArr = li.b.a;
        long j8 = ((long) this.l) + J;
        if (iMin > 0) {
            cVarArr = new c[iMin];
            Object[] objArr = this.h;
            p.d(objArr);
            long j9 = J;
            int i = 0;
            while (true) {
                if (J >= j8) {
                    j3 = j6;
                    j4 = j8;
                    break;
                }
                Object objF = m.f(objArr, J);
                j3 = j6;
                d0 d0Var = m.a;
                if (objF != d0Var) {
                    p.e(objF, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objF;
                    int i2 = i + 1;
                    j4 = j8;
                    cVarArr[i] = aVar.d;
                    m.g(objArr, J, d0Var);
                    m.g(objArr, j9, aVar.c);
                    j5 = 1;
                    j9++;
                    if (i2 >= iMin) {
                        break;
                    }
                    i = i2;
                } else {
                    j4 = j8;
                    j5 = 1;
                }
                J += j5;
                j6 = j3;
                j8 = j4;
            }
            J = j9;
        } else {
            j3 = j6;
            j4 = j8;
        }
        int i3 = (int) (J - jK);
        long j10 = l() == 0 ? J : j3;
        long jMax = Math.max(this.i, J - ((long) Math.min(this.e, i3)));
        if (this.f == 0 && jMax < j4) {
            Object[] objArr2 = this.h;
            p.d(objArr2);
            if (p.b(m.f(objArr2, jMax), m.a)) {
                J++;
                jMax++;
            }
        }
        V(jMax, j10, J, j4);
        z();
        return (cVarArr.length == 0) ^ true ? I(cVarArr) : cVarArr;
    }

    public final long X() {
        long j2 = this.i;
        if (j2 < this.f9j) {
            this.f9j = j2;
        }
        return j2;
    }

    @Override // ki.g
    public boolean c(T t) {
        int i;
        boolean z;
        c<s>[] cVarArrI = li.b.a;
        synchronized (this) {
            if (R(t)) {
                cVarArrI = I(cVarArrI);
                z = true;
            } else {
                z = false;
            }
        }
        for (c<s> cVar : cVarArrI) {
            if (cVar != null) {
                Result.a aVar = Result.Companion;
                cVar.resumeWith(Result.constructor-impl(s.a));
            }
        }
        return z;
    }

    public final Object x(n nVar, c<? super s> cVar) {
        o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        synchronized (this) {
            if (T(nVar) < 0) {
                nVar.b = oVar;
            } else {
                Result.a aVar = Result.Companion;
                oVar.resumeWith(Result.constructor-impl(s.a));
            }
            s sVar = s.a;
        }
        Object objY = oVar.y();
        if (objY == nh.a.f()) {
            f.c(cVar);
        }
        return objY == nh.a.f() ? objY : s.a;
    }

    public final void z() {
        if (this.f != 0 || this.l > 1) {
            Object[] objArr = this.h;
            p.d(objArr);
            while (this.l > 0 && m.f(objArr, (K() + ((long) P())) - 1) == m.a) {
                this.l--;
                m.g(objArr, K() + ((long) P()), null);
            }
        }
    }

    public SharedFlowImpl(int i, int i2, BufferOverflow bufferOverflow) {
        this.e = i;
        this.f = i2;
        this.g = bufferOverflow;
    }

    public static /* synthetic */ <T> Object F(SharedFlowImpl<T> sharedFlowImpl, T t, c<? super s> cVar) {
        if (sharedFlowImpl.c(t)) {
            return s.a;
        }
        Object objG = sharedFlowImpl.G(t, cVar);
        if (objG == nh.a.f()) {
            return objG;
        }
        return s.a;
    }

    public final void B(long j2) {
        li.c[] cVarArrG;
        if (li.a.f(this) != 0 && (cVarArrG = li.a.g(this)) != null) {
            for (li.c cVar : cVarArrG) {
                if (cVar != null) {
                    n nVar = (n) cVar;
                    long j3 = nVar.a;
                    if (j3 >= 0 && j3 < j2) {
                        nVar.a = j2;
                    }
                }
            }
        }
        this.f9j = j2;
    }

    public final void H(Object obj) {
        int iP = P();
        Object[] objArrQ = this.h;
        if (objArrQ == null) {
            objArrQ = Q(null, 0, 2);
        } else if (iP >= objArrQ.length) {
            objArrQ = Q(objArrQ, iP, objArrQ.length * 2);
        }
        m.g(objArrQ, K() + ((long) iP), obj);
    }

    public final long J() {
        return K() + ((long) this.f10k);
    }

    public final long N() {
        return K() + ((long) this.f10k) + ((long) this.l);
    }

    public final int O() {
        return (int) ((K() + ((long) this.f10k)) - this.i);
    }

    public final boolean R(T t) {
        if (l() == 0) {
            return S(t);
        }
        if (this.f10k >= this.f && this.f9j <= this.i) {
            int i = b.$EnumSwitchMapping$0[this.g.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return true;
                }
            } else {
                return false;
            }
        }
        H(t);
        int i2 = this.f10k + 1;
        this.f10k = i2;
        if (i2 > this.f) {
            E();
        }
        if (O() > this.e) {
            V(this.i + 1, this.f9j, J(), N());
        }
        return true;
    }

    public final void V(long j2, long j3, long j4, long j5) {
        long jMin = Math.min(j3, j2);
        for (long jK = K(); jK < jMin; jK++) {
            Object[] objArr = this.h;
            p.d(objArr);
            m.g(objArr, jK, null);
        }
        this.i = j2;
        this.f9j = j3;
        this.f10k = (int) (j4 - jMin);
        this.l = (int) (j5 - j4);
    }

    public ki.b<T> d(kotlin.coroutines.d dVar, int i, BufferOverflow bufferOverflow) {
        return m.e(this, dVar, i, bufferOverflow);
    }
}
