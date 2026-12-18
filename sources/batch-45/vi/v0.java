package vi;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class v0<E> extends v<E, Set<? extends E>, LinkedHashSet<E>> {
    public final ti.f b;

    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void c(LinkedHashSet<E> linkedHashSet, int i) {
        wh.p.g(linkedHashSet, "<this>");
    }

    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public Set<E> l(LinkedHashSet<E> linkedHashSet) {
        wh.p.g(linkedHashSet, "<this>");
        return linkedHashSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(ri.b<E> bVar) {
        super(bVar);
        wh.p.g(bVar, "eSerializer");
        this.b = new u0(bVar.getDescriptor());
    }

    public ti.f getDescriptor() {
        return this.b;
    }

    public void insert(LinkedHashSet<E> linkedHashSet, int i, E e) {
        wh.p.g(linkedHashSet, "<this>");
        linkedHashSet.add(e);
    }

    /* JADX INFO: renamed from: p, reason: from bridge method before code generation */
    public LinkedHashSet<E> a() {
        return new LinkedHashSet<>();
    }

    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public int b(LinkedHashSet<E> linkedHashSet) {
        wh.p.g(linkedHashSet, "<this>");
        return linkedHashSet.size();
    }

    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public LinkedHashSet<E> k(Set<? extends E> set) {
        wh.p.g(set, "<this>");
        LinkedHashSet<E> linkedHashSet = set instanceof LinkedHashSet ? (LinkedHashSet) set : null;
        return linkedHashSet == null ? new LinkedHashSet<>(set) : linkedHashSet;
    }
}
