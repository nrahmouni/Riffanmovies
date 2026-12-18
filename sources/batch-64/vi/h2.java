package vi;

/* JADX INFO: compiled from: ValueClasses.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class h2 implements ri.b<ih.l> {
    public static final h2 a = new h2();
    public static final ti.f b = m0.a("kotlin.UInt", si.a.E(wh.o.a));

    public int a(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return ih.l.b(eVar.f(getDescriptor()).w());
    }

    public void b(ui.f fVar, int i) {
        wh.p.g(fVar, "encoder");
        fVar.s(getDescriptor()).p(i);
    }

    public ti.f getDescriptor() {
        return b;
    }

    public /* bridge */ /* synthetic */ void serialize(ui.f fVar, Object obj) {
        b(fVar, ((ih.l) obj).f());
    }

    public /* bridge */ /* synthetic */ Object deserialize(ui.e eVar) {
        return ih.l.a(a(eVar));
    }
}
