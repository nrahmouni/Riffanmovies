package qi;

import java.util.concurrent.atomic.AtomicReferenceArray;
import mi.a0;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d extends a0<d> {
    public final AtomicReferenceArray e;

    public final AtomicReferenceArray r() {
        return this.e;
    }

    public String toString() {
        return "SemaphoreSegment[id=" + ((a0) this).c + ", hashCode=" + hashCode() + ']';
    }

    public d(long j2, d dVar, int i) {
        super(j2, dVar, i);
        this.e = new AtomicReferenceArray(c.f);
    }

    public int n() {
        return c.f;
    }

    public void o(int i, Throwable th, kotlin.coroutines.d dVar) {
        r().set(i, c.e);
        p();
    }
}
