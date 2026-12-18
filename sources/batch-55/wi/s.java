package wi;

import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.json.JsonNull;
import xi.w;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class s implements ri.b<kotlinx.serialization.json.c> {
    public static final s a = new s();
    public static final ti.f b = SerialDescriptorsKt.d("kotlinx.serialization.json.JsonPrimitive", ti.e.i.a, new ti.f[0], null, 8, null);

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public kotlinx.serialization.json.c deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        kotlinx.serialization.json.b bVarV = i.d(eVar).v();
        if (bVarV instanceof kotlinx.serialization.json.c) {
            return (kotlinx.serialization.json.c) bVarV;
        }
        throw w.f(-1, "Unexpected JSON element, expected JsonPrimitive, had " + wh.s.b(bVarV.getClass()), bVarV.toString());
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void serialize(ui.f fVar, kotlinx.serialization.json.c cVar) {
        wh.p.g(fVar, "encoder");
        wh.p.g(cVar, "value");
        i.c(fVar);
        if (cVar instanceof JsonNull) {
            fVar.j(p.a, JsonNull.c);
        } else {
            fVar.j(n.a, (m) cVar);
        }
    }

    public ti.f getDescriptor() {
        return b;
    }
}
