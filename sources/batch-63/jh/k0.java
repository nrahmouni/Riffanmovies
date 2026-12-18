package jh;

import java.util.Collections;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: compiled from: MapsJVM.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class k0 extends j0 {
    public static final int e(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static final <K, V> Map<K, V> b(Map<K, V> map) {
        wh.p.g(map, "builder");
        return ((MapBuilder) map).build();
    }

    public static final <K, V> Map<K, V> c() {
        return new MapBuilder();
    }

    public static final <K, V> Map<K, V> d(int i) {
        return new MapBuilder(i);
    }

    public static final <K, V> Map<K, V> f(Pair<? extends K, ? extends V> pair) {
        wh.p.g(pair, "pair");
        Map<K, V> mapSingletonMap = Collections.singletonMap(pair.getFirst(), pair.getSecond());
        wh.p.f(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static final <K, V> Map<K, V> g(Map<? extends K, ? extends V> map) {
        wh.p.g(map, "<this>");
        Map.Entry<? extends K, ? extends V> next = map.entrySet().iterator().next();
        Map<K, V> mapSingletonMap = Collections.singletonMap(next.getKey(), next.getValue());
        wh.p.f(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }
}
