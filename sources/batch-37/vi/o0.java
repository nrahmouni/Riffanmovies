package vi;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class o0 extends p1<Integer, int[], n0> {
    public static final o0 c = new o0();

    @Override // vi.p1
    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public int[] q() {
        return new int[0];
    }

    public o0() {
        super(si.a.E(wh.o.a));
    }

    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public int e(int[] iArr) {
        wh.p.g(iArr, "<this>");
        return iArr.length;
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void h(ui.c cVar, int i, n0 n0Var, boolean z) {
        wh.p.g(cVar, "decoder");
        wh.p.g(n0Var, "builder");
        n0Var.e(cVar.y(getDescriptor(), i));
    }

    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public n0 k(int[] iArr) {
        wh.p.g(iArr, "<this>");
        return new n0(iArr);
    }

    @Override // vi.p1
    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public void s(ui.d dVar, int[] iArr, int i) {
        wh.p.g(dVar, "encoder");
        wh.p.g(iArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            dVar.v(getDescriptor(), i2, iArr[i2]);
        }
    }
}
