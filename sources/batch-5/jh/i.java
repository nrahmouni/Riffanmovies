package jh;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ArrayDeque.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i<E> extends f<E> {
    public static final a d = new a(null);
    public static final Object[] e = new Object[0];
    public int a;
    public Object[] b;
    public int c;

    /* JADX INFO: compiled from: ArrayDeque.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public i(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = e;
        } else {
            if (i <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i);
            }
            objArr = new Object[i];
        }
        this.b = objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e2) {
        addLast(e2);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> collection) {
        wh.p.g(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        r();
        j(size() + collection.size());
        g(q(this.a + size()), collection);
        return true;
    }

    public final void p(int i, int i2) {
        if (i < i2) {
            l.l(this.b, null, i, i2);
            return;
        }
        Object[] objArr = this.b;
        l.l(objArr, null, i, objArr.length);
        l.l(this.b, null, 0, i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        wh.p.g(tArr, "array");
        if (tArr.length < size()) {
            tArr = (T[]) j.a(tArr, size());
        }
        int iQ = q(this.a + size());
        int i = this.a;
        if (i < iQ) {
            l.h(this.b, tArr, 0, i, iQ, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.b;
            l.f(objArr, tArr, 0, this.a, objArr.length);
            Object[] objArr2 = this.b;
            l.f(objArr2, tArr, objArr2.length - this.a, 0, iQ);
        }
        return (T[]) r.c(size(), tArr);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, E e2) {
        d.Companion.c(i, size());
        if (i == size()) {
            addLast(e2);
            return;
        }
        if (i == 0) {
            addFirst(e2);
            return;
        }
        r();
        j(size() + 1);
        int iQ = q(this.a + i);
        if (i < ((size() + 1) >> 1)) {
            int i2 = i(iQ);
            int i3 = i(this.a);
            int i4 = this.a;
            if (i2 >= i4) {
                Object[] objArr = this.b;
                objArr[i3] = objArr[i4];
                l.f(objArr, objArr, i4, i4 + 1, i2 + 1);
            } else {
                Object[] objArr2 = this.b;
                l.f(objArr2, objArr2, i4 - 1, i4, objArr2.length);
                Object[] objArr3 = this.b;
                objArr3[objArr3.length - 1] = objArr3[0];
                l.f(objArr3, objArr3, 0, 1, i2 + 1);
            }
            this.b[i2] = e2;
            this.a = i3;
        } else {
            int iQ2 = q(this.a + size());
            if (iQ < iQ2) {
                Object[] objArr4 = this.b;
                l.f(objArr4, objArr4, iQ + 1, iQ, iQ2);
            } else {
                Object[] objArr5 = this.b;
                l.f(objArr5, objArr5, 1, 0, iQ2);
                Object[] objArr6 = this.b;
                objArr6[0] = objArr6[objArr6.length - 1];
                l.f(objArr6, objArr6, iQ + 1, iQ, objArr6.length - 1);
            }
            this.b[iQ] = e2;
        }
        this.c = size() + 1;
    }

    public int e() {
        return this.c;
    }

    public E f(int i) {
        d.Companion.b(i, size());
        if (i == s.j(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        r();
        int iQ = q(this.a + i);
        E e2 = (E) this.b[iQ];
        if (i < (size() >> 1)) {
            int i2 = this.a;
            if (iQ >= i2) {
                Object[] objArr = this.b;
                l.f(objArr, objArr, i2 + 1, i2, iQ);
            } else {
                Object[] objArr2 = this.b;
                l.f(objArr2, objArr2, 1, 0, iQ);
                Object[] objArr3 = this.b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i3 = this.a;
                l.f(objArr3, objArr3, i3 + 1, i3, objArr3.length - 1);
            }
            Object[] objArr4 = this.b;
            int i4 = this.a;
            objArr4[i4] = null;
            this.a = m(i4);
        } else {
            int iQ2 = q(this.a + s.j(this));
            if (iQ <= iQ2) {
                Object[] objArr5 = this.b;
                l.f(objArr5, objArr5, iQ, iQ + 1, iQ2 + 1);
            } else {
                Object[] objArr6 = this.b;
                l.f(objArr6, objArr6, iQ, iQ + 1, objArr6.length);
                Object[] objArr7 = this.b;
                objArr7[objArr7.length - 1] = objArr7[0];
                l.f(objArr7, objArr7, 0, 1, iQ2 + 1);
            }
            this.b[iQ2] = null;
        }
        this.c = size() - 1;
        return e2;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        d.Companion.b(i, size());
        return (E) this.b[q(this.a + i)];
    }

    public final void h(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.b;
        l.f(objArr2, objArr, 0, this.a, objArr2.length);
        Object[] objArr3 = this.b;
        int length = objArr3.length;
        int i2 = this.a;
        l.f(objArr3, objArr, length - i2, 0, i2);
        this.a = 0;
        this.b = objArr;
    }

    public final int i(int i) {
        return i == 0 ? n.E(this.b) : i - 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i;
        int iQ = q(this.a + size());
        int length = this.a;
        if (length < iQ) {
            while (true) {
                if (length >= iQ) {
                    return -1;
                }
                if (wh.p.b(obj, this.b[length])) {
                    i = this.a;
                    break;
                }
                length++;
            }
        } else {
            if (length < iQ) {
                return -1;
            }
            int length2 = this.b.length;
            while (length < length2) {
                if (wh.p.b(obj, this.b[length])) {
                    i = this.a;
                } else {
                    length++;
                }
            }
            int i2 = 0;
            while (true) {
                if (i2 >= iQ) {
                    return -1;
                }
                if (wh.p.b(obj, this.b[i2])) {
                    length = i2 + this.b.length;
                    i = this.a;
                    break;
                }
                i2++;
            }
        }
        return length - i;
    }

    public final void j(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == e) {
            this.b = new Object[ci.i.b(i, 10)];
        } else {
            h(d.Companion.e(objArr.length, i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iE;
        int i;
        int iQ = q(this.a + size());
        int i2 = this.a;
        if (i2 < iQ) {
            iE = iQ - 1;
            if (i2 <= iE) {
                while (!wh.p.b(obj, this.b[iE])) {
                    if (iE != i2) {
                        iE--;
                    }
                }
                i = this.a;
                return iE - i;
            }
            return -1;
        }
        if (i2 > iQ) {
            for (int i3 = iQ - 1; -1 < i3; i3--) {
                if (wh.p.b(obj, this.b[i3])) {
                    iE = i3 + this.b.length;
                    i = this.a;
                    return iE - i;
                }
            }
            iE = n.E(this.b);
            int i4 = this.a;
            if (i4 <= iE) {
                while (!wh.p.b(obj, this.b[iE])) {
                    if (iE != i4) {
                        iE--;
                    }
                }
                i = this.a;
                return iE - i;
            }
        }
        return -1;
    }

    public final int m(int i) {
        if (i == n.E(this.b)) {
            return 0;
        }
        return i + 1;
    }

    public final int o(int i) {
        return i < 0 ? i + this.b.length : i;
    }

    public final int q(int i) {
        Object[] objArr = this.b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void r() {
        ((AbstractList) this).modCount++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<? extends Object> collection) {
        int iQ;
        wh.p.g(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty()) {
            if ((this.b.length == 0) == false) {
                int iQ2 = q(this.a + size());
                int i = this.a;
                if (i < iQ2) {
                    iQ = i;
                    while (i < iQ2) {
                        Object obj = this.b[i];
                        if (!collection.contains(obj)) {
                            this.b[iQ] = obj;
                            iQ++;
                        } else {
                            z = true;
                        }
                        i++;
                    }
                    l.l(this.b, null, iQ, iQ2);
                } else {
                    int length = this.b.length;
                    boolean z2 = false;
                    int i2 = i;
                    while (i < length) {
                        Object[] objArr = this.b;
                        Object obj2 = objArr[i];
                        objArr[i] = null;
                        if (!collection.contains(obj2)) {
                            this.b[i2] = obj2;
                            i2++;
                        } else {
                            z2 = true;
                        }
                        i++;
                    }
                    iQ = q(i2);
                    for (int i3 = 0; i3 < iQ2; i3++) {
                        Object[] objArr2 = this.b;
                        Object obj3 = objArr2[i3];
                        objArr2[i3] = null;
                        if (!collection.contains(obj3)) {
                            this.b[iQ] = obj3;
                            iQ = m(iQ);
                        } else {
                            z2 = true;
                        }
                    }
                    z = z2;
                }
                if (z) {
                    r();
                    this.c = o(iQ - this.a);
                }
            }
        }
        return z;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        d.Companion.d(i, i2, size());
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == size()) {
            clear();
            return;
        }
        if (i3 == 1) {
            remove(i);
            return;
        }
        r();
        if (i < size() - i2) {
            u(i, i2);
            int iQ = q(this.a + i3);
            p(this.a, iQ);
            this.a = iQ;
        } else {
            v(i, i2);
            int iQ2 = q(this.a + size());
            p(o(iQ2 - i3), iQ2);
        }
        this.c = size() - i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<? extends Object> collection) {
        int iQ;
        wh.p.g(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty()) {
            if ((this.b.length == 0) == false) {
                int iQ2 = q(this.a + size());
                int i = this.a;
                if (i < iQ2) {
                    iQ = i;
                    while (i < iQ2) {
                        Object obj = this.b[i];
                        if (collection.contains(obj)) {
                            this.b[iQ] = obj;
                            iQ++;
                        } else {
                            z = true;
                        }
                        i++;
                    }
                    l.l(this.b, null, iQ, iQ2);
                } else {
                    int length = this.b.length;
                    boolean z2 = false;
                    int i2 = i;
                    while (i < length) {
                        Object[] objArr = this.b;
                        Object obj2 = objArr[i];
                        objArr[i] = null;
                        if (collection.contains(obj2)) {
                            this.b[i2] = obj2;
                            i2++;
                        } else {
                            z2 = true;
                        }
                        i++;
                    }
                    iQ = q(i2);
                    for (int i3 = 0; i3 < iQ2; i3++) {
                        Object[] objArr2 = this.b;
                        Object obj3 = objArr2[i3];
                        objArr2[i3] = null;
                        if (collection.contains(obj3)) {
                            this.b[iQ] = obj3;
                            iQ = m(iQ);
                        } else {
                            z2 = true;
                        }
                    }
                    z = z2;
                }
                if (z) {
                    r();
                    this.c = o(iQ - this.a);
                }
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i, E e2) {
        d.Companion.b(i, size());
        int iQ = q(this.a + i);
        Object[] objArr = this.b;
        E e3 = (E) objArr[iQ];
        objArr[iQ] = e2;
        return e3;
    }

    public final void u(int i, int i2) {
        int iQ = q(this.a + (i - 1));
        int iQ2 = q(this.a + (i2 - 1));
        while (i > 0) {
            int i3 = iQ + 1;
            int iMin = Math.min(i, Math.min(i3, iQ2 + 1));
            Object[] objArr = this.b;
            int i4 = iQ2 - iMin;
            int i5 = iQ - iMin;
            l.f(objArr, objArr, i4 + 1, i5 + 1, i3);
            iQ = o(i5);
            iQ2 = o(i4);
            i -= iMin;
        }
    }

    public final void v(int i, int i2) {
        int iQ = q(this.a + i2);
        int iQ2 = q(this.a + i);
        int size = size();
        while (true) {
            size -= i2;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.b;
            i2 = Math.min(size, Math.min(objArr.length - iQ, objArr.length - iQ2));
            Object[] objArr2 = this.b;
            int i3 = iQ + i2;
            l.f(objArr2, objArr2, iQ2, iQ, i3);
            iQ = q(i3);
            iQ2 = q(iQ2 + i2);
        }
    }

    public final void addFirst(E e2) {
        r();
        j(size() + 1);
        int i = i(this.a);
        this.a = i;
        this.b[i] = e2;
        this.c = size() + 1;
    }

    public final void addLast(E e2) {
        r();
        j(size() + 1);
        this.b[q(this.a + size())] = e2;
        this.c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            r();
            p(this.a, q(this.a + size()));
        }
        this.a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final E first() {
        if (!isEmpty()) {
            return (E) this.b[this.a];
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final void g(int i, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.b.length;
        while (i < length && it.hasNext()) {
            this.b[i] = it.next();
            i++;
        }
        int i2 = this.a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.b[i3] = it.next();
        }
        this.c = size() + collection.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public final E l() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.b[this.a];
    }

    public final E last() {
        if (!isEmpty()) {
            return (E) this.b[q(this.a + s.j(this))];
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final E n() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.b[q(this.a + s.j(this))];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    public final E removeFirst() {
        if (!isEmpty()) {
            r();
            Object[] objArr = this.b;
            int i = this.a;
            E e2 = (E) objArr[i];
            objArr[i] = null;
            this.a = m(i);
            this.c = size() - 1;
            return e2;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final E removeLast() {
        if (!isEmpty()) {
            r();
            int iQ = q(this.a + s.j(this));
            Object[] objArr = this.b;
            E e2 = (E) objArr[iQ];
            objArr[iQ] = null;
            this.c = size() - 1;
            return e2;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final E s() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    public final E t() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        wh.p.g(collection, "elements");
        d.Companion.c(i, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        r();
        j(size() + collection.size());
        int iQ = q(this.a + size());
        int iQ2 = q(this.a + i);
        int size = collection.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.a;
            int length = i2 - size;
            if (iQ2 < i2) {
                Object[] objArr = this.b;
                l.f(objArr, objArr, length, i2, objArr.length);
                if (size >= iQ2) {
                    Object[] objArr2 = this.b;
                    l.f(objArr2, objArr2, objArr2.length - size, 0, iQ2);
                } else {
                    Object[] objArr3 = this.b;
                    l.f(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.b;
                    l.f(objArr4, objArr4, 0, size, iQ2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.b;
                l.f(objArr5, objArr5, length, i2, iQ2);
            } else {
                Object[] objArr6 = this.b;
                length += objArr6.length;
                int i3 = iQ2 - i2;
                int length2 = objArr6.length - length;
                if (length2 >= i3) {
                    l.f(objArr6, objArr6, length, i2, iQ2);
                } else {
                    l.f(objArr6, objArr6, length, i2, i2 + length2);
                    Object[] objArr7 = this.b;
                    l.f(objArr7, objArr7, 0, this.a + length2, iQ2);
                }
            }
            this.a = length;
            g(o(iQ2 - size), collection);
        } else {
            int i4 = iQ2 + size;
            if (iQ2 < iQ) {
                int i5 = size + iQ;
                Object[] objArr8 = this.b;
                if (i5 <= objArr8.length) {
                    l.f(objArr8, objArr8, i4, iQ2, iQ);
                } else if (i4 >= objArr8.length) {
                    l.f(objArr8, objArr8, i4 - objArr8.length, iQ2, iQ);
                } else {
                    int length3 = iQ - (i5 - objArr8.length);
                    l.f(objArr8, objArr8, 0, length3, iQ);
                    Object[] objArr9 = this.b;
                    l.f(objArr9, objArr9, i4, iQ2, length3);
                }
            } else {
                Object[] objArr10 = this.b;
                l.f(objArr10, objArr10, size, 0, iQ);
                Object[] objArr11 = this.b;
                if (i4 >= objArr11.length) {
                    l.f(objArr11, objArr11, i4 - objArr11.length, iQ2, objArr11.length);
                } else {
                    l.f(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.b;
                    l.f(objArr12, objArr12, i4, iQ2, objArr12.length - size);
                }
            }
            g(iQ2, collection);
        }
        return true;
    }

    public i() {
        this.b = e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
