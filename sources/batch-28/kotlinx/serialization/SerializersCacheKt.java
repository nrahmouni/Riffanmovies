package kotlinx.serialization;

import di.c;
import di.n;
import java.util.List;
import ri.b;
import ri.h;
import si.a;
import vh.l;
import vi.h1;
import vi.o;
import vi.v1;
import wh.p;
import yi.d;

/* JADX INFO: compiled from: SerializersCache.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class SerializersCacheKt {
    public static final v1<? extends Object> a = o.a(new l<c<?>, b<? extends Object>>() { // from class: kotlinx.serialization.SerializersCacheKt$SERIALIZERS_CACHE$1
        public final b<? extends Object> invoke(c<?> cVar) {
            p.g(cVar, "it");
            return h.c(cVar);
        }
    });
    public static final v1<Object> b = o.a(new l<c<?>, b<Object>>() { // from class: kotlinx.serialization.SerializersCacheKt$SERIALIZERS_CACHE_NULLABLE$1
        public final b<Object> invoke(c<?> cVar) {
            b<Object> bVarS;
            p.g(cVar, "it");
            b bVarC = h.c(cVar);
            if (bVarC == null || (bVarS = a.s(bVarC)) == null) {
                return null;
            }
            return bVarS;
        }
    });
    public static final h1<? extends Object> c = o.b(new vh.p<c<Object>, List<? extends n>, b<? extends Object>>() { // from class: kotlinx.serialization.SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE$1
        public final b<? extends Object> invoke(c<Object> cVar, List<? extends n> list) {
            p.g(cVar, "clazz");
            p.g(list, "types");
            List listE = h.e(d.a(), list, true);
            p.d(listE);
            return h.a(cVar, list, listE);
        }
    });
    public static final h1<Object> d = o.b(new vh.p<c<Object>, List<? extends n>, b<Object>>() { // from class: kotlinx.serialization.SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$1
        public final b<Object> invoke(c<Object> cVar, List<? extends n> list) {
            b<Object> bVarS;
            p.g(cVar, "clazz");
            p.g(list, "types");
            List listE = h.e(d.a(), list, true);
            p.d(listE);
            b bVarA = h.a(cVar, list, listE);
            if (bVarA == null || (bVarS = a.s(bVarA)) == null) {
                return null;
            }
            return bVarS;
        }
    });

    public static final b<Object> a(c<Object> cVar, boolean z) {
        p.g(cVar, "clazz");
        if (z) {
            return b.a(cVar);
        }
        b<Object> bVarA = a.a(cVar);
        if (bVarA != null) {
            return bVarA;
        }
        return null;
    }

    public static final Object b(c<Object> cVar, List<? extends n> list, boolean z) {
        p.g(cVar, "clazz");
        p.g(list, "types");
        return !z ? c.a(cVar, list) : d.a(cVar, list);
    }
}
