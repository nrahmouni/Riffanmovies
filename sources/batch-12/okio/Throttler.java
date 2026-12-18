package okio;

import ih.s;
import java.io.IOException;
import java.io.InterruptedIOException;
import wh.p;

/* JADX INFO: compiled from: Throttler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Throttler {
    private long allocatedUntil;
    private long bytesPerSecond;
    private long maxByteCount;
    private long waitByteCount;

    public Throttler(long j2) {
        this.allocatedUntil = j2;
        this.waitByteCount = 8192L;
        this.maxByteCount = 262144L;
    }

    public final void bytesPerSecond(long j2) {
        bytesPerSecond$default(this, j2, 0L, 0L, 6, null);
    }

    public final void bytesPerSecond(long j2, long j3) {
        bytesPerSecond$default(this, j2, j3, 0L, 4, null);
    }

    public final void bytesPerSecond(long j2, long j3, long j4) {
        synchronized (this) {
            try {
                if (!(j2 >= 0)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (!(j3 > 0)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (!(j4 >= j3)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                this.bytesPerSecond = j2;
                this.waitByteCount = j3;
                this.maxByteCount = j4;
                notifyAll();
                s sVar = s.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void bytesPerSecond$default(Throttler throttler, long j2, long j3, long j4, int i, Object obj) {
        if ((i & 2) != 0) {
            j3 = throttler.waitByteCount;
        }
        long j5 = j3;
        if ((i & 4) != 0) {
            j4 = throttler.maxByteCount;
        }
        throttler.bytesPerSecond(j2, j5, j4);
    }

    private final long nanosToBytes(long j2) {
        return (j2 * this.bytesPerSecond) / 1000000000;
    }

    public final long byteCountOrWaitNanos$okio(long j2, long j3) {
        if (this.bytesPerSecond == 0) {
            return j3;
        }
        long jMax = Math.max(this.allocatedUntil - j2, 0L);
        long jNanosToBytes = this.maxByteCount - nanosToBytes(jMax);
        if (jNanosToBytes >= j3) {
            this.allocatedUntil = j2 + jMax + bytesToNanos(j3);
            return j3;
        }
        long j4 = this.waitByteCount;
        if (jNanosToBytes >= j4) {
            this.allocatedUntil = j2 + bytesToNanos(this.maxByteCount);
            return jNanosToBytes;
        }
        long jMin = Math.min(j4, j3);
        long jBytesToNanos = jMax + bytesToNanos(jMin - this.maxByteCount);
        if (jBytesToNanos != 0) {
            return -jBytesToNanos;
        }
        this.allocatedUntil = j2 + bytesToNanos(this.maxByteCount);
        return jMin;
    }

    public final Sink sink(Sink sink) {
        p.g(sink, "sink");
        return new ForwardingSink(sink) { // from class: okio.Throttler.sink.1
            public final /* synthetic */ Sink $sink;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(sink);
                this.$sink = sink;
            }

            public void write(Buffer buffer, long j2) throws IOException {
                p.g(buffer, "source");
                while (j2 > 0) {
                    try {
                        long jTake$okio = Throttler.this.take$okio(j2);
                        super.write(buffer, jTake$okio);
                        j2 -= jTake$okio;
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException("interrupted");
                    }
                }
            }
        };
    }

    public final Source source(Source source) {
        p.g(source, "source");
        return new ForwardingSource(source) { // from class: okio.Throttler.source.1
            public final /* synthetic */ Source $source;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(source);
                this.$source = source;
            }

            public long read(Buffer buffer, long j2) throws InterruptedIOException {
                p.g(buffer, "sink");
                try {
                    return super.read(buffer, Throttler.this.take$okio(j2));
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException("interrupted");
                }
            }
        };
    }

    public final long take$okio(long j2) {
        long jByteCountOrWaitNanos$okio;
        if (!(j2 > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        synchronized (this) {
            while (true) {
                jByteCountOrWaitNanos$okio = byteCountOrWaitNanos$okio(System.nanoTime(), j2);
                if (jByteCountOrWaitNanos$okio < 0) {
                    waitNanos(-jByteCountOrWaitNanos$okio);
                }
            }
        }
        return jByteCountOrWaitNanos$okio;
    }

    private final long bytesToNanos(long j2) {
        return (j2 * 1000000000) / this.bytesPerSecond;
    }

    private final void waitNanos(long j2) throws InterruptedException {
        long j3 = j2 / 1000000;
        wait(j3, (int) (j2 - (1000000 * j3)));
    }

    public Throttler() {
        this(System.nanoTime());
    }
}
