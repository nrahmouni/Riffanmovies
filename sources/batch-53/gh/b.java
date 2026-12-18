package gh;

/* JADX INFO: compiled from: AsyncEvent.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b {
    public a a;
    public p b;
    public t c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f131d;

    public b(a aVar, p pVar, t tVar) {
        this(aVar, pVar, tVar, null);
    }

    public b(a aVar, p pVar, t tVar, Throwable th) {
        this.a = aVar;
        this.b = pVar;
        this.c = tVar;
        this.f131d = th;
    }

    public p a() {
        return this.b;
    }

    public t b() {
        return this.c;
    }

    public Throwable c() {
        return this.f131d;
    }
}
