package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
class CompactLinkedHashSet<E> extends CompactHashSet<E> {
    public transient int[] e;
    public transient int[] f;
    public transient int g;
    public transient int h;

    public CompactLinkedHashSet() {
    }

    public static <E> CompactLinkedHashSet<E> create() {
        return new CompactLinkedHashSet<>();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return d2.f(this);
    }

    public final void u(int i, int i2) {
        if (i == -2) {
            this.g = i2;
        } else {
            v(i, i2);
        }
        if (i2 == -2) {
            this.h = i;
        } else {
            t(i2, i);
        }
    }

    public CompactLinkedHashSet(int i) {
        super(i);
    }

    public static <E> CompactLinkedHashSet<E> create(Collection<? extends E> collection) {
        CompactLinkedHashSet<E> compactLinkedHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactLinkedHashSetCreateWithExpectedSize.addAll(collection);
        return compactLinkedHashSetCreateWithExpectedSize;
    }

    public static <E> CompactLinkedHashSet<E> createWithExpectedSize(int i) {
        return new CompactLinkedHashSet<>(i);
    }

    public int firstEntryIndex() {
        return this.g;
    }

    public final int[] r() {
        int[] iArr = this.e;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final int[] s() {
        int[] iArr = this.f;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) d2.g(this, tArr);
    }

    public int adjustAfterRemove(int i, int i2) {
        if (i >= size()) {
            return i2;
        }
        return i;
    }

    public int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.e = new int[iAllocArrays];
        this.f = new int[iAllocArrays];
        return iAllocArrays;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.g = -2;
        this.h = -2;
        int[] iArr = this.e;
        if (iArr != null && this.f != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.f, 0, size(), 0);
        }
        super.clear();
    }

    public Set<E> convertToHashFloodingResistantImplementation() {
        Set<E> setConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.e = null;
        this.f = null;
        return setConvertToHashFloodingResistantImplementation;
    }

    public int getSuccessor(int i) {
        return s()[i] - 1;
    }

    public void init(int i) {
        super.init(i);
        this.g = -2;
        this.h = -2;
    }

    public void insertEntry(int i, E e, int i2, int i3) {
        super.insertEntry(i, e, i2, i3);
        u(this.h, i);
        u(i, -2);
    }

    public void moveLastEntry(int i, int i2) {
        int size = size() - 1;
        super.moveLastEntry(i, i2);
        u(q(i), getSuccessor(i));
        if (i < size) {
            u(q(size), i);
            u(i, getSuccessor(size));
        }
        r()[size] = 0;
        s()[size] = 0;
    }

    public final int q(int i) {
        return r()[i] - 1;
    }

    public void resizeEntries(int i) {
        super.resizeEntries(i);
        this.e = Arrays.copyOf(r(), i);
        this.f = Arrays.copyOf(s(), i);
    }

    public final void t(int i, int i2) {
        r()[i] = i2 + 1;
    }

    public final void v(int i, int i2) {
        s()[i] = i2 + 1;
    }

    @SafeVarargs
    public static <E> CompactLinkedHashSet<E> create(E... eArr) {
        CompactLinkedHashSet<E> compactLinkedHashSetCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(compactLinkedHashSetCreateWithExpectedSize, eArr);
        return compactLinkedHashSetCreateWithExpectedSize;
    }
}
