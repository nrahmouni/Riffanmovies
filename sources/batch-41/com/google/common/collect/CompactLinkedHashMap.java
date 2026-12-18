package com.google.common.collect;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {
    private final boolean accessOrder;
    public transient int h;
    public transient int i;
    public transient long[] links;

    public CompactLinkedHashMap() {
        this(3);
    }

    public final void w(int i, int i2) {
        if (i == -2) {
            this.h = i2;
        } else {
            x(i, i2);
        }
        if (i2 == -2) {
            this.i = i;
        } else {
            v(i2, i);
        }
    }

    public CompactLinkedHashMap(int i) {
        this(i, false);
    }

    public static <K, V> CompactLinkedHashMap<K, V> create() {
        return new CompactLinkedHashMap<>();
    }

    public static <K, V> CompactLinkedHashMap<K, V> createWithExpectedSize(int i) {
        return new CompactLinkedHashMap<>(i);
    }

    public void accessEntry(int i) {
        if (this.accessOrder) {
            w(r(i), getSuccessor(i));
            w(this.i, i);
            w(i, -2);
            incrementModCount();
        }
    }

    public Map<K, V> createHashFloodingResistantDelegate(int i) {
        return new LinkedHashMap(i, 1.0f, this.accessOrder);
    }

    public int firstEntryIndex() {
        return this.h;
    }

    public final long[] t() {
        long[] jArr = this.links;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    public CompactLinkedHashMap(int i, boolean z) {
        super(i);
        this.accessOrder = z;
    }

    public int adjustAfterRemove(int i, int i2) {
        if (i >= size()) {
            return i2;
        }
        return i;
    }

    public int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.links = new long[iAllocArrays];
        return iAllocArrays;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.h = -2;
        this.i = -2;
        long[] jArr = this.links;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    public Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> mapConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.links = null;
        return mapConvertToHashFloodingResistantImplementation;
    }

    public int getSuccessor(int i) {
        return ((int) s(i)) - 1;
    }

    public void init(int i) {
        super.init(i);
        this.h = -2;
        this.i = -2;
    }

    public void insertEntry(int i, K k, V v, int i2, int i3) {
        super.insertEntry(i, k, v, i2, i3);
        w(this.i, i);
        w(i, -2);
    }

    public void moveLastEntry(int i, int i2) {
        int size = size() - 1;
        super.moveLastEntry(i, i2);
        w(r(i), getSuccessor(i));
        if (i < size) {
            w(r(size), i);
            w(i, getSuccessor(size));
        }
        u(size, 0L);
    }

    public final int r(int i) {
        return ((int) (s(i) >>> 32)) - 1;
    }

    public void resizeEntries(int i) {
        super.resizeEntries(i);
        this.links = Arrays.copyOf(t(), i);
    }

    public final long s(int i) {
        return t()[i];
    }

    public final void u(int i, long j) {
        t()[i] = j;
    }

    public final void v(int i, int i2) {
        u(i, (s(i) & 4294967295L) | (((long) (i2 + 1)) << 32));
    }

    public final void x(int i, int i2) {
        u(i, (s(i) & (-4294967296L)) | (((long) (i2 + 1)) & 4294967295L));
    }
}
