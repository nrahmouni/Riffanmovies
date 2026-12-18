package vi;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y0 extends p1<Long, long[], x0> {
    public static final y0 c = new y0();

    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public long[] q() {
        return new long[0];
    }

    public y0() {
        super(si.a.F(wh.q.a));
    }

    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public int e(long[] jArr) {
        wh.p.g(jArr, "<this>");
        return jArr.length;
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void h(ui.c cVar, int i, x0 x0Var, boolean z) {
        wh.p.g(cVar, "decoder");
        wh.p.g(x0Var, "builder");
        x0Var.e(cVar.r(getDescriptor(), i));
    }

    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public x0 k(long[] jArr) {
        wh.p.g(jArr, "<this>");
        return new x0(jArr);
    }

    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public void s(ui.d dVar, long[] jArr, int i) {
        wh.p.g(dVar, "encoder");
        wh.p.g(jArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            dVar.D(getDescriptor(), i2, jArr[i2]);
        }
    }
}
