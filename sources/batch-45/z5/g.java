package z5;

/* JADX INFO: compiled from: Token.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class g {
    public static final g b = new e(null, 0, 0);
    public final g a;

    public abstract void c(a6.a aVar, byte[] bArr);

    public final g a(int i, int i2) {
        return new e(this, i, i2);
    }

    public final g b(int i, int i2) {
        return new b(this, i, i2);
    }

    public final g d() {
        return this.a;
    }

    public g(g gVar) {
        this.a = gVar;
    }
}
