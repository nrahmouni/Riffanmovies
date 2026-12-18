package kotlinx.serialization.modules;

import di.c;
import java.util.List;
import ri.a;
import ri.b;
import ri.g;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: SerializersModuleCollector.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface SerializersModuleCollector {

    /* JADX INFO: compiled from: SerializersModuleCollector.kt */
    public static final class DefaultImpls {
        public static <T> void a(SerializersModuleCollector serializersModuleCollector, c<T> cVar, final b<T> bVar) {
            p.g(cVar, "kClass");
            p.g(bVar, "serializer");
            serializersModuleCollector.c(cVar, new l<List<? extends b<?>>, b<?>>() { // from class: kotlinx.serialization.modules.SerializersModuleCollector$contextual$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final b<?> invoke(List<? extends b<?>> list) {
                    p.g(list, "it");
                    return bVar;
                }
            });
        }
    }

    <Base, Sub extends Base> void a(c<Base> cVar, c<Sub> cVar2, b<Sub> bVar);

    <Base> void b(c<Base> cVar, l<? super Base, ? extends g<? super Base>> lVar);

    <T> void c(c<T> cVar, l<? super List<? extends b<?>>, ? extends b<?>> lVar);

    <T> void d(c<T> cVar, b<T> bVar);

    <Base> void e(c<Base> cVar, l<? super String, ? extends a<? extends Base>> lVar);
}
