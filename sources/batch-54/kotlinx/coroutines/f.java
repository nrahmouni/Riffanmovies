package kotlinx.coroutines;

import hi.a1;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class f extends a1 {
    public abstract Thread K();

    public void M(long j4, e.c cVar) {
        c.g.W(j4, cVar);
    }

    public final void N() {
        Thread threadK = K();
        if (Thread.currentThread() != threadK) {
            hi.c.a();
            LockSupport.unpark(threadK);
        }
    }
}
