package wi;

import kotlinx.serialization.json.internal.TreeJsonEncoderKt;

/* JADX INFO: compiled from: JsonTransformingSerializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class u<T> implements ri.b<T> {
    private final ri.b<T> tSerializer;

    public kotlinx.serialization.json.b transformDeserialize(kotlinx.serialization.json.b bVar) {
        wh.p.g(bVar, "element");
        return bVar;
    }

    public kotlinx.serialization.json.b transformSerialize(kotlinx.serialization.json.b bVar) {
        wh.p.g(bVar, "element");
        return bVar;
    }

    public u(ri.b<T> bVar) {
        wh.p.g(bVar, "tSerializer");
        this.tSerializer = bVar;
    }

    public final T deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        f fVarD = i.d(eVar);
        return (T) fVarD.d().d(this.tSerializer, transformDeserialize(fVarD.v()));
    }

    public ti.f getDescriptor() {
        return this.tSerializer.getDescriptor();
    }

    public final void serialize(ui.f fVar, T t) {
        wh.p.g(fVar, "encoder");
        wh.p.g(t, "value");
        j jVarE = i.e(fVar);
        jVarE.o(transformSerialize(TreeJsonEncoderKt.c(jVarE.d(), t, this.tSerializer)));
    }
}
