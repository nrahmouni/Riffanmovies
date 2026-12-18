package io.reactivex.internal.operators.observable;

import fg.p;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import jg.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class ObservableBuffer<T, U extends Collection<? super T>> extends ug.a<T, U> {
    public final int b;
    public final int c;
    public final Callable<U> d;

    public static final class BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements r<T>, b {
        private static final long serialVersionUID = -8223395059921494546L;
        public final Callable<U> bufferSupplier;
        public final ArrayDeque<U> buffers = new ArrayDeque<>();
        public final int count;
        public final r<? super U> downstream;
        public long index;
        public final int skip;
        public b upstream;

        public void dispose() {
            this.upstream.dispose();
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onComplete() {
            while (!this.buffers.isEmpty()) {
                this.downstream.onNext(this.buffers.poll());
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th) {
            this.buffers.clear();
            this.downstream.onError(th);
        }

        public void onNext(T t) {
            long j2 = this.index;
            this.index = 1 + j2;
            if (j2 % ((long) this.skip) == 0) {
                try {
                    this.buffers.offer((U) ((Collection) ng.a.e(this.bufferSupplier.call(), "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
                } catch (Throwable th) {
                    this.buffers.clear();
                    this.upstream.dispose();
                    this.downstream.onError(th);
                    return;
                }
            }
            Iterator<U> it = this.buffers.iterator();
            while (it.hasNext()) {
                U next = it.next();
                next.add(t);
                if (this.count <= next.size()) {
                    it.remove();
                    this.downstream.onNext(next);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public BufferSkipObserver(r<? super U> rVar, int i, int i2, Callable<U> callable) {
            this.downstream = rVar;
            this.count = i;
            this.skip = i2;
            this.bufferSupplier = callable;
        }
    }

    public static final class a<T, U extends Collection<? super T>> implements r<T>, b {
        public final r<? super U> a;
        public final int b;
        public final Callable<U> c;
        public U d;
        public int e;
        public b f;

        public void onError(Throwable th) {
            this.d = null;
            this.a.onError(th);
        }

        public boolean a() {
            try {
                this.d = (U) ng.a.e(this.c.call(), "Empty buffer supplied");
                return true;
            } catch (Throwable th) {
                kg.a.b(th);
                this.d = null;
                b bVar = this.f;
                if (bVar == null) {
                    EmptyDisposable.error(th, this.a);
                    return false;
                }
                bVar.dispose();
                this.a.onError(th);
                return false;
            }
        }

        public void dispose() {
            this.f.dispose();
        }

        public boolean isDisposed() {
            return this.f.isDisposed();
        }

        public void onComplete() {
            U u = this.d;
            if (u != null) {
                this.d = null;
                if (!u.isEmpty()) {
                    this.a.onNext(u);
                }
                this.a.onComplete();
            }
        }

        public void onNext(T t) {
            U u = this.d;
            if (u != null) {
                u.add(t);
                int i = this.e + 1;
                this.e = i;
                if (i >= this.b) {
                    this.a.onNext(u);
                    this.e = 0;
                    a();
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f, bVar)) {
                this.f = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(r<? super U> rVar, int i, Callable<U> callable) {
            this.a = rVar;
            this.b = i;
            this.c = callable;
        }
    }

    public void subscribeActual(r<? super U> rVar) {
        int i = this.c;
        int i2 = this.b;
        if (i != i2) {
            ((ug.a) this).a.subscribe(new BufferSkipObserver(rVar, this.b, this.c, this.d));
            return;
        }
        a aVar = new a(rVar, i2, this.d);
        if (aVar.a()) {
            ((ug.a) this).a.subscribe(aVar);
        }
    }

    public ObservableBuffer(p<T> pVar, int i, int i2, Callable<U> callable) {
        super(pVar);
        this.b = i;
        this.c = i2;
        this.d = callable;
    }
}
