package mi;

import hi.b2;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import mi.a0;

/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class a0<S extends a0<S>> extends e<S> implements b2 {
    public static final AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(a0.class, "cleanedAndPointers");
    public final long c;
    private volatile int cleanedAndPointers;

    public abstract int n();

    public abstract void o(int i, Throwable th, kotlin.coroutines.d dVar);

    public boolean h() {
        return d.get(this) == n() && !i();
    }

    public final boolean m() {
        return d.addAndGet(this, -65536) == n() && !i();
    }

    public final void p() {
        if (d.incrementAndGet(this) == n()) {
            k();
        }
    }

    public final boolean q() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            if (!(i != n() || i())) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 65536 + i));
        return true;
    }

    public a0(long j2, S s, int i) {
        super(s);
        this.c = j2;
        this.cleanedAndPointers = i << 16;
    }
}
