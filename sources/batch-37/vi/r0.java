package vi;

import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class r0<K, V, R> implements ri.b<R> {
    public final ri.b<K> a;
    public final ri.b<V> b;

    public r0(ri.b<K> bVar, ri.b<V> bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public /* synthetic */ r0(ri.b bVar, ri.b bVar2, wh.i iVar) {
        this(bVar, bVar2);
    }

    public abstract K a(R r);

    public abstract V b(R r);

    public abstract R c(K k, V v);

    /* JADX WARN: Multi-variable type inference failed */
    public R deserialize(ui.e eVar) {
        wh.p.g(eVar, "decoder");
        ui.c cVarB = eVar.b(getDescriptor());
        if (cVarB.j()) {
            return (R) c(ui.c.a.c(cVarB, getDescriptor(), 0, this.a, null, 8, null), ui.c.a.c(cVarB, getDescriptor(), 1, this.b, null, 8, null));
        }
        Object objA = b2.a();
        Object objA2 = b2.a();
        while (true) {
            int iP = cVarB.p(getDescriptor());
            if (iP == -1) {
                cVarB.c(getDescriptor());
                if (objA == b2.a()) {
                    throw new SerializationException("Element 'key' is missing");
                }
                if (objA2 != b2.a()) {
                    return (R) c(objA, objA2);
                }
                throw new SerializationException("Element 'value' is missing");
            }
            if (iP == 0) {
                objA = ui.c.a.c(cVarB, getDescriptor(), 0, this.a, null, 8, null);
            } else {
                if (iP != 1) {
                    throw new SerializationException("Invalid index: " + iP);
                }
                objA2 = ui.c.a.c(cVarB, getDescriptor(), 1, this.b, null, 8, null);
            }
        }
    }

    public void serialize(ui.f fVar, R r) {
        wh.p.g(fVar, "encoder");
        ui.d dVarB = fVar.b(getDescriptor());
        dVarB.y(getDescriptor(), 0, this.a, a(r));
        dVarB.y(getDescriptor(), 1, this.b, b(r));
        dVarB.c(getDescriptor());
    }
}
