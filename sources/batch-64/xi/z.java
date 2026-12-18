package xi;

import kotlinx.serialization.json.internal.AbstractJsonTreeEncoder;

/* JADX INFO: compiled from: TreeJsonEncoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class z extends AbstractJsonTreeEncoder {
    public kotlinx.serialization.json.b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(wi.a aVar, vh.l<? super kotlinx.serialization.json.b, ih.s> lVar) {
        super(aVar, lVar, null);
        wh.p.g(aVar, "json");
        wh.p.g(lVar, "nodeConsumer");
        Z("primitive");
    }

    public kotlinx.serialization.json.b r0() {
        kotlinx.serialization.json.b bVar = this.f;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?".toString());
    }

    public void s0(String str, kotlinx.serialization.json.b bVar) {
        wh.p.g(str, "key");
        wh.p.g(bVar, "element");
        if (!(str == "primitive")) {
            throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag".toString());
        }
        if (!(this.f == null)) {
            throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?".toString());
        }
        this.f = bVar;
    }
}
