package ih;

/* JADX INFO: compiled from: UByte.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j implements Comparable<j> {
    public static final a b = new a(null);
    public final byte a;

    /* JADX INFO: compiled from: UByte.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public static final /* synthetic */ j a(byte b2) {
        return new j(b2);
    }

    public static byte b(byte b2) {
        return b2;
    }

    public static boolean c(byte b2, Object obj) {
        return (obj instanceof j) && b2 == ((j) obj).f();
    }

    public static int d(byte b2) {
        return Byte.hashCode(b2);
    }

    public boolean equals(Object obj) {
        return c(this.a, obj);
    }

    public final /* synthetic */ byte f() {
        return this.a;
    }

    public int hashCode() {
        return d(this.a);
    }

    public static String e(byte b2) {
        return String.valueOf(b2 & 255);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(j jVar) {
        return wh.p.i(f() & 255, jVar.f() & 255);
    }

    public String toString() {
        return e(this.a);
    }

    public /* synthetic */ j(byte b2) {
        this.a = b2;
    }
}
