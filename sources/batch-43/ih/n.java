package ih;

/* JADX INFO: compiled from: ULong.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class n implements Comparable<n> {
    public static final a b = new a(null);
    public final long a;

    /* JADX INFO: compiled from: ULong.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public static final /* synthetic */ n a(long j) {
        return new n(j);
    }

    public static long b(long j) {
        return j;
    }

    public static boolean c(long j, Object obj) {
        return (obj instanceof n) && j == ((n) obj).f();
    }

    public static int d(long j) {
        return Long.hashCode(j);
    }

    public boolean equals(Object obj) {
        return c(this.a, obj);
    }

    public final /* synthetic */ long f() {
        return this.a;
    }

    public int hashCode() {
        return d(this.a);
    }

    public static String e(long j) {
        return t.c(j, 10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(n nVar) {
        return t.b(f(), nVar.f());
    }

    public String toString() {
        return e(this.a);
    }

    public /* synthetic */ n(long j) {
        this.a = j;
    }
}
