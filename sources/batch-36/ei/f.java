package ei;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class f<T> implements g<T> {
    public final vh.a<T> a;
    public final vh.l<T, T> b;

    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a implements Iterator<T>, xh.a {
        public T a;
        public int b = -2;
        public final /* synthetic */ f<T> c;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(f<T> fVar) {
            this.c = fVar;
        }

        public final void a() {
            T t;
            if (this.b == -2) {
                t = (T) this.c.a.invoke();
            } else {
                vh.l lVar = this.c.b;
                T t2 = this.a;
                wh.p.d(t2);
                t = (T) lVar.invoke(t2);
            }
            this.a = t;
            this.b = t == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b < 0) {
                a();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.b < 0) {
                a();
            }
            if (this.b == 0) {
                throw new NoSuchElementException();
            }
            T t = this.a;
            wh.p.e(t, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.b = -1;
            return t;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(vh.a<? extends T> aVar, vh.l<? super T, ? extends T> lVar) {
        wh.p.g(aVar, "getInitialValue");
        wh.p.g(lVar, "getNextValue");
        this.a = aVar;
        this.b = lVar;
    }

    @Override // ei.g
    public Iterator<T> iterator() {
        return new a(this);
    }
}
