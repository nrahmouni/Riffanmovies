package xi;

import java.util.ArrayList;
import kotlinx.serialization.json.internal.AbstractJsonTreeEncoder;

/* JADX INFO: compiled from: TreeJsonEncoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e0 extends AbstractJsonTreeEncoder {
    public final ArrayList<kotlinx.serialization.json.b> f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(wi.a aVar, vh.l<? super kotlinx.serialization.json.b, ih.s> lVar) {
        super(aVar, lVar, null);
        wh.p.g(aVar, "json");
        wh.p.g(lVar, "nodeConsumer");
        this.f = new ArrayList<>();
    }

    public String b0(ti.f fVar, int i) {
        wh.p.g(fVar, "descriptor");
        return String.valueOf(i);
    }

    public kotlinx.serialization.json.b r0() {
        return new kotlinx.serialization.json.a(this.f);
    }

    public void s0(String str, kotlinx.serialization.json.b bVar) {
        wh.p.g(str, "key");
        wh.p.g(bVar, "element");
        this.f.add(Integer.parseInt(str), bVar);
    }
}
