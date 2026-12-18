package vi;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class t0<K, V> extends b1<K, V, Map<K, ? extends V>, LinkedHashMap<K, V>> {
    public final ti.f c;

    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public void c(LinkedHashMap<K, V> linkedHashMap, int i) {
        wh.p.g(linkedHashMap, "<this>");
    }

    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public Map<K, V> l(LinkedHashMap<K, V> linkedHashMap) {
        wh.p.g(linkedHashMap, "<this>");
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(ri.b<K> bVar, ri.b<V> bVar2) {
        super(bVar, bVar2, null);
        wh.p.g(bVar, "kSerializer");
        wh.p.g(bVar2, "vSerializer");
        this.c = new s0(bVar.getDescriptor(), bVar2.getDescriptor());
    }

    public ti.f getDescriptor() {
        return this.c;
    }

    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public LinkedHashMap<K, V> a() {
        return new LinkedHashMap<>();
    }

    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public int b(LinkedHashMap<K, V> linkedHashMap) {
        wh.p.g(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public Iterator<Map.Entry<K, V>> d(Map<K, ? extends V> map) {
        wh.p.g(map, "<this>");
        return map.entrySet().iterator();
    }

    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public int e(Map<K, ? extends V> map) {
        wh.p.g(map, "<this>");
        return map.size();
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public LinkedHashMap<K, V> k(Map<K, ? extends V> map) {
        wh.p.g(map, "<this>");
        LinkedHashMap<K, V> linkedHashMap = map instanceof LinkedHashMap ? (LinkedHashMap) map : null;
        return linkedHashMap == null ? new LinkedHashMap<>(map) : linkedHashMap;
    }
}
