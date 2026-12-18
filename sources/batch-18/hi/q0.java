package hi;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class q0<T> extends mi.z<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f31e = AtomicIntegerFieldUpdater.newUpdater(q0.class, "_decision");
    private volatile int _decision;

    public final boolean X0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f31e;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f31e.compareAndSet(this, 0, 2));
        return true;
    }

    public final boolean Y0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f31e;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f31e.compareAndSet(this, 0, 1));
        return true;
    }

    public q0(kotlin.coroutines.d dVar, mh.c<? super T> cVar) {
        super(dVar, cVar);
    }

    @Override // hi.t1
    public void Q(Object obj) {
        S0(obj);
    }

    public void S0(Object obj) {
        if (X0()) {
            return;
        }
        mi.j.c(IntrinsicsKt__IntrinsicsJvmKt.d(((mi.z) this).d), e0.a(obj, ((mi.z) this).d), null, 2, null);
    }

    public final Object W0() throws Throwable {
        if (Y0()) {
            return nh.a.f();
        }
        Object objH = u1.h(m0());
        if (!(objH instanceof b0)) {
            return objH;
        }
        throw ((b0) objH).a;
    }
}
