package vi;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h extends p1<Boolean, boolean[], g> {
    public static final h c = new h();

    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public boolean[] q() {
        return new boolean[0];
    }

    public h() {
        super(si.a.z(wh.c.a));
    }

    @Override // vi.a
    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public int e(boolean[] zArr) {
        wh.p.g(zArr, "<this>");
        return zArr.length;
    }

    @Override // vi.u, vi.a
    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void h(ui.c cVar, int i, g gVar, boolean z) {
        wh.p.g(cVar, "decoder");
        wh.p.g(gVar, "builder");
        gVar.e(cVar.F(getDescriptor(), i));
    }

    @Override // vi.a
    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public g k(boolean[] zArr) {
        wh.p.g(zArr, "<this>");
        return new g(zArr);
    }

    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public void s(ui.d dVar, boolean[] zArr, int i) {
        wh.p.g(dVar, "encoder");
        wh.p.g(zArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            dVar.F(getDescriptor(), i2, zArr[i2]);
        }
    }
}
