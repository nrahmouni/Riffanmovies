package ei;

import java.util.Iterator;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b<T> implements g<T>, c<T> {
    public final g<T> a;
    public final int b;

    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a implements Iterator<T>, xh.a {
        public final Iterator<T> a;
        public int b;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void a() {
            while (this.b > 0 && this.a.hasNext()) {
                this.a.next();
                this.b--;
            }
        }

        public a(b<T> bVar) {
            this.a = bVar.a.iterator();
            this.b = bVar.b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            return this.a.next();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(g<? extends T> gVar, int i) {
        wh.p.g(gVar, "sequence");
        this.a = gVar;
        this.b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // ei.c
    public g<T> a(int i) {
        int i2 = this.b + i;
        return i2 < 0 ? new b(this, i) : new b(this.a, i2);
    }

    @Override // ei.c
    public g<T> b(int i) {
        int i2 = this.b;
        int i3 = i2 + i;
        return i3 < 0 ? new r(this, i) : new q(this.a, i2, i3);
    }

    @Override // ei.g
    public Iterator<T> iterator() {
        return new a(this);
    }
}
