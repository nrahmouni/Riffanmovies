package ei;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class q<T> implements g<T>, c<T> {
    public final g<T> a;
    public final int b;
    public final int c;

    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a implements Iterator<T>, xh.a {
        public final Iterator<T> a;
        public int b;
        public final /* synthetic */ q<T> c;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(q<T> qVar) {
            this.c = qVar;
            this.a = qVar.a.iterator();
        }

        public final void a() {
            while (this.b < this.c.b && this.a.hasNext()) {
                this.a.next();
                this.b++;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            if (this.b < this.c.c && this.a.hasNext()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            if (this.b < this.c.c) {
                this.b++;
                return this.a.next();
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q(g<? extends T> gVar, int i, int i2) {
        wh.p.g(gVar, "sequence");
        this.a = gVar;
        this.b = i;
        this.c = i2;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("startIndex should be non-negative, but is " + i).toString());
        }
        if (!(i2 >= 0)) {
            throw new IllegalArgumentException(("endIndex should be non-negative, but is " + i2).toString());
        }
        if (i2 >= i) {
            return;
        }
        throw new IllegalArgumentException(("endIndex should be not less than startIndex, but was " + i2 + " < " + i).toString());
    }

    public final int f() {
        return this.c - this.b;
    }

    @Override // ei.g
    public Iterator<T> iterator() {
        return new a(this);
    }

    @Override // ei.c
    public g<T> a(int i) {
        if (i >= f()) {
            return n.g();
        }
        return new q(this.a, this.b + i, this.c);
    }

    @Override // ei.c
    public g<T> b(int i) {
        if (i >= f()) {
            return this;
        }
        g<T> gVar = this.a;
        int i2 = this.b;
        return new q(gVar, i2, i + i2);
    }
}
