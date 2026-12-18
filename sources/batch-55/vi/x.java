package vi;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;

/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class x<T> implements h1<T> {
    public final vh.p<di.c<Object>, List<? extends di.n>, ri.b<T>> a;
    public final ConcurrentHashMap<Class<?>, g1<T>> b;

    /* JADX WARN: Multi-variable type inference failed */
    public x(vh.p<? super di.c<Object>, ? super List<? extends di.n>, ? extends ri.b<T>> pVar) {
        wh.p.g(pVar, "compute");
        this.a = pVar;
        this.b = new ConcurrentHashMap<>();
    }

    public Object a(di.c<Object> cVar, List<? extends di.n> list) {
        Object obj;
        g1<T> g1VarPutIfAbsent;
        wh.p.g(cVar, "key");
        wh.p.g(list, "types");
        ConcurrentHashMap<Class<?>, g1<T>> concurrentHashMap = this.b;
        Class<?> clsA = uh.a.a(cVar);
        g1<T> g1Var = concurrentHashMap.get(clsA);
        if (g1Var == null && (g1VarPutIfAbsent = concurrentHashMap.putIfAbsent(clsA, (g1Var = new g1<>()))) != null) {
            g1Var = g1VarPutIfAbsent;
        }
        ConcurrentHashMap concurrentHashMapA = g1.a(g1Var);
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
}
