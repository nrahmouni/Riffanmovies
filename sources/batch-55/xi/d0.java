package xi;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d0 extends c {
    public final kotlinx.serialization.json.a f;
    public final int g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(wi.a aVar, kotlinx.serialization.json.a aVar2) {
        super(aVar, aVar2, null);
        wh.p.g(aVar, "json");
        wh.p.g(aVar2, "value");
        this.f = aVar2;
        this.g = s0().size();
        this.h = -1;
    }

    public String a0(ti.f fVar, int i) {
        wh.p.g(fVar, "desc");
        return String.valueOf(i);
    }

    @Override // xi.c
    public kotlinx.serialization.json.b e0(String str) {
        wh.p.g(str, "tag");
        return s0().f(Integer.parseInt(str));
    }

    public int p(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
        int i = this.h;
        if (i >= this.g - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.h = i2;
        return i2;
    }

    @Override // xi.c
    /* JADX INFO: renamed from: u0, reason: from bridge method before code generation */
    public kotlinx.serialization.json.a s0() {
        return this.f;
    }
}
