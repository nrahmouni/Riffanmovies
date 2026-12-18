package xi;

/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class r extends j {
    public final wi.a c;
    public int d;

    @Override // xi.j
    public void b() {
        n(true);
        this.d++;
    }

    @Override // xi.j
    public void c() {
        n(false);
        j("\n");
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            j(this.c.e().i());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(h0 h0Var, wi.a aVar) {
        super(h0Var);
        wh.p.g(h0Var, "writer");
        wh.p.g(aVar, "json");
        this.c = aVar;
    }

    @Override // xi.j
    public void o() {
        e(' ');
    }

    @Override // xi.j
    public void p() {
        this.d--;
    }
}
