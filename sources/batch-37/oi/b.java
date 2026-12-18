package oi;

import kotlinx.coroutines.CoroutineDispatcher;
import mi.o;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b extends e {
    public static final b g = new b();

    public String toString() {
        return "Dispatchers.Default";
    }

    public b() {
        super(k.c, k.d, k.e, k.a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    public CoroutineDispatcher limitedParallelism(int i) {
        o.a(i);
        if (i >= k.c) {
            return this;
        }
        return super.limitedParallelism(i);
    }
}
