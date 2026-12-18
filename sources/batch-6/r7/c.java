package r7;

/* JADX INFO: compiled from: DownloadMgrInitialParams.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c {
    public final a a;

    /* JADX INFO: compiled from: DownloadMgrInitialParams.java */
    public static class a {
        public t7.c.c a;
        public Integer b;
        public t7.c.e c;
        public t7.c.b d;
        public t7.c.a e;
        public t7.c.d f;
        public i g;

        public String toString() {
            return t7.f.o("component: database[%s], maxNetworkCount[%s], outputStream[%s], connection[%s], connectionCountAdapter[%s]", new Object[]{this.a, this.b, this.c, this.d, this.e});
        }
    }

    public c() {
        this.a = null;
    }

    public t7.c.a a() {
        a aVar = this.a;
        if (aVar == null) {
            return d();
        }
        t7.c.a aVar2 = aVar.e;
        if (aVar2 == null) {
            return d();
        }
        if (t7.d.a) {
            t7.d.a(this, "initial FileDownloader manager with the customize connection count adapter: %s", new Object[]{aVar2});
        }
        return aVar2;
    }

    public t7.c.b b() {
        a aVar = this.a;
        if (aVar == null) {
            return e();
        }
        t7.c.b bVar = aVar.d;
        if (bVar == null) {
            return e();
        }
        if (t7.d.a) {
            t7.d.a(this, "initial FileDownloader manager with the customize connection creator: %s", new Object[]{bVar});
        }
        return bVar;
    }

    public l7.a c() {
        t7.c.c cVar;
        a aVar = this.a;
        if (aVar == null || (cVar = aVar.a) == null) {
            return f();
        }
        l7.a aVarA = cVar.a();
        if (aVarA == null) {
            return f();
        }
        if (t7.d.a) {
            t7.d.a(this, "initial FileDownloader manager with the customize database: %s", new Object[]{aVarA});
        }
        return aVarA;
    }

    public final t7.c.a d() {
        return new k7.a();
    }

    public final t7.c.b e() {
        return new k7.c.b();
    }

    public final l7.a f() {
        return new l7.c();
    }

    public final i g() {
        return new i.b().b(true).a();
    }

    public final t7.c.d h() {
        return new b();
    }

    public final t7.c.e i() {
        return new s7.b.a();
    }

    public i j() {
        a aVar = this.a;
        if (aVar == null) {
            return g();
        }
        i iVar = aVar.g;
        if (iVar == null) {
            return g();
        }
        if (t7.d.a) {
            t7.d.a(this, "initial FileDownloader manager with the customize foreground service config: %s", new Object[]{iVar});
        }
        return iVar;
    }

    public t7.c.d k() {
        a aVar = this.a;
        if (aVar == null) {
            return h();
        }
        t7.c.d dVar = aVar.f;
        if (dVar == null) {
            return h();
        }
        if (t7.d.a) {
            t7.d.a(this, "initial FileDownloader manager with the customize id generator: %s", new Object[]{dVar});
        }
        return dVar;
    }

    public t7.c.e l() {
        a aVar = this.a;
        if (aVar == null) {
            return i();
        }
        t7.c.e eVar = aVar.c;
        if (eVar == null) {
            return i();
        }
        if (t7.d.a) {
            t7.d.a(this, "initial FileDownloader manager with the customize output stream: %s", new Object[]{eVar});
        }
        return eVar;
    }

    public int n() {
        a aVar = this.a;
        if (aVar == null) {
            return m();
        }
        Integer num = aVar.b;
        if (num == null) {
            return m();
        }
        if (t7.d.a) {
            t7.d.a(this, "initial FileDownloader manager with the customize maxNetworkThreadCount: %d", new Object[]{num});
        }
        return t7.e.b(num.intValue());
    }

    public c(a aVar) {
        this.a = aVar;
    }

    public final int m() {
        return t7.e.a().e;
    }
}
