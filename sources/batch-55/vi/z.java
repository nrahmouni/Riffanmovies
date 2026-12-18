package vi;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class z extends p1<Double, double[], y> {
    public static final z c = new z();

    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public double[] q() {
        return new double[0];
    }

    public z() {
        super(si.a.C(wh.j.a));
    }

    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public int e(double[] dArr) {
        wh.p.g(dArr, "<this>");
        return dArr.length;
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void h(ui.c cVar, int i, y yVar, boolean z2) {
        wh.p.g(cVar, "decoder");
        wh.p.g(yVar, "builder");
        yVar.e(cVar.g(getDescriptor(), i));
    }

    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public y k(double[] dArr) {
        wh.p.g(dArr, "<this>");
        return new y(dArr);
    }

    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public void s(ui.d dVar, double[] dArr, int i) {
        wh.p.g(dVar, "encoder");
        wh.p.g(dArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            dVar.n(getDescriptor(), i2, dArr[i2]);
        }
    }
}
