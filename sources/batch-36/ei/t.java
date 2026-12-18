package ei;

import java.util.Iterator;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class t<T, R> implements g<R> {
    public final g<T> a;
    public final vh.l<T, R> b;

    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a implements Iterator<R>, xh.a {
        public final Iterator<T> a;
        public final /* synthetic */ t<T, R> b;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(t<T, R> tVar) {
            this.b = tVar;
            this.a = tVar.a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) this.b.b.invoke(this.a.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(g<? extends T> gVar, vh.l<? super T, ? extends R> lVar) {
        wh.p.g(gVar, "sequence");
        wh.p.g(lVar, "transformer");
        this.a = gVar;
        this.b = lVar;
    }

    @Override // ei.g
    public Iterator<R> iterator() {
        return new a(this);
    }
}
