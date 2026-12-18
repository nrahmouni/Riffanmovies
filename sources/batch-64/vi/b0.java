package vi;

/* JADX INFO: compiled from: BuiltInSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b0 implements ri.b<gi.b> {
    public static final b0 a = new b0();
    public static final ti.f b = new q1("kotlin.time.Duration", ti.e.i.a);

    public long a(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        return gi.b.b.d(eVar.q());
    }

    public void b(ui.f fVar, long j) {
        wh.p.g(fVar, "encoder");
        fVar.q(gi.b.G(j));
    }

    public ti.f getDescriptor() {
        return b;
    }

    public /* bridge */ /* synthetic */ void serialize(ui.f fVar, Object obj) {
        b(fVar, ((gi.b) obj).K());
    }

    public /* bridge */ /* synthetic */ Object deserialize(ui.e eVar) {
        return gi.b.f(a(eVar));
    }
}
