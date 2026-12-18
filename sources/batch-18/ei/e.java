package ei;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class e<T> implements g<T> {
    public final g<T> a;
    public final boolean b;
    public final vh.l<T, Boolean> c;

    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a implements Iterator<T>, xh.a {
        public final Iterator<T> a;
        public int b = -1;
        public T c;
        public final /* synthetic */ e<T> d;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(e<T> eVar) {
            this.d = eVar;
            this.a = eVar.a.iterator();
        }

        public final void a() {
            while (this.a.hasNext()) {
                T next = this.a.next();
                if (((Boolean) this.d.c.invoke(next)).booleanValue() == this.d.b) {
                    this.c = next;
                    this.b = 1;
                    return;
                }
            }
            this.b = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b == -1) {
                a();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.b == -1) {
                a();
            }
            if (this.b == 0) {
                throw new NoSuchElementException();
            }
            T t = this.c;
            this.c = null;
            this.b = -1;
            return t;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(g<? extends T> gVar, boolean z, vh.l<? super T, Boolean> lVar) {
        wh.p.g(gVar, "sequence");
        wh.p.g(lVar, "predicate");
        this.a = gVar;
        this.b = z;
        this.c = lVar;
    }

    public Iterator<T> iterator() {
        return new a(this);
    }
}
