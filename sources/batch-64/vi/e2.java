package vi;

/* JADX INFO: compiled from: ValueClasses.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e2 implements ri.b<ih.j> {
    public static final e2 a = new e2();
    public static final ti.f b = m0.a("kotlin.UByte", si.a.A(wh.d.a));

    public byte a(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return ih.j.b(eVar.f(getDescriptor()).H());
    }

    public void b(ui.f fVar, byte b2) {
        wh.p.g(fVar, "encoder");
        fVar.s(getDescriptor()).f(b2);
    }

    public ti.f getDescriptor() {
        return b;
    }

    public /* bridge */ /* synthetic */ void serialize(ui.f fVar, Object obj) {
        b(fVar, ((ih.j) obj).f());
    }

    public /* bridge */ /* synthetic */ Object deserialize(ui.e eVar) {
        return ih.j.a(a(eVar));
    }
}
