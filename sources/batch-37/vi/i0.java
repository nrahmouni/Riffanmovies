package vi;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class i0<K, V> extends b1<K, V, Map<K, ? extends V>, HashMap<K, V>> {
    public final ti.f c;

    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public void c(HashMap<K, V> map, int i) {
        wh.p.g(map, "<this>");
    }

    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public Map<K, V> l(HashMap<K, V> map) {
        wh.p.g(map, "<this>");
        return map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(ri.b<K> bVar, ri.b<V> bVar2) {
        super(bVar, bVar2, null);
        wh.p.g(bVar, "kSerializer");
        wh.p.g(bVar2, "vSerializer");
        this.c = new h0(bVar.getDescriptor(), bVar2.getDescriptor());
    }

    public ti.f getDescriptor() {
        return this.c;
    }

    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public HashMap<K, V> a() {
        return new HashMap<>();
    }

    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public int b(HashMap<K, V> map) {
        wh.p.g(map, "<this>");
        return map.size() * 2;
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
    public HashMap<K, V> k(Map<K, ? extends V> map) {
        wh.p.g(map, "<this>");
        HashMap<K, V> map2 = map instanceof HashMap ? (HashMap) map : null;
        return map2 == null ? new HashMap<>(map) : map2;
    }
}
