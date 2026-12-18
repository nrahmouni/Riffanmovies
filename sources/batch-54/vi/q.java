package vi;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class q extends p1<Character, char[], p> {
    public static final q c = new q();

    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public char[] q() {
        return new char[0];
    }

    public q() {
        super(si.a.B(wh.e.a));
    }

    @Override // vi.a
    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public int e(char[] cArr) {
        wh.p.g(cArr, "<this>");
        return cArr.length;
    }

    @Override // vi.u, vi.a
    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void h(ui.c cVar, int i, p pVar, boolean z) {
        wh.p.g(cVar, "decoder");
        wh.p.g(pVar, "builder");
        pVar.e(cVar.n(getDescriptor(), i));
    }

    @Override // vi.a
    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public p k(char[] cArr) {
        wh.p.g(cArr, "<this>");
        return new p(cArr);
    }

    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public void s(ui.d dVar, char[] cArr, int i) {
        wh.p.g(dVar, "encoder");
        wh.p.g(cArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            dVar.e(getDescriptor(), i2, cArr[i2]);
        }
    }
}
