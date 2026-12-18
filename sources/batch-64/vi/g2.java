package vi;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class g2 extends p1<ih.l, ih.m, f2> {
    public static final g2 c = new g2();

    public int[] u() {
        return ih.m.f(0);
    }

    public g2() {
        super(si.a.v(ih.l.b));
    }

    public /* bridge */ /* synthetic */ int e(Object obj) {
        return t(((ih.m) obj).u());
    }

    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return w(((ih.m) obj).u());
    }

    public /* bridge */ /* synthetic */ void s(ui.d dVar, Object obj, int i) {
        x(dVar, ((ih.m) obj).u(), i);
    }

    public int t(int[] iArr) {
        wh.p.g(iArr, "$this$collectionSize");
        return ih.m.o(iArr);
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void h(ui.c cVar, int i, f2 f2Var, boolean z) {
        wh.p.g(cVar, "decoder");
        wh.p.g(f2Var, "builder");
        f2Var.e(ih.l.b(cVar.s(getDescriptor(), i).w()));
    }

    public f2 w(int[] iArr) {
        wh.p.g(iArr, "$this$toBuilder");
        return new f2(iArr, null);
    }

    public void x(ui.d dVar, int[] iArr, int i) {
        wh.p.g(dVar, "encoder");
        wh.p.g(iArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            dVar.g(getDescriptor(), i2).p(ih.m.m(iArr, i2));
        }
    }

    public /* bridge */ /* synthetic */ Object q() {
        return ih.m.e(u());
    }
}
