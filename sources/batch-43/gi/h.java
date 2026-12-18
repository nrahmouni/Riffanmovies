package gi;

import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: MonoTimeSource.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h implements k {
    public static final h a = new h();
    public static final long b = System.nanoTime();

    public String toString() {
        return "TimeSource(System.nanoTime())";
    }

    public final long b(long j, long j2) {
        return g.d(j, j2, DurationUnit.NANOSECONDS);
    }

    @Override // gi.k
    public /* bridge */ /* synthetic */ a a() {
        return j.a.b(d());
    }

    public final long c(long j) {
        return g.b(e(), j, DurationUnit.NANOSECONDS);
    }

    public long d() {
        return j.a.d(e());
    }

    public final long e() {
        return System.nanoTime() - b;
    }
}
