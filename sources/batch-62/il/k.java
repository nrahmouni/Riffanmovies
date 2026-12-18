package il;

/* JADX INFO: compiled from: ValidationError.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class k {
    public Class a;
    public String b;
    public String c;

    public Class a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String toString() {
        return getClass().getSimpleName() + " (Class: " + a().getSimpleName() + ", propertyName: " + b() + "): " + this.c;
    }

    public k(Class cls, String str, String str2) {
        this.a = cls;
        this.b = str;
        this.c = str2;
    }
}
