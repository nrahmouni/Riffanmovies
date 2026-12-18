package xi;

import java.util.List;
import kotlinx.serialization.modules.SerializersModuleCollector;

/* JADX INFO: compiled from: PolymorphismValidator.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class j0 implements SerializersModuleCollector {
    public final boolean a;
    public final String b;

    public <Base> void b(di.c<Base> cVar, vh.l<? super Base, ? extends ri.g<? super Base>> lVar) {
        wh.p.g(cVar, "baseClass");
        wh.p.g(lVar, "defaultSerializerProvider");
    }

    public <T> void c(di.c<T> cVar, vh.l<? super List<? extends ri.b<?>>, ? extends ri.b<?>> lVar) {
        wh.p.g(cVar, "kClass");
        wh.p.g(lVar, "provider");
    }

    public <Base> void e(di.c<Base> cVar, vh.l<? super String, ? extends ri.a<? extends Base>> lVar) {
        wh.p.g(cVar, "baseClass");
        wh.p.g(lVar, "defaultDeserializerProvider");
    }

    public j0(boolean z2, String str) {
        wh.p.g(str, "discriminator");
        this.a = z2;
        this.b = str;
    }

    public <Base, Sub extends Base> void a(di.c<Base> cVar, di.c<Sub> cVar2, ri.b<Sub> bVar) {
        wh.p.g(cVar, "baseClass");
        wh.p.g(cVar2, "actualClass");
        wh.p.g(bVar, "actualSerializer");
        ti.f descriptor = bVar.getDescriptor();
        g(descriptor, cVar2);
        if (this.a) {
            return;
        }
        f(descriptor, cVar2);
    }

    public <T> void d(di.c<T> cVar, ri.b<T> bVar) {
        SerializersModuleCollector.DefaultImpls.a(this, cVar, bVar);
    }

    public final void f(ti.f fVar, di.c<?> cVar) {
        int iE = fVar.e();
        for (int i = 0; i < iE; i++) {
            String strF = fVar.f(i);
            if (wh.p.b(strF, this.b)) {
                throw new IllegalArgumentException("Polymorphic serializer for " + cVar + " has property '" + strF + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            }
        }
    }

    public final void g(ti.f fVar, di.c<?> cVar) {
        ti.h kind = fVar.getKind();
        if (!(kind instanceof ti.d) && !wh.p.b(kind, ti.h.a.a)) {
            if (this.a) {
                return;
            }
            if (!wh.p.b(kind, ti.i.b.a) && !wh.p.b(kind, ti.i.c.a) && !(kind instanceof ti.e) && !(kind instanceof ti.h.b)) {
                return;
            }
            throw new IllegalArgumentException("Serializer for " + cVar.f() + " of kind " + kind + " cannot be serialized polymorphically with class discriminator.");
        }
        throw new IllegalArgumentException("Serializer for " + cVar.f() + " can't be registered as a subclass for polymorphic serialization because its kind " + kind + " is not concrete. To work with multiple hierarchies, register it as a base class.");
    }
}
