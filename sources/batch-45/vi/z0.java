package vi;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class z0 implements ri.b<Long> {
    public static final z0 a = new z0();
    public static final ti.f b = new q1("kotlin.Long", ti.e.g.a);

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public Long deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return Long.valueOf(eVar.i());
    }

    public void b(ui.f fVar, long j) {
        wh.p.g(fVar, "encoder");
        fVar.w(j);
    }

    public ti.f getDescriptor() {
        return b;
    }

    public /* bridge */ /* synthetic */ void serialize(ui.f fVar, Object obj) {
        b(fVar, ((Number) obj).longValue());
    }
}
