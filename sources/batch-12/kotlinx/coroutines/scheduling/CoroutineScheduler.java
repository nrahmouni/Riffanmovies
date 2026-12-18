package kotlinx.coroutines.scheduling;

import hi.k0;
import ih.s;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import mi.d0;
import mi.y;
import oi.g;
import oi.h;
import oi.j;
import oi.k;
import oi.m;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: CoroutineScheduler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CoroutineScheduler implements Executor, Closeable {
    public static final a h = new a(null);
    public static final AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f11j = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f12k = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");
    public static final d0 l = new d0("NOT_IN_STACK");
    private volatile int _isTerminated;
    public final int a;
    public final int b;
    public final long c;
    private volatile long controlState;
    public final String d;
    public final oi.c e;
    public final oi.c f;
    public final y<c> g;
    private volatile long parkedWorkersStack;

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkerState.values().length];
            try {
                iArr[WorkerState.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerState.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkerState.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkerState.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    public final class c extends Thread {
        public static final AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");
        public final m a;
        public final Ref.ObjectRef<g> b;
        public WorkerState c;
        public long d;
        public long e;
        public int f;
        public boolean g;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        private volatile int workerCtl;

        public c() {
            setDaemon(true);
            this.a = new m();
            this.b = new Ref.ObjectRef<>();
            this.c = WorkerState.DORMANT;
            this.nextParkedWorker = CoroutineScheduler.l;
            this.f = Random.Default.nextInt();
        }

        public static final AtomicIntegerFieldUpdater m() {
            return i;
        }

        public final g r() {
            if (p(2) == 0) {
                g gVar = (g) CoroutineScheduler.this.e.d();
                return gVar != null ? gVar : (g) CoroutineScheduler.this.f.d();
            }
            g gVar2 = (g) CoroutineScheduler.this.f.d();
            return gVar2 != null ? gVar2 : (g) CoroutineScheduler.this.e.d();
        }

        public final void s() {
            loop0: while (true) {
                boolean z = false;
                while (true) {
                    if (CoroutineScheduler.this.isTerminated() || this.c == WorkerState.TERMINATED) {
                        break loop0;
                    }
                    g gVarH = h(this.g);
                    if (gVarH != null) {
                        this.e = 0L;
                        e(gVarH);
                        break;
                    }
                    this.g = false;
                    if (this.e == 0) {
                        x();
                    } else {
                        if (z) {
                            y(WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.e);
                            this.e = 0L;
                            break;
                        }
                        z = true;
                    }
                }
            }
            y(WorkerState.TERMINATED);
        }

        public final void A() {
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            synchronized (coroutineScheduler.g) {
                if (coroutineScheduler.isTerminated()) {
                    return;
                }
                if (((int) (CoroutineScheduler.f11j.get(coroutineScheduler) & 2097151)) <= coroutineScheduler.a) {
                    return;
                }
                if (i.compareAndSet(this, -1, 1)) {
                    int i2 = this.indexInArray;
                    u(0);
                    coroutineScheduler.q(this, i2, 0);
                    int andDecrement = (int) (CoroutineScheduler.f11j.getAndDecrement(coroutineScheduler) & 2097151);
                    if (andDecrement != i2) {
                        Object objB = coroutineScheduler.g.b(andDecrement);
                        p.d(objB);
                        c cVar = (c) objB;
                        coroutineScheduler.g.c(i2, cVar);
                        cVar.u(i2);
                        coroutineScheduler.q(cVar, andDecrement, i2);
                    }
                    coroutineScheduler.g.c(andDecrement, null);
                    s sVar = s.a;
                    this.c = WorkerState.TERMINATED;
                }
            }
        }

        public final void c(int i2) {
            if (i2 == 0) {
                return;
            }
            CoroutineScheduler.f11j.addAndGet(CoroutineScheduler.this, -2097152L);
            if (this.c != WorkerState.TERMINATED) {
                this.c = WorkerState.DORMANT;
            }
        }

        public final void d(int i2) {
            if (i2 != 0 && y(WorkerState.BLOCKING)) {
                CoroutineScheduler.this.u();
            }
        }

        public final void e(g gVar) {
            int iB = gVar.b.b();
            n(iB);
            d(iB);
            CoroutineScheduler.this.r(gVar);
            c(iB);
        }

        public final g f(boolean z) {
            g gVarR;
            g gVarR2;
            if (z) {
                boolean z2 = p(CoroutineScheduler.this.a * 2) == 0;
                if (z2 && (gVarR2 = r()) != null) {
                    return gVarR2;
                }
                g gVarG = this.a.g();
                if (gVarG != null) {
                    return gVarG;
                }
                if (!z2 && (gVarR = r()) != null) {
                    return gVarR;
                }
            } else {
                g gVarR3 = r();
                if (gVarR3 != null) {
                    return gVarR3;
                }
            }
            return z(3);
        }

        public final g g() {
            g gVarH = this.a.h();
            if (gVarH != null) {
                return gVarH;
            }
            g gVar = (g) CoroutineScheduler.this.f.d();
            return gVar == null ? z(1) : gVar;
        }

        public final int i() {
            return this.indexInArray;
        }

        public final Object l() {
            return this.nextParkedWorker;
        }

        public final void n(int i2) {
            this.d = 0L;
            if (this.c == WorkerState.PARKING) {
                this.c = WorkerState.BLOCKING;
            }
        }

        public final boolean o() {
            return this.nextParkedWorker != CoroutineScheduler.l;
        }

        public final int p(int i2) {
            int i3 = this.f;
            int i4 = i3 ^ (i3 << 13);
            int i5 = i4 ^ (i4 >> 17);
            int i6 = i5 ^ (i5 << 5);
            this.f = i6;
            int i7 = i2 - 1;
            return (i7 & i2) == 0 ? i6 & i7 : (i6 & Integer.MAX_VALUE) % i2;
        }

        public final void q() {
            if (this.d == 0) {
                this.d = System.nanoTime() + CoroutineScheduler.this.c;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.c);
            if (System.nanoTime() - this.d >= 0) {
                this.d = 0L;
                A();
            }
        }

        public final void u(int i2) {
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.d);
            sb.append("-worker-");
            sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
            setName(sb.toString());
            this.indexInArray = i2;
        }

        public final void v(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean w() {
            boolean z;
            if (this.c != WorkerState.CPU_ACQUIRED) {
                CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
                AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.f11j;
                while (true) {
                    long j2 = atomicLongFieldUpdater.get(coroutineScheduler);
                    if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                        z = false;
                        break;
                    }
                    if (CoroutineScheduler.f11j.compareAndSet(coroutineScheduler, j2, j2 - 4398046511104L)) {
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    return false;
                }
                this.c = WorkerState.CPU_ACQUIRED;
            }
            return true;
        }

        public final boolean y(WorkerState workerState) {
            WorkerState workerState2 = this.c;
            boolean z = workerState2 == WorkerState.CPU_ACQUIRED;
            if (z) {
                CoroutineScheduler.f11j.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.c = workerState;
            }
            return z;
        }

        public final g z(int i2) {
            int i3 = (int) (CoroutineScheduler.f11j.get(CoroutineScheduler.this) & 2097151);
            if (i3 < 2) {
                return null;
            }
            int iP = p(i3);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long jMin = Long.MAX_VALUE;
            for (int i4 = 0; i4 < i3; i4++) {
                iP++;
                if (iP > i3) {
                    iP = 1;
                }
                c cVar = (c) coroutineScheduler.g.b(iP);
                if (cVar != null && cVar != this) {
                    long jN = cVar.a.n(i2, this.b);
                    if (jN == -1) {
                        Ref.ObjectRef<g> objectRef = this.b;
                        g gVar = (g) objectRef.element;
                        objectRef.element = null;
                        return gVar;
                    }
                    if (jN > 0) {
                        jMin = Math.min(jMin, jN);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.e = jMin;
            return null;
        }

        public final g h(boolean z) {
            if (w()) {
                return f(z);
            }
            return g();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            s();
        }

        public final void x() {
            if (!o()) {
                CoroutineScheduler.this.p(this);
                return;
            }
            i.set(this, -1);
            while (o() && i.get(this) == -1 && !CoroutineScheduler.this.isTerminated() && this.c != WorkerState.TERMINATED) {
                y(WorkerState.PARKING);
                Thread.interrupted();
                q();
            }
        }

        public c(CoroutineScheduler coroutineScheduler, int i2) {
            this();
            u(i2);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m(this, runnable, null, false, 6, null);
    }

    public static /* synthetic */ void m(CoroutineScheduler coroutineScheduler, Runnable runnable, h hVar, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            hVar = k.g;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        coroutineScheduler.l(runnable, hVar, z);
    }

    public static /* synthetic */ boolean x(CoroutineScheduler coroutineScheduler, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = f11j.get(coroutineScheduler);
        }
        return coroutineScheduler.w(j2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        s(10000L);
    }

    public final boolean e(g gVar) {
        return gVar.b.b() == 1 ? this.f.a(gVar) : this.e.a(gVar);
    }

    public final int h() {
        synchronized (this.g) {
            if (isTerminated()) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = f11j;
            long j2 = atomicLongFieldUpdater.get(this);
            int i2 = (int) (j2 & 2097151);
            int iB = ci.i.b(i2 - ((int) ((j2 & 4398044413952L) >> 21)), 0);
            if (iB >= this.a) {
                return 0;
            }
            if (i2 >= this.b) {
                return 0;
            }
            int i3 = ((int) (f11j.get(this) & 2097151)) + 1;
            if (!(i3 > 0 && this.g.b(i3) == null)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            c cVar = new c(this, i3);
            this.g.c(i3, cVar);
            if (!(i3 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this))))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            int i4 = iB + 1;
            cVar.start();
            return i4;
        }
    }

    public final g i(Runnable runnable, h hVar) {
        long jA = k.f.a();
        if (!(runnable instanceof g)) {
            return new j(runnable, jA, hVar);
        }
        g gVar = (g) runnable;
        gVar.a = jA;
        gVar.b = hVar;
        return gVar;
    }

    public final boolean isTerminated() {
        return f12k.get(this) != 0;
    }

    public final c o() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = i;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            c cVar = (c) this.g.b((int) (2097151 & j2));
            if (cVar == null) {
                return null;
            }
            long j3 = (2097152 + j2) & (-2097152);
            int iN = n(cVar);
            if (iN >= 0 && i.compareAndSet(this, j2, ((long) iN) | j3)) {
                cVar.v(l);
                return cVar;
            }
        }
    }

    public final void q(c cVar, int i2, int i3) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = i;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            int iN = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (iN == i2) {
                iN = i3 == 0 ? n(cVar) : i3;
            }
            if (iN >= 0 && i.compareAndSet(this, j2, j3 | ((long) iN))) {
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b */
    public final void s(long j2) throws InterruptedException {
        int i2;
        g gVarH;
        if (f12k.compareAndSet(this, 0, 1)) {
            c cVarK = k();
            synchronized (this.g) {
                i2 = (int) (f11j.get(this) & 2097151);
            }
            if (1 <= i2) {
                int i3 = 1;
                while (true) {
                    Object objB = this.g.b(i3);
                    p.d(objB);
                    c cVar = (c) objB;
                    if (cVar != cVarK) {
                        while (cVar.isAlive()) {
                            LockSupport.unpark(cVar);
                            cVar.join(j2);
                        }
                        cVar.a.f(this.f);
                    }
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.f.b();
            this.e.b();
            while (true) {
                if (cVarK == null) {
                    gVarH = (g) this.e.d();
                    if (gVarH == null && (gVarH = (g) this.f.d()) == null) {
                        break;
                    }
                } else {
                    gVarH = cVarK.h(true);
                    if (gVarH == null) {
                        gVarH = (g) this.e.d();
                        if (gVarH == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                r(gVarH);
            }
            if (cVarK != null) {
                cVarK.y(WorkerState.TERMINATED);
            }
            i.set(this, 0L);
            f11j.set(this, 0L);
        }
    }

    public final void t(long j2, boolean z) {
        if (z || y() || w(j2)) {
            return;
        }
        y();
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.g.a();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < iA; i7++) {
            c cVar = (c) this.g.b(i7);
            if (cVar != null) {
                int iE = cVar.a.e();
                int i8 = b.$EnumSwitchMapping$0[cVar.c.ordinal()];
                if (i8 == 1) {
                    i4++;
                } else if (i8 == 2) {
                    i3++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iE);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i8 == 3) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iE);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i8 == 4) {
                    i5++;
                    if (iE > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iE);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (i8 == 5) {
                    i6++;
                }
            }
        }
        long j2 = f11j.get(this);
        return this.d + '@' + k0.b(this) + "[Pool Size {core = " + this.a + ", max = " + this.b + "}, Worker States {CPU = " + i2 + ", blocking = " + i3 + ", parked = " + i4 + ", dormant = " + i5 + ", terminated = " + i6 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.e.c() + ", global blocking queue size = " + this.f.c() + ", Control State {created workers= " + ((int) (2097151 & j2)) + ", blocking tasks = " + ((int) ((4398044413952L & j2) >> 21)) + ", CPUs acquired = " + (this.a - ((int) ((9223367638808264704L & j2) >> 42))) + "}]";
    }

    public final g v(c cVar, g gVar, boolean z) {
        if (cVar == null || cVar.c == WorkerState.TERMINATED) {
            return gVar;
        }
        if (gVar.b.b() == 0 && cVar.c == WorkerState.BLOCKING) {
            return gVar;
        }
        cVar.g = true;
        return cVar.a.a(gVar, z);
    }

    public CoroutineScheduler(int i2, int i3, long j2, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        this.a = i2;
        this.b = i3;
        this.c = j2;
        this.d = str;
        if (i2 >= 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i3 >= i2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (i3 <= 2097150) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    if (j2 > 0) {
                        this.e = new oi.c();
                        this.f = new oi.c();
                        this.g = new y<>((i2 + 1) * 2);
                        this.controlState = ((long) i2) << 42;
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
                }
                throw new IllegalArgumentException(("Max pool size " + i3 + " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(("Max pool size " + i3 + " should be greater than or equals to core pool size " + i2).toString());
        }
        throw new IllegalArgumentException(("Core pool size " + i2 + " should be at least 1").toString());
    }

    public final c k() {
        c cVar;
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread instanceof c) {
            cVar = (c) threadCurrentThread;
        } else {
            cVar = null;
        }
        if (cVar == null || !p.b(CoroutineScheduler.this, this)) {
            return null;
        }
        return cVar;
    }

    public final void l(Runnable runnable, h hVar, boolean z) {
        boolean z2;
        long jAddAndGet;
        hi.c.a();
        g gVarI = i(runnable, hVar);
        boolean z3 = false;
        if (gVarI.b.b() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            jAddAndGet = f11j.addAndGet(this, 2097152L);
        } else {
            jAddAndGet = 0;
        }
        c cVarK = k();
        g gVarV = v(cVarK, gVarI, z);
        if (gVarV != null && !e(gVarV)) {
            throw new RejectedExecutionException(this.d + " was terminated");
        }
        if (z && cVarK != null) {
            z3 = true;
        }
        if (z2) {
            t(jAddAndGet, z3);
        } else {
            if (z3) {
                return;
            }
            u();
        }
    }

    public final int n(c cVar) {
        Object objL = cVar.l();
        while (objL != l) {
            if (objL == null) {
                return 0;
            }
            c cVar2 = (c) objL;
            int i2 = cVar2.i();
            if (i2 != 0) {
                return i2;
            }
            objL = cVar2.l();
        }
        return -1;
    }

    public final boolean p(c cVar) {
        long j2;
        int i2;
        if (cVar.l() != l) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = i;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            i2 = cVar.i();
            cVar.v(this.g.b((int) (2097151 & j2)));
        } while (!i.compareAndSet(this, j2, ((2097152 + j2) & (-2097152)) | ((long) i2)));
        return true;
    }

    public final void r(g gVar) {
        try {
            gVar.run();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                hi.c.a();
            }
        }
    }

    public final void u() {
        if (y() || x(this, 0L, 1, null)) {
            return;
        }
        y();
    }

    public final boolean w(long j2) {
        if (ci.i.b(((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21)), 0) < this.a) {
            int iH = h();
            if (iH == 1 && this.a > 1) {
                h();
            }
            if (iH > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean y() {
        c cVarO;
        do {
            cVarO = o();
            if (cVarO == null) {
                return false;
            }
        } while (!c.m().compareAndSet(cVarO, -1, 0));
        LockSupport.unpark(cVarO);
        return true;
    }
}
