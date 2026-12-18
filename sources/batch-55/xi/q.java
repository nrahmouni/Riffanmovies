package xi;

/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class q extends j {
    public final boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(h0 h0Var, boolean z2) {
        super(h0Var);
        wh.p.g(h0Var, "writer");
        this.c = z2;
    }

    @Override // xi.j
    public void d(byte b) {
        boolean z2 = this.c;
        String strE = ih.j.e(ih.j.b(b));
        if (z2) {
            m(strE);
        } else {
            j(strE);
        }
    }

    @Override // xi.j
    public void h(int i) {
        boolean z2 = this.c;
        int iB = ih.l.b(i);
        if (z2) {
            m(Long.toString(((long) iB) & 4294967295L, 10));
        } else {
            j(Long.toString(((long) iB) & 4294967295L, 10));
        }
    }

    @Override // xi.j
    public void i(long j) {
        boolean z2 = this.c;
        long jB = ih.n.b(j);
        if (z2) {
            m(p.a(jB, 10));
        } else {
            j(o.a(jB, 10));
        }
    }

    @Override // xi.j
    public void k(short s) {
        boolean z2 = this.c;
        String strE = ih.q.e(ih.q.b(s));
        if (z2) {
            m(strE);
        } else {
            j(strE);
        }
    }
}
