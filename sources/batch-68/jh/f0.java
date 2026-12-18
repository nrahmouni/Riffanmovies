package jh;

import java.util.Iterator;

/* JADX INFO: compiled from: Iterators.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class f0<T> implements Iterator<d0<? extends T>>, xh.a {
    public final Iterator<T> a;
    public int b;

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f0(Iterator<? extends T> it) {
        wh.p.g(it, "iterator");
        this.a = it;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final d0<T> next() {
        int i = this.b;
        this.b = i + 1;
        if (i < 0) {
            s.q();
        }
        return new d0<>(i, this.a.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }
}
