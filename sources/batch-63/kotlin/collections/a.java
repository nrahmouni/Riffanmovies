package kotlin.collections;

import ei.g;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jh.j0;
import jh.k0;
import kotlin.Pair;
import wh.p;

/* JADX INFO: compiled from: Maps.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a extends k0 {
    public static final <K, V> Map<K, V> h() {
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        p.e(emptyMap, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return emptyMap;
    }

    public static final <K, V> V i(Map<K, ? extends V> map, K k2) {
        p.g(map, "<this>");
        return (V) j0.a(map, k2);
    }

    public static final <K, V> HashMap<K, V> j(Pair<? extends K, ? extends V>... pairArr) {
        p.g(pairArr, "pairs");
        HashMap<K, V> map = new HashMap<>(k0.e(pairArr.length));
        s(map, pairArr);
        return map;
    }

    public static final <K, V> Map<K, V> k(Pair<? extends K, ? extends V>... pairArr) {
        p.g(pairArr, "pairs");
        return pairArr.length > 0 ? y(pairArr, new LinkedHashMap(k0.e(pairArr.length))) : h();
    }

    public static final <K, V> Map<K, V> l(Map<? extends K, ? extends V> map, K k2) {
        p.g(map, "<this>");
        Map mapZ = z(map);
        mapZ.remove(k2);
        return n(mapZ);
    }

    public static final <K, V> Map<K, V> m(Pair<? extends K, ? extends V>... pairArr) {
        p.g(pairArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(k0.e(pairArr.length));
        s(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> n(Map<K, ? extends V> map) {
        p.g(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : k0.g(map);
        }
        return h();
    }

    public static final <K, V> Map<K, V> o(Map<? extends K, ? extends V> map, Map<? extends K, ? extends V> map2) {
        p.g(map, "<this>");
        p.g(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> p(Map<? extends K, ? extends V> map, Pair<? extends K, ? extends V> pair) {
        p.g(map, "<this>");
        p.g(pair, "pair");
        if (map.isEmpty()) {
            return k0.f(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.getFirst(), pair.getSecond());
        return linkedHashMap;
    }

    public static final <K, V> void q(Map<? super K, ? super V> map, g<? extends Pair<? extends K, ? extends V>> gVar) {
        p.g(map, "<this>");
        p.g(gVar, "pairs");
        Iterator it = gVar.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            map.put(pair.component1(), pair.component2());
        }
    }

    public static final <K, V> void r(Map<? super K, ? super V> map, Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        p.g(map, "<this>");
        p.g(iterable, "pairs");
        for (Pair<? extends K, ? extends V> pair : iterable) {
            map.put(pair.component1(), pair.component2());
        }
    }

    public static final <K, V> void s(Map<? super K, ? super V> map, Pair<? extends K, ? extends V>[] pairArr) {
        p.g(map, "<this>");
        p.g(pairArr, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairArr) {
            map.put(pair.component1(), pair.component2());
        }
    }

    public static final <K, V> Map<K, V> t(g<? extends Pair<? extends K, ? extends V>> gVar) {
        p.g(gVar, "<this>");
        return n(u(gVar, new LinkedHashMap()));
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M u(g<? extends Pair<? extends K, ? extends V>> gVar, M m3) {
        p.g(gVar, "<this>");
        p.g(m3, "destination");
        q(m3, gVar);
        return m3;
    }

    public static final <K, V> Map<K, V> v(Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        p.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return n(w(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return h();
        }
        if (size != 1) {
            return w(iterable, new LinkedHashMap(k0.e(collection.size())));
        }
        return k0.f((Pair) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M w(Iterable<? extends Pair<? extends K, ? extends V>> iterable, M m3) {
        p.g(iterable, "<this>");
        p.g(m3, "destination");
        r(m3, iterable);
        return m3;
    }

    public static final <K, V> Map<K, V> x(Map<? extends K, ? extends V> map) {
        p.g(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? z(map) : k0.g(map);
        }
        return h();
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M y(Pair<? extends K, ? extends V>[] pairArr, M m3) {
        p.g(pairArr, "<this>");
        p.g(m3, "destination");
        s(m3, pairArr);
        return m3;
    }

    public static final <K, V> Map<K, V> z(Map<? extends K, ? extends V> map) {
        p.g(map, "<this>");
        return new LinkedHashMap(map);
    }
}
