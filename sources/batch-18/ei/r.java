package ei;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class r<T> implements g<T>, c<T> {
    public final g<T> a;
    public final int b;

    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a implements Iterator<T>, xh.a {
        public int a;
        public final Iterator<T> b;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0 && this.b.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            int i = this.a;
            if (i == 0) {
                throw new NoSuchElementException();
            }
            this.a = i - 1;
            return this.b.next();
        }

        public a(r<T> rVar) {
            this.a = rVar.b;
            this.b = rVar.a.iterator();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r(g<? extends T> gVar, int i) {
        wh.p.g(gVar, "sequence");
        this.a = gVar;
        this.b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    public g<T> a(int i) {
        int i2 = this.b;
        return i >= i2 ? n.g() : new q(this.a, i, i2);
    }

    public g<T> b(int i) {
        return i >= this.b ? this : new r(this.a, i);
    }

    public Iterator<T> iterator() {
        return new a(this);
    }
}
