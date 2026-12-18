package vi;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class r implements ri.b<Character> {
    public static final r a = new r();
    public static final ti.f b = new q1("kotlin.Char", ti.e.c.a);

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public Character deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return Character.valueOf(eVar.o());
    }

    public void b(ui.f fVar, char c) {
        wh.p.g(fVar, "encoder");
        fVar.B(c);
    }

    public ti.f getDescriptor() {
        return b;
    }

    public /* bridge */ /* synthetic */ void serialize(ui.f fVar, Object obj) {
        b(fVar, ((Character) obj).charValue());
    }
}
