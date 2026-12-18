package xi;

import java.util.List;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.JsonTreeDecoder;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class f0 extends JsonTreeDecoder {
    public final JsonObject k;
    public final List<String> l;
    public final int m;
    public int n;

    @Override // xi.c
    public void c(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(wi.a aVar, JsonObject jsonObject) {
        super(aVar, jsonObject, null, null, 12, null);
        wh.p.g(aVar, "json");
        wh.p.g(jsonObject, "value");
        this.k = jsonObject;
        List<String> listB0 = jh.b0.B0(s0().keySet());
        this.l = listB0;
        this.m = listB0.size() * 2;
        this.n = -1;
    }

    public String a0(ti.f fVar, int i) {
        wh.p.g(fVar, "desc");
        return this.l.get(i / 2);
    }

    @Override // xi.c
    public kotlinx.serialization.json.b e0(String str) {
        wh.p.g(str, "tag");
        return this.n % 2 == 0 ? wi.h.c(str) : (kotlinx.serialization.json.b) kotlin.collections.a.i(s0(), str);
    }

    public int p(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
        int i = this.n;
        if (i >= this.m - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.n = i2;
        return i2;
    }

    @Override // xi.c
    /* JADX INFO: renamed from: w0, reason: from bridge method before code generation */
    public JsonObject s0() {
        return this.k;
    }
}
