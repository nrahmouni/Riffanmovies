package ih;

/* JADX INFO: compiled from: UShort.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class q implements Comparable<q> {
    public static final a b = new a(null);
    public final short a;

    /* JADX INFO: compiled from: UShort.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public static final /* synthetic */ q a(short s) {
        return new q(s);
    }

    public static short b(short s) {
        return s;
    }

    public static boolean c(short s, Object obj) {
        return (obj instanceof q) && s == ((q) obj).f();
    }

    public static int d(short s) {
        return Short.hashCode(s);
    }

    public boolean equals(Object obj) {
        return c(this.a, obj);
    }

    public final /* synthetic */ short f() {
        return this.a;
    }

    public int hashCode() {
        return d(this.a);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(q qVar) {
        return wh.p.i(f() & 65535, qVar.f() & 65535);
    }

    public String toString() {
        return e(this.a);
    }

    public /* synthetic */ q(short s) {
        this.a = s;
    }

    public static String e(short s) {
        return String.valueOf(s & 65535);
    }
}
