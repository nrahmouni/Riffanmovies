package ih;

/* JADX INFO: compiled from: KotlinVersion.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f implements Comparable<f> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f182e = new a(null);
    public static final f f = g.a();
    public final int a;
    public final int b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f183d;

    /* JADX INFO: compiled from: KotlinVersion.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        f fVar = obj instanceof f ? (f) obj : null;
        return fVar != null && this.f183d == fVar.f183d;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public int compareTo(f fVar) {
        wh.p.g(fVar, "other");
        return this.f183d - fVar.f183d;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0020 */
    public final int b(int i, int i2, int i3) {
        boolean z;
        if (i >= 0 && i < 256) {
            if (i2 >= 0 && i2 < 256) {
                z = i3 >= 0 && i3 < 256;
            }
        }
        if (z) {
            return (i << 16) + (i2 << 8) + i3;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + '.' + i2 + '.' + i3).toString());
    }

    public int hashCode() {
        return this.f183d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('.');
        sb.append(this.b);
        sb.append('.');
        sb.append(this.c);
        return sb.toString();
    }

    public f(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.f183d = b(i, i2, i3);
    }
}
