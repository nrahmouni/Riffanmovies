package okio;

import wh.p;

/* JADX INFO: compiled from: Okio.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class BlackholeSink implements Sink {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public Timeout timeout() {
        return Timeout.NONE;
    }

    public void write(Buffer buffer, long j2) {
        p.g(buffer, "source");
        buffer.skip(j2);
    }
}
