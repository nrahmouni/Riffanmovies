package vi;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class k0<E> extends v<E, Set<? extends E>, HashSet<E>> {
    public final ti.f b;

    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void c(HashSet<E> hashSet, int i) {
        wh.p.g(hashSet, "<this>");
    }

    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public Set<E> l(HashSet<E> hashSet) {
        wh.p.g(hashSet, "<this>");
        return hashSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(ri.b<E> bVar) {
        super(bVar);
        wh.p.g(bVar, "eSerializer");
        this.b = new j0(bVar.getDescriptor());
    }

    public ti.f getDescriptor() {
        return this.b;
    }

    public void insert(HashSet<E> hashSet, int i, E e) {
        wh.p.g(hashSet, "<this>");
        hashSet.add(e);
    }

    /* JADX INFO: renamed from: p, reason: from bridge method before code generation */
    public HashSet<E> a() {
        return new HashSet<>();
    }

    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public int b(HashSet<E> hashSet) {
        wh.p.g(hashSet, "<this>");
        return hashSet.size();
    }

    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public HashSet<E> k(Set<? extends E> set) {
        wh.p.g(set, "<this>");
        HashSet<E> hashSet = set instanceof HashSet ? (HashSet) set : null;
        return hashSet == null ? new HashSet<>(set) : hashSet;
    }
}
