package ih;

/* JADX INFO: compiled from: UInt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class l implements Comparable<l> {
    public static final a b = new a(null);
    public final int a;

    /* JADX INFO: compiled from: UInt.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public static final /* synthetic */ l a(int i2) {
        return new l(i2);
    }

    public static int b(int i2) {
        return i2;
    }

    public static boolean c(int i2, Object obj) {
        return (obj instanceof l) && i2 == ((l) obj).f();
    }

    public static int d(int i2) {
        return Integer.hashCode(i2);
    }

    public static String e(int i2) {
        return String.valueOf(((long) i2) & 4294967295L);
    }

    public boolean equals(Object obj) {
        return c(this.a, obj);
    }

    public final /* synthetic */ int f() {
        return this.a;
    }

    public int hashCode() {
        return d(this.a);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(l lVar) {
        return t.a(f(), lVar.f());
    }

    public String toString() {
        return e(this.a);
    }

    public /* synthetic */ l(int i2) {
        this.a = i2;
    }
}
