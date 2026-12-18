package hi;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g<T> extends a<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Thread f124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a1 f125e;

    public g(kotlin.coroutines.d dVar, Thread thread, a1 a1Var) {
        super(dVar, true, true);
        this.f124d = thread;
        this.f125e = a1Var;
    }

    public boolean q0() {
        return true;
    }

    public void Q(Object obj) {
        if (!wh.p.b(Thread.currentThread(), this.f124d)) {
            Thread thread = this.f124d;
            c.a();
            LockSupport.unpark(thread);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T W0() throws Throwable {
        long jF;
        c.a();
        try {
            a1 a1Var = this.f125e;
            b0 b0Var = null;
            if (a1Var != null) {
                a1.A(a1Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    a1 a1Var2 = this.f125e;
                    if (a1Var2 != null) {
                        jF = a1Var2.F();
                    } else {
                        jF = Long.MAX_VALUE;
                    }
                    if (!d()) {
                        c.a();
                        LockSupport.parkNanos(this, jF);
                    } else {
                        a1 a1Var3 = this.f125e;
                        if (a1Var3 != null) {
                            a1.v(a1Var3, false, 1, null);
                        }
                        c.a();
                        T t = (T) u1.h(m0());
                        if (t instanceof b0) {
                            b0Var = (b0) t;
                        }
                        if (b0Var == null) {
                            return t;
                        }
                        throw b0Var.a;
                    }
                } catch (Throwable th) {
                    a1 a1Var4 = this.f125e;
                    if (a1Var4 != null) {
                        a1.v(a1Var4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            T(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            c.a();
            throw th2;
        }
    }
}
