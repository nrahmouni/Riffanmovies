package vi;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class i implements ri.b<Boolean> {
    public static final i a = new i();
    public static final ti.f b = new q1("kotlin.Boolean", ti.e.a.a);

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public Boolean deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return Boolean.valueOf(eVar.C());
    }

    public void b(ui.f fVar, boolean z) {
        wh.p.g(fVar, "encoder");
        fVar.l(z);
    }

    public ti.f getDescriptor() {
        return b;
    }

    public /* bridge */ /* synthetic */ void serialize(ui.f fVar, Object obj) {
        b(fVar, ((Boolean) obj).booleanValue());
    }
}
