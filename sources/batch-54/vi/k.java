package vi;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class k extends p1<Byte, byte[], j> {
    public static final k c = new k();

    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public byte[] q() {
        return new byte[0];
    }

    public k() {
        super(si.a.A(wh.d.a));
    }

    @Override // vi.a
    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public int e(byte[] bArr) {
        wh.p.g(bArr, "<this>");
        return bArr.length;
    }

    @Override // vi.u, vi.a
    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void h(ui.c cVar, int i, j jVar, boolean z) {
        wh.p.g(cVar, "decoder");
        wh.p.g(jVar, "builder");
        jVar.e(cVar.B(getDescriptor(), i));
    }

    @Override // vi.a
    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public j k(byte[] bArr) {
        wh.p.g(bArr, "<this>");
        return new j(bArr);
    }

    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public void s(ui.d dVar, byte[] bArr, int i) {
        wh.p.g(dVar, "encoder");
        wh.p.g(bArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            dVar.r(getDescriptor(), i2, bArr[i2]);
        }
    }
}
