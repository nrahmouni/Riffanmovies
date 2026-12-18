package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableDebounce.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q<T, U> extends ug.a<T, T> {
    public final lg.o<? super T, ? extends fg.p<U>> b;

    /* JADX INFO: compiled from: ObservableDebounce.java */
    public static final class a<T, U> implements fg.r<T>, jg.b {
        public final fg.r<? super T> a;
        public final lg.o<? super T, ? extends fg.p<U>> b;
        public jg.b c;
        public final AtomicReference<jg.b> d = new AtomicReference<>();
        public volatile long e;
        public boolean f;

        /* JADX INFO: renamed from: ug.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableDebounce.java */
        public static final class C0031a<T, U> extends ah.c<U> {
            public final a<T, U> b;
            public final long c;
            public final T d;
            public boolean e;
            public final AtomicBoolean f = new AtomicBoolean();

            public void b() {
                if (this.f.compareAndSet(false, true)) {
                    this.b.a(this.c, this.d);
                }
            }

            public void onComplete() {
                if (this.e) {
                    return;
                }
                this.e = true;
                b();
            }

            public void onError(Throwable th) {
                if (this.e) {
                    bh.a.s(th);
                } else {
                    this.e = true;
                    this.b.onError(th);
                }
            }

            public void onNext(U u) {
                if (this.e) {
                    return;
                }
                this.e = true;
                dispose();
                b();
            }

            public C0031a(a<T, U> aVar, long j2, T t) {
                this.b = aVar;
                this.c = j2;
                this.d = t;
            }
        }

        public void a(long j2, T t) {
            if (j2 == this.e) {
                this.a.onNext(t);
            }
        }

        public void dispose() {
            this.c.dispose();
            DisposableHelper.dispose(this.d);
        }

        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            jg.b bVar = this.d.get();
            if (bVar != DisposableHelper.DISPOSED) {
                ((C0031a) bVar).b();
                DisposableHelper.dispose(this.d);
                this.a.onComplete();
            }
        }

        public void onError(Throwable th) {
            DisposableHelper.dispose(this.d);
            this.a.onError(th);
        }

        public void onNext(T t) {
            if (this.f) {
                return;
            }
            long j2 = this.e + 1;
            this.e = j2;
            jg.b bVar = this.d.get();
            if (bVar != null) {
                bVar.dispose();
            }
            try {
                fg.p pVar = (fg.p) ng.a.e(this.b.apply(t), "The ObservableSource supplied is null");
                C0031a c0031a = new C0031a(this, j2, t);
                if (androidx.lifecycle.e.a(this.d, bVar, c0031a)) {
                    pVar.subscribe(c0031a);
                }
            } catch (Throwable th) {
                kg.a.b(th);
                dispose();
                this.a.onError(th);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super T> rVar, lg.o<? super T, ? extends fg.p<U>> oVar) {
            this.a = rVar;
            this.b = oVar;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        this.a.subscribe(new a(new ah.e(rVar), this.b));
    }

    public q(fg.p<T> pVar, lg.o<? super T, ? extends fg.p<U>> oVar) {
        super(pVar);
        this.b = oVar;
    }
}
