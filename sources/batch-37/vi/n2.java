package vi;

/* JADX INFO: compiled from: ValueClasses.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class n2 implements ri.b<ih.q> {
    public static final n2 a = new n2();
    public static final ti.f b = m0.a("kotlin.UShort", si.a.G(wh.u.a));

    public short a(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return ih.q.b(eVar.f(getDescriptor()).k());
    }

    public void b(ui.f fVar, short s) {
        wh.p.g(fVar, "encoder");
        fVar.s(getDescriptor()).k(s);
    }

    public ti.f getDescriptor() {
        return b;
    }

    public /* bridge */ /* synthetic */ void serialize(ui.f fVar, Object obj) {
        b(fVar, ((ih.q) obj).f());
    }

    public /* bridge */ /* synthetic */ Object deserialize(ui.e eVar) {
        return ih.q.a(a(eVar));
    }
}
