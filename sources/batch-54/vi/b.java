package vi;

import kotlin.jvm.internal.Ref;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: AbstractPolymorphicSerializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class b<T> implements ri.b<T> {
    public abstract di.c<T> e();

    public ri.a<? extends T> c(ui.c cVar, String str) {
        wh.p.g(cVar, "decoder");
        return cVar.a().d(e(), str);
    }

    public ri.g<T> d(ui.f fVar, T t) {
        wh.p.g(fVar, "encoder");
        wh.p.g(t, "value");
        return fVar.a().e(e(), t);
    }

    public final T deserialize(ui.e eVar) {
        T t;
        wh.p.g(eVar, "decoder");
        ti.f descriptor = getDescriptor();
        ui.c cVarB = eVar.b(descriptor);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (cVarB.j()) {
            t = (T) b(cVarB);
        } else {
            t = null;
            while (true) {
                int iP = cVarB.p(getDescriptor());
                if (iP == -1) {
                    if (t != null) {
                        wh.p.e(t, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer.deserialize$lambda$3");
                        break;
                    }
                    throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) objectRef.element)).toString());
                }
                if (iP == 0) {
                    objectRef.element = cVarB.u(getDescriptor(), iP);
                } else {
                    if (iP != 1) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Invalid index in polymorphic deserialization of ");
                        String str = (String) objectRef.element;
                        if (str == null) {
                            str = "unknown class";
                        }
                        sb.append(str);
                        sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                        sb.append(iP);
                        throw new SerializationException(sb.toString());
                    }
                    Object obj = objectRef.element;
                    if (obj == null) {
                        throw new IllegalArgumentException("Cannot read polymorphic value before its type token".toString());
                    }
                    objectRef.element = obj;
                    t = (T) ui.c.a.c(cVarB, getDescriptor(), iP, ri.d.a(this, cVarB, (String) obj), null, 8, null);
                }
            }
        }
        cVarB.c(descriptor);
        return t;
    }

    public final void serialize(ui.f fVar, T t) {
        wh.p.g(fVar, "encoder");
        wh.p.g(t, "value");
        ri.g<? super T> gVarB = ri.d.b(this, fVar, t);
        ti.f descriptor = getDescriptor();
        ui.d dVarB = fVar.b(descriptor);
        dVarB.E(getDescriptor(), 0, gVarB.getDescriptor().h());
        ti.f descriptor2 = getDescriptor();
        wh.p.e(gVarB, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        dVarB.y(descriptor2, 1, gVarB, t);
        dVarB.c(descriptor);
    }

    public final T b(ui.c cVar) {
        return (T) ui.c.a.c(cVar, getDescriptor(), 1, ri.d.a(this, cVar, cVar.u(getDescriptor(), 0)), null, 8, null);
    }
}
