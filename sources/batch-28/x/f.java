package x;

/* JADX INFO: compiled from: CastControlImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class f implements l {
    public final e.a a;
    public final e.c b;
    public final e.b c;
    public boolean d;

    /* JADX INFO: compiled from: CastControlImpl.kt */
    public static final class a implements r {
        public final /* synthetic */ o b;
        public final /* synthetic */ ql.a<?, ?, ?> c;

        public a(o oVar, ql.a<?, ?, ?> aVar) {
            this.b = oVar;
            this.c = aVar;
        }

        public void a(String str) {
            if (f.this.d()) {
                return;
            }
            this.b.b(this.c);
        }

        public void b(String str) {
            if (f.this.d()) {
                return;
            }
            this.b.c(this.c);
        }

        public void c(String str, dm.b<?> bVar) {
            wh.p.g(bVar, "event");
            if (f.this.d()) {
                return;
            }
            this.b.a(bVar);
        }

        public void d(String str) {
            if (f.this.d()) {
                return;
            }
            this.b.b(this.c);
        }
    }

    /* JADX INFO: compiled from: CastControlImpl.kt */
    public static final class b implements r {
        public void a(String str) {
            r.a.c(this, str);
        }

        public void b(String str) {
            r.a.b(this, str);
        }

        public void c(String str, dm.b<?> bVar) {
            r.a.d(this, str, bVar);
        }

        public void d(String str) {
            r.a.a(this, str);
        }
    }

    /* JADX INFO: compiled from: CastControlImpl.kt */
    public static final class c implements r {
        public void a(String str) {
            r.a.c(this, str);
        }

        public void b(String str) {
            r.a.b(this, str);
        }

        public void c(String str, dm.b<?> bVar) {
            r.a.d(this, str, bVar);
        }

        public void d(String str) {
            r.a.a(this, str);
        }
    }

    public f(hl.b bVar, ql.a<?, ?, ?> aVar, o oVar) {
        wh.p.g(bVar, "controlPoint");
        wh.p.g(aVar, "device");
        wh.p.g(oVar, "listener");
        w.a aVar2 = w.a.a;
        e.a aVar3 = new e.a(bVar, aVar.j(aVar2.l()));
        this.a = aVar3;
        aVar3.q(new a(oVar, aVar), new bm.a());
        e.c cVar = new e.c(bVar, aVar.j(aVar2.n()));
        this.b = cVar;
        cVar.q(new b(), new hm.i());
        e.b bVar2 = new e.b(bVar, aVar.j(aVar2.m()));
        this.c = bVar2;
        bVar2.q(new c(), new bm.a());
    }

    @Override // x.b
    public void a(String str, p<ih.s> pVar) {
        wh.p.g(str, "speed");
        this.a.a(str, pVar);
    }

    @Override // x.b
    public void b(String str, String str2, p<ih.s> pVar) {
        wh.p.g(str, "uri");
        wh.p.g(str2, "title");
        this.a.b(str, str2, pVar);
    }

    @Override // x.b
    public void c(p<ih.s> pVar) {
        this.a.c(pVar);
    }

    public final boolean d() {
        return this.d;
    }

    public final void e(boolean z) {
        this.d = z;
    }
}
