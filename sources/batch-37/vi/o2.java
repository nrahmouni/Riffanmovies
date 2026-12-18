package vi;

import kotlinx.serialization.internal.ObjectSerializer;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class o2 implements ri.b<ih.s> {
    public static final o2 b = new o2();
    public final /* synthetic */ ObjectSerializer<ih.s> a = new ObjectSerializer<>("kotlin.Unit", ih.s.a);

    public void a(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        this.a.deserialize(eVar);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void serialize(ui.f fVar, ih.s sVar) {
        wh.p.g(fVar, "encoder");
        wh.p.g(sVar, "value");
        this.a.serialize(fVar, sVar);
    }

    public ti.f getDescriptor() {
        return this.a.getDescriptor();
    }

    public /* bridge */ /* synthetic */ Object deserialize(ui.e eVar) {
        a(eVar);
        return ih.s.a;
    }
}
