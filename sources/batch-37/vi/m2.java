package vi;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class m2 extends p1<ih.q, ih.r, l2> {
    public static final m2 c = new m2();

    public short[] u() {
        return ih.r.f(0);
    }

    public m2() {
        super(si.a.x(ih.q.b));
    }

    public /* bridge */ /* synthetic */ int e(Object obj) {
        return t(((ih.r) obj).u());
    }

    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return w(((ih.r) obj).u());
    }

    @Override // vi.p1
    public /* bridge */ /* synthetic */ void s(ui.d dVar, ih.r rVar, int i) {
        x(dVar, rVar.u(), i);
    }

    public int t(short[] sArr) {
        wh.p.g(sArr, "$this$collectionSize");
        return ih.r.o(sArr);
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void h(ui.c cVar, int i, l2 l2Var, boolean z) {
        wh.p.g(cVar, "decoder");
        wh.p.g(l2Var, "builder");
        l2Var.e(ih.q.b(cVar.s(getDescriptor(), i).k()));
    }

    public l2 w(short[] sArr) {
        wh.p.g(sArr, "$this$toBuilder");
        return new l2(sArr, null);
    }

    public void x(ui.d dVar, short[] sArr, int i) {
        wh.p.g(dVar, "encoder");
        wh.p.g(sArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            dVar.g(getDescriptor(), i2).k(ih.r.m(sArr, i2));
        }
    }

    @Override // vi.p1
    public /* bridge */ /* synthetic */ ih.r q() {
        return ih.r.e(u());
    }
}
