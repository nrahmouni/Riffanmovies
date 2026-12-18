package vi;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d2 extends p1<ih.j, ih.k, c2> {
    public static final d2 c = new d2();

    public byte[] u() {
        return ih.k.f(0);
    }

    public d2() {
        super(si.a.u(ih.j.b));
    }

    public /* bridge */ /* synthetic */ int e(Object obj) {
        return t(((ih.k) obj).u());
    }

    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return w(((ih.k) obj).u());
    }

    public /* bridge */ /* synthetic */ void s(ui.d dVar, Object obj, int i) {
        x(dVar, ((ih.k) obj).u(), i);
    }

    public int t(byte[] bArr) {
        wh.p.g(bArr, "$this$collectionSize");
        return ih.k.o(bArr);
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void h(ui.c cVar, int i, c2 c2Var, boolean z) {
        wh.p.g(cVar, "decoder");
        wh.p.g(c2Var, "builder");
        c2Var.e(ih.j.b(cVar.s(getDescriptor(), i).H()));
    }

    public c2 w(byte[] bArr) {
        wh.p.g(bArr, "$this$toBuilder");
        return new c2(bArr, null);
    }

    public void x(ui.d dVar, byte[] bArr, int i) {
        wh.p.g(dVar, "encoder");
        wh.p.g(bArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            dVar.g(getDescriptor(), i2).f(ih.k.m(bArr, i2));
        }
    }

    public /* bridge */ /* synthetic */ Object q() {
        return ih.k.e(u());
    }
}
