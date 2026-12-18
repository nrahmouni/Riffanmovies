package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class ReverseNaturalOrdering extends Ordering<Comparable<?>> implements Serializable {
    public static final ReverseNaturalOrdering INSTANCE = new ReverseNaturalOrdering();
    private static final long serialVersionUID = 0;

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // java.util.Comparator
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        k5.l.m(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    private ReverseNaturalOrdering() {
    }

    public <S extends Comparable<?>> Ordering<S> reverse() {
        return Ordering.natural();
    }

    public <E extends Comparable<?>> E max(E e, E e2) {
        return (E) NaturalOrdering.INSTANCE.min(e, e2);
    }

    public <E extends Comparable<?>> E min(E e, E e2) {
        return (E) NaturalOrdering.INSTANCE.max(e, e2);
    }

    public <E extends Comparable<?>> E max(E e, E e2, E e3, E... eArr) {
        return (E) NaturalOrdering.INSTANCE.min(e, e2, e3, eArr);
    }

    public <E extends Comparable<?>> E min(E e, E e2, E e3, E... eArr) {
        return (E) NaturalOrdering.INSTANCE.max(e, e2, e3, eArr);
    }

    /* JADX INFO: renamed from: max, reason: from bridge method before code generation */
    public <E extends Comparable<?>> E m3max(Iterator<E> it) {
        return (E) NaturalOrdering.INSTANCE.min(it);
    }

    /* JADX INFO: renamed from: min, reason: from bridge method before code generation */
    public <E extends Comparable<?>> E m5min(Iterator<E> it) {
        return (E) NaturalOrdering.INSTANCE.max(it);
    }

    /* JADX INFO: renamed from: max, reason: from bridge method before code generation */
    public <E extends Comparable<?>> E m2max(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.min(iterable);
    }

    /* JADX INFO: renamed from: min, reason: from bridge method before code generation */
    public <E extends Comparable<?>> E m4min(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.max(iterable);
    }
}
