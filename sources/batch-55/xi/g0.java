package xi;

import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: TreeJsonEncoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class g0 extends c0 {
    public String g;
    public boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(wi.a aVar, vh.l<? super kotlinx.serialization.json.b, ih.s> lVar) {
        super(aVar, lVar);
        wh.p.g(aVar, "json");
        wh.p.g(lVar, "nodeConsumer");
        this.h = true;
    }

    @Override // xi.c0
    public kotlinx.serialization.json.b r0() {
        return new JsonObject(t0());
    }

    @Override // xi.c0
    public void s0(String str, kotlinx.serialization.json.b bVar) {
        wh.p.g(str, "key");
        wh.p.g(bVar, "element");
        if (!this.h) {
            Map<String, kotlinx.serialization.json.b> mapT0 = t0();
            String str2 = this.g;
            if (str2 == null) {
                wh.p.y("tag");
                str2 = null;
            }
            mapT0.put(str2, bVar);
            this.h = true;
            return;
        }
        if (bVar instanceof kotlinx.serialization.json.c) {
            this.g = ((kotlinx.serialization.json.c) bVar).e();
            this.h = false;
        } else {
            if (bVar instanceof JsonObject) {
                throw w.d(wi.r.a.getDescriptor());
            }
            if (!(bVar instanceof kotlinx.serialization.json.a)) {
                throw new NoWhenBranchMatchedException();
            }
            throw w.d(wi.b.a.getDescriptor());
        }
    }
}
