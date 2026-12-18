package vi;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e0 extends p1<Float, float[], d0> {
    public static final e0 c = new e0();

    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public float[] q() {
        return new float[0];
    }

    public e0() {
        super(si.a.D(wh.k.a));
    }

    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public int e(float[] fArr) {
        wh.p.g(fArr, "<this>");
        return fArr.length;
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void h(ui.c cVar, int i, d0 d0Var, boolean z) {
        wh.p.g(cVar, "decoder");
        wh.p.g(d0Var, "builder");
        d0Var.e(cVar.m(getDescriptor(), i));
    }

    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public d0 k(float[] fArr) {
        wh.p.g(fArr, "<this>");
        return new d0(fArr);
    }

    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public void s(ui.d dVar, float[] fArr, int i) {
        wh.p.g(dVar, "encoder");
        wh.p.g(fArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            dVar.i(getDescriptor(), i2, fArr[i2]);
        }
    }
}
