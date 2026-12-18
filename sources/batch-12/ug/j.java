package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.queue.MpscLinkedQueue;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableBufferBoundarySupplier.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j<T, U extends Collection<? super T>, B> extends ug.a<T, U> {
    public final Callable<? extends fg.p<B>> b;
    public final Callable<U> c;

    /* JADX INFO: compiled from: ObservableBufferBoundarySupplier.java */
    public static final class a<T, U extends Collection<? super T>, B> extends ah.c<B> {
        public final b<T, U, B> b;
        public boolean c;

        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.o();
        }

        public void onError(Throwable th) {
            if (this.c) {
                bh.a.s(th);
            } else {
                this.c = true;
                this.b.onError(th);
            }
        }

        public void onNext(B b) {
            if (this.c) {
                return;
            }
            this.c = true;
            dispose();
            this.b.o();
        }

        public a(b<T, U, B> bVar) {
            this.b = bVar;
        }
    }

    /* JADX INFO: compiled from: ObservableBufferBoundarySupplier.java */
    public static final class b<T, U extends Collection<? super T>, B> extends pg.j<T, U, U> implements jg.b {
        public final Callable<U> g;
        public final Callable<? extends fg.p<B>> h;
        public jg.b i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AtomicReference<jg.b> f30j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public U f31k;

        public void onComplete() {
            synchronized (this) {
                U u = this.f31k;
                if (u == null) {
                    return;
                }
                this.f31k = null;
                ((pg.j) this).c.offer(u);
                ((pg.j) this).e = true;
                if (g()) {
                    yg.k.c(((pg.j) this).c, ((pg.j) this).b, false, this, this);
                }
            }
        }

        public void onNext(T t) {
            synchronized (this) {
                U u = this.f31k;
                if (u == null) {
                    return;
                }
                u.add(t);
            }
        }

        public b(fg.r<? super U> rVar, Callable<U> callable, Callable<? extends fg.p<B>> callable2) {
            super(rVar, new MpscLinkedQueue());
            this.f30j = new AtomicReference<>();
            this.g = callable;
            this.h = callable2;
        }

        public void dispose() {
            if (((pg.j) this).d) {
                return;
            }
            ((pg.j) this).d = true;
            this.i.dispose();
            n();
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
            DisposableHelper.dispose(this.f30j);
        }

        public void o() {
            try {
                U u = (U) ng.a.e(this.g.call(), "The buffer supplied is null");
                try {
                    fg.p pVar = (fg.p) ng.a.e(this.h.call(), "The boundary ObservableSource supplied is null");
                    a aVar = new a(this);
                    if (DisposableHelper.replace(this.f30j, aVar)) {
                        synchronized (this) {
                            U u2 = this.f31k;
                            if (u2 == null) {
                                return;
                            }
                            this.f31k = u;
                            pVar.subscribe(aVar);
                            i(u2, false, this);
                        }
                    }
                } catch (Throwable th) {
                    kg.a.b(th);
                    ((pg.j) this).d = true;
                    this.i.dispose();
                    ((pg.j) this).b.onError(th);
                }
            } catch (Throwable th2) {
                kg.a.b(th2);
                dispose();
                ((pg.j) this).b.onError(th2);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.i, bVar)) {
                this.i = bVar;
                fg.r rVar = ((pg.j) this).b;
                try {
                    this.f31k = (U) ng.a.e(this.g.call(), "The buffer supplied is null");
                    try {
                        fg.p pVar = (fg.p) ng.a.e(this.h.call(), "The boundary ObservableSource supplied is null");
                        a aVar = new a(this);
                        this.f30j.set(aVar);
                        rVar.onSubscribe(this);
                        if (((pg.j) this).d) {
                            return;
                        }
                        pVar.subscribe(aVar);
                    } catch (Throwable th) {
                        kg.a.b(th);
                        ((pg.j) this).d = true;
                        bVar.dispose();
                        EmptyDisposable.error(th, rVar);
                    }
                } catch (Throwable th2) {
                    kg.a.b(th2);
                    ((pg.j) this).d = true;
                    bVar.dispose();
                    EmptyDisposable.error(th2, rVar);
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

    public j(fg.p<T> pVar, Callable<? extends fg.p<B>> callable, Callable<U> callable2) {
        super(pVar);
        this.b = callable;
        this.c = callable2;
    }
}
