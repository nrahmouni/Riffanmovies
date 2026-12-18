package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.queue.MpscLinkedQueue;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableBufferExactBoundary.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k<T, U extends Collection<? super T>, B> extends ug.a<T, U> {
    public final fg.p<B> b;
    public final Callable<U> c;

    /* JADX INFO: compiled from: ObservableBufferExactBoundary.java */
    public static final class a<T, U extends Collection<? super T>, B> extends ah.c<B> {
        public final b<T, U, B> b;

        public void onComplete() {
            this.b.onComplete();
        }

        public void onError(Throwable th) {
            this.b.onError(th);
        }

        public void onNext(B b) {
            this.b.n();
        }

        public a(b<T, U, B> bVar) {
            this.b = bVar;
        }
    }

    /* JADX INFO: compiled from: ObservableBufferExactBoundary.java */
    public static final class b<T, U extends Collection<? super T>, B> extends pg.j<T, U, U> implements jg.b {
        public final Callable<U> g;
        public final fg.p<B> h;
        public jg.b i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public jg.b f32j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public U f33k;

        public void onComplete() {
            synchronized (this) {
                U u = this.f33k;
                if (u == null) {
                    return;
                }
                this.f33k = null;
                ((pg.j) this).c.offer(u);
                ((pg.j) this).e = true;
                if (g()) {
                    yg.k.c(((pg.j) this).c, ((pg.j) this).b, false, this, this);
                }
            }
        }

        public void onNext(T t) {
            synchronized (this) {
                U u = this.f33k;
                if (u == null) {
                    return;
                }
                u.add(t);
            }
        }

        public b(fg.r<? super U> rVar, Callable<U> callable, fg.p<B> pVar) {
            super(rVar, new MpscLinkedQueue());
            this.g = callable;
            this.h = pVar;
        }

        public void dispose() {
            if (((pg.j) this).d) {
                return;
            }
            ((pg.j) this).d = true;
            this.f32j.dispose();
            this.i.dispose();
            if (g()) {
                ((pg.j) this).c.clear();
            }
        }

        public boolean isDisposed() {
            return ((pg.j) this).d;
        }

        /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
        public void d(fg.r<? super U> rVar, U u) {
            ((pg.j) this).b.onNext(u);
        }

        public void n() {
            try {
                U u = (U) ng.a.e(this.g.call(), "The buffer supplied is null");
                synchronized (this) {
                    U u2 = this.f33k;
                    if (u2 == null) {
                        return;
                    }
                    this.f33k = u;
                    i(u2, false, this);
                }
            } catch (Throwable th) {
                kg.a.b(th);
                dispose();
                ((pg.j) this).b.onError(th);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.i, bVar)) {
                this.i = bVar;
                try {
                    this.f33k = (U) ng.a.e(this.g.call(), "The buffer supplied is null");
                    a aVar = new a(this);
                    this.f32j = aVar;
                    ((pg.j) this).b.onSubscribe(this);
                    if (((pg.j) this).d) {
                        return;
                    }
                    this.h.subscribe(aVar);
                } catch (Throwable th) {
                    kg.a.b(th);
                    ((pg.j) this).d = true;
                    bVar.dispose();
                    EmptyDisposable.error(th, ((pg.j) this).b);
                }
            }
        }

        public void onError(Throwable th) {
            dispose();
            ((pg.j) this).b.onError(th);
        }
    }

    public void subscribeActual(fg.r<? super U> rVar) {
        this.a.subscribe(new b(new ah.e(rVar), this.c, this.b));
    }

    public k(fg.p<T> pVar, fg.p<B> pVar2, Callable<U> callable) {
        super(pVar);
        this.b = pVar2;
        this.c = callable;
    }
}
