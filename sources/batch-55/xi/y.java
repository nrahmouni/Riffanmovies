package xi;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class y extends c {
    public final kotlinx.serialization.json.c f;

    public int p(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(wi.a aVar, kotlinx.serialization.json.c cVar) {
        super(aVar, cVar, null);
        wh.p.g(aVar, "json");
        wh.p.g(cVar, "value");
        this.f = cVar;
        X("primitive");
    }

    @Override // xi.c
    public kotlinx.serialization.json.b e0(String str) {
        wh.p.g(str, "tag");
        if (str == "primitive") {
            return s0();
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag".toString());
    }

    @Override // xi.c
    /* JADX INFO: renamed from: u0, reason: from bridge method before code generation */
    public kotlinx.serialization.json.c s0() {
        return this.f;
    }
}
