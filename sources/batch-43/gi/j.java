package gi;

import wh.p;

/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j implements k {
    public static final j a = new j();

    /* JADX INFO: compiled from: TimeSource.kt */
    public static final class a implements gi.a {
        public final long a;

        public static final /* synthetic */ a b(long j) {
            return new a(j);
        }

        public static long d(long j) {
            return j;
        }

        public static boolean f(long j, Object obj) {
            return (obj instanceof a) && j == ((a) obj).k();
        }

        public static int g(long j) {
            return Long.hashCode(j);
        }

        public static String j(long j) {
            return "ValueTimeMark(reading=" + j + ')';
        }

        public boolean equals(Object obj) {
            return f(this.a, obj);
        }

        public int hashCode() {
            return g(this.a);
        }

        public final /* synthetic */ long k() {
            return this.a;
        }

        public String toString() {
            return j(this.a);
        }

        public static long e(long j) {
            return h.a.c(j);
        }

        public static final long h(long j, long j2) {
            return h.a.b(j, j2);
        }

        public static long i(long j, gi.a aVar) {
            p.g(aVar, "other");
            if (aVar instanceof a) {
                return h(j, ((a) aVar).k());
            }
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) j(j)) + " and " + aVar);
        }

        @Override // gi.i
        public long a() {
            return e(this.a);
        }

        public long l(gi.a aVar) {
            p.g(aVar, "other");
            return i(this.a, aVar);
        }

        public /* synthetic */ a(long j) {
            this.a = j;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public int compareTo(gi.a aVar) {
            return gi.a.a.a(this, aVar);
        }
    }

    public long b() {
        return h.a.d();
    }

    public String toString() {
        return h.a.toString();
    }

    @Override // gi.k
    public /* bridge */ /* synthetic */ gi.a a() {
        return a.b(b());
    }
}
