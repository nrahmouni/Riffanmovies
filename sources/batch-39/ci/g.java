package ci;

/* JADX INFO: compiled from: PrimitiveRanges.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g extends e implements d<Integer> {
    public static final a e = new a(null);
    public static final g f = new g(1, 0);

    public g(int i, int i2) {
        super(i, i2, 1);
    }

    /* JADX INFO: compiled from: PrimitiveRanges.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final g a() {
            return g.f;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            if (!isEmpty() || !((g) obj).isEmpty()) {
                g gVar = (g) obj;
                if (e() != gVar.e() || f() != gVar.f()) {
                }
            }
            return true;
        }
        return false;
    }

    public String toString() {
        return e() + ".." + f();
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (e() * 31) + f();
    }

    public boolean isEmpty() {
        if (e() > f()) {
            return true;
        }
        return false;
    }

    public boolean j(int i) {
        if (e() <= i && i <= f()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l, reason: from bridge method before code generation */
    public Integer getEndInclusive() {
        return Integer.valueOf(f());
    }

    /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
    public Integer getStart() {
        return Integer.valueOf(e());
    }
}
