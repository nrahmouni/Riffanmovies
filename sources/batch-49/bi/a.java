package bi;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import wh.p;

/* JADX INFO: compiled from: PlatformThreadLocalRandom.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends ai.a {
    public long nextLong(long j) {
        return ThreadLocalRandom.current().nextLong(j);
    }

    public long nextLong(long j, long j2) {
        return ThreadLocalRandom.current().nextLong(j, j2);
    }

    @Override // ai.a
    public Random a() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        p.f(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }

    public double nextDouble(double d) {
        return ThreadLocalRandom.current().nextDouble(d);
    }

    public int nextInt(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }
}
