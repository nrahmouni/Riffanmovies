package vi;

/* JADX INFO: compiled from: ValueClasses.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class k2 implements ri.b<ih.n> {
    public static final k2 a = new k2();
    public static final ti.f b = m0.a("kotlin.ULong", si.a.F(wh.q.a));

    public long a(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return ih.n.b(eVar.f(getDescriptor()).i());
    }

    public void b(ui.f fVar, long j) {
        wh.p.g(fVar, "encoder");
        fVar.s(getDescriptor()).w(j);
    }

    public ti.f getDescriptor() {
        return b;
    }

    public /* bridge */ /* synthetic */ void serialize(ui.f fVar, Object obj) {
        b(fVar, ((ih.n) obj).f());
    }

    public /* bridge */ /* synthetic */ Object deserialize(ui.e eVar) {
        return ih.n.a(a(eVar));
    }
}
