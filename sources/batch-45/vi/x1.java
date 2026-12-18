package vi;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x1 extends p1<Short, short[], w1> {
    public static final x1 c = new x1();

    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public short[] q() {
        return new short[0];
    }

    public x1() {
        super(si.a.G(wh.u.a));
    }

    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public int e(short[] sArr) {
        wh.p.g(sArr, "<this>");
        return sArr.length;
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void h(ui.c cVar, int i, w1 w1Var, boolean z) {
        wh.p.g(cVar, "decoder");
        wh.p.g(w1Var, "builder");
        w1Var.e(cVar.t(getDescriptor(), i));
    }

    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public w1 k(short[] sArr) {
        wh.p.g(sArr, "<this>");
        return new w1(sArr);
    }

    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public void s(ui.d dVar, short[] sArr, int i) {
        wh.p.g(dVar, "encoder");
        wh.p.g(sArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            dVar.z(getDescriptor(), i2, sArr[i2]);
        }
    }
}
