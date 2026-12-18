package vi;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class p0 implements ri.b<Integer> {
    public static final p0 a = new p0();
    public static final ti.f b = new q1("kotlin.Int", ti.e.f.a);

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public Integer deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return Integer.valueOf(eVar.w());
    }

    public void b(ui.f fVar, int i) {
        wh.p.g(fVar, "encoder");
        fVar.p(i);
    }

    public ti.f getDescriptor() {
        return b;
    }

    public /* bridge */ /* synthetic */ void serialize(ui.f fVar, Object obj) {
        b(fVar, ((Number) obj).intValue());
    }
}
