package vi;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;

/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class t<T> implements h1<T> {
    public final vh.p<di.c<Object>, List<? extends di.n>, ri.b<T>> a;
    public final a b;

    /* JADX INFO: compiled from: Caching.kt */
    public static final class a extends ClassValue<g1<T>> {
        @Override // java.lang.ClassValue
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public g1<T> computeValue(Class<?> cls) {
            wh.p.g(cls, "type");
            return new g1<>();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(vh.p<? super di.c<Object>, ? super List<? extends di.n>, ? extends ri.b<T>> pVar) {
        wh.p.g(pVar, "compute");
        this.a = pVar;
        this.b = b();
    }

    public Object a(di.c<Object> cVar, List<? extends di.n> list) {
        Object obj;
        wh.p.g(cVar, "key");
        wh.p.g(list, "types");
        ConcurrentHashMap concurrentHashMapA = g1.a(this.b.get(uh.a.a(cVar)));
        Object obj2 = concurrentHashMapA.get(list);
        if (obj2 == null) {
            try {
                Result.a aVar = Result.Companion;
                obj = Result.constructor-impl((ri.b) this.a.invoke(cVar, list));
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th));
            }
            Result result = Result.box-impl(obj);
            Object objPutIfAbsent = concurrentHashMapA.putIfAbsent(list, result);
            obj2 = objPutIfAbsent == null ? result : objPutIfAbsent;
        }
        wh.p.f(obj2, "serializers.getOrPut(typ… { producer() }\n        }");
        return ((Result) obj2).unbox-impl();
    }

    public final a b() {
        return new a();
    }
}
