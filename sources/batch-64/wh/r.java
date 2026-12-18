package wh;

/* JADX INFO: compiled from: PackageReference.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class r implements f {
    public final Class<?> a;
    public final String b;

    public r(Class<?> cls, String str) {
        p.g(cls, "jClass");
        p.g(str, "moduleName");
        this.a = cls;
        this.b = str;
    }

    @Override // wh.f
    public Class<?> a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof r) && p.b(a(), ((r) obj).a());
    }

    public String toString() {
        return a() + " (Kotlin reflection is not available)";
    }

    public int hashCode() {
        return a().hashCode();
    }
}
