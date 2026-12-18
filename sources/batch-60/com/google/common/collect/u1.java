package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: compiled from: ForwardingSortedSet.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class u1<E> extends s1<E> implements SortedSet<E> {
    @Override // com.google.common.collect.s1, com.google.common.collect.r1
    /* JADX INFO: renamed from: delegate */
    public abstract SortedSet<E> e();

    /* JADX WARN: Multi-variable type inference failed */
    public boolean standardContains(Object obj) {
        try {
            return t1.e(comparator(), tailSet(obj).first(), obj) == 0;
        } catch (ClassCastException | NullPointerException | NoSuchElementException unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean standardRemove(Object obj) {
        try {
            Iterator<E> it = tailSet(obj).iterator();
            if (it.hasNext()) {
                if (t1.e(comparator(), it.next(), obj) == 0) {
                    it.remove();
                    return true;
                }
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    @Override // java.util.SortedSet
    public Comparator<? super E> comparator() {
        return e().comparator();
    }

    @Override // java.util.SortedSet
    public E first() {
        return e().first();
    }

    @Override // java.util.SortedSet
    public SortedSet<E> headSet(E e) {
        return e().headSet(e);
    }

    @Override // java.util.SortedSet
    public E last() {
        return e().last();
    }

    public SortedSet<E> standardSubSet(E e, E e2) {
        return tailSet(e).headSet(e2);
    }

    @Override // java.util.SortedSet
    public SortedSet<E> subSet(E e, E e2) {
        return e().subSet(e, e2);
    }

    @Override // java.util.SortedSet
    public SortedSet<E> tailSet(E e) {
        return e().tailSet(e);
    }
}
