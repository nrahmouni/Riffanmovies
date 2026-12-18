package vi;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class l implements ri.b<Byte> {
    public static final l a = new l();
    public static final ti.f b = new q1("kotlin.Byte", ti.e.b.a);

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public Byte deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return Byte.valueOf(eVar.H());
    }

    public void b(ui.f fVar, byte b2) {
        wh.p.g(fVar, "encoder");
        fVar.f(b2);
    }

    public ti.f getDescriptor() {
        return b;
    }

    public /* bridge */ /* synthetic */ void serialize(ui.f fVar, Object obj) {
        b(fVar, ((Number) obj).byteValue());
    }
}
