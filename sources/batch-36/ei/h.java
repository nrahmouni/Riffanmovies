package ei;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class h<T> extends i<T> implements Iterator<T>, mh.c<ih.s>, xh.a {
    public int a;
    public T b;
    public Iterator<? extends T> c;
    public mh.c<? super ih.s> d;

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // ei.i
    public Object a(T t, mh.c<? super ih.s> cVar) {
        this.b = t;
        this.a = 3;
        this.d = cVar;
        Object objF = nh.a.f();
        if (objF == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objF == nh.a.f() ? objF : ih.s.a;
    }

    public final Throwable f() {
        int i = this.a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.a);
    }

    public kotlin.coroutines.d getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    public final void h(mh.c<? super ih.s> cVar) {
        this.d = cVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw f();
                }
                Iterator<? extends T> it = this.c;
                wh.p.d(it);
                if (it.hasNext()) {
                    this.a = 2;
                    return true;
                }
                this.c = null;
            }
            this.a = 5;
            mh.c<? super ih.s> cVar = this.d;
            wh.p.d(cVar);
            this.d = null;
            Result.a aVar = Result.Companion;
            cVar.resumeWith(Result.constructor-impl(ih.s.a));
        }
    }

    @Override // java.util.Iterator
    public T next() throws Throwable {
        int i = this.a;
        if (i == 0 || i == 1) {
            return g();
        }
        if (i == 2) {
            this.a = 1;
            Iterator<? extends T> it = this.c;
            wh.p.d(it);
            return it.next();
        }
        if (i != 3) {
            throw f();
        }
        this.a = 0;
        T t = this.b;
        this.b = null;
        return t;
    }

    @Override // ei.i
    public Object e(Iterator<? extends T> it, mh.c<? super ih.s> cVar) {
        if (!it.hasNext()) {
            return ih.s.a;
        }
        this.c = it;
        this.a = 2;
        this.d = cVar;
        Object objF = nh.a.f();
        if (objF == nh.a.f()) {
            oh.f.c(cVar);
        }
        if (objF == nh.a.f()) {
            return objF;
        }
        return ih.s.a;
    }

    public final T g() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    public void resumeWith(Object obj) {
        kotlin.c.b(obj);
        this.a = 4;
    }
}
