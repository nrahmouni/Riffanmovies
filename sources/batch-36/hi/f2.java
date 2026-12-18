package hi;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class f2 implements Runnable {
    public final CoroutineDispatcher a;
    public final n<ih.s> b;

    @Override // java.lang.Runnable
    public void run() {
        this.b.I(this.a, ih.s.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f2(CoroutineDispatcher coroutineDispatcher, n<? super ih.s> nVar) {
        this.a = coroutineDispatcher;
        this.b = nVar;
    }
}
