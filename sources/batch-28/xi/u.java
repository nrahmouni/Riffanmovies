package xi;

import java.util.Map;

/* JADX INFO: compiled from: SchemaCache.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class u {
    public final Map<ti.f, Map<a<Object>, Object>> a = t.a(1);

    /* JADX INFO: compiled from: SchemaCache.kt */
    public static final class a<T> {
    }

    public final <T> T a(ti.f fVar, a<T> aVar) {
        wh.p.g(fVar, "descriptor");
        wh.p.g(aVar, "key");
        Map<a<Object>, Object> map = this.a.get(fVar);
        Object obj = map != null ? map.get(aVar) : null;
        if (obj == null) {
            return null;
        }
        return (T) obj;
    }

    public final <T> T b(ti.f fVar, a<T> aVar, vh.a<? extends T> aVar2) {
        wh.p.g(fVar, "descriptor");
        wh.p.g(aVar, "key");
        wh.p.g(aVar2, "defaultValue");
        T t = (T) a(fVar, aVar);
        if (t != null) {
            return t;
        }
        T t2 = (T) aVar2.invoke();
        c(fVar, aVar, t2);
        return t2;
    }

    public final <T> void c(ti.f fVar, a<T> aVar, T t) {
        wh.p.g(fVar, "descriptor");
        wh.p.g(aVar, "key");
        wh.p.g(t, "value");
        Map<ti.f, Map<a<Object>, Object>> map = this.a;
        Map<a<Object>, Object> mapA = map.get(fVar);
        if (mapA == null) {
            mapA = t.a(1);
            map.put(fVar, mapA);
        }
        mapA.put(aVar, t);
    }
}
