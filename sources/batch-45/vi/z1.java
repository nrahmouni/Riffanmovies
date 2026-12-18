package vi;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class z1 implements ri.b<String> {
    public static final z1 a = new z1();
    public static final ti.f b = new q1("kotlin.String", ti.e.i.a);

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public String deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return eVar.q();
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void serialize(ui.f fVar, String str) {
        wh.p.g(fVar, "encoder");
        wh.p.g(str, "value");
        fVar.q(str);
    }

    public ti.f getDescriptor() {
        return b;
    }
}
