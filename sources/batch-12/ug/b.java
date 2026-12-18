package ug;

import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: BlockingObservableLatest.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b<T> implements Iterable<T> {
    public final fg.p<T> a;

    /* JADX INFO: compiled from: BlockingObservableLatest.java */
    public static final class a<T> extends ah.c<fg.j<T>> implements Iterator<T> {
        public fg.j<T> b;
        public final Semaphore c = new Semaphore(0);
        public final AtomicReference<fg.j<T>> d = new AtomicReference<>();

        public void onComplete() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void onNext(fg.j<T> jVar) {
            if (this.d.getAndSet(jVar) == null) {
                this.c.release();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            fg.j<T> jVar = this.b;
            if (jVar != null && jVar.g()) {
                throw ExceptionHelper.d(this.b.d());
            }
            if (this.b == null) {
                try {
                    yg.c.b();
                    this.c.acquire();
                    fg.j<T> andSet = this.d.getAndSet(null);
                    this.b = andSet;
                    if (andSet.g()) {
                        throw ExceptionHelper.d(andSet.d());
                    }
                } catch (InterruptedException e) {
                    dispose();
                    this.b = fg.j.b(e);
                    throw ExceptionHelper.d(e);
                }
            }
            return this.b.h();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T t = (T) this.b.e();
                this.b = null;
                return t;
            }
            throw new NoSuchElementException();
        }

        public void onError(Throwable th) {
            bh.a.s(th);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a();
        fg.k.wrap(this.a).materialize().subscribe(aVar);
        return aVar;
    }

    public b(fg.p<T> pVar) {
        this.a = pVar;
    }
}
