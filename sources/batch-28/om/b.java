package om;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: Iterators.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class b<E> implements Iterator<E> {
    public final Iterator<E> a;
    public int b = 0;
    public boolean c = false;

    public abstract void a(int i);

    @Override // java.util.Iterator
    public E next() {
        this.c = false;
        this.b++;
        return this.a.next();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        int i = this.b;
        if (i == 0) {
            throw new IllegalStateException("Call next() first");
        }
        if (this.c) {
            throw new IllegalStateException("Already removed current, call next()");
        }
        a(i - 1);
        this.c = true;
    }

    public b(Collection<E> collection) {
        this.a = new CopyOnWriteArrayList(collection).iterator();
    }
}
