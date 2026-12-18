package vi;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f0 implements ri.b<Float> {
    public static final f0 a = new f0();
    public static final ti.f b = new q1("kotlin.Float", ti.e.e.a);

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public Float deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return Float.valueOf(eVar.z());
    }

    public void b(ui.f fVar, float f) {
        wh.p.g(fVar, "encoder");
        fVar.m(f);
    }

    public ti.f getDescriptor() {
        return b;
    }

    public /* bridge */ /* synthetic */ void serialize(ui.f fVar, Object obj) {
        b(fVar, ((Number) obj).floatValue());
    }
}
