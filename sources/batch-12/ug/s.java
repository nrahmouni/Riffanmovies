package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ObservableDelay.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s<T> extends ug.a<T, T> {
    public final long b;
    public final TimeUnit c;
    public final fg.s d;
    public final boolean e;

    /* JADX INFO: compiled from: ObservableDelay.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.r<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final fg.s.c d;
        public final boolean e;
        public jg.b f;

        /* JADX INFO: renamed from: ug.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableDelay.java */
        public final class RunnableC0032a implements Runnable {
            public RunnableC0032a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.a.onComplete();
                } finally {
                    a.this.d.dispose();
                }
            }
        }

        /* JADX INFO: compiled from: ObservableDelay.java */
        public final class b implements Runnable {
            public final Throwable a;

            public b(Throwable th) {
                this.a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.a.onError(this.a);
                } finally {
                    a.this.d.dispose();
                }
            }
        }

        /* JADX INFO: compiled from: ObservableDelay.java */
        public final class c implements Runnable {
            public final T a;

            public c(T t) {
                this.a = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.a.onNext(this.a);
            }
        }

        public void dispose() {
            this.f.dispose();
            this.d.dispose();
        }

        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        public void onComplete() {
            this.d.c(new RunnableC0032a(), this.b, this.c);
        }

        public void onError(Throwable th) {
            this.d.c(new b(th), this.e ? this.b : 0L, this.c);
        }

        public void onNext(T t) {
            this.d.c(new c(t), this.b, this.c);
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.f, bVar)) {
                this.f = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super T> rVar, long j2, TimeUnit timeUnit, fg.s.c cVar, boolean z) {
            this.a = rVar;
            this.b = j2;
            this.c = timeUnit;
            this.d = cVar;
            this.e = z;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        this.a.subscribe(new a(this.e ? rVar : new ah.e(rVar), this.b, this.c, this.d.a(), this.e));
    }

    public s(fg.p<T> pVar, long j2, TimeUnit timeUnit, fg.s sVar, boolean z) {
        super(pVar);
        this.b = j2;
        this.c = timeUnit;
        this.d = sVar;
        this.e = z;
    }
}
