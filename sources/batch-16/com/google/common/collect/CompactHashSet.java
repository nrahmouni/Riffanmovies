package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
    public static final double HASH_FLOODING_FPP = 0.001d;
    public transient Object a;
    public transient int[] b;
    public transient int c;
    public transient int d;
    public transient Object[] elements;

    public class a implements Iterator<E> {
        public int a;
        public int b;
        public int c = -1;

        public a() {
            this.a = CompactHashSet.this.c;
            this.b = CompactHashSet.this.firstEntryIndex();
        }

        public final void a() {
            if (CompactHashSet.this.c != this.a) {
                throw new ConcurrentModificationException();
            }
        }

        public void b() {
            this.a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b >= 0;
        }

        @Override // java.util.Iterator
        public E next() {
            a();
            if (hasNext()) {
                int i = this.b;
                this.c = i;
                E e = (E) CompactHashSet.this.e(i);
                this.b = CompactHashSet.this.getSuccessor(this.b);
                return e;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            boolean z;
            a();
            if (this.c >= 0) {
                z = true;
            } else {
                z = false;
            }
            j1.e(z);
            b();
            CompactHashSet compactHashSet = CompactHashSet.this;
            compactHashSet.remove(compactHashSet.e(this.c));
            this.b = CompactHashSet.this.adjustAfterRemove(this.b, this.c);
            this.c = -1;
        }
    }

    public CompactHashSet() {
        init(3);
    }

    public static <E> CompactHashSet<E> create() {
        return new CompactHashSet<>();
    }

    public int adjustAfterRemove(int i, int i2) {
        return i - 1;
    }

    public void init(int i) {
        k5.l.e(i >= 0, "Expected size must be >= 0");
        this.c = Ints.f(i, 1, 1073741823);
    }

    public void insertEntry(int i, E e, int i2, int i3) {
        o(i, l1.d(i2, 0, i3));
        n(i, e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (needsAllocArrays()) {
            return new Object[0];
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.toArray() : Arrays.copyOf(h(), this.d);
    }

    public static <E> CompactHashSet<E> create(Collection<? extends E> collection) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactHashSetCreateWithExpectedSize.addAll(collection);
        return compactHashSetCreateWithExpectedSize;
    }

    public static <E> CompactHashSet<E> createWithExpectedSize(int i) {
        return new CompactHashSet<>(i);
    }

    public final Set<E> c(int i) {
        return new LinkedHashSet(i, 1.0f);
    }

    public Set<E> delegateOrNull() {
        Object obj = this.a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public final int g() {
        return (1 << (this.c & 31)) - 1;
    }

    public int getSuccessor(int i) {
        int i2 = i + 1;
        if (i2 < this.d) {
            return i2;
        }
        return -1;
    }

    public final Object[] h() {
        Object[] objArr = this.elements;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int[] i() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public void incrementModCount() {
        this.c += 32;
    }

    public final Object j() {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        return obj;
    }

    public boolean needsAllocArrays() {
        return this.a == null;
    }

    public CompactHashSet(int i) {
        init(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i >= 0) {
            init(i);
            for (int i2 = 0; i2 < i; i2++) {
                add(objectInputStream.readObject());
            }
            return;
        }
        throw new InvalidObjectException("Invalid size: " + i);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e) {
        if (needsAllocArrays()) {
            allocArrays();
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.add(e);
        }
        int[] iArrI = i();
        Object[] objArrH = h();
        int i = this.d;
        int i2 = i + 1;
        int iC = v1.c(e);
        int iG = g();
        int i3 = iC & iG;
        int iH = l1.h(j(), i3);
        if (iH == 0) {
            if (i2 > iG) {
                iG = m(iG, l1.e(iG), iC, i);
            } else {
                l1.i(j(), i3, i2);
            }
        } else {
            int iB = l1.b(iC, iG);
            int i4 = 0;
            while (true) {
                int i5 = iH - 1;
                int i6 = iArrI[i5];
                if (l1.b(i6, iG) == iB && k5.i.a(e, objArrH[i5])) {
                    return false;
                }
                int iC2 = l1.c(i6, iG);
                i4++;
                if (iC2 == 0) {
                    if (i4 >= 9) {
                        return convertToHashFloodingResistantImplementation().add(e);
                    }
                    if (i2 > iG) {
                        iG = m(iG, l1.e(iG), iC, i);
                        break;
                    }
                    iArrI[i5] = l1.d(i6, i2, iG);
                    break;
                }
                iH = iC2;
            }
        }
        l(i2);
        insertEntry(i, e, iC, iG);
        this.d = i2;
        incrementModCount();
        return true;
    }

    public int allocArrays() {
        k5.l.s(needsAllocArrays(), "Arrays already allocated");
        int i = this.c;
        int iJ = l1.j(i);
        this.a = l1.a(iJ);
        p(iJ - 1);
        this.b = new int[i];
        this.elements = new Object[i];
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            this.c = Ints.f(size(), 3, 1073741823);
            setDelegateOrNull.clear();
            this.a = null;
            this.d = 0;
            return;
        }
        Arrays.fill(h(), 0, this.d, (Object) null);
        l1.g(j());
        Arrays.fill(i(), 0, this.d, 0);
        this.d = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.contains(obj);
        }
        int iC = v1.c(obj);
        int iG = g();
        int iH = l1.h(j(), iC & iG);
        if (iH == 0) {
            return false;
        }
        int iB = l1.b(iC, iG);
        do {
            int i = iH - 1;
            int iF = f(i);
            if (l1.b(iF, iG) == iB && k5.i.a(obj, e(i))) {
                return true;
            }
            iH = l1.c(iF, iG);
        } while (iH != 0);
        return false;
    }

    public Set<E> convertToHashFloodingResistantImplementation() {
        Set<E> setC = c(g() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            setC.add(e(iFirstEntryIndex));
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.a = setC;
        this.b = null;
        this.elements = null;
        incrementModCount();
        return setC;
    }

    public final E e(int i) {
        return (E) h()[i];
    }

    public final int f(int i) {
        return i()[i];
    }

    public int firstEntryIndex() {
        if (isEmpty()) {
            return -1;
        }
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public boolean isUsingHashFloodingResistance() {
        if (delegateOrNull() != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.iterator();
        }
        return new a();
    }

    public final void l(int i) {
        int iMin;
        int length = i().length;
        if (i > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            resizeEntries(iMin);
        }
    }

    public final int m(int i, int i2, int i3, int i4) {
        Object objA = l1.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            l1.i(objA, i3 & i5, i4 + 1);
        }
        Object objJ = j();
        int[] iArrI = i();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = l1.h(objJ, i6);
            while (iH != 0) {
                int i7 = iH - 1;
                int i8 = iArrI[i7];
                int iB = l1.b(i8, i) | i6;
                int i9 = iB & i5;
                int iH2 = l1.h(objA, i9);
                l1.i(objA, i9, iH);
                iArrI[i7] = l1.d(iB, iH2, i5);
                iH = l1.c(i8, i);
            }
        }
        this.a = objA;
        p(i5);
        return i5;
    }

    public void moveLastEntry(int i, int i2) {
        Object objJ = j();
        int[] iArrI = i();
        Object[] objArrH = h();
        int size = size() - 1;
        if (i < size) {
            Object obj = objArrH[size];
            objArrH[i] = obj;
            objArrH[size] = null;
            iArrI[i] = iArrI[size];
            iArrI[size] = 0;
            int iC = v1.c(obj) & i2;
            int iH = l1.h(objJ, iC);
            int i3 = size + 1;
            if (iH == i3) {
                l1.i(objJ, iC, i + 1);
                return;
            }
            while (true) {
                int i4 = iH - 1;
                int i5 = iArrI[i4];
                int iC2 = l1.c(i5, i2);
                if (iC2 == i3) {
                    iArrI[i4] = l1.d(i5, i + 1, i2);
                    return;
                }
                iH = iC2;
            }
        } else {
            objArrH[i] = null;
            iArrI[i] = 0;
        }
    }

    public final void n(int i, E e) {
        h()[i] = e;
    }

    public final void o(int i, int i2) {
        i()[i] = i2;
    }

    public final void p(int i) {
        this.c = l1.d(this.c, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.remove(obj);
        }
        int iG = g();
        int iF = l1.f(obj, null, iG, j(), i(), h(), null);
        if (iF == -1) {
            return false;
        }
        moveLastEntry(iF, iG);
        this.d--;
        incrementModCount();
        return true;
    }

    public void resizeEntries(int i) {
        this.b = Arrays.copyOf(i(), i);
        this.elements = Arrays.copyOf(h(), i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.size();
        }
        return this.d;
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            Set<E> setC = c(size());
            setC.addAll(setDelegateOrNull);
            this.a = setC;
            return;
        }
        int i = this.d;
        if (i < i().length) {
            resizeEntries(i);
        }
        int iJ = l1.j(i);
        int iG = g();
        if (iJ < iG) {
            m(iG, iJ, 0, 0);
        }
    }

    @SafeVarargs
    public static <E> CompactHashSet<E> create(E... eArr) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(compactHashSetCreateWithExpectedSize, eArr);
        return compactHashSetCreateWithExpectedSize;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (needsAllocArrays()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return (T[]) setDelegateOrNull.toArray(tArr);
        }
        return (T[]) d2.h(h(), 0, this.d, tArr);
    }
}
