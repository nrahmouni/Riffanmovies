package qi;

import mi.d0;
import mi.e0;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c {
    public static final int a = e0.g("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);
    public static final d0 b = new d0("PERMIT");
    public static final d0 c = new d0("TAKEN");
    public static final d0 d = new d0("BROKEN");
    public static final d0 e = new d0("CANCELLED");
    public static final int f = e0.g("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    public static final d h(long j2, d dVar) {
        return new d(j2, dVar, 0);
    }
}
