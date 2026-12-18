package vi;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j2 extends p1<ih.n, ih.o, i2> {
    public static final j2 c = new j2();

    public long[] u() {
        return ih.o.f(0);
    }

    public j2() {
        super(si.a.w(ih.n.b));
    }

    public /* bridge */ /* synthetic */ int e(Object obj) {
        return t(((ih.o) obj).u());
    }

    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return w(((ih.o) obj).u());
    }

    @Override // vi.p1
    public /* bridge */ /* synthetic */ void s(ui.d dVar, ih.o oVar, int i) {
        x(dVar, oVar.u(), i);
    }

    public int t(long[] jArr) {
        wh.p.g(jArr, "$this$collectionSize");
        return ih.o.o(jArr);
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void h(ui.c cVar, int i, i2 i2Var, boolean z) {
        wh.p.g(cVar, "decoder");
        wh.p.g(i2Var, "builder");
        i2Var.e(ih.n.b(cVar.s(getDescriptor(), i).i()));
    }

    public i2 w(long[] jArr) {
        wh.p.g(jArr, "$this$toBuilder");
        return new i2(jArr, null);
    }

    public void x(ui.d dVar, long[] jArr, int i) {
        wh.p.g(dVar, "encoder");
        wh.p.g(jArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            dVar.g(getDescriptor(), i2).w(ih.o.m(jArr, i2));
        }
    }

    @Override // vi.p1
    public /* bridge */ /* synthetic */ ih.o q() {
        return ih.o.e(u());
    }
}
