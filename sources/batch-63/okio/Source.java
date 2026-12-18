package okio;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: Source.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface Source extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    long read(Buffer buffer, long j2) throws IOException;

    Timeout timeout();
}
