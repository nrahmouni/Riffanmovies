package vi;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a0 implements ri.b<Double> {
    public static final a0 a = new a0();
    public static final ti.f b = new q1("kotlin.Double", ti.e.d.a);

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public Double deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return Double.valueOf(eVar.l());
    }

    public void b(ui.f fVar, double d) {
        wh.p.g(fVar, "encoder");
        fVar.u(d);
    }

    public ti.f getDescriptor() {
        return b;
    }

    public /* bridge */ /* synthetic */ void serialize(ui.f fVar, Object obj) {
        b(fVar, ((Number) obj).doubleValue());
    }
}
