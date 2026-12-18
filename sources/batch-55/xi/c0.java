package xi;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.AbstractJsonTreeEncoder;

/* JADX INFO: compiled from: TreeJsonEncoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c0 extends AbstractJsonTreeEncoder {
    public final Map<String, kotlinx.serialization.json.b> f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(wi.a aVar, vh.l<? super kotlinx.serialization.json.b, ih.s> lVar) {
        super(aVar, lVar, null);
        wh.p.g(aVar, "json");
        wh.p.g(lVar, "nodeConsumer");
        this.f = new LinkedHashMap();
    }

    public <T> void G(ti.f fVar, int i, ri.g<? super T> gVar, T t) {
        wh.p.g(fVar, "descriptor");
        wh.p.g(gVar, "serializer");
        if (t != null || ((AbstractJsonTreeEncoder) this).d.f()) {
            super.G(fVar, i, gVar, t);
        }
    }

    public kotlinx.serialization.json.b r0() {
        return new JsonObject(this.f);
    }

    public void s0(String str, kotlinx.serialization.json.b bVar) {
        wh.p.g(str, "key");
        wh.p.g(bVar, "element");
        this.f.put(str, bVar);
    }

    public final Map<String, kotlinx.serialization.json.b> t0() {
        return this.f;
    }
}
