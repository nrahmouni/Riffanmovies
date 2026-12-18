package vi;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class w<T> implements v1<T> {
    public final vh.l<di.c<?>, ri.b<T>> a;
    public final ConcurrentHashMap<Class<?>, m<T>> b;

    /* JADX WARN: Multi-variable type inference failed */
    public w(vh.l<? super di.c<?>, ? extends ri.b<T>> lVar) {
        wh.p.g(lVar, "compute");
        this.a = lVar;
        this.b = new ConcurrentHashMap<>();
    }

    public ri.b<T> a(di.c<Object> cVar) {
        m<T> mVarPutIfAbsent;
        wh.p.g(cVar, "key");
        ConcurrentHashMap<Class<?>, m<T>> concurrentHashMap = this.b;
        Class<?> clsA = uh.a.a(cVar);
        m<T> mVar = concurrentHashMap.get(clsA);
        if (mVar == null && (mVarPutIfAbsent = concurrentHashMap.putIfAbsent(clsA, (mVar = new m<>((ri.b) this.a.invoke(cVar))))) != null) {
            mVar = mVarPutIfAbsent;
        }
        return mVar.a;
    }
}
