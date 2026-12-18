package androidx.lifecycle;

import hi.i0;
import hi.p1;
import java.io.Closeable;
import wh.p;

/* JADX INFO: compiled from: ViewModel.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class CloseableCoroutineScope implements Closeable, i0 {
    private final kotlin.coroutines.d coroutineContext;

    public CloseableCoroutineScope(kotlin.coroutines.d dVar) {
        p.g(dVar, "context");
        this.coroutineContext = dVar;
    }

    public kotlin.coroutines.d getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        p1.d(getCoroutineContext(), null, 1, null);
    }
}
