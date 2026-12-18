package tk;

import java.util.AbstractList;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: BlockingArrayQueue.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e<E> extends AbstractList<E> implements BlockingQueue<E> {
    public final int c;
    public final int e;
    public volatile int f;
    public Object[] g;
    public final ReentrantLock h;
    public final Condition i;
    public int j;
    public final ReentrantLock k;
    public int l;
    public final int a = 128;
    public final int b = 64;
    public final AtomicInteger d = new AtomicInteger();

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.concurrent.BlockingQueue, java.util.Queue
    public boolean add(E e) {
        return offer(e);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Queue
    public boolean offer(E e) {
        e.getClass();
        this.k.lock();
        try {
            if (this.d.get() < this.c) {
                if (this.d.get() == this.f) {
                    this.h.lock();
                    try {
                        if (e()) {
                            this.h.unlock();
                        } else {
                            this.h.unlock();
                        }
                    } catch (Throwable th) {
                        this.h.unlock();
                        throw th;
                    }
                }
                Object[] objArr = this.g;
                int i = this.l;
                objArr[i] = e;
                this.l = (i + 1) % this.f;
                boolean z = this.d.getAndIncrement() == 0;
                this.k.unlock();
                if (z) {
                    this.h.lock();
                    try {
                        this.i.signal();
                    } finally {
                        this.h.unlock();
                    }
                }
                return true;
            }
            this.k.unlock();
            return false;
        } catch (Throwable th2) {
            this.k.unlock();
            throw th2;
        }
    }

    @Override // java.util.Queue
    public E poll() {
        E e = null;
        if (this.d.get() == 0) {
            return null;
        }
        this.h.lock();
        try {
            if (this.d.get() > 0) {
                int i = this.j;
                Object[] objArr = this.g;
                Object obj = objArr[i];
                objArr[i] = null;
                this.j = (i + 1) % this.f;
                if (this.d.decrementAndGet() > 0) {
                    this.i.signal();
                }
                e = (E) obj;
            }
            return e;
        } finally {
            this.h.unlock();
        }
    }

    @Override // java.util.Queue
    public E remove() {
        E ePoll = poll();
        if (ePoll != null) {
            return ePoll;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, E e) {
        e.getClass();
        this.k.lock();
        try {
            this.h.lock();
            try {
                if (i < 0 || i > this.d.get()) {
                    throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.d + ")");
                }
                if (i == this.d.get()) {
                    add(e);
                } else {
                    if (this.l == this.j && !e()) {
                        throw new IllegalStateException("full");
                    }
                    int i2 = this.j + i;
                    if (i2 >= this.f) {
                        i2 -= this.f;
                    }
                    this.d.incrementAndGet();
                    int i3 = (this.l + 1) % this.f;
                    this.l = i3;
                    if (i2 < i3) {
                        Object[] objArr = this.g;
                        System.arraycopy(objArr, i2, objArr, i2 + 1, i3 - i2);
                        this.g[i2] = e;
                    } else {
                        if (i3 > 0) {
                            Object[] objArr2 = this.g;
                            System.arraycopy(objArr2, 0, objArr2, 1, i3);
                            Object[] objArr3 = this.g;
                            objArr3[0] = objArr3[this.f - 1];
                        }
                        Object[] objArr4 = this.g;
                        System.arraycopy(objArr4, i2, objArr4, i2 + 1, (this.f - i2) - 1);
                        this.g[i2] = e;
                    }
                }
                this.h.unlock();
                this.k.unlock();
            } catch (Throwable th) {
                this.h.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            this.k.unlock();
            throw th2;
        }
    }

    public int c() {
        return this.f;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.k.lock();
        try {
            this.h.lock();
            try {
                this.j = 0;
                this.l = 0;
                this.d.set(0);
                this.h.unlock();
                this.k.unlock();
            } catch (Throwable th) {
                this.h.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            this.k.unlock();
            throw th2;
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection, int i) {
        throw new UnsupportedOperationException();
    }

    public final boolean e() {
        int i;
        if (this.e <= 0) {
            return false;
        }
        this.k.lock();
        try {
            this.h.lock();
            try {
                int i2 = this.j;
                int i3 = this.l;
                Object[] objArr = new Object[this.f + this.e];
                if (i2 < i3) {
                    i = i3 - i2;
                    System.arraycopy(this.g, i2, objArr, 0, i);
                } else if (i2 > i3 || this.d.get() > 0) {
                    int i4 = (this.f + i3) - i2;
                    int i5 = this.f - i2;
                    System.arraycopy(this.g, i2, objArr, 0, i5);
                    System.arraycopy(this.g, 0, objArr, i5, i3);
                    i = i4;
                } else {
                    i = 0;
                }
                this.g = objArr;
                this.f = objArr.length;
                this.j = 0;
                this.l = i;
                this.h.unlock();
                this.k.unlock();
                return true;
            } catch (Throwable th) {
                this.h.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            this.k.unlock();
            throw th2;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        this.k.lock();
        try {
            this.h.lock();
            try {
                if (i < 0 || i >= this.d.get()) {
                    throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.d + ")");
                }
                int i2 = this.j + i;
                if (i2 >= this.f) {
                    i2 -= this.f;
                }
                E e = (E) this.g[i2];
                this.h.unlock();
                this.k.unlock();
                return e;
            } catch (Throwable th) {
                this.h.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            this.k.unlock();
            throw th2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.d.get() == 0;
    }

    @Override // java.util.Queue
    public E peek() {
        E e = null;
        if (this.d.get() == 0) {
            return null;
        }
        this.h.lock();
        try {
            if (this.d.get() > 0) {
                e = (E) this.g[this.j];
            }
            return e;
        } finally {
            this.h.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        this.k.lock();
        try {
            this.h.lock();
            try {
                int iC = c() - size();
                this.h.unlock();
                this.k.unlock();
                return iC;
            } catch (Throwable th) {
                this.h.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            this.k.unlock();
            throw th2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.d.get();
    }

    @Override // java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        this.h.lockInterruptibly();
        while (this.d.get() == 0) {
            try {
                try {
                    this.i.await();
                } catch (InterruptedException e) {
                    this.i.signal();
                    throw e;
                }
            } catch (Throwable th) {
                this.h.unlock();
                throw th;
            }
        }
        int i = this.j;
        Object[] objArr = this.g;
        E e2 = (E) objArr[i];
        objArr[i] = null;
        this.j = (i + 1) % this.f;
        if (this.d.decrementAndGet() > 0) {
            this.i.signal();
        }
        this.h.unlock();
        return e2;
    }

    public e(int i, int i2) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.h = reentrantLock;
        this.i = reentrantLock.newCondition();
        this.k = new ReentrantLock();
        Object[] objArr = new Object[i];
        this.g = objArr;
        this.f = objArr.length;
        this.e = i2;
        this.c = Integer.MAX_VALUE;
    }

    @Override // java.util.Queue
    public E element() {
        E ePeek = peek();
        if (ePeek != null) {
            return ePeek;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(E e) throws InterruptedException {
        if (add(e)) {
        } else {
            throw new IllegalStateException("full");
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i) {
        this.k.lock();
        try {
            this.h.lock();
            try {
                if (i >= 0 && i < this.d.get()) {
                    int i2 = this.j + i;
                    if (i2 >= this.f) {
                        i2 -= this.f;
                    }
                    Object[] objArr = this.g;
                    E e = (E) objArr[i2];
                    int i3 = this.l;
                    if (i2 < i3) {
                        System.arraycopy(objArr, i2 + 1, objArr, i2, i3 - i2);
                        this.l--;
                        this.d.decrementAndGet();
                    } else {
                        System.arraycopy(objArr, i2 + 1, objArr, i2, (this.f - i2) - 1);
                        if (this.l > 0) {
                            Object[] objArr2 = this.g;
                            int i4 = this.f;
                            Object[] objArr3 = this.g;
                            objArr2[i4] = objArr3[0];
                            System.arraycopy(objArr3, 1, objArr3, 0, this.l - 1);
                            this.l--;
                        } else {
                            this.l = this.f - 1;
                        }
                        this.d.decrementAndGet();
                    }
                    this.h.unlock();
                    this.k.unlock();
                    return e;
                }
                throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.d + ")");
            } catch (Throwable th) {
                this.h.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            this.k.unlock();
            throw th2;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i, E e) {
        e.getClass();
        this.k.lock();
        try {
            this.h.lock();
            try {
                if (i >= 0 && i < this.d.get()) {
                    int i2 = this.j + i;
                    if (i2 >= this.f) {
                        i2 -= this.f;
                    }
                    Object[] objArr = this.g;
                    E e2 = (E) objArr[i2];
                    objArr[i2] = e;
                    this.h.unlock();
                    this.k.unlock();
                    return e2;
                }
                throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.d + ")");
            } catch (Throwable th) {
                this.h.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            this.k.unlock();
            throw th2;
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public E poll(long j, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j);
        this.h.lockInterruptibly();
        while (this.d.get() == 0) {
            try {
                try {
                    if (nanos <= 0) {
                        this.h.unlock();
                        return null;
                    }
                    nanos = this.i.awaitNanos(nanos);
                } catch (InterruptedException e) {
                    this.i.signal();
                    throw e;
                }
            } catch (Throwable th) {
                this.h.unlock();
                throw th;
            }
        }
        Object[] objArr = this.g;
        int i = this.j;
        E e2 = (E) objArr[i];
        objArr[i] = null;
        this.j = (i + 1) % this.f;
        if (this.d.decrementAndGet() > 0) {
            this.i.signal();
        }
        this.h.unlock();
        return e2;
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(E e, long j, TimeUnit timeUnit) throws InterruptedException {
        throw new UnsupportedOperationException();
    }
}
