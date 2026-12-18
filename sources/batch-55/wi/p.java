package wi;

import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.internal.JsonDecodingException;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class p implements ri.b<JsonNull> {
    public static final p a = new p();
    public static final ti.f b = SerialDescriptorsKt.d("kotlinx.serialization.json.JsonNull", ti.h.b.a, new ti.f[0], null, 8, null);

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public JsonNull deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        i.b(eVar);
        if (eVar.G()) {
            throw new JsonDecodingException("Expected 'null' literal");
        }
        eVar.h();
        return JsonNull.c;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void serialize(ui.f fVar, JsonNull jsonNull) {
        wh.p.g(fVar, "encoder");
        wh.p.g(jsonNull, "value");
        i.c(fVar);
        fVar.x();
    }

    public ti.f getDescriptor() {
        return b;
    }
}
