package ug;

import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: BlockingObservableNext.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d<T> implements Iterable<T> {
    public final fg.p<T> a;

    /* JADX INFO: compiled from: BlockingObservableNext.java */
    public static final class a<T> implements Iterator<T> {
        public final b<T> a;
        public final fg.p<T> b;
        public T c;
        public boolean d = true;
        public boolean e = true;
        public Throwable f;
        public boolean g;

        public final boolean a() {
            if (!this.g) {
                this.g = true;
                this.a.c();
                new y0(this.b).subscribe(this.a);
            }
            try {
                fg.j<T> jVarD = this.a.d();
                if (jVarD.h()) {
                    this.e = false;
                    this.c = (T) jVarD.e();
                    return true;
                }
                this.d = false;
                if (jVarD.f()) {
                    return false;
                }
                Throwable thD = jVarD.d();
                this.f = thD;
                throw ExceptionHelper.d(thD);
            } catch (InterruptedException e) {
                this.a.dispose();
                this.f = e;
                throw ExceptionHelper.d(e);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th = this.f;
            if (th != null) {
                throw ExceptionHelper.d(th);
            }
            if (this.d) {
                return !this.e || a();
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            Throwable th = this.f;
            if (th != null) {
                throw ExceptionHelper.d(th);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.e = true;
            return this.c;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }

        public a(fg.p<T> pVar, b<T> bVar) {
            this.b = pVar;
            this.a = bVar;
        }
    }

    /* JADX INFO: compiled from: BlockingObservableNext.java */
    public static final class b<T> extends ah.c<fg.j<T>> {
        public final BlockingQueue<fg.j<T>> b = new ArrayBlockingQueue(1);
        public final AtomicInteger c = new AtomicInteger();

        public void onComplete() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void onNext(fg.j<T> jVar) {
            if (this.c.getAndSet(0) == 1 || !jVar.h()) {
                while (!this.b.offer(jVar)) {
                    fg.j<T> jVarPoll = this.b.poll();
                    if (jVarPoll != null && !jVarPoll.h()) {
                        jVar = jVarPoll;
                    }
                }
            }
        }

        public void c() {
            this.c.set(1);
        }

        public fg.j<T> d() throws InterruptedException {
            c();
            yg.c.b();
            return this.b.take();
        }

        public void onError(Throwable th) {
            bh.a.s(th);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this.a, new b());
    }

    public d(fg.p<T> pVar) {
        this.a = pVar;
    }
}
