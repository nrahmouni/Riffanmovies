package kotlinx.serialization.json;

import ih.s;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import ti.d;
import ti.f;
import ui.e;
import vh.l;
import wh.p;
import wi.i;
import wi.n;
import wi.r;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class JsonElementSerializer implements ri.b<b> {
    public static final JsonElementSerializer a = new JsonElementSerializer();
    public static final f b = SerialDescriptorsKt.c("kotlinx.serialization.json.JsonElement", d.b.a, new f[0], new l<ti.a, s>() { // from class: kotlinx.serialization.json.JsonElementSerializer$descriptor$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ti.a) obj);
            return s.a;
        }

        public final void invoke(ti.a aVar) {
            p.g(aVar, "$this$buildSerialDescriptor");
            ti.a.b(aVar, "JsonPrimitive", i.a(new vh.a<f>() { // from class: kotlinx.serialization.json.JsonElementSerializer$descriptor$1.1
                public final f invoke() {
                    return wi.s.a.getDescriptor();
                }
            }), null, false, 12, null);
            ti.a.b(aVar, "JsonNull", i.a(new vh.a<f>() { // from class: kotlinx.serialization.json.JsonElementSerializer$descriptor$1.2
                public final f invoke() {
                    return wi.p.a.getDescriptor();
                }
            }), null, false, 12, null);
            ti.a.b(aVar, "JsonLiteral", i.a(new vh.a<f>() { // from class: kotlinx.serialization.json.JsonElementSerializer$descriptor$1.3
                public final f invoke() {
                    return n.a.getDescriptor();
                }
            }), null, false, 12, null);
            ti.a.b(aVar, "JsonObject", i.a(new vh.a<f>() { // from class: kotlinx.serialization.json.JsonElementSerializer$descriptor$1.4
                public final f invoke() {
                    return r.a.getDescriptor();
                }
            }), null, false, 12, null);
            ti.a.b(aVar, "JsonArray", i.a(new vh.a<f>() { // from class: kotlinx.serialization.json.JsonElementSerializer$descriptor$1.5
                public final f invoke() {
                    return wi.b.a.getDescriptor();
                }
            }), null, false, 12, null);
        }
    });

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public b deserialize(e eVar) {
        p.g(eVar, "decoder");
        return i.d(eVar).v();
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public void serialize(ui.f fVar, b bVar) {
        p.g(fVar, "encoder");
        p.g(bVar, "value");
        i.c(fVar);
        if (bVar instanceof c) {
            fVar.j(wi.s.a, bVar);
        } else if (bVar instanceof JsonObject) {
            fVar.j(r.a, bVar);
        } else if (bVar instanceof a) {
            fVar.j(wi.b.a, bVar);
        }
    }

    public f getDescriptor() {
        return b;
    }
}
