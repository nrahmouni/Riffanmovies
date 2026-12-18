package vi;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y1 implements ri.b<Short> {
    public static final y1 a = new y1();
    public static final ti.f b = new q1("kotlin.Short", ti.e.h.a);

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public Short deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return Short.valueOf(eVar.k());
    }

    public void b(ui.f fVar, short s) {
        wh.p.g(fVar, "encoder");
        fVar.k(s);
    }

    public ti.f getDescriptor() {
        return b;
    }

    public /* bridge */ /* synthetic */ void serialize(ui.f fVar, Object obj) {
        b(fVar, ((Number) obj).shortValue());
    }
}
